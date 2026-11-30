package dev.chronicle.metrics;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/**
 * Lock-free latency histogram with sub-microsecond resolution at the low end.
 *
 * <p>Uses the same bucket scheme as HdrHistogram's leading-zero approach: a fixed number
 * of linear sub-buckets inside each power-of-two decade. Relative error is bounded by
 * {@code 1 / 2^SUB_BITS} (~3% with 5 sub-bits per octave), which is far tighter than the
 * run-to-run noise of a benchmark on a shared 2-vCPU host.</p>
 *
 * <p>Recording is a handful of arithmetic ops plus one {@code incrementAndGet} on a
 * preallocated array: no allocation, no lock, no boxing. That matters because this sits
 * on the write path being measured.</p>
 */
public final class LatencyHistogram {

    /** Sub-buckets per power of two. 32 gives ~3.1% worst-case relative error. */
    private static final int SUB_BITS = 5;
    private static final int SUB_COUNT = 1 << SUB_BITS;
    private static final int SUB_MASK = SUB_COUNT - 1;
    /** Covers the whole positive long range. */
    private static final int BUCKETS = (64 - SUB_BITS + 1) * SUB_COUNT;
    /** Below this, buckets are exact (one nanosecond each). */
    private static final int LINEAR = 2 * SUB_COUNT;

    private final AtomicLongArray counts = new AtomicLongArray(BUCKETS);
    private final AtomicLong total = new AtomicLong();
    private final AtomicLong sumNanos = new AtomicLong();
    private final AtomicLong maxNanos = new AtomicLong();

    /** Records one observation in nanoseconds. Negative values are clamped to zero. */
    public void record(long nanos) {
        long v = Math.max(0L, nanos);
        counts.incrementAndGet(bucket(v));
        total.incrementAndGet();
        sumNanos.addAndGet(v);
        maxNanos.accumulateAndGet(v, Math::max);
    }

    private static int bucket(long v) {
        if (v < LINEAR) {
            return (int) v;
        }
        // floor(log2(v)) - SUB_BITS: the octave whose step is 2^octave.
        int octave = 63 - Long.numberOfLeadingZeros(v) - SUB_BITS;
        int sub = (int) (v >>> octave) & SUB_MASK;
        int idx = (octave + 1) * SUB_COUNT + sub;
        return Math.min(idx, BUCKETS - 1);
    }

    /** Inclusive upper bound of a bucket, in nanoseconds. Never below the true value. */
    private static long bucketUpper(int idx) {
        if (idx < LINEAR) {
            return idx;
        }
        int octave = idx / SUB_COUNT - 1;
        int sub = idx % SUB_COUNT;
        return (((long) SUB_COUNT + sub + 1) << octave) - 1;
    }

    /** Inclusive lower bound of a bucket. Public so the offline verifier can check bounds. */
    public static long bucketLower(int idx) {
        if (idx < LINEAR) {
            return idx;
        }
        int octave = idx / SUB_COUNT - 1;
        int sub = idx % SUB_COUNT;
        return ((long) SUB_COUNT + sub) << octave;
    }

    /** Bucket index for a value. Public so the offline verifier can check bounds. */
    public static int bucketOf(long v) {
        return bucket(Math.max(0L, v));
    }

    public static long upperOf(int idx) {
        return bucketUpper(idx);
    }

    public static int bucketCount() {
        return BUCKETS;
    }

    public long count() {
        return total.get();
    }

    public double meanMillis() {
        long n = total.get();
        return n == 0 ? 0.0 : sumNanos.get() / (double) n / 1_000_000.0;
    }

    public double maxMillis() {
        return maxNanos.get() / 1_000_000.0;
    }

    /**
     * Percentile in milliseconds. Returns the upper bound of the bucket containing the
     * requested rank, so the reported value is never optimistic, then clamps it to the
     * exactly-tracked maximum: no percentile of a sample can exceed its largest member,
     * and reporting one that did would be an artefact of bucket width, not a measurement.
     *
     * @param p percentile in (0, 100]
     */
    public double percentileMillis(double p) {
        long n = total.get();
        if (n == 0) {
            return 0.0;
        }
        long rank = (long) Math.ceil(p / 100.0 * n);
        if (rank < 1) {
            rank = 1;
        }
        long ceiling = maxNanos.get();
        long seen = 0;
        for (int i = 0; i < BUCKETS; i++) {
            seen += counts.get(i);
            if (seen >= rank) {
                return Math.min(bucketUpper(i), ceiling) / 1_000_000.0;
            }
        }
        return ceiling / 1_000_000.0;
    }

    /** Resets all counters. Used between benchmark phases, never during capture. */
    public void reset() {
        for (int i = 0; i < BUCKETS; i++) {
            counts.set(i, 0);
        }
        total.set(0);
        sumNanos.set(0);
        maxNanos.set(0);
    }

    /** Immutable read-out, safe to hand to a command or the web dashboard. */
    public record Summary(long count, double meanMs, double p50Ms, double p95Ms,
                          double p99Ms, double maxMs) {
        public String toJson() {
            return "{\"count\":" + count + ",\"mean\":" + meanMs + ",\"p50\":" + p50Ms
                    + ",\"p95\":" + p95Ms + ",\"p99\":" + p99Ms + ",\"max\":" + maxMs + "}";
        }
    }

    public Summary summary() {
        return new Summary(count(), round(meanMillis()), round(percentileMillis(50)),
                round(percentileMillis(95)), round(percentileMillis(99)), round(maxMillis()));
    }

    private static double round(double v) {
        return Math.round(v * 1000.0) / 1000.0;
    }
}
