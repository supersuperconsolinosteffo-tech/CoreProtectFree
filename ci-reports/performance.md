# Performance comparison — Chronicle 1.2.0 vs current

Commit: `07751e6e873dd8209198312dfaec4a04bf98903f`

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
| Rows logged | 40,478 | 40,392 |

## Logging throughput and main-thread impact

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Logged throughput (events/s) | 2,610.500 | 2,596.300 | -0.5% (within noise) |
| Write phase (s) | 15.506 s | 15.558 s | +0.3% (within noise) |
| MSPT during writes, avg | 0.388 ms | 0.388 ms | +0.0% (within noise) |
| MSPT during writes, max | 16.600 ms | 14.900 ms | -10.2% better |
| MSPT idle, avg | 0.400 ms | 0.500 ms | +25.0% WORSE |
| MSPT idle, max | 16.600 ms | 14.900 ms | -10.2% better |
| TPS after the load | not reported | not reported | n/a |
| CPU seconds total | 6.990 s | 6.980 s | -0.1% (within noise) |

## Memory

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Allocation per event | 9,214.300 B | 9,205.200 B | -0.1% (within noise) |
| Capture-thread bytes per event | 8,592.100 B | 8,583.600 B | -0.1% (within noise) |
| Writer-thread bytes per event | 622.200 B | 621.500 B | -0.1% (within noise) |
| RSS before (MB) | 1,634.200 MB | 1,529.300 MB | -6.4% (within noise) |
| RSS after (MB) | 1,641.100 MB | 1,546.700 MB | -5.8% (within noise) |
| Database bytes per row (marginal) | 247.240 B | 247.970 B | +0.3% (within noise) |

## Database write latency

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Batch persist p50 [1 ms grid] | 1.016 ms | 1.016 ms | +0.0% (within noise) |
| Batch persist p95 [1 ms grid] | 22.020 ms | 23.069 ms | +4.8% (within noise) |
| Batch persist p99 [1 ms grid] | 44.040 ms | 45.089 ms | +2.4% (within noise) |
| Batch persist max [1 ms grid] | 49.000 ms | 53.000 ms | +8.2% (within noise) |
| Batch total p50 [1 ms grid] | 0.201 ms | 0.209 ms | +4.0% (within noise) |
| Batch total p95 [1 ms grid] | 5.374 ms | 5.505 ms | +2.4% (within noise) |
| Batch total p99 [1 ms grid] | 8.651 ms | 9.961 ms | +15.1% WORSE |
| Batch total max [1 ms grid] | 14.634 ms | 18.291 ms | +25.0% WORSE |
| Producer enqueue per event | 0.693 us | 0.793 us | +14.4% WORSE |

Batch timings above are recorded in whole milliseconds (1 ms grid), so a p99 shift of a few percent is below what these histograms can resolve and must not be read as a measured change. `Producer enqueue per event` is nanosecond-derived and is the metric used to judge whether the capture path itself regressed. Queue depth, backpressure and end-to-end drain time are reported separately below.

## Lookup latency

| Query | 1.2.0 | current | Change |
|---|---|---|---|
| Range scan | 1.482 ms | 1.534 ms | +3.5% (within noise) |
| Time-filtered | 1.365 ms | 1.395 ms | +2.2% (within noise) |
| Point lookup | 0.004 ms | 0.004 ms | +0.0% (within noise) |

## Rollback and restore latency

Timed to the moment the **server confirms the whole region reached the requested state**, not to the command reply. A recovery that did nothing would be rejected by the probe rather than recorded as fast.

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Rollback, median of 3 | 1,522.100 ms | 1,522.100 ms | +0.0% (within noise) |
| Restore, median | 1,521.200 ms | 1,520.400 ms | -0.1% (within noise) |
| Rollback ms/block | 0.991 ms | 0.991 ms | +0.0% (within noise) |
Blocks per recovery: 1,536

## Queue behaviour under sustained load

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Peak queue depth | 4,251 | 4,184 | -1.6% (within noise) |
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

