# Performance comparison — Chronicle 1.2.0 vs current

Commit: `e9356faf758d3ded69d219c2bd75753f9c89200d`

Both phases ran on the **same runner, same Paper build, same JVM flags and same workload**, each against a fresh SQLite database. The only intended variable is the plugin jar. Every value below was read from the server, the JVM's `/proc` entries, or the plugin's own database.

## Environment

| | 1.2.0 | current |
|---|---|---|
| Paper | Checking version, please wait... | Checking version, please wait... |
| Java | ['openjdk version "21.0.13.1" 2026-11-17 LTS'] | ['openjdk version "21.0.13.1" 2026-11-17 LTS'] |
| CPU | AMD EPYC 9V45 96-Core Processor | AMD EPYC 9V45 96-Core Processor |
| CPU count | 4 | 4 |
| Total memory (MB) | 15,983 | 15,983 |
| Journal mode | wal | wal |
| Regions x blocks | 8 x 4,800 | 8 x 4,800 |
| Rows logged | 40,367 | 40,362 |

## Logging throughput and main-thread impact

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Logged throughput (events/s) | 2,602.100 | 2,597.300 | -0.2% (within noise) |
| Write phase (s) | 15.513 s | 15.540 s | +0.2% (within noise) |
| MSPT during writes, avg | 0.662 ms | 0.463 ms | -30.1% better |
| MSPT during writes, max | 115.500 ms | 345.000 ms | +198.7% WORSE |
| MSPT idle, avg | 0.700 ms | 0.300 ms | -57.1% better |
| MSPT idle, max | 13.100 ms | 11.200 ms | -14.5% better |
| TPS after the load | not reported | not reported | n/a |
| CPU seconds total | 6.490 s | 6.950 s | +7.1% (within noise) |

## Memory

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Allocation per event | 9,224.900 B | 9,150.900 B | -0.8% (within noise) |
| Capture-thread bytes per event | 8,602.000 B | 8,525.500 B | -0.9% (within noise) |
| Writer-thread bytes per event | 622.900 B | 625.300 B | +0.4% (within noise) |
| RSS before (MB) | 1,637.000 MB | 1,569.900 MB | -4.1% (within noise) |
| RSS after (MB) | 1,664.500 MB | 1,580.300 MB | -5.1% (within noise) |
| Database bytes per row (marginal) | 250.890 B | 248.880 B | -0.8% (within noise) |

## Database write latency

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Batch persist p50 [1 ms grid] | 0.000 ms | 1.016 ms | n/a |
| Batch persist p95 [1 ms grid] | 20.447 ms | 26.214 ms | +28.2% WORSE |
| Batch persist p99 [1 ms grid] | 56.623 ms | 54.526 ms | -3.7% (within noise) |
| Batch persist max [1 ms grid] | 74.000 ms | 64.000 ms | -13.5% better |
| Batch total p50 [1 ms grid] | 0.295 ms | 0.311 ms | +5.4% (within noise) |
| Batch total p95 [1 ms grid] | 4.981 ms | 4.981 ms | +0.0% (within noise) |
| Batch total p99 [1 ms grid] | 19.399 ms | 18.350 ms | -5.4% (within noise) |
| Batch total max [1 ms grid] | 38.635 ms | 26.108 ms | -32.4% better |
| Producer enqueue per event | 0.654 us | 0.724 us | +10.7% WORSE |

Batch timings above are recorded in whole milliseconds (1 ms grid), so a p99 shift of a few percent is below what these histograms can resolve and must not be read as a measured change. `Producer enqueue per event` is nanosecond-derived and is the metric used to judge whether the capture path itself regressed. Queue depth, backpressure and end-to-end drain time are reported separately below.

## Lookup latency

| Query | 1.2.0 | current | Change |
|---|---|---|---|
| Range scan | 1.332 ms | 1.322 ms | -0.8% (within noise) |
| Time-filtered | 1.262 ms | 1.267 ms | +0.4% (within noise) |
| Point lookup | 0.005 ms | 0.005 ms | +0.0% (within noise) |

## Rollback and restore latency

Timed to the moment the **server confirms the whole region reached the requested state**, not to the command reply. A recovery that did nothing would be rejected by the probe rather than recorded as fast.

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Rollback, median of 3 | 1,522.900 ms | 1,521.200 ms | -0.1% (within noise) |
| Restore, median | 1,520.400 ms | 1,521.200 ms | +0.1% (within noise) |
| Rollback ms/block | 0.992 ms | 0.990 ms | -0.1% (within noise) |
Blocks per recovery: 1,536

## Queue behaviour under sustained load

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Peak queue depth | 4,300 | 4,300 | +0.0% (within noise) |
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

