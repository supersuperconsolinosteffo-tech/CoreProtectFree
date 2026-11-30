import dev.chronicle.metrics.LatencyHistogram;
import java.util.Random;

/** Proves the latency histogram's bucket bounds and percentile ordering. */
public final class HistogramVerify {
    private static int checks;
    private static int failures;

    private static void ok(boolean b, String what) {
        checks++;
        if (!b) {
            failures++;
            System.out.println("FAIL: " + what);
        }
    }

    public static void main(String[] args) {
        // 1. Every value must fall inside its own bucket's bounds.
        for (long v = 0; v < 5000; v++) {
            int idx = LatencyHistogram.bucketOf(v);
            ok(LatencyHistogram.bucketLower(idx) <= v && v <= LatencyHistogram.upperOf(idx),
                    "value " + v + " outside bucket " + idx);
        }
        Random rng = new Random(3L);
        for (int i = 0; i < 200000; i++) {
            long v = Math.abs(rng.nextLong()) >>> rng.nextInt(63);
            int idx = LatencyHistogram.bucketOf(v);
            ok(LatencyHistogram.bucketLower(idx) <= v && v <= LatencyHistogram.upperOf(idx),
                    "random value " + v + " outside bucket " + idx);
        }
        for (int e = 0; e < 63; e++) {
            for (long d : new long[] {-1, 0, 1}) {
                long v = (1L << e) + d;
                if (v < 0) {
                    continue;
                }
                int idx = LatencyHistogram.bucketOf(v);
                ok(LatencyHistogram.bucketLower(idx) <= v && v <= LatencyHistogram.upperOf(idx),
                        "boundary " + v);
            }
        }
        ok(LatencyHistogram.bucketOf(Long.MAX_VALUE) < LatencyHistogram.bucketCount(),
                "Long.MAX_VALUE has a bucket");

        // 2. Bucket bounds must be monotonic and contiguous.
        long prevUpper = -1;
        for (int i = 0; i < LatencyHistogram.bucketCount(); i++) {
            long lo = LatencyHistogram.bucketLower(i);
            long hi = LatencyHistogram.upperOf(i);
            ok(lo == prevUpper + 1, "bucket " + i + " not contiguous");
            ok(hi >= lo, "bucket " + i + " inverted");
            prevUpper = hi;
        }

        // 3. Percentiles must be ordered and never exceed the true maximum.
        for (int trial = 0; trial < 200; trial++) {
            LatencyHistogram h = new LatencyHistogram();
            long max = 0;
            int n = 1 + rng.nextInt(2000);
            for (int i = 0; i < n; i++) {
                long v = Math.abs(rng.nextLong()) % 500_000_000L;
                max = Math.max(max, v);
                h.record(v);
            }
            var s = h.summary();
            ok(s.count() == n, "count");
            ok(s.p50Ms() <= s.p95Ms() && s.p95Ms() <= s.p99Ms(), "percentile order");
            ok(s.p99Ms() <= s.maxMs() + 1e-9,
                    "p99 " + s.p99Ms() + " > max " + s.maxMs());
            ok(s.p50Ms() <= s.maxMs() + 1e-9, "p50 > max");
            ok(s.meanMs() <= s.maxMs() + 1e-9, "mean > max");
            // Upper bounds may overshoot the true max by at most one bucket step.
            ok(s.p99Ms() <= s.maxMs() * 1.07 + 0.001,
                    "p99 overshoot beyond bucket error: " + s.p99Ms() + " vs " + s.maxMs());
        }

        // 4. Single-value and reset behaviour.
        LatencyHistogram h = new LatencyHistogram();
        ok(h.count() == 0 && h.percentileMillis(99) == 0.0, "empty histogram");
        h.record(1_000_000L);
        ok(h.summary().p50Ms() == 1.0 && h.summary().maxMs() == 1.0, "single 1ms sample");
        h.reset();
        ok(h.count() == 0 && h.maxMillis() == 0.0, "reset clears everything");

        System.out.println("checks=" + checks + " failures=" + failures);
        if (failures > 0) {
            System.exit(1);
        }
        System.out.println("ALL HISTOGRAM CHECKS PASSED");
    }
}
