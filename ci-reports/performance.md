# Performance comparison — Chronicle 1.2.0 vs current

Commit: `89288072f059d99c0125a165bb197934b2f4f5c9`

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
| Rows logged | 30,111 | 30,112 |

## Logging throughput and main-thread impact

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Logged throughput (events/s) | 1,935.900 | 1,940.800 | +0.3% (within noise) |
| Write phase (s) | 15.554 s | 15.515 s | -0.3% (within noise) |
| MSPT during writes, avg | 0.338 ms | 0.387 ms | +14.5% WORSE |
| MSPT during writes, max | 31.100 ms | 15.700 ms | -49.5% better |
| MSPT idle, avg | 0.700 ms | 0.700 ms | +0.0% (within noise) |
| MSPT idle, max | 14.200 ms | 15.700 ms | +10.6% WORSE |
| TPS after the load | not reported | not reported | n/a |
| CPU seconds total | 12.420 s | 11.210 s | -9.7% (within noise) |

## Memory

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Allocation per event | 13,178.600 B | 13,080.400 B | -0.7% (within noise) |
| Capture-thread bytes per event | 12,557.600 B | 12,458.200 B | -0.8% (within noise) |
| Writer-thread bytes per event | 621.100 B | 622.200 B | +0.2% (within noise) |
| RSS before (MB) | 1,605.300 MB | 1,567.500 MB | -2.4% (within noise) |
| RSS after (MB) | 1,647.400 MB | 1,625.300 MB | -1.3% (within noise) |
| Database bytes per row (marginal) | 247.490 B | 244.750 B | -1.1% (within noise) |

## Database write latency

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Batch persist p50 | 0.000 ms | 1.016 ms | n/a |
| Batch persist p95 | 35.652 ms | 39.846 ms | +11.8% WORSE |
| Batch persist p99 | 81.789 ms | 69.206 ms | -15.4% better |
| Batch persist max | 107.000 ms | 84.000 ms | -21.5% better |
| Batch total p50 | 0.369 ms | 0.377 ms | +2.2% (within noise) |
| Batch total p95 | 9.175 ms | 8.913 ms | -2.9% (within noise) |
| Batch total p99 | 17.302 ms | 14.942 ms | -13.6% better |
| Batch total max | 23.385 ms | 23.101 ms | -1.2% (within noise) |
| Producer enqueue per event | 1.476 us | 1.447 us | -2.0% (within noise) |

## Lookup latency

| Query | 1.2.0 | current | Change |
|---|---|---|---|
| Range scan | 2.159 ms | 2.177 ms | +0.8% (within noise) |
| Time-filtered | 1.887 ms | 2.033 ms | +7.7% (within noise) |
| Point lookup | 0.008 ms | 0.008 ms | +0.0% (within noise) |

## Rollback and restore latency

Timed to the moment the **server confirms the whole region reached the requested state**, not to the command reply. A recovery that did nothing would be rejected by the probe rather than recorded as fast.

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Rollback, median of 3 | 1,529.100 ms | 1,527.600 ms | -0.1% (within noise) |
| Restore, median | 1,525.400 ms | 1,527.000 ms | +0.1% (within noise) |
| Rollback ms/block | 0.996 ms | 0.995 ms | -0.1% (within noise) |
Blocks per recovery: 1,536

## Queue behaviour under sustained load

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Peak queue depth | 4,164 | 4,094 | -1.7% (within noise) |
| Dropped | 0 | 0 | n/a |
| Spilled | 0 | 0 | n/a |
| Failed batches | 0 | 0 | n/a |
| Replay failures | not reported | 0 | n/a |

## What this comparison does and does not establish

- One runner, one repetition set per phase. Shared CI runners vary between jobs; a change under 10% is labelled noise and is not a finding.
- **SQLite only.** MySQL and MariaDB performance is not measured here. Their functional parity is verified by the database workflows.
- A metric one build does not report is shown as *not reported*. It is never treated as zero, so a missing counter cannot fabricate a delta.
- The workload is WorldEdit-attributed block capture plus timed recoveries. It is not a production server profile.

