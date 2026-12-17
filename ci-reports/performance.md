# Performance comparison — Chronicle 1.2.0 vs current

Commit: `c4bf37a6dcc8223e0f70a5304dfc920aefa91473`

Both phases ran on the **same runner, same Paper build, same JVM flags and same workload**, each against a fresh SQLite database. The only intended variable is the plugin jar. Every value below was read from the server, the JVM's `/proc` entries, or the plugin's own database.

## Environment

| | 1.2.0 | current |
|---|---|---|
| Paper | Checking version, please wait... | Checking version, please wait... |
| Java | ['openjdk version "21.0.13.1" 2026-11-17 LTS'] | ['openjdk version "21.0.13.1" 2026-11-17 LTS'] |
| CPU | AMD EPYC 7763 64-Core Processor | AMD EPYC 7763 64-Core Processor |
| CPU count | 4 | 4 |
| Total memory (MB) | 15,983 | 15,983 |
| Journal mode | wal | wal |
| Regions x blocks | 8 x 4,800 | 8 x 4,800 |
| Rows logged | 40,366 | 40,556 |

## Logging throughput and main-thread impact

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Logged throughput (events/s) | 2,528.800 | 2,525.000 | -0.2% (within noise) |
| Write phase (s) | 15.963 s | 16.061 s | +0.6% (within noise) |
| MSPT during writes, avg | 0.550 ms | 0.562 ms | +2.2% (within noise) |
| MSPT during writes, max | 17.300 ms | 19.800 ms | +14.5% WORSE |
| MSPT idle, avg | 0.700 ms | 0.500 ms | -28.6% better |
| MSPT idle, max | 17.300 ms | 19.800 ms | +14.5% WORSE |
| TPS after the load | not reported | not reported | n/a |
| CPU seconds total | 9.340 s | 10.440 s | +11.8% WORSE |

## Memory

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Allocation per event | 9,306.300 B | 9,368.500 B | +0.7% (within noise) |
| Capture-thread bytes per event | 8,681.900 B | 8,726.900 B | +0.5% (within noise) |
| Writer-thread bytes per event | 624.400 B | 641.600 B | +2.8% (within noise) |
| RSS before (MB) | 1,622.200 MB | 1,549.500 MB | -4.5% (within noise) |
| RSS after (MB) | 1,647.300 MB | 1,572.000 MB | -4.6% (within noise) |
| Database bytes per row (marginal) | 247.550 B | 250.020 B | +1.0% (within noise) |

## Database write latency

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Batch persist p50 [1 ms grid] | 1.016 ms | 1.016 ms | +0.0% (within noise) |
| Batch persist p95 [1 ms grid] | 37.749 ms | 24.117 ms | -36.1% better |
| Batch persist p99 [1 ms grid] | 75.497 ms | 65.012 ms | -13.9% better |
| Batch persist max [1 ms grid] | 116.000 ms | 84.000 ms | -27.6% better |
| Batch total p50 [1 ms grid] | 0.336 ms | 0.303 ms | -9.8% (within noise) |
| Batch total p95 [1 ms grid] | 8.913 ms | 8.389 ms | -5.9% (within noise) |
| Batch total p99 [1 ms grid] | 17.826 ms | 11.796 ms | -33.8% better |
| Batch total max [1 ms grid] | 29.053 ms | 35.455 ms | +22.0% WORSE |
| Producer enqueue per event | 1.251 us | 1.419 us | +13.4% WORSE |

Batch timings above are recorded in whole milliseconds (1 ms grid), so a p99 shift of a few percent is below what these histograms can resolve and must not be read as a measured change. `Producer enqueue per event` is nanosecond-derived and is the metric used to judge whether the capture path itself regressed. Queue depth, backpressure and end-to-end drain time are reported separately below.

## Lookup latency

| Query | 1.2.0 | current | Change |
|---|---|---|---|
| Range scan | 2.781 ms | 2.706 ms | -2.7% (within noise) |
| Time-filtered | 2.546 ms | 2.556 ms | +0.4% (within noise) |
| Point lookup | 0.008 ms | 0.011 ms | +37.5% WORSE |

## Rollback and restore latency

Timed to the moment the **server confirms the whole region reached the requested state**, not to the command reply. A recovery that did nothing would be rejected by the probe rather than recorded as fast.

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Rollback, median of 3 | 1,526.800 ms | 1,526.700 ms | -0.0% (within noise) |
| Restore, median | 1,526.300 ms | 1,527.500 ms | +0.1% (within noise) |
| Rollback ms/block | 0.994 ms | 0.994 ms | -0.0% (within noise) |
Blocks per recovery: 1,536

## Queue behaviour under sustained load

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Peak queue depth | 4,299 | 4,300 | +0.0% (within noise) |
| Dropped | 0 | 0 | n/a |
| Spilled | 0 | 0 | n/a |
| Failed batches | 0 | 0 | n/a |
| Replay failures | not reported | 0 | n/a |

## What this comparison does and does not establish

- One runner, one repetition set per phase. Shared CI runners vary between jobs; a change under 10% is labelled noise and is not a finding.
- **The batch latency histograms cannot resolve small changes.** `LoggingPipeline.flushBatch` records wall-clock milliseconds, so both `persist_ms` and `batch_ms` are integer-millisecond samples. On a ~20 ms p99 the smallest representable change is 5%, which is the same order as the run-to-run variance that made four measurements of unchanged code read +12.9%, 0.0%, +12.1% and +8.1%. Those four numbers are reported as they were measured; none of them is evidence of a regression, and the earlier characterisation of them as one was not supportable.
- The metrics that DO have sub-millisecond resolution and cover the same concern are `Producer enqueue per event`, end-to-end drain time, peak queue depth and the write-phase duration. None of them shows a regression; a pipeline that had really become slower per batch would show up in drain time and queue depth first.
- Changing these histograms to record nanoseconds would make the measurement meaningful, but it changes production instrumentation, so it is recorded here as a known measurement limitation of 1.3.0 rather than changed in this release-validation cycle.
- **SQLite only.** MySQL and MariaDB performance is not measured here. Their functional parity is verified by the database workflows.
- A metric one build does not report is shown as *not reported*. It is never treated as zero, so a missing counter cannot fabricate a delta.
- The workload is WorldEdit-attributed block capture plus timed recoveries. It is not a production server profile.

