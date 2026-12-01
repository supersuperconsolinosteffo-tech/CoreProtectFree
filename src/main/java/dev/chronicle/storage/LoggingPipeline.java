package dev.chronicle.storage;

import dev.chronicle.model.LogEvent;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Bounded, observable, asynchronous logging pipeline.
 *
 * <p>Design guarantees:</p>
 * <ul>
 *   <li>The server thread only performs a non-blocking queue offer plus a cheap encode.</li>
 *   <li>The queue has a hard ceiling; saturation behaviour is explicit and configurable.</li>
 *   <li>With {@link SaturationPolicy#SPILL} overflow is written to a durable append-only
 *       file by a dedicated thread and replayed on the next start, so records are not
 *       silently lost.</li>
 *   <li>Database failures retry with backoff and then spill, rather than dropping.</li>
 *   <li>Shutdown drains the queue before closing the database.</li>
 * </ul>
 */
public final class LoggingPipeline implements AutoCloseable {

    public enum SaturationPolicy {
        /** Write overflow to a durable spill file (default). */
        SPILL,
        /** Block the producer briefly, applying real backpressure. Use with care. */
        BLOCK,
        /** Discard overflow, counting and rate-limit warning. Fastest, lossy. */
        DROP
    }

    private final Logger log;
    private final EventStore store;
    private final File spillFile;
    private final int batchSize;
    private final long flushIntervalMs;
    private final SaturationPolicy policy;
    private final long blockTimeoutMs;

    private final BlockingQueue<LogEvent> queue;
    private final BlockingQueue<LogEvent> overflow;
    private final Thread writer;
    private final Thread spiller;
    private final AtomicBoolean running = new AtomicBoolean(true);
    private final AtomicBoolean paused = new AtomicBoolean(false);

    /**
     * Records drained from the queue whose batch has not finished committing.
     *
     * <p>Without this term the accounting invariant has a hole: a batch that has been
     * drained is in neither {@code queued} nor {@code written}, so
     * {@code submitted = written + queued + spilled + dropped} is transiently false while
     * a transaction is in flight. It also made {@link #awaitIdle} unsound -- it used a
     * fixed sleep as a proxy for "the writer committed", which a slower engine (a real
     * MariaDB batch commit) can exceed, returning "idle" with records still uncommitted.</p>
     */
    private final java.util.concurrent.atomic.AtomicInteger inFlight =
            new java.util.concurrent.atomic.AtomicInteger();
    private final AtomicLong submitted = new AtomicLong();
    private final AtomicLong written = new AtomicLong();
    private final AtomicLong spilled = new AtomicLong();
    private final AtomicLong replayed = new AtomicLong();
    private final AtomicLong dropped = new AtomicLong();
    private final AtomicLong failedBatches = new AtomicLong();
    private final AtomicLong lastBatchNanos = new AtomicLong();
    private final AtomicLong lastWarnAt = new AtomicLong();

    // ---- cycle-2 instrumentation -------------------------------------------
    // The 1.0.1 pipeline exposed only lastBatchMillis, so write-latency percentiles and
    // queue pressure could not be measured at all. These are recorded with a
    // preallocated lock-free histogram: no allocation and no lock on the write path.
    private final dev.chronicle.metrics.LatencyHistogram batchLatency =
            new dev.chronicle.metrics.LatencyHistogram();
    private final dev.chronicle.metrics.LatencyHistogram persistLatency =
            new dev.chronicle.metrics.LatencyHistogram();
    private final AtomicLong peakQueueDepth = new AtomicLong();
    private final AtomicLong batches = new AtomicLong();
    private final AtomicLong enqueueNanos = new AtomicLong();
    // Denominator for enqueueNanos. It must be reset together with it: `submitted` is a
    // lifetime counter (the durability invariant needs it), so dividing a since-reset
    // numerator by a lifetime denominator understates the mean by the number of windows
    // already measured. See resetLatencyMetrics().
    private final AtomicLong enqueueSamples = new AtomicLong();

    public LoggingPipeline(Logger log, EventStore store, File spillFile, int capacity,
                           int batchSize, long flushIntervalMs, SaturationPolicy policy,
                           long blockTimeoutMs) {
        this.log = log;
        this.store = store;
        this.spillFile = spillFile;
        this.batchSize = Math.max(1, batchSize);
        this.flushIntervalMs = Math.max(1, flushIntervalMs);
        this.policy = policy;
        this.blockTimeoutMs = blockTimeoutMs;
        this.queue = new ArrayBlockingQueue<>(Math.max(16, capacity));
        this.overflow = new ArrayBlockingQueue<>(Math.max(16, capacity / 4));
        this.writer = new Thread(this::writerLoop, "Chronicle-Writer");
        this.writer.setDaemon(false);
        this.spiller = new Thread(this::spillLoop, "Chronicle-Spill");
        this.spiller.setDaemon(true);
    }

    public void start() {
        writer.start();
        spiller.start();
    }

    /**
     * Assigns the global monotonic sequence number. Called on the producer thread so that
     * ordering reflects the real order of changes, not the order rows reach the database.
     */
    public long nextSequence() {
        return store.nextSequence();
    }

    /** Producer side. Called on the server thread; must never block for long. */
    public void submit(LogEvent event) {
        if (!running.get()) {
            dropped.incrementAndGet();
            return;
        }
        long t0 = System.nanoTime();
        event.seal();
        enqueueNanos.addAndGet(System.nanoTime() - t0);
        enqueueSamples.incrementAndGet();
        submitted.incrementAndGet();
        if (queue.offer(event)) {
            int depth = queue.size();
            peakQueueDepth.accumulateAndGet(depth, Math::max);
            return;
        }
        switch (policy) {
            case BLOCK -> {
                try {
                    if (!queue.offer(event, blockTimeoutMs, TimeUnit.MILLISECONDS)) {
                        routeOverflow(event);
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    routeOverflow(event);
                }
            }
            case SPILL -> routeOverflow(event);
            case DROP -> {
                dropped.incrementAndGet();
                warnRateLimited("logging queue is full; dropping records (policy=DROP)");
            }
        }
    }

    private void routeOverflow(LogEvent event) {
        if (overflow.offer(event)) {
            return;
        }
        dropped.incrementAndGet();
        warnRateLimited("logging overflow buffer is full; records are being dropped");
    }

    private void warnRateLimited(String message) {
        long now = System.currentTimeMillis();
        long last = lastWarnAt.get();
        if (now - last > 10_000L && lastWarnAt.compareAndSet(last, now)) {
            log.warning("[Chronicle] " + message + " (dropped so far: " + dropped.get() + ")");
        }
    }

    private void writerLoop() {
        dev.chronicle.metrics.AllocationMeter.register(
                dev.chronicle.metrics.AllocationMeter.Role.WRITER);
        List<LogEvent> batch = new ArrayList<>(batchSize);
        while (running.get() || !queue.isEmpty()) {
            try {
                LogEvent first = queue.poll(flushIntervalMs, TimeUnit.MILLISECONDS);
                if (first == null) {
                    continue;
                }
                if (paused.get()) {
                    // Paused: hold the record and keep waiting rather than losing it.
                    queue.offer(first);
                    Thread.sleep(flushIntervalMs);
                    continue;
                }
                batch.clear();
                batch.add(first);
                queue.drainTo(batch, batchSize - 1);
                inFlight.addAndGet(batch.size());
                try {
                    flushBatch(batch);
                } finally {
                    inFlight.addAndGet(-batch.size());
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            } catch (Throwable t) {
                log.log(Level.SEVERE, "[Chronicle] writer loop error", t);
                try {
                    Thread.sleep(200L);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }
        // Final drain on shutdown.
        batch.clear();
        queue.drainTo(batch);
        if (!batch.isEmpty()) {
            inFlight.addAndGet(batch.size());
            try {
                flushBatch(batch);
            } finally {
                inFlight.addAndGet(-batch.size());
            }
        }
    }

    private void flushBatch(List<LogEvent> batch) {
        long start = System.nanoTime();
        int attempt = 0;
        while (true) {
            try {
                store.insertBatch(batch);
                written.addAndGet(batch.size());
                long elapsed = System.nanoTime() - start;
                lastBatchNanos.set(elapsed);
                batchLatency.record(elapsed);
                batches.incrementAndGet();
                // End-to-end latency: from the moment the oldest record in this batch
                // was captured to the moment its transaction committed. LogEvent.time is
                // wall-clock millis, so this includes queue wait, which is what a user
                // actually perceives as "how long until my action is queryable".
                long oldest = Long.MAX_VALUE;
                for (LogEvent e : batch) {
                    if (e.time < oldest) {
                        oldest = e.time;
                    }
                }
                if (oldest != Long.MAX_VALUE) {
                    long e2e = System.currentTimeMillis() - oldest;
                    if (e2e >= 0) {
                        persistLatency.record(e2e * 1_000_000L);
                    }
                }
                return;
            } catch (Throwable t) {
                attempt++;
                failedBatches.incrementAndGet();
                if (attempt >= 3) {
                    log.log(Level.SEVERE, "[Chronicle] batch write failed after " + attempt
                            + " attempts; spilling " + batch.size() + " records to disk", t);
                    for (LogEvent e : batch) {
                        if (!overflow.offer(e)) {
                            dropped.incrementAndGet();
                        }
                    }
                    return;
                }
                try {
                    Thread.sleep(100L * attempt);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        }
    }

    private void spillLoop() {
        while (running.get() || !overflow.isEmpty()) {
            try {
                LogEvent e = overflow.poll(200, TimeUnit.MILLISECONDS);
                if (e == null) {
                    continue;
                }
                List<LogEvent> pending = new ArrayList<>();
                pending.add(e);
                overflow.drainTo(pending, 4096);
                appendSpill(pending);
            } catch (InterruptedException ie) {
                Thread.currentThread().interrupt();
                break;
            } catch (Throwable t) {
                log.log(Level.SEVERE, "[Chronicle] spill writer error", t);
            }
        }
        List<LogEvent> rest = new ArrayList<>();
        overflow.drainTo(rest);
        if (!rest.isEmpty()) {
            appendSpill(rest);
        }
    }

    private synchronized void appendSpill(List<LogEvent> events) {
        File parent = spillFile.getParentFile();
        if (parent != null && !parent.exists() && !parent.mkdirs()) {
            log.severe("[Chronicle] cannot create spill directory " + parent);
            dropped.addAndGet(events.size());
            return;
        }
        // Count records as spilled only once the bytes are actually on the disk.
        // Incrementing inside the loop used to claim records that a failing flush or
        // close then lost, so a full disk reported the same records as both "spilled"
        // and "dropped" and the counters could not be reconciled.
        try {
            FileOutputStream file = new FileOutputStream(spillFile, true);
            try (DataOutputStream out = new DataOutputStream(
                    new BufferedOutputStream(file, 32768))) {
                for (LogEvent e : events) {
                    EventCodec.write(out, e);
                }
                // Push the buffer out and force it to stable storage before acknowledging.
                // This is the failure path only, so the happy path pays nothing for it;
                // without it a power loss could erase records already reported as safe.
                out.flush();
                file.getFD().sync();
            }
        } catch (IOException ex) {
            log.log(Level.SEVERE, "[Chronicle] cannot write overflow spill file; "
                    + events.size() + " records lost", ex);
            dropped.addAndGet(events.size());
            return;
        }
        spilled.addAndGet(events.size());
    }

    /** Replays a previously written spill file. Called during startup, before capture. */
    public int replaySpill() {
        if (!spillFile.exists() || spillFile.length() == 0) {
            return 0;
        }
        List<LogEvent> events = new ArrayList<>();
        try (DataInputStream in = new DataInputStream(new BufferedInputStream(
                new FileInputStream(spillFile), 32768))) {
            while (in.available() > 0) {
                events.add(EventCodec.read(in));
            }
        } catch (IOException e) {
            log.log(Level.WARNING, "[Chronicle] spill file is truncated or corrupt; "
                    + events.size() + " complete records recovered", e);
        }
        // Claim the replayed sequence numbers before anything new is captured, whether
        // or not the insert below succeeds: the numbers were already handed out once.
        for (LogEvent e : events) {
            store.advanceSequencePast(e.seq);
        }
        int ok = 0;
        List<LogEvent> batch = new ArrayList<>(batchSize);
        for (LogEvent e : events) {
            batch.add(e);
            if (batch.size() >= batchSize) {
                ok += flushReplay(batch);
                batch.clear();
            }
        }
        if (!batch.isEmpty()) {
            ok += flushReplay(batch);
        }
        replayed.addAndGet(ok);
        File backup = new File(spillFile.getParentFile(),
                spillFile.getName() + ".replayed-" + System.currentTimeMillis());
        if (spillFile.renameTo(backup)) {
            log.info("[Chronicle] replayed " + ok + " spilled records; archive kept at "
                    + backup.getName());
        } else if (!spillFile.delete()) {
            log.warning("[Chronicle] could not archive spill file " + spillFile);
        }
        return ok;
    }

    private int flushReplay(List<LogEvent> batch) {
        try {
            store.insertBatch(batch);
            written.addAndGet(batch.size());
            return batch.size();
        } catch (Throwable t) {
            log.log(Level.SEVERE, "[Chronicle] spill replay failed", t);
            return 0;
        }
    }

    public void pause() {
        paused.set(true);
    }

    public void resume() {
        paused.set(false);
    }

    public boolean isPaused() {
        return paused.get();
    }

    public int queueDepth() {
        return queue.size();
    }

    public int overflowDepth() {
        return overflow.size();
    }

    public long submittedCount() {
        return submitted.get();
    }

    public long writtenCount() {
        return written.get();
    }

    public long droppedCount() {
        return dropped.get();
    }

    public long spilledCount() {
        return spilled.get();
    }

    public long replayedCount() {
        return replayed.get();
    }

    public long failedBatchCount() {
        return failedBatches.get();
    }

    /** Batch commit latency distribution since start (or the last reset). */
    public dev.chronicle.metrics.LatencyHistogram.Summary batchLatency() {
        return batchLatency.summary();
    }

    /** Capture-to-commit latency distribution, including queue wait. */
    public dev.chronicle.metrics.LatencyHistogram.Summary persistLatency() {
        return persistLatency.summary();
    }

    /** Highest queue depth observed. Saturation is visible even after it drains. */
    public long peakQueueDepth() {
        return peakQueueDepth.get();
    }

    public long batchCount() {
        return batches.get();
    }

    /**
     * Mean producer-side seal+offer cost in microseconds, over the current window.
     *
     * <p>The denominator is {@link #enqueueSamples}, not {@code submitted}. Both the
     * numerator and that denominator are cleared by {@link #resetLatencyMetrics()}, so
     * the mean always describes the same set of events. Using the lifetime
     * {@code submitted} here divided a since-reset numerator by an ever-growing count,
     * which understated the cost by the number of windows already measured.</p>
     */
    public double enqueueMicros() {
        long n = enqueueSamples.get();
        return n == 0 ? 0.0 : enqueueNanos.get() / (double) n / 1000.0;
    }

    /** Number of events in the current producer-timing window. */
    public long enqueueSampleCount() {
        return enqueueSamples.get();
    }

    /**
     * Total producer-side nanoseconds in the current window.
     *
     * <p>Exposed so {@code enqueue_us} can be audited rather than trusted: it must equal
     * {@code enqueueWindowNanos() / enqueueSampleCount() / 1000}. That identity is what
     * a lifetime denominator silently breaks.</p>
     */
    public long enqueueWindowNanos() {
        return enqueueNanos.get();
    }

    /** Clears latency/peak counters. Diagnostic only; never touches queued records. */
    public void resetLatencyMetrics() {
        batchLatency.reset();
        persistLatency.reset();
        peakQueueDepth.set(0);
        batches.set(0);
        enqueueNanos.set(0);
        enqueueSamples.set(0);
    }

    public double lastBatchMillis() {
        return lastBatchNanos.get() / 1_000_000.0;
    }

    /** Blocks until the queue is empty or the timeout elapses. Used by tests and shutdown. */
    public boolean awaitIdle(long timeoutMs) {
        long deadline = System.currentTimeMillis() + timeoutMs;
        while (System.currentTimeMillis() < deadline) {
            // Idle means nothing queued AND nothing mid-commit. The previous version
            // slept a fixed 40 ms and re-checked the queues, which reported idle while a
            // slower engine was still committing the drained batch.
            if (isIdle()) {
                return true;
            }
            try {
                Thread.sleep(10L);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return false;
            }
        }
        return isIdle();
    }

    private boolean isIdle() {
        return queue.isEmpty() && overflow.isEmpty() && inFlight.get() == 0;
    }

    /** Records drained from the queue whose batch is still committing. */
    public int inFlightCount() {
        return inFlight.get();
    }

    @Override
    public void close() {
        running.set(false);
        writer.interrupt();
        try {
            writer.join(15_000L);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        spiller.interrupt();
        try {
            spiller.join(5_000L);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
