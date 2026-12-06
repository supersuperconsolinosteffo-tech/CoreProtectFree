# Performance comparison — Chronicle 1.2.0 vs current

Commit: `ce35fd33db107b8f4f5dae569f1f66ccd4b9076a`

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
| Rows logged | 40,494 | 40,420 |

## Logging throughput and main-thread impact

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Logged throughput (events/s) | 2,596.000 | 2,569.800 | -1.0% (within noise) |
| Write phase (s) | 15.599 s | 15.729 s | +0.8% (within noise) |
| MSPT during writes, avg | 0.562 ms | 0.700 ms | +24.6% WORSE |
| MSPT during writes, max | 18.900 ms | 13.000 ms | -31.2% better |
| MSPT idle, avg | 0.700 ms | 0.800 ms | +14.3% WORSE |
| MSPT idle, max | 18.900 ms | 11.900 ms | -37.0% better |
| TPS after the load | not reported | not reported | n/a |
| CPU seconds total | 7.800 s | 8.380 s | +7.4% (within noise) |

## Memory

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Allocation per event | 9,450.400 B | 9,301.200 B | -1.6% (within noise) |
| Capture-thread bytes per event | 8,821.800 B | 8,675.500 B | -1.7% (within noise) |
| Writer-thread bytes per event | 628.600 B | 625.700 B | -0.5% (within noise) |
| RSS before (MB) | 1,696.500 MB | 1,540.700 MB | -9.2% (within noise) |
| RSS after (MB) | 1,706.300 MB | 1,566.300 MB | -8.2% (within noise) |
| Database bytes per row (marginal) | 247.460 B | 250.760 B | +1.3% (within noise) |

## Database write latency

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Batch persist p50 | 0.000 ms | 1.016 ms | n/a |
| Batch persist p95 | 26.214 ms | 37.749 ms | +44.0% WORSE |
| Batch persist p99 | 73.400 ms | 69.206 ms | -5.7% (within noise) |
| Batch persist max | 182.000 ms | 88.000 ms | -51.6% better |
| Batch total p50 | 0.270 ms | 0.328 ms | +21.5% WORSE |
| Batch total p95 | 6.160 ms | 6.291 ms | +2.1% (within noise) |
| Batch total p99 | 20.972 ms | 26.214 ms | +25.0% WORSE |
| Batch total max | 182.617 ms | 52.593 ms | -71.2% better |
| Producer enqueue per event | 0.809 us | 0.909 us | +12.4% WORSE |

## Lookup latency

| Query | 1.2.0 | current | Change |
|---|---|---|---|
| Range scan | 2.131 ms | 2.158 ms | +1.3% (within noise) |
| Time-filtered | 2.000 ms | 2.022 ms | +1.1% (within noise) |
| Point lookup | 0.007 ms | 0.007 ms | +0.0% (within noise) |

## Rollback and restore latency

Timed to the moment the **server confirms the whole region reached the requested state**, not to the command reply. A recovery that did nothing would be rejected by the probe rather than recorded as fast.

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Rollback, median of 3 | 1,523.200 ms | 1,523.300 ms | +0.0% (within noise) |
| Restore, median | 1,522.200 ms | 1,522.300 ms | +0.0% (within noise) |
| Rollback ms/block | 0.992 ms | 0.992 ms | +0.0% (within noise) |
Blocks per recovery: 1,536

## Queue behaviour under sustained load

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Peak queue depth | 4,735 | 4,397 | -7.1% (within noise) |
| Dropped | 0 | 0 | n/a |
| Spilled | 0 | 0 | n/a |
| Failed batches | 0 | 0 | n/a |
| Replay failures | not reported | 0 | n/a |

## What this comparison does and does not establish

- One runner, one repetition set per phase. Shared CI runners vary between jobs; a change under 10% is labelled noise and is not a finding.
- **SQLite only.** MySQL and MariaDB performance is not measured here. Their functional parity is verified by the database workflows.
- A metric one build does not report is shown as *not reported*. It is never treated as zero, so a missing counter cannot fabricate a delta.
- The workload is WorldEdit-attributed block capture plus timed recoveries. It is not a production server profile.

