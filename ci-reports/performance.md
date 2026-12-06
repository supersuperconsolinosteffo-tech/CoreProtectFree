# Performance comparison — Chronicle 1.2.0 vs current

Commit: `7de0addb98b7bb654819bc89ff3a25257d3c89c0`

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
| Rows logged | 40,185 | 40,004 |

## Logging throughput and main-thread impact

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Logged throughput (events/s) | 1,878.800 | 1,915.100 | +1.9% (within noise) |
| Write phase (s) | 21.389 s | 20.889 s | -2.3% (within noise) |
| MSPT during writes, avg | 0.312 ms | 0.175 ms | -43.9% better |
| MSPT during writes, max | 36.800 ms | 12.300 ms | -66.6% better |
| MSPT idle, avg | 0.900 ms | 0.300 ms | -66.7% better |
| MSPT idle, max | 12.200 ms | 10.400 ms | -14.8% better |
| TPS after the load | not reported | not reported | n/a |
| CPU seconds total | 9.210 s | 9.940 s | +7.9% (within noise) |

## Memory

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Allocation per event | 11,138.700 B | 11,073.400 B | -0.6% (within noise) |
| Capture-thread bytes per event | 10,525.600 B | 10,468.600 B | -0.5% (within noise) |
| Writer-thread bytes per event | 613.100 B | 604.800 B | -1.4% (within noise) |
| RSS before (MB) | 1,671.100 MB | 1,563.000 MB | -6.5% (within noise) |
| RSS after (MB) | 1,726.300 MB | 1,650.400 MB | -4.4% (within noise) |
| Database bytes per row (marginal) | 251.210 B | 248.540 B | -1.1% (within noise) |

## Database write latency

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Batch persist p50 | 1.016 ms | 0.000 ms | -100.0% better |
| Batch persist p95 | 26.214 ms | 31.457 ms | +20.0% WORSE |
| Batch persist p99 | 61.866 ms | 59.769 ms | -3.4% (within noise) |
| Batch persist max | 80.000 ms | 77.000 ms | -3.8% (within noise) |
| Batch total p50 | 0.360 ms | 0.279 ms | -22.5% better |
| Batch total p95 | 4.850 ms | 6.029 ms | +24.3% WORSE |
| Batch total p99 | 19.399 ms | 20.972 ms | +8.1% (within noise) |
| Batch total max | 42.244 ms | 29.026 ms | -31.3% better |
| Producer enqueue per event | 0.647 us | 0.872 us | +34.8% WORSE |

## Lookup latency

| Query | 1.2.0 | current | Change |
|---|---|---|---|
| Range scan | 1.275 ms | 1.354 ms | +6.2% (within noise) |
| Time-filtered | 1.173 ms | 1.220 ms | +4.0% (within noise) |
| Point lookup | 0.005 ms | 0.005 ms | +0.0% (within noise) |

## Rollback and restore latency

Timed to the moment the **server confirms the whole region reached the requested state**, not to the command reply. A recovery that did nothing would be rejected by the probe rather than recorded as fast.

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Rollback, median of 3 | 1,521.500 ms | 1,520.100 ms | -0.1% (within noise) |
| Restore, median | 1,520.900 ms | 1,520.100 ms | -0.1% (within noise) |
| Rollback ms/block | 0.991 ms | 0.990 ms | -0.1% (within noise) |
Blocks per recovery: 1,536

## Queue behaviour under sustained load

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Peak queue depth | 4,300 | 4,037 | -6.1% (within noise) |
| Dropped | 0 | 0 | n/a |
| Spilled | 0 | 0 | n/a |
| Failed batches | 0 | 0 | n/a |
| Replay failures | not reported | 0 | n/a |

## What this comparison does and does not establish

- One runner, one repetition set per phase. Shared CI runners vary between jobs; a change under 10% is labelled noise and is not a finding.
- **SQLite only.** MySQL and MariaDB performance is not measured here. Their functional parity is verified by the database workflows.
- A metric one build does not report is shown as *not reported*. It is never treated as zero, so a missing counter cannot fabricate a delta.
- The workload is WorldEdit-attributed block capture plus timed recoveries. It is not a production server profile.

