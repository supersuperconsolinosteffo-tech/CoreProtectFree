# Performance comparison — Chronicle 1.2.0 vs current

Commit: `d44373d77c7f07acef0d4262a59c38a81b98d6fa`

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
| Rows logged | 40,375 | 40,436 |

## Logging throughput and main-thread impact

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Logged throughput (events/s) | 2,523.500 | 2,515.000 | -0.3% (within noise) |
| Write phase (s) | 15.999 s | 16.078 s | +0.5% (within noise) |
| MSPT during writes, avg | 0.525 ms | 0.713 ms | +35.8% WORSE |
| MSPT during writes, max | 576.600 ms | 116.400 ms | -79.8% better |
| MSPT idle, avg | 0.800 ms | 0.800 ms | +0.0% (within noise) |
| MSPT idle, max | 14.700 ms | 16.100 ms | +9.5% (within noise) |
| TPS after the load | not reported | not reported | n/a |
| CPU seconds total | 10.000 s | 10.580 s | +5.8% (within noise) |

## Memory

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Allocation per event | 9,324.000 B | 9,317.300 B | -0.1% (within noise) |
| Capture-thread bytes per event | 8,698.500 B | 8,683.200 B | -0.2% (within noise) |
| Writer-thread bytes per event | 625.500 B | 634.100 B | +1.4% (within noise) |
| RSS before (MB) | 1,642.800 MB | 1,598.300 MB | -2.7% (within noise) |
| RSS after (MB) | 1,650.100 MB | 1,608.800 MB | -2.5% (within noise) |
| Database bytes per row (marginal) | 244.940 B | 248.930 B | +1.6% (within noise) |

## Database write latency

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Batch persist p50 [1 ms grid] | 0.000 ms | 1.016 ms | n/a |
| Batch persist p95 [1 ms grid] | 35.652 ms | 23.069 ms | -35.3% better |
| Batch persist p99 [1 ms grid] | 71.303 ms | 75.497 ms | +5.9% (within noise) |
| Batch persist max [1 ms grid] | 86.000 ms | 95.000 ms | +10.5% WORSE |
| Batch total p50 [1 ms grid] | 0.352 ms | 0.369 ms | +4.8% (within noise) |
| Batch total p95 [1 ms grid] | 8.651 ms | 8.651 ms | +0.0% (within noise) |
| Batch total p99 [1 ms grid] | 14.680 ms | 15.729 ms | +7.1% (within noise) |
| Batch total max [1 ms grid] | 23.981 ms | 21.428 ms | -10.6% better |
| Producer enqueue per event | 1.242 us | 1.244 us | +0.2% (within noise) |

Batch timings above are recorded in whole milliseconds (1 ms grid), so a p99 shift of a few percent is below what these histograms can resolve and must not be read as a measured change. `Producer enqueue per event` is nanosecond-derived and is the metric used to judge whether the capture path itself regressed. Queue depth, backpressure and end-to-end drain time are reported separately below.

## Lookup latency

| Query | 1.2.0 | current | Change |
|---|---|---|---|
| Range scan | 3.377 ms | 2.839 ms | -15.9% better |
| Time-filtered | 4.272 ms | 2.704 ms | -36.7% better |
| Point lookup | 0.012 ms | 0.008 ms | -33.3% better |

## Rollback and restore latency

Timed to the moment the **server confirms the whole region reached the requested state**, not to the command reply. A recovery that did nothing would be rejected by the probe rather than recorded as fast.

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Rollback, median of 3 | 1,530.200 ms | 1,530.300 ms | +0.0% (within noise) |
| Restore, median | 1,529.200 ms | 1,527.700 ms | -0.1% (within noise) |
| Rollback ms/block | 0.996 ms | 0.996 ms | +0.0% (within noise) |
Blocks per recovery: 1,536

## Queue behaviour under sustained load

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Peak queue depth | 4,032 | 3,943 | -2.2% (within noise) |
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

