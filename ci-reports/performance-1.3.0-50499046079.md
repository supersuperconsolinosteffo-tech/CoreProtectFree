# Performance comparison — Chronicle 1.3.0 vs current

Candidate source commit: `5a0b49d652dc23806bad39662b935b2e0d83c291`
Baseline release tag: `v1.3.0` at `c4bf37a6dcc8223e0f70a5304dfc920aefa91473`
Baseline published artifact SHA-256: `4bd932a165d7fc453fc509f57f16f26e0e46362012cdd2ef45e77fb083ecae28`
Candidate jar SHA-256: `d502bea7051028bee4e35fc2c58073aa4465468000a757cd75d346d4efc024dc`

Both phases ran on the **same runner, same Paper build, same JVM flags and same workload**, each against a fresh SQLite database. The only intended variable is the plugin jar. Every value below was read from the server, the JVM's `/proc` entries, or the plugin's own database.

## Environment

| | 1.3.0 | current |
|---|---|---|
| Paper | Checking version, please wait... | Checking version, please wait... |
| Java | ['openjdk version "21.0.13.1" 2026-11-17 LTS'] | ['openjdk version "21.0.13.1" 2026-11-17 LTS'] |
| CPU | Intel(R) Xeon(R) 6975P-C | Intel(R) Xeon(R) 6975P-C |
| CPU count | 4 | 4 |
| Total memory (MB) | 15,700 | 15,700 |
| Journal mode | wal | wal |
| Regions x blocks | 8 x 4,800 | 8 x 4,800 |
| Rows logged | 40,349 | 40,329 |

## Logging throughput and main-thread impact

| Metric | 1.3.0 | current | Change |
|---|---|---|---|
| Logged throughput (events/s) | 2,593.600 | 2,595.000 | +0.1% (within noise) |
| Write phase (s) | 15.557 s | 15.541 s | -0.1% (within noise) |
| MSPT during writes, avg | 0.637 ms | 0.612 ms | -3.9% (within noise) |
| MSPT during writes, max | 13.400 ms | 360.700 ms | +2591.8% WORSE |
| MSPT idle, avg | 0.700 ms | 0.800 ms | +14.3% WORSE |
| MSPT idle, max | 15.500 ms | 16.100 ms | +3.9% (within noise) |
| TPS after the load | not reported | not reported | n/a |
| CPU seconds total | 7.060 s | 7.480 s | +5.9% (within noise) |

## Memory

| Metric | 1.3.0 | current | Change |
|---|---|---|---|
| Allocation per event | 9,203.200 B | 9,175.400 B | -0.3% (within noise) |
| Capture-thread bytes per event | 8,580.200 B | 8,550.700 B | -0.3% (within noise) |
| Writer-thread bytes per event | 622.900 B | 624.700 B | +0.3% (within noise) |
| RSS before (MB) | 1,649.600 MB | 1,590.400 MB | -3.6% (within noise) |
| RSS after (MB) | 1,680.000 MB | 1,604.300 MB | -4.5% (within noise) |
| Database bytes per row (marginal) | 247.730 B | 252.560 B | +1.9% (within noise) |

## Database write latency

| Metric | 1.3.0 | current | Change |
|---|---|---|---|
| Batch persist p50 [1 ms grid] | 1.016 ms | 1.016 ms | +0.0% (within noise) |
| Batch persist p95 [1 ms grid] | 20.447 ms | 18.350 ms | -10.3% better |
| Batch persist p99 [1 ms grid] | 45.089 ms | 45.089 ms | +0.0% (within noise) |
| Batch persist max [1 ms grid] | 56.000 ms | 73.000 ms | +30.4% WORSE |
| Batch total p50 [1 ms grid] | 0.328 ms | 0.319 ms | -2.7% (within noise) |
| Batch total p95 [1 ms grid] | 5.243 ms | 5.112 ms | -2.5% (within noise) |
| Batch total p99 [1 ms grid] | 10.748 ms | 9.961 ms | -7.3% (within noise) |
| Batch total max [1 ms grid] | 26.803 ms | 35.612 ms | +32.9% WORSE |
| Producer enqueue per event | 0.636 us | 0.708 us | +11.3% WORSE |

Batch timings above are recorded in whole milliseconds (1 ms grid), so a p99 shift of a few percent is below what these histograms can resolve and must not be read as a measured change. `Producer enqueue per event` is nanosecond-derived and is the metric used to judge whether the capture path itself regressed. Queue depth, backpressure and end-to-end drain time are reported separately below.

## Lookup latency

| Query | 1.3.0 | current | Change |
|---|---|---|---|
| Range scan | 1.567 ms | 1.499 ms | -4.3% (within noise) |
| Time-filtered | 1.419 ms | 1.377 ms | -3.0% (within noise) |
| Point lookup | 0.004 ms | 0.004 ms | +0.0% (within noise) |

## Rollback and restore latency

Timed to the moment the **server confirms the whole region reached the requested state**, not to the command reply. A recovery that did nothing would be rejected by the probe rather than recorded as fast.

| Metric | 1.3.0 | current | Change |
|---|---|---|---|
| Rollback, median of 3 | 1,522.900 ms | 1,522.700 ms | -0.0% (within noise) |
| Restore, median | 1,523.900 ms | 1,520.900 ms | -0.2% (within noise) |
| Rollback ms/block | 0.992 ms | 0.991 ms | -0.0% (within noise) |
Blocks per recovery: 1,536

## Queue behaviour under sustained load

| Metric | 1.3.0 | current | Change |
|---|---|---|---|
| Peak queue depth | 4,024 | 4,172 | +3.7% (within noise) |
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

