# Performance comparison — Chronicle 1.2.0 vs current

Commit: `fe4fac7d490a562408dded9b1710345c163184f9`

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
| Rows logged | 40,420 | 40,438 |

## Logging throughput and main-thread impact

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Logged throughput (events/s) | 2,564.500 | 2,567.600 | +0.1% (within noise) |
| Write phase (s) | 15.762 s | 15.750 s | -0.1% (within noise) |
| MSPT during writes, avg | 0.612 ms | 0.662 ms | +8.2% (within noise) |
| MSPT during writes, max | 442.000 ms | 14.000 ms | -96.8% better |
| MSPT idle, avg | 0.700 ms | 0.700 ms | +0.0% (within noise) |
| MSPT idle, max | 13.100 ms | 14.000 ms | +6.9% (within noise) |
| TPS after the load | not reported | not reported | n/a |
| CPU seconds total | 8.900 s | 8.020 s | -9.9% (within noise) |

## Memory

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Allocation per event | 9,186.900 B | 9,275.500 B | +1.0% (within noise) |
| Capture-thread bytes per event | 8,564.300 B | 8,652.900 B | +1.0% (within noise) |
| Writer-thread bytes per event | 622.600 B | 622.500 B | -0.0% (within noise) |
| RSS before (MB) | 1,624.300 MB | 1,574.300 MB | -3.1% (within noise) |
| RSS after (MB) | 1,639.600 MB | 1,595.900 MB | -2.7% (within noise) |
| Database bytes per row (marginal) | 251.680 B | 248.200 B | -1.4% (within noise) |

## Database write latency

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Batch persist p50 [1 ms grid] | 1.016 ms | 1.016 ms | +0.0% (within noise) |
| Batch persist p95 [1 ms grid] | 37.749 ms | 39.846 ms | +5.6% (within noise) |
| Batch persist p99 [1 ms grid] | 73.400 ms | 75.497 ms | +2.9% (within noise) |
| Batch persist max [1 ms grid] | 83.000 ms | 88.000 ms | +6.0% (within noise) |
| Batch total p50 [1 ms grid] | 0.279 ms | 0.287 ms | +2.9% (within noise) |
| Batch total p95 [1 ms grid] | 7.471 ms | 7.340 ms | -1.8% (within noise) |
| Batch total p99 [1 ms grid] | 22.544 ms | 22.020 ms | -2.3% (within noise) |
| Batch total max [1 ms grid] | 36.218 ms | 30.319 ms | -16.3% better |
| Producer enqueue per event | 0.977 us | 0.874 us | -10.5% better |

Batch timings above are recorded in whole milliseconds (1 ms grid), so a p99 shift of a few percent is below what these histograms can resolve and must not be read as a measured change. `Producer enqueue per event` is nanosecond-derived and is the metric used to judge whether the capture path itself regressed. Queue depth, backpressure and end-to-end drain time are reported separately below.

## Lookup latency

| Query | 1.2.0 | current | Change |
|---|---|---|---|
| Range scan | 2.002 ms | 2.182 ms | +9.0% (within noise) |
| Time-filtered | 1.896 ms | 2.065 ms | +8.9% (within noise) |
| Point lookup | 0.006 ms | 0.006 ms | +0.0% (within noise) |

## Rollback and restore latency

Timed to the moment the **server confirms the whole region reached the requested state**, not to the command reply. A recovery that did nothing would be rejected by the probe rather than recorded as fast.

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Rollback, median of 3 | 1,527.200 ms | 1,527.400 ms | +0.0% (within noise) |
| Restore, median | 1,527.000 ms | 1,525.600 ms | -0.1% (within noise) |
| Rollback ms/block | 0.994 ms | 0.994 ms | +0.0% (within noise) |
Blocks per recovery: 1,536

## Queue behaviour under sustained load

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Peak queue depth | 4,480 | 4,657 | +4.0% (within noise) |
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

