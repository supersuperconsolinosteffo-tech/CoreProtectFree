# Performance comparison — Chronicle 1.2.0 vs current

Commit: `8cb294b00033eedf409bcdaff3555aaec0385882`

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
| Rows logged | 40,029 | 40,041 |

## Logging throughput and main-thread impact

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Logged throughput (events/s) | 1,894.400 | 1,877.900 | -0.9% (within noise) |
| Write phase (s) | 21.130 s | 21.322 s | +0.9% (within noise) |
| MSPT during writes, avg | 0.337 ms | 0.275 ms | -18.4% better |
| MSPT during writes, max | 56.600 ms | 45.600 ms | -19.4% better |
| MSPT idle, avg | 0.600 ms | 0.600 ms | +0.0% (within noise) |
| MSPT idle, max | 14.400 ms | 45.600 ms | +216.7% WORSE |
| TPS after the load | not reported | not reported | n/a |
| CPU seconds total | 11.440 s | 10.470 s | -8.5% (within noise) |

## Memory

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Allocation per event | 11,142.400 B | 11,103.200 B | -0.4% (within noise) |
| Capture-thread bytes per event | 10,540.800 B | 10,501.700 B | -0.4% (within noise) |
| Writer-thread bytes per event | 601.700 B | 601.500 B | -0.0% (within noise) |
| RSS before (MB) | 1,658.300 MB | 1,552.100 MB | -6.4% (within noise) |
| RSS after (MB) | 1,723.400 MB | 1,589.500 MB | -7.8% (within noise) |
| Database bytes per row (marginal) | 253.230 B | 250.980 B | -0.9% (within noise) |

## Database write latency

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Batch persist p50 | 1.016 ms | 1.016 ms | +0.0% (within noise) |
| Batch persist p95 | 104.858 ms | 66.060 ms | -37.0% better |
| Batch persist p99 | 327.156 ms | 142.606 ms | -56.4% better |
| Batch persist max | 661.000 ms | 252.000 ms | -61.9% better |
| Batch total p50 | 0.287 ms | 0.287 ms | +0.0% (within noise) |
| Batch total p95 | 6.685 ms | 7.340 ms | +9.8% (within noise) |
| Batch total p99 | 77.595 ms | 30.933 ms | -60.1% better |
| Batch total max | 660.309 ms | 251.019 ms | -62.0% better |
| Producer enqueue per event | 0.807 us | 0.766 us | -5.1% (within noise) |

## Lookup latency

| Query | 1.2.0 | current | Change |
|---|---|---|---|
| Range scan | 2.266 ms | 2.165 ms | -4.5% (within noise) |
| Time-filtered | 2.126 ms | 2.043 ms | -3.9% (within noise) |
| Point lookup | 0.007 ms | 0.007 ms | +0.0% (within noise) |

## Rollback and restore latency

Timed to the moment the **server confirms the whole region reached the requested state**, not to the command reply. A recovery that did nothing would be rejected by the probe rather than recorded as fast.

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Rollback, median of 3 | 1,522.300 ms | 1,522.500 ms | +0.0% (within noise) |
| Restore, median | 1,521.300 ms | 1,521.700 ms | +0.0% (within noise) |
| Rollback ms/block | 0.991 ms | 0.991 ms | +0.0% (within noise) |
Blocks per recovery: 1,536

## Queue behaviour under sustained load

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Peak queue depth | 4,304 | 4,554 | +5.8% (within noise) |
| Dropped | 0 | 0 | n/a |
| Spilled | 0 | 0 | n/a |
| Failed batches | 0 | 0 | n/a |
| Replay failures | not reported | 0 | n/a |

## What this comparison does and does not establish

- One runner, one repetition set per phase. Shared CI runners vary between jobs; a change under 10% is labelled noise and is not a finding.
- **SQLite only.** MySQL and MariaDB performance is not measured here. Their functional parity is verified by the database workflows.
- A metric one build does not report is shown as *not reported*. It is never treated as zero, so a missing counter cannot fabricate a delta.
- The workload is WorldEdit-attributed block capture plus timed recoveries. It is not a production server profile.

