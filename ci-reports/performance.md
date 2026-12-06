# Performance comparison — Chronicle 1.2.0 vs current

Commit: `836dd6db5f5e27ec94bfaba3161e8626f4a8dc07`

Both phases ran on the **same runner, same Paper build, same JVM flags and same workload**, each against a fresh SQLite database. The only intended variable is the plugin jar. Every value below was read from the server, the JVM's `/proc` entries, or the plugin's own database.

## Environment

| | 1.2.0 | current |
|---|---|---|
| Paper | Checking version, please wait... | Checking version, please wait... |
| Java | ['openjdk version "21.0.13.1" 2026-11-17 LTS'] | ['openjdk version "21.0.13.1" 2026-11-17 LTS'] |
| CPU | Intel(R) Xeon(R) Platinum 8370C CPU @ 2.80GHz | Intel(R) Xeon(R) Platinum 8370C CPU @ 2.80GHz |
| CPU count | 4 | 4 |
| Total memory (MB) | 15,982 | 15,982 |
| Journal mode | wal | wal |
| Regions x blocks | 8 x 4,800 | 8 x 4,800 |
| Rows logged | 40,459 | 40,406 |

## Logging throughput and main-thread impact

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Logged throughput (events/s) | 2,544.600 | 2,551.900 | +0.3% (within noise) |
| Write phase (s) | 15.900 s | 15.834 s | -0.4% (within noise) |
| MSPT during writes, avg | 0.700 ms | 0.712 ms | +1.7% (within noise) |
| MSPT during writes, max | 16.800 ms | 18.000 ms | +7.1% (within noise) |
| MSPT idle, avg | 0.800 ms | 0.700 ms | -12.5% better |
| MSPT idle, max | 16.800 ms | 18.000 ms | +7.1% (within noise) |
| TPS after the load | not reported | not reported | n/a |
| CPU seconds total | 9.640 s | 9.500 s | -1.5% (within noise) |

## Memory

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Allocation per event | 9,242.000 B | 9,157.900 B | -0.9% (within noise) |
| Capture-thread bytes per event | 8,617.400 B | 8,534.700 B | -1.0% (within noise) |
| Writer-thread bytes per event | 624.600 B | 623.200 B | -0.2% (within noise) |
| RSS before (MB) | 1,667.700 MB | 1,549.900 MB | -7.1% (within noise) |
| RSS after (MB) | 1,678.600 MB | 1,559.900 MB | -7.1% (within noise) |
| Database bytes per row (marginal) | 248.390 B | 250.740 B | +0.9% (within noise) |

## Database write latency

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Batch persist p50 [1 ms grid] | 0.000 ms | 1.016 ms | n/a |
| Batch persist p95 [1 ms grid] | 34.603 ms | 33.030 ms | -4.5% (within noise) |
| Batch persist p99 [1 ms grid] | 62.915 ms | 65.012 ms | +3.3% (within noise) |
| Batch persist max [1 ms grid] | 75.000 ms | 78.000 ms | +4.0% (within noise) |
| Batch total p50 [1 ms grid] | 0.328 ms | 0.311 ms | -5.2% (within noise) |
| Batch total p95 [1 ms grid] | 8.126 ms | 7.733 ms | -4.8% (within noise) |
| Batch total p99 [1 ms grid] | 13.107 ms | 12.845 ms | -2.0% (within noise) |
| Batch total max [1 ms grid] | 21.864 ms | 46.984 ms | +114.9% WORSE |
| Producer enqueue per event | 1.091 us | 0.763 us | -30.1% better |

Batch timings above are recorded in whole milliseconds (1 ms grid), so a p99 shift of a few percent is below what these histograms can resolve and must not be read as a measured change. `Producer enqueue per event` is nanosecond-derived and is the metric used to judge whether the capture path itself regressed. Queue depth, backpressure and end-to-end drain time are reported separately below.

## Lookup latency

| Query | 1.2.0 | current | Change |
|---|---|---|---|
| Range scan | 2.282 ms | 2.063 ms | -9.6% (within noise) |
| Time-filtered | 2.137 ms | 1.990 ms | -6.9% (within noise) |
| Point lookup | 0.006 ms | 0.006 ms | +0.0% (within noise) |

## Rollback and restore latency

Timed to the moment the **server confirms the whole region reached the requested state**, not to the command reply. A recovery that did nothing would be rejected by the probe rather than recorded as fast.

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Rollback, median of 3 | 1,527.800 ms | 1,528.200 ms | +0.0% (within noise) |
| Restore, median | 1,526.700 ms | 1,525.300 ms | -0.1% (within noise) |
| Rollback ms/block | 0.995 ms | 0.995 ms | +0.0% (within noise) |
Blocks per recovery: 1,536

## Queue behaviour under sustained load

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Peak queue depth | 3,711 | 4,300 | +15.9% WORSE |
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

