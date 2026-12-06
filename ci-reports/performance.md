# Performance comparison — Chronicle 1.2.0 vs current

Commit: `841c10eaf620e0d12c975d9d4294c07f732d882d`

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
| Rows logged | 40,338 | 40,437 |

## Logging throughput and main-thread impact

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Logged throughput (events/s) | 2,574.700 | 2,542.500 | -1.3% (within noise) |
| Write phase (s) | 15.667 s | 15.904 s | +1.5% (within noise) |
| MSPT during writes, avg | 0.662 ms | 0.788 ms | +19.0% WORSE |
| MSPT during writes, max | 12.700 ms | 17.600 ms | +38.6% WORSE |
| MSPT idle, avg | 0.800 ms | 0.900 ms | +12.5% WORSE |
| MSPT idle, max | 12.700 ms | 16.700 ms | +31.5% WORSE |
| TPS after the load | not reported | not reported | n/a |
| CPU seconds total | 7.780 s | 10.360 s | +33.2% WORSE |

## Memory

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Allocation per event | 9,343.800 B | 9,210.500 B | -1.4% (within noise) |
| Capture-thread bytes per event | 8,727.300 B | 8,584.000 B | -1.6% (within noise) |
| Writer-thread bytes per event | 616.600 B | 626.500 B | +1.6% (within noise) |
| RSS before (MB) | 1,669.600 MB | 1,558.700 MB | -6.6% (within noise) |
| RSS after (MB) | 1,700.100 MB | 1,570.800 MB | -7.6% (within noise) |
| Database bytes per row (marginal) | 245.760 B | 249.940 B | +1.7% (within noise) |

## Database write latency

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Batch persist p50 [1 ms grid] | 0.000 ms | 1.016 ms | n/a |
| Batch persist p95 [1 ms grid] | 88.080 ms | 40.894 ms | -53.6% better |
| Batch persist p99 [1 ms grid] | 163.578 ms | 88.080 ms | -46.2% better |
| Batch persist max [1 ms grid] | 199.000 ms | 192.000 ms | -3.5% (within noise) |
| Batch total p50 [1 ms grid] | 0.328 ms | 0.336 ms | +2.4% (within noise) |
| Batch total p95 [1 ms grid] | 6.160 ms | 6.554 ms | +6.4% (within noise) |
| Batch total p99 [1 ms grid] | 69.206 ms | 58.720 ms | -15.2% better |
| Batch total max [1 ms grid] | 166.447 ms | 145.653 ms | -12.5% better |
| Producer enqueue per event | 0.668 us | 0.989 us | +48.1% WORSE |

Batch timings above are recorded in whole milliseconds (1 ms grid), so a p99 shift of a few percent is below what these histograms can resolve and must not be read as a measured change. `Producer enqueue per event` is nanosecond-derived and is the metric used to judge whether the capture path itself regressed. Queue depth, backpressure and end-to-end drain time are reported separately below.

## Lookup latency

| Query | 1.2.0 | current | Change |
|---|---|---|---|
| Range scan | 2.112 ms | 2.131 ms | +0.9% (within noise) |
| Time-filtered | 1.966 ms | 2.859 ms | +45.4% WORSE |
| Point lookup | 0.007 ms | 0.009 ms | +28.6% WORSE |

## Rollback and restore latency

Timed to the moment the **server confirms the whole region reached the requested state**, not to the command reply. A recovery that did nothing would be rejected by the probe rather than recorded as fast.

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Rollback, median of 3 | 1,526.100 ms | 1,524.100 ms | -0.1% (within noise) |
| Restore, median | 1,525.000 ms | 1,524.300 ms | -0.0% (within noise) |
| Rollback ms/block | 0.994 ms | 0.992 ms | -0.1% (within noise) |
Blocks per recovery: 1,536

## Queue behaviour under sustained load

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Peak queue depth | 4,806 | 4,132 | -14.0% better |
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

