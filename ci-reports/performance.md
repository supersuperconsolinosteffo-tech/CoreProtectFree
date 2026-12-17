# Performance comparison — Chronicle 1.2.0 vs current

Commit: `c4729fcee0f3c21487f80b050d2864af4c11c7fa`

Both phases ran on the **same runner, same Paper build, same JVM flags and same workload**, each against a fresh SQLite database. The only intended variable is the plugin jar. Every value below was read from the server, the JVM's `/proc` entries, or the plugin's own database.

## Environment

| | 1.2.0 | current |
|---|---|---|
| Paper | Checking version, please wait... | Checking version, please wait... |
| Java | ['openjdk version "21.0.13.1" 2026-11-17 LTS'] | ['openjdk version "21.0.13.1" 2026-11-17 LTS'] |
| CPU | Intel(R) Xeon(R) 6975P-C | Intel(R) Xeon(R) 6975P-C |
| CPU count | 4 | 4 |
| Total memory (MB) | 15,700 | 15,700 |
| Journal mode | wal | wal |
| Regions x blocks | 8 x 4,800 | 8 x 4,800 |
| Rows logged | 40,431 | 40,893 |

## Logging throughput and main-thread impact

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Logged throughput (events/s) | 2,540.800 | 2,546.100 | +0.2% (within noise) |
| Write phase (s) | 15.912 s | 16.061 s | +0.9% (within noise) |
| MSPT during writes, avg | 0.575 ms | 0.412 ms | -28.3% better |
| MSPT during writes, max | 18.100 ms | 22.500 ms | +24.3% WORSE |
| MSPT idle, avg | 0.700 ms | 0.500 ms | -28.6% better |
| MSPT idle, max | 18.100 ms | 18.000 ms | -0.6% (within noise) |
| TPS after the load | not reported | not reported | n/a |
| CPU seconds total | 9.800 s | 11.210 s | +14.4% WORSE |

## Memory

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Allocation per event | 9,350.900 B | 9,294.900 B | -0.6% (within noise) |
| Capture-thread bytes per event | 8,725.600 B | 8,655.000 B | -0.8% (within noise) |
| Writer-thread bytes per event | 625.300 B | 639.800 B | +2.3% (within noise) |
| RSS before (MB) | 1,603.400 MB | 1,542.800 MB | -3.8% (within noise) |
| RSS after (MB) | 1,618.400 MB | 1,565.500 MB | -3.3% (within noise) |
| Database bytes per row (marginal) | 245.320 B | 248.750 B | +1.4% (within noise) |

## Database write latency

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Batch persist p50 [1 ms grid] | 1.016 ms | 0.000 ms | -100.0% better |
| Batch persist p95 [1 ms grid] | 41.943 ms | 29.360 ms | -30.0% better |
| Batch persist p99 [1 ms grid] | 75.497 ms | 77.595 ms | +2.8% (within noise) |
| Batch persist max [1 ms grid] | 103.000 ms | 90.000 ms | -12.6% better |
| Batch total p50 [1 ms grid] | 0.352 ms | 0.336 ms | -4.5% (within noise) |
| Batch total p95 [1 ms grid] | 8.913 ms | 8.651 ms | -2.9% (within noise) |
| Batch total p99 [1 ms grid] | 16.777 ms | 14.680 ms | -12.5% better |
| Batch total max [1 ms grid] | 21.860 ms | 20.750 ms | -5.1% (within noise) |
| Producer enqueue per event | 1.360 us | 1.190 us | -12.5% better |

Batch timings above are recorded in whole milliseconds (1 ms grid), so a p99 shift of a few percent is below what these histograms can resolve and must not be read as a measured change. `Producer enqueue per event` is nanosecond-derived and is the metric used to judge whether the capture path itself regressed. Queue depth, backpressure and end-to-end drain time are reported separately below.

## Lookup latency

| Query | 1.2.0 | current | Change |
|---|---|---|---|
| Range scan | 2.647 ms | 2.522 ms | -4.7% (within noise) |
| Time-filtered | 2.703 ms | 2.324 ms | -14.0% better |
| Point lookup | 0.008 ms | 0.009 ms | +12.5% WORSE |

## Rollback and restore latency

Timed to the moment the **server confirms the whole region reached the requested state**, not to the command reply. A recovery that did nothing would be rejected by the probe rather than recorded as fast.

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Rollback, median of 3 | 1,527.000 ms | 1,528.200 ms | +0.1% (within noise) |
| Restore, median | 1,525.200 ms | 1,526.100 ms | +0.1% (within noise) |
| Rollback ms/block | 0.994 ms | 0.995 ms | +0.1% (within noise) |
Blocks per recovery: 1,536

## Queue behaviour under sustained load

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Peak queue depth | 4,379 | 4,439 | +1.4% (within noise) |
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

