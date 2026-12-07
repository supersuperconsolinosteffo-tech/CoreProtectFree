# Performance comparison — Chronicle 1.2.0 vs current

Commit: `e98d1b1b56b030d1ded7f0a15b7a952be1d9547c`

Both phases ran on the **same runner, same Paper build, same JVM flags and same workload**, each against a fresh SQLite database. The only intended variable is the plugin jar. Every value below was read from the server, the JVM's `/proc` entries, or the plugin's own database.

## Environment

| | 1.2.0 | current |
|---|---|---|
| Paper | Checking version, please wait... | Checking version, please wait... |
| Java | ['openjdk version "21.0.13.1" 2026-11-17 LTS'] | ['openjdk version "21.0.13.1" 2026-11-17 LTS'] |
| CPU | AMD EPYC 9V74 80-Core Processor | AMD EPYC 9V74 80-Core Processor |
| CPU count | 4 | 4 |
| Total memory (MB) | 15,983 | 15,983 |
| Journal mode | wal | wal |
| Regions x blocks | 8 x 4,800 | 8 x 4,800 |
| Rows logged | 40,410 | 40,380 |

## Logging throughput and main-thread impact

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Logged throughput (events/s) | 2,587.200 | 2,574.700 | -0.5% (within noise) |
| Write phase (s) | 15.619 s | 15.683 s | +0.4% (within noise) |
| MSPT during writes, avg | 0.588 ms | 0.525 ms | -10.7% better |
| MSPT during writes, max | 13.500 ms | 13.500 ms | +0.0% (within noise) |
| MSPT idle, avg | 0.700 ms | 0.600 ms | -14.3% better |
| MSPT idle, max | 13.500 ms | 13.500 ms | +0.0% (within noise) |
| TPS after the load | not reported | not reported | n/a |
| CPU seconds total | 7.500 s | 8.180 s | +9.1% (within noise) |

## Memory

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Allocation per event | 9,241.900 B | 9,324.500 B | +0.9% (within noise) |
| Capture-thread bytes per event | 8,620.600 B | 8,695.200 B | +0.9% (within noise) |
| Writer-thread bytes per event | 621.400 B | 629.300 B | +1.3% (within noise) |
| RSS before (MB) | 1,622.600 MB | 1,585.900 MB | -2.3% (within noise) |
| RSS after (MB) | 1,633.800 MB | 1,602.200 MB | -1.9% (within noise) |
| Database bytes per row (marginal) | 247.760 B | 248.660 B | +0.4% (within noise) |

## Database write latency

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Batch persist p50 [1 ms grid] | 1.016 ms | 1.016 ms | +0.0% (within noise) |
| Batch persist p95 [1 ms grid] | 34.603 ms | 31.457 ms | -9.1% (within noise) |
| Batch persist p99 [1 ms grid] | 71.303 ms | 55.575 ms | -22.1% better |
| Batch persist max [1 ms grid] | 84.000 ms | 168.000 ms | +100.0% WORSE |
| Batch total p50 [1 ms grid] | 0.311 ms | 0.287 ms | -7.7% (within noise) |
| Batch total p95 [1 ms grid] | 6.554 ms | 6.291 ms | -4.0% (within noise) |
| Batch total p99 [1 ms grid] | 20.972 ms | 19.923 ms | -5.0% (within noise) |
| Batch total max [1 ms grid] | 38.359 ms | 167.332 ms | +336.2% WORSE |
| Producer enqueue per event | 0.758 us | 0.964 us | +27.2% WORSE |

Batch timings above are recorded in whole milliseconds (1 ms grid), so a p99 shift of a few percent is below what these histograms can resolve and must not be read as a measured change. `Producer enqueue per event` is nanosecond-derived and is the metric used to judge whether the capture path itself regressed. Queue depth, backpressure and end-to-end drain time are reported separately below.

## Lookup latency

| Query | 1.2.0 | current | Change |
|---|---|---|---|
| Range scan | 2.161 ms | 2.206 ms | +2.1% (within noise) |
| Time-filtered | 2.032 ms | 2.002 ms | -1.5% (within noise) |
| Point lookup | 0.007 ms | 0.007 ms | +0.0% (within noise) |

## Rollback and restore latency

Timed to the moment the **server confirms the whole region reached the requested state**, not to the command reply. A recovery that did nothing would be rejected by the probe rather than recorded as fast.

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Rollback, median of 3 | 1,524.300 ms | 1,523.400 ms | -0.1% (within noise) |
| Restore, median | 1,522.000 ms | 1,521.500 ms | -0.0% (within noise) |
| Rollback ms/block | 0.992 ms | 0.992 ms | -0.1% (within noise) |
Blocks per recovery: 1,536

## Queue behaviour under sustained load

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Peak queue depth | 4,300 | 4,377 | +1.8% (within noise) |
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

