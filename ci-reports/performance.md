# Performance comparison — Chronicle 1.2.0 vs current

Commit: `2db1dd3b4bbce0850a0b126c8f7d3da8024a72a4`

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
| Rows logged | 40,191 | 40,074 |

## Logging throughput and main-thread impact

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Logged throughput (events/s) | 1,813.700 | 1,794.200 | -1.1% (within noise) |
| Write phase (s) | 22.159 s | 22.336 s | +0.8% (within noise) |
| MSPT during writes, avg | 0.300 ms | 0.350 ms | +16.7% WORSE |
| MSPT during writes, max | 18.700 ms | 13.900 ms | -25.7% better |
| MSPT idle, avg | 0.700 ms | 0.800 ms | +14.3% WORSE |
| MSPT idle, max | 17.800 ms | 13.900 ms | -21.9% better |
| TPS after the load | not reported | not reported | n/a |
| CPU seconds total | 13.790 s | 14.440 s | +4.7% (within noise) |

## Memory

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Allocation per event | 11,125.300 B | 11,180.800 B | +0.5% (within noise) |
| Capture-thread bytes per event | 10,515.200 B | 10,568.200 B | +0.5% (within noise) |
| Writer-thread bytes per event | 610.100 B | 612.600 B | +0.4% (within noise) |
| RSS before (MB) | 1,567.300 MB | 1,578.200 MB | +0.7% (within noise) |
| RSS after (MB) | 1,630.500 MB | 1,627.200 MB | -0.2% (within noise) |
| Database bytes per row (marginal) | 249.540 B | 251.190 B | +0.7% (within noise) |

## Database write latency

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Batch persist p50 | 1.016 ms | 1.016 ms | +0.0% (within noise) |
| Batch persist p95 | 42.992 ms | 44.040 ms | +2.4% (within noise) |
| Batch persist p99 | 79.692 ms | 98.566 ms | +23.7% WORSE |
| Batch persist max | 119.000 ms | 114.000 ms | -4.2% (within noise) |
| Batch total p50 | 0.385 ms | 0.385 ms | +0.0% (within noise) |
| Batch total p95 | 9.175 ms | 9.175 ms | +0.0% (within noise) |
| Batch total p99 | 17.302 ms | 19.399 ms | +12.1% WORSE |
| Batch total max | 46.767 ms | 65.835 ms | +40.8% WORSE |
| Producer enqueue per event | 1.209 us | 1.419 us | +17.4% WORSE |

## Lookup latency

| Query | 1.2.0 | current | Change |
|---|---|---|---|
| Range scan | 2.997 ms | 3.270 ms | +9.1% (within noise) |
| Time-filtered | 3.007 ms | 2.867 ms | -4.7% (within noise) |
| Point lookup | 0.011 ms | 0.008 ms | -27.3% better |

## Rollback and restore latency

Timed to the moment the **server confirms the whole region reached the requested state**, not to the command reply. A recovery that did nothing would be rejected by the probe rather than recorded as fast.

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Rollback, median of 3 | 1,526.600 ms | 1,528.100 ms | +0.1% (within noise) |
| Restore, median | 1,527.300 ms | 1,527.500 ms | +0.0% (within noise) |
| Rollback ms/block | 0.994 ms | 0.995 ms | +0.1% (within noise) |
Blocks per recovery: 1,536

## Queue behaviour under sustained load

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Peak queue depth | 4,206 | 3,652 | -13.2% better |
| Dropped | 0 | 0 | n/a |
| Spilled | 0 | 0 | n/a |
| Failed batches | 0 | 0 | n/a |
| Replay failures | not reported | 0 | n/a |

## What this comparison does and does not establish

- One runner, one repetition set per phase. Shared CI runners vary between jobs; a change under 10% is labelled noise and is not a finding.
- **SQLite only.** MySQL and MariaDB performance is not measured here. Their functional parity is verified by the database workflows.
- A metric one build does not report is shown as *not reported*. It is never treated as zero, so a missing counter cannot fabricate a delta.
- The workload is WorldEdit-attributed block capture plus timed recoveries. It is not a production server profile.

