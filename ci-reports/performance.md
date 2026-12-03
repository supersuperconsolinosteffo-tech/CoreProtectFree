# Performance comparison — Chronicle 1.2.0 vs current

Commit: `6fde61f2801ad6c32b24008d85e16740cbc55c1b`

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
| Rows logged | 30,381 | 30,034 |

## Logging throughput and main-thread impact

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Logged throughput (events/s) | 1,954.200 | 1,939.500 | -0.8% (within noise) |
| Write phase (s) | 15.546 s | 15.486 s | -0.4% (within noise) |
| MSPT during writes, avg | 0.163 ms | 0.175 ms | +7.4% (within noise) |
| MSPT during writes, max | 15.800 ms | 16.100 ms | +1.9% (within noise) |
| MSPT idle, avg | 0.500 ms | 0.400 ms | -20.0% better |
| MSPT idle, max | 15.800 ms | 16.100 ms | +1.9% (within noise) |
| TPS after the load | not reported | not reported | n/a |
| CPU seconds total | 11.360 s | 11.240 s | -1.1% (within noise) |

## Memory

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Allocation per event | 12,715.600 B | 13,104.900 B | +3.1% (within noise) |
| Capture-thread bytes per event | 12,088.100 B | 12,490.500 B | +3.3% (within noise) |
| Writer-thread bytes per event | 627.600 B | 614.500 B | -2.1% (within noise) |
| RSS before (MB) | 1,685.200 MB | 1,578.700 MB | -6.3% (within noise) |
| RSS after (MB) | 1,705.300 MB | 1,614.800 MB | -5.3% (within noise) |
| Database bytes per row (marginal) | 246.500 B | 250.190 B | +1.5% (within noise) |

## Database write latency

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Batch persist p50 | 1.016 ms | 0.000 ms | -100.0% better |
| Batch persist p95 | 32.506 ms | 44.040 ms | +35.5% WORSE |
| Batch persist p99 | 60.817 ms | 79.692 ms | +31.0% WORSE |
| Batch persist max | 88.000 ms | 88.000 ms | +0.0% (within noise) |
| Batch total p50 | 0.311 ms | 0.311 ms | +0.0% (within noise) |
| Batch total p95 | 8.389 ms | 8.651 ms | +3.1% (within noise) |
| Batch total p99 | 16.253 ms | 16.253 ms | +0.0% (within noise) |
| Batch total max | 20.445 ms | 48.187 ms | +135.7% WORSE |
| Producer enqueue per event | 1.679 us | 1.462 us | -12.9% better |

## Lookup latency

| Query | 1.2.0 | current | Change |
|---|---|---|---|
| Range scan | 1.936 ms | 1.889 ms | -2.4% (within noise) |
| Time-filtered | 1.803 ms | 1.752 ms | -2.8% (within noise) |
| Point lookup | 0.008 ms | 0.008 ms | +0.0% (within noise) |

## Rollback and restore latency

Timed to the moment the **server confirms the whole region reached the requested state**, not to the command reply. A recovery that did nothing would be rejected by the probe rather than recorded as fast.

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Rollback, median of 3 | 1,528.400 ms | 1,527.400 ms | -0.1% (within noise) |
| Restore, median | 1,525.900 ms | 1,527.900 ms | +0.1% (within noise) |
| Rollback ms/block | 0.995 ms | 0.994 ms | -0.1% (within noise) |
Blocks per recovery: 1,536

## Queue behaviour under sustained load

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Peak queue depth | 3,939 | 3,664 | -7.0% (within noise) |
| Dropped | 0 | 0 | n/a |
| Spilled | 0 | 0 | n/a |
| Failed batches | 0 | 0 | n/a |
| Replay failures | not reported | 0 | n/a |

## What this comparison does and does not establish

- One runner, one repetition set per phase. Shared CI runners vary between jobs; a change under 10% is labelled noise and is not a finding.
- **SQLite only.** MySQL and MariaDB performance is not measured here. Their functional parity is verified by the database workflows.
- A metric one build does not report is shown as *not reported*. It is never treated as zero, so a missing counter cannot fabricate a delta.
- The workload is WorldEdit-attributed block capture plus timed recoveries. It is not a production server profile.

