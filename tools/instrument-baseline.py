#!/usr/bin/env python3
"""Apply ONLY the cycle-2 measurement instrumentation to a pristine 1.0.1 source tree.

Comparing an optimised build against an uninstrumented one would conflate the cost of
measuring with the cost of the code. This produces a 1.0.1 build that carries the same
histogram, allocation meter and `perf` command as the optimised build, but none of the
optimisations, so bytes/event and latency percentiles are directly comparable.

Usage: python3 tools/instrument-baseline.py <baseline-src-dir> <optimised-src-dir>
"""
import pathlib
import shutil
import sys

NEW_FILES = [
    "src/main/java/dev/chronicle/metrics/LatencyHistogram.java",
    "src/main/java/dev/chronicle/metrics/AllocationMeter.java",
]


def patch(path, old, new, required=True):
    p = pathlib.Path(path)
    s = p.read_text()
    if old not in s:
        if required:
            raise SystemExit(f"anchor not found in {path}:\n{old[:120]}")
        return
    p.write_text(s.replace(old, new, 1))


def main():
    base = pathlib.Path(sys.argv[1])
    opt = pathlib.Path(sys.argv[2])

    for rel in NEW_FILES:
        dst = base / rel
        dst.parent.mkdir(parents=True, exist_ok=True)
        shutil.copyfile(opt / rel, dst)

    # --- pipeline: histograms, peak queue depth, allocation registration ---
    p = base / "src/main/java/dev/chronicle/storage/LoggingPipeline.java"
    patch(p, "    private final AtomicLong lastWarnAt = new AtomicLong();",
          """    private final AtomicLong lastWarnAt = new AtomicLong();

    private final dev.chronicle.metrics.LatencyHistogram batchLatency =
            new dev.chronicle.metrics.LatencyHistogram();
    private final dev.chronicle.metrics.LatencyHistogram persistLatency =
            new dev.chronicle.metrics.LatencyHistogram();
    private final AtomicLong peakQueueDepth = new AtomicLong();
    private final AtomicLong batches = new AtomicLong();
    private final AtomicLong enqueueNanos = new AtomicLong();
    private final AtomicLong enqueueSamples = new AtomicLong();""")
    patch(p, """        event.seal();
        submitted.incrementAndGet();
        if (queue.offer(event)) {
            return;
        }""",
          """        long t0 = System.nanoTime();
        event.seal();
        enqueueNanos.addAndGet(System.nanoTime() - t0);
        enqueueSamples.incrementAndGet();
        submitted.incrementAndGet();
        if (queue.offer(event)) {
            int depth = queue.size();
            peakQueueDepth.accumulateAndGet(depth, Math::max);
            return;
        }""")
    patch(p, """                store.insertBatch(batch);
                written.addAndGet(batch.size());
                lastBatchNanos.set(System.nanoTime() - start);
                return;""",
          """                store.insertBatch(batch);
                written.addAndGet(batch.size());
                long elapsed = System.nanoTime() - start;
                lastBatchNanos.set(elapsed);
                batchLatency.record(elapsed);
                batches.incrementAndGet();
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
                return;""")
    patch(p, "    private void writerLoop() {\n        List<LogEvent> batch = new ArrayList<>(batchSize);",
          """    private void writerLoop() {
        dev.chronicle.metrics.AllocationMeter.register(
                dev.chronicle.metrics.AllocationMeter.Role.WRITER);
        List<LogEvent> batch = new ArrayList<>(batchSize);""")
    patch(p, "    public double lastBatchMillis() {",
          """    public dev.chronicle.metrics.LatencyHistogram.Summary batchLatency() {
        return batchLatency.summary();
    }

    public dev.chronicle.metrics.LatencyHistogram.Summary persistLatency() {
        return persistLatency.summary();
    }

    public long peakQueueDepth() {
        return peakQueueDepth.get();
    }

    public long batchCount() {
        return batches.get();
    }

    public double enqueueMicros() {
        long n = enqueueSamples.get();
        return n == 0 ? 0.0 : enqueueNanos.get() / (double) n / 1000.0;
    }

    public long enqueueSampleCount() {
        return enqueueSamples.get();
    }

    public void resetLatencyMetrics() {
        batchLatency.reset();
        persistLatency.reset();
        peakQueueDepth.set(0);
        batches.set(0);
        enqueueNanos.set(0);
        enqueueSamples.set(0);
    }

    public double lastBatchMillis() {""")

    # --- recorder: capture-thread registration hook only ---
    patch(base / "src/main/java/dev/chronicle/capture/Recorder.java",
          "    public void updateConfig(ChronicleConfig config) {",
          """    public void registerCaptureThread() {
        dev.chronicle.metrics.AllocationMeter.register(
                dev.chronicle.metrics.AllocationMeter.Role.CAPTURE);
    }

    public void updateConfig(ChronicleConfig config) {""")

    patch(base / "src/main/java/dev/chronicle/ChroniclePlugin.java",
          "        recorder = new Recorder(getLogger(), pipeline, attribution, config.serverId, config);",
          """        recorder = new Recorder(getLogger(), pipeline, attribution, config.serverId, config);
        recorder.registerCaptureThread();""")

    # --- command: copy the optimised command file, then revert nothing (it has no
    # optimisation hunks; only the perf subcommand was added) ---
    shutil.copyfile(opt / "src/main/java/dev/chronicle/command/ChronicleCommand.java",
                    base / "src/main/java/dev/chronicle/command/ChronicleCommand.java")

    patch(base / "src/main/resources/plugin.yml",
          """  chronicle.version:
    description: View the plugin, schema and server version.
    default: true""",
          """  chronicle.version:
    description: View the plugin, schema and server version.
    default: true
  chronicle.perf:
    description: Read machine-readable pipeline performance counters.
    default: op""")

    print("instrumentation applied to", base)


if __name__ == "__main__":
    main()
