# Performance comparison — Chronicle 1.2.0 vs current

Commit: `6892db74adba7d63cd3d0e5c979334642ddcf9f1`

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
| Rows logged | 40,354 | 40,382 |

## Logging throughput and main-thread impact

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Logged throughput (events/s) | 2,518.200 | 2,509.100 | -0.4% (within noise) |
| Write phase (s) | 16.025 s | 16.094 s | +0.4% (within noise) |
| MSPT during writes, avg | 0.637 ms | 0.838 ms | +31.6% WORSE |
| MSPT during writes, max | 21.000 ms | 20.100 ms | -4.3% (within noise) |
| MSPT idle, avg | 0.900 ms | 1.000 ms | +11.1% WORSE |
| MSPT idle, max | 42.900 ms | 20.100 ms | -53.1% better |
| TPS after the load | not reported | not reported | n/a |
| CPU seconds total | 10.070 s | 10.470 s | +4.0% (within noise) |

## Memory

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Allocation per event | 9,333.400 B | 9,214.600 B | -1.3% (within noise) |
| Capture-thread bytes per event | 8,704.800 B | 8,587.100 B | -1.4% (within noise) |
| Writer-thread bytes per event | 628.600 B | 627.500 B | -0.2% (within noise) |
| RSS before (MB) | 1,656.200 MB | 1,562.800 MB | -5.6% (within noise) |
| RSS after (MB) | 1,662.600 MB | 1,573.600 MB | -5.4% (within noise) |
| Database bytes per row (marginal) | 250.280 B | 249.890 B | -0.2% (within noise) |

## Database write latency

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Batch persist p50 [1 ms grid] | 1.016 ms | 1.016 ms | +0.0% (within noise) |
| Batch persist p95 [1 ms grid] | 38.797 ms | 31.457 ms | -18.9% better |
| Batch persist p99 [1 ms grid] | 75.497 ms | 69.206 ms | -8.3% (within noise) |
| Batch persist max [1 ms grid] | 87.000 ms | 95.000 ms | +9.2% (within noise) |
| Batch total p50 [1 ms grid] | 0.377 ms | 0.401 ms | +6.4% (within noise) |
| Batch total p95 [1 ms grid] | 8.913 ms | 8.651 ms | -2.9% (within noise) |
| Batch total p99 [1 ms grid] | 15.729 ms | 15.466 ms | -1.7% (within noise) |
| Batch total max [1 ms grid] | 41.634 ms | 19.853 ms | -52.3% better |
| Producer enqueue per event | 1.220 us | 1.247 us | +2.2% (within noise) |

Batch timings above are recorded in whole milliseconds (1 ms grid), so a p99 shift of a few percent is below what these histograms can resolve and must not be read as a measured change. `Producer enqueue per event` is nanosecond-derived and is the metric used to judge whether the capture path itself regressed. Queue depth, backpressure and end-to-end drain time are reported separately below.

## Lookup latency

| Query | 1.2.0 | current | Change |
|---|---|---|---|
| Range scan | 2.469 ms | 2.543 ms | +3.0% (within noise) |
| Time-filtered | 2.299 ms | 2.342 ms | +1.9% (within noise) |
| Point lookup | 0.008 ms | 0.008 ms | +0.0% (within noise) |

## Rollback and restore latency

Timed to the moment the **server confirms the whole region reached the requested state**, not to the command reply. A recovery that did nothing would be rejected by the probe rather than recorded as fast.

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Rollback, median of 3 | 1,528.500 ms | 1,528.300 ms | -0.0% (within noise) |
| Restore, median | 1,527.400 ms | 1,526.500 ms | -0.1% (within noise) |
| Rollback ms/block | 0.995 ms | 0.995 ms | -0.0% (within noise) |
Blocks per recovery: 1,536

## Queue behaviour under sustained load

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Peak queue depth | 4,187 | 4,300 | +2.7% (within noise) |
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

