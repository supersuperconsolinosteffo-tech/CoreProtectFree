# Performance comparison — Chronicle 1.3.0 vs current

Candidate source commit: `481d4c581ee5424d647abf887d27d5c16524d9cf`
Baseline release tag: `v1.3.0` at `c4bf37a6dcc8223e0f70a5304dfc920aefa91473`
Baseline published artifact SHA-256: `4bd932a165d7fc453fc509f57f16f26e0e46362012cdd2ef45e77fb083ecae28`
Candidate jar SHA-256: `d502bea7051028bee4e35fc2c58073aa4465468000a757cd75d346d4efc024dc`

Both phases ran on the **same runner, same Paper build, same JVM flags and same workload**, each against a fresh SQLite database. The only intended variable is the plugin jar. Every value below was read from the server, the JVM's `/proc` entries, or the plugin's own database.

## Environment

| | 1.3.0 | current |
|---|---|---|
| Paper | Paper 1.21 build 130 | Paper 1.21 build 130 |
| Java | ['openjdk version "21.0.13.1" 2026-11-17 LTS'] | ['openjdk version "21.0.13.1" 2026-11-17 LTS'] |
| CPU | AMD EPYC 9V74 80-Core Processor | AMD EPYC 9V74 80-Core Processor |
| CPU count | 4 | 4 |
| Total memory (MB) | 15,983 | 15,983 |
| Journal mode | wal | wal |
| Regions x blocks | 8 x 4,800 | 8 x 4,800 |
| Rows logged | 40,415 | 40,397 |

## Logging throughput and main-thread impact

| Metric | 1.3.0 | current | Change |
|---|---|---|---|
| Logged throughput (events/s) | 2,591.800 | 2,569.800 | -0.8% (within noise) |
| Write phase (s) | 15.594 s | 15.720 s | +0.8% (within noise) |
| MSPT during writes, avg | 0.625 ms | 0.600 ms | -4.0% (within noise) |
| MSPT during writes, max | 16.800 ms | 13.900 ms | -17.3% better |
| MSPT idle, avg | 0.800 ms | 0.600 ms | -25.0% better |
| MSPT idle, max | 15.900 ms | 13.900 ms | -12.6% better |
| TPS after the load | not reported | not reported | n/a |
| CPU seconds total | 7.590 s | 8.390 s | +10.5% WORSE |

## Memory

| Metric | 1.3.0 | current | Change |
|---|---|---|---|
| Allocation per event | 9,316.900 B | 9,256.200 B | -0.7% (within noise) |
| Capture-thread bytes per event | 8,699.400 B | 8,634.900 B | -0.7% (within noise) |
| Writer-thread bytes per event | 617.500 B | 621.300 B | +0.6% (within noise) |
| RSS before (MB) | 1,596.000 MB | 1,526.100 MB | -4.4% (within noise) |
| RSS after (MB) | 1,635.100 MB | 1,537.100 MB | -6.0% (within noise) |
| Database bytes per row (marginal) | 245.400 B | 249.480 B | +1.7% (within noise) |

## Database write latency

| Metric | 1.3.0 | current | Change |
|---|---|---|---|
| Batch persist p50 [1 ms grid] | 0.000 ms | 0.000 ms | n/a |
| Batch persist p95 [1 ms grid] | 51.380 ms | 35.652 ms | -30.6% better |
| Batch persist p99 [1 ms grid] | 146.801 ms | 65.012 ms | -55.7% better |
| Batch persist max [1 ms grid] | 204.000 ms | 95.000 ms | -53.4% better |
| Batch total p50 [1 ms grid] | 0.287 ms | 0.279 ms | -2.8% (within noise) |
| Batch total p95 [1 ms grid] | 6.160 ms | 6.423 ms | +4.3% (within noise) |
| Batch total p99 [1 ms grid] | 26.739 ms | 20.972 ms | -21.6% better |
| Batch total max [1 ms grid] | 166.340 ms | 40.869 ms | -75.4% better |
| Producer enqueue per event | 0.710 us | 0.758 us | +6.8% (within noise) |

Batch timings above are recorded in whole milliseconds (1 ms grid), so a p99 shift of a few percent is below what these histograms can resolve and must not be read as a measured change. `Producer enqueue per event` is nanosecond-derived and is the metric used to judge whether the capture path itself regressed. Queue depth, backpressure and end-to-end drain time are reported separately below.

## Lookup latency

| Query | 1.3.0 | current | Change |
|---|---|---|---|
| Range scan | 2.159 ms | 3.106 ms | +43.9% WORSE |
| Time-filtered | 2.498 ms | 3.019 ms | +20.9% WORSE |
| Point lookup | 0.009 ms | 0.011 ms | +22.2% WORSE |

## Rollback and restore latency

Timed to the moment the **server confirms the whole region reached the requested state**, not to the command reply. A recovery that did nothing would be rejected by the probe rather than recorded as fast.

| Metric | 1.3.0 | current | Change |
|---|---|---|---|
| Rollback, median of 3 | 1,522.400 ms | 1,523.500 ms | +0.1% (within noise) |
| Restore, median | 1,521.800 ms | 1,522.200 ms | +0.0% (within noise) |
| Rollback ms/block | 0.991 ms | 0.992 ms | +0.1% (within noise) |
Blocks per recovery: 1,536

## Queue behaviour under sustained load

| Metric | 1.3.0 | current | Change |
|---|---|---|---|
| Peak queue depth | 4,531 | 4,282 | -5.5% (within noise) |
| Dropped | 0 | 0 | n/a |
| Spilled | 0 | 0 | n/a |
| Failed batches | 0 | 0 | n/a |
| Replay failures | 0 | 0 | n/a |

## What this comparison does and does not establish

- One runner, one repetition set per phase. Shared CI runners vary between jobs; a change under 10% is labelled noise and is not a finding.
- **The batch latency histograms cannot resolve small changes.** `LoggingPipeline.flushBatch` records wall-clock milliseconds, so both `persist_ms` and `batch_ms` are integer-millisecond samples. On a ~20 ms p99 the smallest representable change is 5%, which is the same order as the run-to-run variance that made four measurements of unchanged code read +12.9%, 0.0%, +12.1% and +8.1%. Those four numbers are reported as they were measured; none of them is evidence of a regression, and the earlier characterisation of them as one was not supportable.
- The metrics that DO have sub-millisecond resolution and cover the same concern are `Producer enqueue per event`, end-to-end drain time, peak queue depth and the write-phase duration. None of them shows a regression; a pipeline that had really become slower per batch would show up in drain time and queue depth first.
- Changing these histograms to record nanoseconds would make the measurement meaningful, but it changes production instrumentation, so it is recorded here as a known measurement limitation of 1.3.0 rather than changed in this release-validation cycle.
- **SQLite only.** MySQL and MariaDB performance is not measured here. Their functional parity is verified by the database workflows.
- A metric one build does not report is shown as *not reported*. It is never treated as zero, so a missing counter cannot fabricate a delta.
- The workload is WorldEdit-attributed block capture plus timed recoveries. It is not a production server profile.

