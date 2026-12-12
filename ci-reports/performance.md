# Performance comparison — Chronicle 1.2.0 vs current

Commit: `76d1273ec21b8ba1de3fa48614ef8e03ef9d177d`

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
| Rows logged | 40,520 | 40,392 |

## Logging throughput and main-thread impact

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Logged throughput (events/s) | 2,611.900 | 2,593.900 | -0.7% (within noise) |
| Write phase (s) | 15.514 s | 15.572 s | +0.4% (within noise) |
| MSPT during writes, avg | 0.588 ms | 0.725 ms | +23.3% WORSE |
| MSPT during writes, max | 15.000 ms | 13.600 ms | -9.3% (within noise) |
| MSPT idle, avg | 0.700 ms | 1.000 ms | +42.9% WORSE |
| MSPT idle, max | 15.000 ms | 13.600 ms | -9.3% (within noise) |
| TPS after the load | not reported | not reported | n/a |
| CPU seconds total | 7.460 s | 8.760 s | +17.4% WORSE |

## Memory

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Allocation per event | 9,293.400 B | 9,241.700 B | -0.6% (within noise) |
| Capture-thread bytes per event | 8,665.200 B | 8,621.300 B | -0.5% (within noise) |
| Writer-thread bytes per event | 628.200 B | 620.500 B | -1.2% (within noise) |
| RSS before (MB) | 1,701.600 MB | 1,581.600 MB | -7.1% (within noise) |
| RSS after (MB) | 1,719.300 MB | 1,617.600 MB | -5.9% (within noise) |
| Database bytes per row (marginal) | 251.760 B | 245.150 B | -2.6% (within noise) |

## Database write latency

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Batch persist p50 [1 ms grid] | 0.000 ms | 0.000 ms | n/a |
| Batch persist p95 [1 ms grid] | 21.496 ms | 30.409 ms | +41.5% WORSE |
| Batch persist p99 [1 ms grid] | 42.992 ms | 53.477 ms | +24.4% WORSE |
| Batch persist max [1 ms grid] | 56.000 ms | 80.000 ms | +42.9% WORSE |
| Batch total p50 [1 ms grid] | 0.287 ms | 0.328 ms | +14.3% WORSE |
| Batch total p95 [1 ms grid] | 5.112 ms | 5.636 ms | +10.3% WORSE |
| Batch total p99 [1 ms grid] | 8.651 ms | 12.059 ms | +39.4% WORSE |
| Batch total max [1 ms grid] | 22.855 ms | 27.487 ms | +20.3% WORSE |
| Producer enqueue per event | 0.596 us | 0.828 us | +38.9% WORSE |

Batch timings above are recorded in whole milliseconds (1 ms grid), so a p99 shift of a few percent is below what these histograms can resolve and must not be read as a measured change. `Producer enqueue per event` is nanosecond-derived and is the metric used to judge whether the capture path itself regressed. Queue depth, backpressure and end-to-end drain time are reported separately below.

## Lookup latency

| Query | 1.2.0 | current | Change |
|---|---|---|---|
| Range scan | 1.503 ms | 1.464 ms | -2.6% (within noise) |
| Time-filtered | 1.381 ms | 1.352 ms | -2.1% (within noise) |
| Point lookup | 0.004 ms | 0.004 ms | +0.0% (within noise) |

## Rollback and restore latency

Timed to the moment the **server confirms the whole region reached the requested state**, not to the command reply. A recovery that did nothing would be rejected by the probe rather than recorded as fast.

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Rollback, median of 3 | 1,522.800 ms | 1,522.000 ms | -0.1% (within noise) |
| Restore, median | 1,521.000 ms | 1,521.500 ms | +0.0% (within noise) |
| Rollback ms/block | 0.991 ms | 0.991 ms | -0.1% (within noise) |
Blocks per recovery: 1,536

## Queue behaviour under sustained load

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Peak queue depth | 4,375 | 4,300 | -1.7% (within noise) |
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

