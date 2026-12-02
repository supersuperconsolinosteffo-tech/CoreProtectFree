# Performance comparison — Chronicle 1.2.0 vs current

Commit: `7b4959a98bfa0956d7dc6f38105d1d04e8ffff8c`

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
| Rows logged | 30,026 | 30,043 |

## Logging throughput and main-thread impact

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Logged throughput (events/s) | 1,976.200 | 1,977.600 | +0.1% (within noise) |
| Write phase (s) | 15.194 s | 15.192 s | -0.0% (within noise) |
| MSPT during writes, avg | 0.200 ms | 0.250 ms | +25.0% WORSE |
| MSPT during writes, max | 20.800 ms | 60.400 ms | +190.4% WORSE |
| MSPT idle, avg | 0.400 ms | 0.700 ms | +75.0% WORSE |
| MSPT idle, max | 12.100 ms | 11.200 ms | -7.4% (within noise) |
| TPS after the load | not reported | not reported | n/a |
| CPU seconds total | 7.770 s | 7.660 s | -1.4% (within noise) |

## Memory

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Allocation per event | 12,989.600 B | 13,166.000 B | +1.4% (within noise) |
| Capture-thread bytes per event | 12,384.600 B | 12,553.500 B | +1.4% (within noise) |
| Writer-thread bytes per event | 605.000 B | 612.500 B | +1.2% (within noise) |
| RSS before (MB) | 1,677.900 MB | 1,564.400 MB | -6.8% (within noise) |
| RSS after (MB) | 1,735.900 MB | 1,621.600 MB | -6.6% (within noise) |
| Database bytes per row (marginal) | 242.030 B | 248.190 B | +2.5% (within noise) |

## Database write latency

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Batch persist p50 | 1.016 ms | 0.000 ms | -100.0% better |
| Batch persist p95 | 30.409 ms | 25.166 ms | -17.2% better |
| Batch persist p99 | 44.040 ms | 56.623 ms | +28.6% WORSE |
| Batch persist max | 75.000 ms | 70.000 ms | -6.7% (within noise) |
| Batch total p50 | 0.254 ms | 0.336 ms | +32.3% WORSE |
| Batch total p95 | 4.981 ms | 6.160 ms | +23.7% WORSE |
| Batch total p99 | 18.874 ms | 16.515 ms | -12.5% better |
| Batch total max | 25.792 ms | 27.477 ms | +6.5% (within noise) |
| Producer enqueue per event | 0.588 us | 0.701 us | +19.2% WORSE |

## Lookup latency

| Query | 1.2.0 | current | Change |
|---|---|---|---|
| Range scan | 0.928 ms | 0.899 ms | -3.1% (within noise) |
| Time-filtered | 0.873 ms | 1.013 ms | +16.0% WORSE |
| Point lookup | 0.005 ms | 0.005 ms | +0.0% (within noise) |

## Rollback and restore latency

Timed to the moment the **server confirms the whole region reached the requested state**, not to the command reply. A recovery that did nothing would be rejected by the probe rather than recorded as fast.

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Rollback, median of 3 | 1,520.800 ms | 1,519.600 ms | -0.1% (within noise) |
| Restore, median | 1,519.100 ms | 1,519.100 ms | +0.0% (within noise) |
| Rollback ms/block | 0.990 ms | 0.989 ms | -0.1% (within noise) |
Blocks per recovery: 1,536

## Queue behaviour under sustained load

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Peak queue depth | 4,196 | 4,076 | -2.9% (within noise) |
| Dropped | 0 | 0 | n/a |
| Spilled | 0 | 0 | n/a |
| Failed batches | 0 | 0 | n/a |
| Replay failures | not reported | 0 | n/a |

## What this comparison does and does not establish

- One runner, one repetition set per phase. Shared CI runners vary between jobs; a change under 10% is labelled noise and is not a finding.
- **SQLite only.** MySQL and MariaDB performance is not measured here. Their functional parity is verified by the database workflows.
- A metric one build does not report is shown as *not reported*. It is never treated as zero, so a missing counter cannot fabricate a delta.
- The workload is WorldEdit-attributed block capture plus timed recoveries. It is not a production server profile.

