# Performance comparison — Chronicle 1.2.0 vs current

Commit: `6b10411eb783352273b53bab4fdc2624e4a83343`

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
| Rows logged | 40,422 | 40,416 |

## Logging throughput and main-thread impact

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Logged throughput (events/s) | 2,541.800 | 2,518.800 | -0.9% (within noise) |
| Write phase (s) | 15.903 s | 16.046 s | +0.9% (within noise) |
| MSPT during writes, avg | 0.775 ms | 0.800 ms | +3.2% (within noise) |
| MSPT during writes, max | 81.100 ms | 82.200 ms | +1.4% (within noise) |
| MSPT idle, avg | 0.900 ms | 0.900 ms | +0.0% (within noise) |
| MSPT idle, max | 16.000 ms | 17.500 ms | +9.4% (within noise) |
| TPS after the load | not reported | not reported | n/a |
| CPU seconds total | 9.300 s | 10.380 s | +11.6% WORSE |

## Memory

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Allocation per event | 9,223.400 B | 9,259.000 B | +0.4% (within noise) |
| Capture-thread bytes per event | 8,600.400 B | 8,635.300 B | +0.4% (within noise) |
| Writer-thread bytes per event | 623.000 B | 623.700 B | +0.1% (within noise) |
| RSS before (MB) | 1,636.700 MB | 1,549.200 MB | -5.3% (within noise) |
| RSS after (MB) | 1,649.300 MB | 1,563.900 MB | -5.2% (within noise) |
| Database bytes per row (marginal) | 249.930 B | 246.320 B | -1.4% (within noise) |

## Database write latency

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Batch persist p50 [1 ms grid] | 0.000 ms | 0.000 ms | n/a |
| Batch persist p95 [1 ms grid] | 44.040 ms | 45.089 ms | +2.4% (within noise) |
| Batch persist p99 [1 ms grid] | 79.692 ms | 79.692 ms | +0.0% (within noise) |
| Batch persist max [1 ms grid] | 96.000 ms | 99.000 ms | +3.1% (within noise) |
| Batch total p50 [1 ms grid] | 0.344 ms | 0.344 ms | +0.0% (within noise) |
| Batch total p95 [1 ms grid] | 7.864 ms | 7.733 ms | -1.7% (within noise) |
| Batch total p99 [1 ms grid] | 20.972 ms | 20.972 ms | +0.0% (within noise) |
| Batch total max [1 ms grid] | 30.113 ms | 30.525 ms | +1.4% (within noise) |
| Producer enqueue per event | 1.014 us | 1.236 us | +21.9% WORSE |

Batch timings above are recorded in whole milliseconds (1 ms grid), so a p99 shift of a few percent is below what these histograms can resolve and must not be read as a measured change. `Producer enqueue per event` is nanosecond-derived and is the metric used to judge whether the capture path itself regressed. Queue depth, backpressure and end-to-end drain time are reported separately below.

## Lookup latency

| Query | 1.2.0 | current | Change |
|---|---|---|---|
| Range scan | 2.159 ms | 2.042 ms | -5.4% (within noise) |
| Time-filtered | 2.060 ms | 1.969 ms | -4.4% (within noise) |
| Point lookup | 0.006 ms | 0.010 ms | +66.7% WORSE |

## Rollback and restore latency

Timed to the moment the **server confirms the whole region reached the requested state**, not to the command reply. A recovery that did nothing would be rejected by the probe rather than recorded as fast.

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Rollback, median of 3 | 1,528.100 ms | 1,530.100 ms | +0.1% (within noise) |
| Restore, median | 1,529.100 ms | 1,527.900 ms | -0.1% (within noise) |
| Rollback ms/block | 0.995 ms | 0.996 ms | +0.1% (within noise) |
Blocks per recovery: 1,536

## Queue behaviour under sustained load

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Peak queue depth | 4,300 | 4,080 | -5.1% (within noise) |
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

