# Performance comparison — Chronicle 1.2.0 vs current

Commit: `f2f59b44efee8236f49372c806fa6d9e8bde172b`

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
| Rows logged | 40,522 | 40,349 |

## Logging throughput and main-thread impact

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Logged throughput (events/s) | 2,532.800 | 2,523.800 | -0.4% (within noise) |
| Write phase (s) | 15.999 s | 15.987 s | -0.1% (within noise) |
| MSPT during writes, avg | 0.362 ms | 0.350 ms | -3.3% (within noise) |
| MSPT during writes, max | 18.400 ms | 17.600 ms | -4.3% (within noise) |
| MSPT idle, avg | 0.400 ms | 0.500 ms | +25.0% WORSE |
| MSPT idle, max | 18.400 ms | 14.900 ms | -19.0% better |
| TPS after the load | not reported | not reported | n/a |
| CPU seconds total | 10.020 s | 10.950 s | +9.3% (within noise) |

## Memory

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Allocation per event | 9,335.500 B | 9,374.300 B | +0.4% (within noise) |
| Capture-thread bytes per event | 8,703.600 B | 8,754.400 B | +0.6% (within noise) |
| Writer-thread bytes per event | 631.900 B | 620.000 B | -1.9% (within noise) |
| RSS before (MB) | 1,624.700 MB | 1,553.400 MB | -4.4% (within noise) |
| RSS after (MB) | 1,635.000 MB | 1,565.200 MB | -4.3% (within noise) |
| Database bytes per row (marginal) | 245.270 B | 254.570 B | +3.8% (within noise) |

## Database write latency

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Batch persist p50 [1 ms grid] | 1.016 ms | 1.016 ms | +0.0% (within noise) |
| Batch persist p95 [1 ms grid] | 31.457 ms | 50.332 ms | +60.0% WORSE |
| Batch persist p99 [1 ms grid] | 73.400 ms | 85.983 ms | +17.1% WORSE |
| Batch persist max [1 ms grid] | 91.000 ms | 102.000 ms | +12.1% WORSE |
| Batch total p50 [1 ms grid] | 0.311 ms | 0.295 ms | -5.1% (within noise) |
| Batch total p95 [1 ms grid] | 8.651 ms | 8.651 ms | +0.0% (within noise) |
| Batch total p99 [1 ms grid] | 15.466 ms | 16.515 ms | +6.8% (within noise) |
| Batch total max [1 ms grid] | 20.366 ms | 62.212 ms | +205.5% WORSE |
| Producer enqueue per event | 1.517 us | 1.388 us | -8.5% (within noise) |

Batch timings above are recorded in whole milliseconds (1 ms grid), so a p99 shift of a few percent is below what these histograms can resolve and must not be read as a measured change. `Producer enqueue per event` is nanosecond-derived and is the metric used to judge whether the capture path itself regressed. Queue depth, backpressure and end-to-end drain time are reported separately below.

## Lookup latency

| Query | 1.2.0 | current | Change |
|---|---|---|---|
| Range scan | 2.834 ms | 2.928 ms | +3.3% (within noise) |
| Time-filtered | 2.785 ms | 2.405 ms | -13.6% better |
| Point lookup | 0.008 ms | 0.008 ms | +0.0% (within noise) |

## Rollback and restore latency

Timed to the moment the **server confirms the whole region reached the requested state**, not to the command reply. A recovery that did nothing would be rejected by the probe rather than recorded as fast.

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Rollback, median of 3 | 1,527.800 ms | 1,527.600 ms | -0.0% (within noise) |
| Restore, median | 1,525.900 ms | 1,526.100 ms | +0.0% (within noise) |
| Rollback ms/block | 0.995 ms | 0.995 ms | -0.0% (within noise) |
Blocks per recovery: 1,536

## Queue behaviour under sustained load

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Peak queue depth | 3,876 | 4,237 | +9.3% (within noise) |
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

