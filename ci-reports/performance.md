# Performance comparison — Chronicle 1.2.0 vs current

Commit: `9ff6b1cbb0e312f067c11a86f4ed218570dd56bd`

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
| Rows logged | 30,081 | 30,021 |

## Logging throughput and main-thread impact

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Logged throughput (events/s) | 1,967.700 | 1,976.300 | +0.4% (within noise) |
| Write phase (s) | 15.288 s | 15.191 s | -0.6% (within noise) |
| MSPT during writes, avg | 0.263 ms | 0.175 ms | -33.5% better |
| MSPT during writes, max | 14.000 ms | 11.100 ms | -20.7% better |
| MSPT idle, avg | 0.900 ms | 0.300 ms | -66.7% better |
| MSPT idle, max | 11.700 ms | 10.500 ms | -10.3% better |
| TPS after the load | not reported | not reported | n/a |
| CPU seconds total | 7.560 s | 8.020 s | +6.1% (within noise) |

## Memory

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Allocation per event | 13,110.000 B | 13,166.500 B | +0.4% (within noise) |
| Capture-thread bytes per event | 12,500.800 B | 12,555.900 B | +0.4% (within noise) |
| Writer-thread bytes per event | 609.200 B | 610.500 B | +0.2% (within noise) |
| RSS before (MB) | 1,620.400 MB | 1,587.200 MB | -2.0% (within noise) |
| RSS after (MB) | 1,651.500 MB | 1,611.900 MB | -2.4% (within noise) |
| Database bytes per row (marginal) | 250.610 B | 249.460 B | -0.5% (within noise) |

## Database write latency

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Batch persist p50 | 1.016 ms | 0.000 ms | -100.0% better |
| Batch persist p95 | 40.894 ms | 30.409 ms | -25.6% better |
| Batch persist p99 | 61.866 ms | 55.575 ms | -10.2% better |
| Batch persist max | 78.000 ms | 68.000 ms | -12.8% better |
| Batch total p50 | 0.385 ms | 0.352 ms | -8.6% (within noise) |
| Batch total p95 | 5.636 ms | 5.505 ms | -2.3% (within noise) |
| Batch total p99 | 16.253 ms | 18.350 ms | +12.9% WORSE |
| Batch total max | 28.312 ms | 29.004 ms | +2.4% (within noise) |
| Producer enqueue per event | 0.918 us | 0.834 us | -9.2% (within noise) |

## Lookup latency

| Query | 1.2.0 | current | Change |
|---|---|---|---|
| Range scan | 0.935 ms | 0.977 ms | +4.5% (within noise) |
| Time-filtered | 0.879 ms | 1.196 ms | +36.1% WORSE |
| Point lookup | 0.005 ms | 0.005 ms | +0.0% (within noise) |

## Rollback and restore latency

Timed to the moment the **server confirms the whole region reached the requested state**, not to the command reply. A recovery that did nothing would be rejected by the probe rather than recorded as fast.

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Rollback, median of 3 | 1,522.900 ms | 1,520.000 ms | -0.2% (within noise) |
| Restore, median | 1,520.500 ms | 1,520.800 ms | +0.0% (within noise) |
| Rollback ms/block | 0.992 ms | 0.990 ms | -0.2% (within noise) |
Blocks per recovery: 1,536

## Queue behaviour under sustained load

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Peak queue depth | 4,009 | 4,272 | +6.6% (within noise) |
| Dropped | 0 | 0 | n/a |
| Spilled | 0 | 0 | n/a |
| Failed batches | 0 | 0 | n/a |
| Replay failures | not reported | 0 | n/a |

## What this comparison does and does not establish

- One runner, one repetition set per phase. Shared CI runners vary between jobs; a change under 10% is labelled noise and is not a finding.
- **SQLite only.** MySQL and MariaDB performance is not measured here. Their functional parity is verified by the database workflows.
- A metric one build does not report is shown as *not reported*. It is never treated as zero, so a missing counter cannot fabricate a delta.
- The workload is WorldEdit-attributed block capture plus timed recoveries. It is not a production server profile.

