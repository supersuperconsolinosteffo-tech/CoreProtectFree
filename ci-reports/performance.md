# Performance comparison — Chronicle 1.2.0 vs current

Commit: `7229530d9575fd5afdd7e656c40ad5e780f8d975`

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
| Rows logged | 30,016 | 29,987 |

## Logging throughput and main-thread impact

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Logged throughput (events/s) | 1,982.000 | 2,065.500 | +4.2% (within noise) |
| Write phase (s) | 15.144 s | 14.518 s | -4.1% (within noise) |
| MSPT during writes, avg | 0.088 ms | 0.050 ms | -43.2% better |
| MSPT during writes, max | 11.500 ms | 13.700 ms | +19.1% WORSE |
| MSPT idle, avg | 0.200 ms | 0.200 ms | +0.0% (within noise) |
| MSPT idle, max | 11.500 ms | 11.200 ms | -2.6% (within noise) |
| TPS after the load | not reported | not reported | n/a |
| CPU seconds total | 6.870 s | 6.730 s | -2.0% (within noise) |

## Memory

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Allocation per event | 13,147.500 B | 13,040.800 B | -0.8% (within noise) |
| Capture-thread bytes per event | 12,538.300 B | 12,430.700 B | -0.9% (within noise) |
| Writer-thread bytes per event | 609.200 B | 610.000 B | +0.1% (within noise) |
| RSS before (MB) | 1,646.200 MB | 1,576.300 MB | -4.2% (within noise) |
| RSS after (MB) | 1,713.200 MB | 1,625.600 MB | -5.1% (within noise) |
| Database bytes per row (marginal) | 250.470 B | 250.030 B | -0.2% (within noise) |

## Database write latency

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Batch persist p50 | 0.000 ms | 0.000 ms | n/a |
| Batch persist p95 | 27.263 ms | 18.350 ms | -32.7% better |
| Batch persist p99 | 59.769 ms | 48.234 ms | -19.3% better |
| Batch persist max | 64.000 ms | 61.000 ms | -4.7% (within noise) |
| Batch total p50 | 0.270 ms | 0.176 ms | -34.8% better |
| Batch total p95 | 5.374 ms | 4.456 ms | -17.1% better |
| Batch total p99 | 12.321 ms | 15.729 ms | +27.7% WORSE |
| Batch total max | 29.674 ms | 26.111 ms | -12.0% better |
| Producer enqueue per event | 0.721 us | 0.479 us | -33.6% better |

## Lookup latency

| Query | 1.2.0 | current | Change |
|---|---|---|---|
| Range scan | 0.899 ms | 0.882 ms | -1.9% (within noise) |
| Time-filtered | 0.843 ms | 0.819 ms | -2.8% (within noise) |
| Point lookup | 0.005 ms | 0.005 ms | +0.0% (within noise) |

## Rollback and restore latency

Timed to the moment the **server confirms the whole region reached the requested state**, not to the command reply. A recovery that did nothing would be rejected by the probe rather than recorded as fast.

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Rollback, median of 3 | 1,519.900 ms | 1,517.600 ms | -0.2% (within noise) |
| Restore, median | 1,518.500 ms | 1,518.900 ms | +0.0% (within noise) |
| Rollback ms/block | 0.990 ms | 0.988 ms | -0.2% (within noise) |
Blocks per recovery: 1,536

## Queue behaviour under sustained load

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Peak queue depth | 4,214 | 3,625 | -14.0% better |
| Dropped | 0 | 0 | n/a |
| Spilled | 0 | 0 | n/a |
| Failed batches | 0 | 0 | n/a |
| Replay failures | not reported | 0 | n/a |

## What this comparison does and does not establish

- One runner, one repetition set per phase. Shared CI runners vary between jobs; a change under 10% is labelled noise and is not a finding.
- **SQLite only.** MySQL and MariaDB performance is not measured here. Their functional parity is verified by the database workflows.
- A metric one build does not report is shown as *not reported*. It is never treated as zero, so a missing counter cannot fabricate a delta.
- The workload is WorldEdit-attributed block capture plus timed recoveries. It is not a production server profile.

