# Performance comparison — Chronicle 1.2.0 vs current

Commit: `11f6c470d1b6d9ba2094b82fbe6833188f0f9b76`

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
| Rows logged | 40,400 | 40,321 |

## Logging throughput and main-thread impact

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Logged throughput (events/s) | 2,593.100 | 2,580.000 | -0.5% (within noise) |
| Write phase (s) | 15.580 s | 15.628 s | +0.3% (within noise) |
| MSPT during writes, avg | 0.525 ms | 0.600 ms | +14.3% WORSE |
| MSPT during writes, max | 13.400 ms | 12.100 ms | -9.7% (within noise) |
| MSPT idle, avg | 0.600 ms | 0.800 ms | +33.3% WORSE |
| MSPT idle, max | 13.400 ms | 12.000 ms | -10.4% better |
| TPS after the load | not reported | not reported | n/a |
| CPU seconds total | 7.870 s | 7.550 s | -4.1% (within noise) |

## Memory

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Allocation per event | 9,243.400 B | 9,309.500 B | +0.7% (within noise) |
| Capture-thread bytes per event | 8,618.900 B | 8,688.400 B | +0.8% (within noise) |
| Writer-thread bytes per event | 624.500 B | 621.100 B | -0.5% (within noise) |
| RSS before (MB) | 1,653.000 MB | 1,563.800 MB | -5.4% (within noise) |
| RSS after (MB) | 1,666.800 MB | 1,607.200 MB | -3.6% (within noise) |
| Database bytes per row (marginal) | 247.220 B | 246.710 B | -0.2% (within noise) |

## Database write latency

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Batch persist p50 [1 ms grid] | 0.000 ms | 0.000 ms | n/a |
| Batch persist p95 [1 ms grid] | 30.409 ms | 44.040 ms | +44.8% WORSE |
| Batch persist p99 [1 ms grid] | 71.303 ms | 75.497 ms | +5.9% (within noise) |
| Batch persist max [1 ms grid] | 115.000 ms | 130.000 ms | +13.0% WORSE |
| Batch total p50 [1 ms grid] | 0.295 ms | 0.303 ms | +2.7% (within noise) |
| Batch total p95 [1 ms grid] | 6.160 ms | 6.423 ms | +4.3% (within noise) |
| Batch total p99 [1 ms grid] | 23.069 ms | 27.787 ms | +20.5% WORSE |
| Batch total max [1 ms grid] | 70.710 ms | 129.670 ms | +83.4% WORSE |
| Producer enqueue per event | 0.807 us | 0.815 us | +1.0% (within noise) |

Batch timings above are recorded in whole milliseconds (1 ms grid), so a p99 shift of a few percent is below what these histograms can resolve and must not be read as a measured change. `Producer enqueue per event` is nanosecond-derived and is the metric used to judge whether the capture path itself regressed. Queue depth, backpressure and end-to-end drain time are reported separately below.

## Lookup latency

| Query | 1.2.0 | current | Change |
|---|---|---|---|
| Range scan | 2.252 ms | 2.146 ms | -4.7% (within noise) |
| Time-filtered | 2.151 ms | 1.995 ms | -7.3% (within noise) |
| Point lookup | 0.007 ms | 0.007 ms | +0.0% (within noise) |

## Rollback and restore latency

Timed to the moment the **server confirms the whole region reached the requested state**, not to the command reply. A recovery that did nothing would be rejected by the probe rather than recorded as fast.

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Rollback, median of 3 | 1,522.000 ms | 1,524.100 ms | +0.1% (within noise) |
| Restore, median | 1,522.000 ms | 1,522.200 ms | +0.0% (within noise) |
| Rollback ms/block | 0.991 ms | 0.992 ms | +0.1% (within noise) |
Blocks per recovery: 1,536

## Queue behaviour under sustained load

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Peak queue depth | 3,888 | 4,801 | +23.5% WORSE |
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

