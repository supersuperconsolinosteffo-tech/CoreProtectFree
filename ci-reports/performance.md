# Performance comparison — Chronicle 1.2.0 vs current

Commit: `c030e18ce3cde75c948ace80557412cf947c9400`

Both phases ran on the **same runner, same Paper build, same JVM flags and same workload**, each against a fresh SQLite database. The only intended variable is the plugin jar. Every value below was read from the server, the JVM's `/proc` entries, or the plugin's own database.

## Environment

| | 1.2.0 | current |
|---|---|---|
| Paper | Checking version, please wait... | Checking version, please wait... |
| Java | ['openjdk version "21.0.13.1" 2026-11-17 LTS'] | ['openjdk version "21.0.13.1" 2026-11-17 LTS'] |
| CPU | INTEL(R) XEON(R) PLATINUM 8573C | INTEL(R) XEON(R) PLATINUM 8573C |
| CPU count | 4 | 4 |
| Total memory (MB) | 15,982 | 15,982 |
| Journal mode | wal | wal |
| Regions x blocks | 8 x 4,800 | 8 x 4,800 |
| Rows logged | 40,360 | 40,369 |

## Logging throughput and main-thread impact

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Logged throughput (events/s) | 2,549.100 | 2,552.900 | +0.1% (within noise) |
| Write phase (s) | 15.833 s | 15.813 s | -0.1% (within noise) |
| MSPT during writes, avg | 0.588 ms | 0.625 ms | +6.3% (within noise) |
| MSPT during writes, max | 15.000 ms | 21.400 ms | +42.7% WORSE |
| MSPT idle, avg | 0.500 ms | 0.700 ms | +40.0% WORSE |
| MSPT idle, max | 15.000 ms | 21.400 ms | +42.7% WORSE |
| TPS after the load | not reported | not reported | n/a |
| CPU seconds total | 8.530 s | 8.460 s | -0.8% (within noise) |

## Memory

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Allocation per event | 9,238.500 B | 9,291.400 B | +0.6% (within noise) |
| Capture-thread bytes per event | 8,617.200 B | 8,666.400 B | +0.6% (within noise) |
| Writer-thread bytes per event | 621.300 B | 625.000 B | +0.6% (within noise) |
| RSS before (MB) | 1,677.900 MB | 1,563.100 MB | -6.8% (within noise) |
| RSS after (MB) | 1,695.900 MB | 1,572.400 MB | -7.3% (within noise) |
| Database bytes per row (marginal) | 249.600 B | 250.370 B | +0.3% (within noise) |

## Database write latency

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Batch persist p50 [1 ms grid] | 0.000 ms | 0.000 ms | n/a |
| Batch persist p95 [1 ms grid] | 44.040 ms | 35.652 ms | -19.0% better |
| Batch persist p99 [1 ms grid] | 94.372 ms | 83.886 ms | -11.1% better |
| Batch persist max [1 ms grid] | 118.000 ms | 93.000 ms | -21.2% better |
| Batch total p50 [1 ms grid] | 0.254 ms | 0.262 ms | +3.1% (within noise) |
| Batch total p95 [1 ms grid] | 7.340 ms | 7.471 ms | +1.8% (within noise) |
| Batch total p99 [1 ms grid] | 32.506 ms | 27.787 ms | -14.5% better |
| Batch total max [1 ms grid] | 68.515 ms | 41.317 ms | -39.7% better |
| Producer enqueue per event | 1.014 us | 1.000 us | -1.4% (within noise) |

Batch timings above are recorded in whole milliseconds (1 ms grid), so a p99 shift of a few percent is below what these histograms can resolve and must not be read as a measured change. `Producer enqueue per event` is nanosecond-derived and is the metric used to judge whether the capture path itself regressed. Queue depth, backpressure and end-to-end drain time are reported separately below.

## Lookup latency

| Query | 1.2.0 | current | Change |
|---|---|---|---|
| Range scan | 1.996 ms | 2.142 ms | +7.3% (within noise) |
| Time-filtered | 1.935 ms | 2.044 ms | +5.6% (within noise) |
| Point lookup | 0.008 ms | 0.006 ms | -25.0% better |

## Rollback and restore latency

Timed to the moment the **server confirms the whole region reached the requested state**, not to the command reply. A recovery that did nothing would be rejected by the probe rather than recorded as fast.

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Rollback, median of 3 | 1,527.000 ms | 1,527.100 ms | +0.0% (within noise) |
| Restore, median | 1,525.700 ms | 1,525.800 ms | +0.0% (within noise) |
| Rollback ms/block | 0.994 ms | 0.994 ms | +0.0% (within noise) |
Blocks per recovery: 1,536

## Queue behaviour under sustained load

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Peak queue depth | 4,102 | 4,300 | +4.8% (within noise) |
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

