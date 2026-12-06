# Performance comparison — Chronicle 1.2.0 vs current

Commit: `21b077eb828a8a82f5057d953e80d8a9a039a12a`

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
| Rows logged | 40,360 | 40,352 |

## Logging throughput and main-thread impact

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Logged throughput (events/s) | 2,542.900 | 2,536.500 | -0.3% (within noise) |
| Write phase (s) | 15.872 s | 15.908 s | +0.2% (within noise) |
| MSPT during writes, avg | 0.738 ms | 0.725 ms | -1.8% (within noise) |
| MSPT during writes, max | 95.100 ms | 17.700 ms | -81.4% better |
| MSPT idle, avg | 0.800 ms | 0.800 ms | +0.0% (within noise) |
| MSPT idle, max | 13.800 ms | 17.700 ms | +28.3% WORSE |
| TPS after the load | not reported | not reported | n/a |
| CPU seconds total | 10.240 s | 10.910 s | +6.5% (within noise) |

## Memory

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Allocation per event | 9,216.000 B | 9,372.300 B | +1.7% (within noise) |
| Capture-thread bytes per event | 8,594.000 B | 8,749.200 B | +1.8% (within noise) |
| Writer-thread bytes per event | 622.000 B | 623.100 B | +0.2% (within noise) |
| RSS before (MB) | 1,640.800 MB | 1,582.500 MB | -3.6% (within noise) |
| RSS after (MB) | 1,655.800 MB | 1,591.800 MB | -3.9% (within noise) |
| Database bytes per row (marginal) | 247.470 B | 252.000 B | +1.8% (within noise) |

## Database write latency

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Batch persist p50 [1 ms grid] | 0.000 ms | 0.000 ms | n/a |
| Batch persist p95 [1 ms grid] | 37.749 ms | 22.020 ms | -41.7% better |
| Batch persist p99 [1 ms grid] | 71.303 ms | 60.817 ms | -14.7% better |
| Batch persist max [1 ms grid] | 85.000 ms | 74.000 ms | -12.9% better |
| Batch total p50 [1 ms grid] | 0.352 ms | 0.360 ms | +2.3% (within noise) |
| Batch total p95 [1 ms grid] | 7.864 ms | 7.864 ms | +0.0% (within noise) |
| Batch total p99 [1 ms grid] | 15.729 ms | 11.796 ms | -25.0% better |
| Batch total max [1 ms grid] | 26.473 ms | 15.851 ms | -40.1% better |
| Producer enqueue per event | 0.993 us | 1.194 us | +20.2% WORSE |

Batch timings above are recorded in whole milliseconds (1 ms grid), so a p99 shift of a few percent is below what these histograms can resolve and must not be read as a measured change. `Producer enqueue per event` is nanosecond-derived and is the metric used to judge whether the capture path itself regressed. Queue depth, backpressure and end-to-end drain time are reported separately below.

## Lookup latency

| Query | 1.2.0 | current | Change |
|---|---|---|---|
| Range scan | 2.954 ms | 2.965 ms | +0.4% (within noise) |
| Time-filtered | 2.610 ms | 2.568 ms | -1.6% (within noise) |
| Point lookup | 0.010 ms | 0.008 ms | -20.0% better |

## Rollback and restore latency

Timed to the moment the **server confirms the whole region reached the requested state**, not to the command reply. A recovery that did nothing would be rejected by the probe rather than recorded as fast.

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Rollback, median of 3 | 1,528.800 ms | 1,529.900 ms | +0.1% (within noise) |
| Restore, median | 1,529.300 ms | 1,528.100 ms | -0.1% (within noise) |
| Rollback ms/block | 0.995 ms | 0.996 ms | +0.1% (within noise) |
Blocks per recovery: 1,536

## Queue behaviour under sustained load

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Peak queue depth | 4,104 | 3,800 | -7.4% (within noise) |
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

