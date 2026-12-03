# Performance comparison — Chronicle 1.2.0 vs current

Commit: `acfe28cb96f3d25a2f803f232b8fff257a322609`

> **INCOMPLETE — no comparison is possible.** These measurements were not produced: current recovery probe. The phase that should have produced them failed; see the committed phase logs. Every empty cell below is *not reported*, not zero, and no conclusion may be drawn from this file.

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
| Rows logged | 30,122 | 30,392 |

## Logging throughput and main-thread impact

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Logged throughput (events/s) | 1,936.300 | 1,954.300 | +0.9% (within noise) |
| Write phase (s) | 15.557 s | 15.551 s | -0.0% (within noise) |
| MSPT during writes, avg | 0.225 ms | 0.550 ms | +144.4% WORSE |
| MSPT during writes, max | 38.200 ms | 176.000 ms | +360.7% WORSE |
| MSPT idle, avg | 0.600 ms | 0.900 ms | +50.0% WORSE |
| MSPT idle, max | 38.200 ms | 20.300 ms | -46.9% better |
| TPS after the load | not reported | not reported | n/a |
| CPU seconds total | 12.430 s | 12.360 s | -0.6% (within noise) |

## Memory

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Allocation per event | 13,260.200 B | 12,815.300 B | -3.4% (within noise) |
| Capture-thread bytes per event | 12,636.600 B | 12,188.400 B | -3.5% (within noise) |
| Writer-thread bytes per event | 623.600 B | 626.900 B | +0.5% (within noise) |
| RSS before (MB) | 1,649.900 MB | 1,564.600 MB | -5.2% (within noise) |
| RSS after (MB) | 1,681.600 MB | 1,592.000 MB | -5.3% (within noise) |
| Database bytes per row (marginal) | 247.680 B | 252.650 B | +2.0% (within noise) |

## Database write latency

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Batch persist p50 | 1.016 ms | 1.016 ms | +0.0% (within noise) |
| Batch persist p95 | 38.797 ms | 29.360 ms | -24.3% better |
| Batch persist p99 | 81.789 ms | 55.575 ms | -32.1% better |
| Batch persist max | 89.000 ms | 95.000 ms | +6.7% (within noise) |
| Batch total p50 | 0.377 ms | 0.369 ms | -2.1% (within noise) |
| Batch total p95 | 8.913 ms | 8.913 ms | +0.0% (within noise) |
| Batch total p99 | 17.826 ms | 17.302 ms | -2.9% (within noise) |
| Batch total max | 46.184 ms | 27.837 ms | -39.7% better |
| Producer enqueue per event | 1.565 us | 1.464 us | -6.5% (within noise) |

## Lookup latency

| Query | 1.2.0 | current | Change |
|---|---|---|---|
| Range scan | 1.975 ms | 2.009 ms | +1.7% (within noise) |
| Time-filtered | 1.813 ms | 1.825 ms | +0.7% (within noise) |
| Point lookup | 0.008 ms | 0.008 ms | +0.0% (within noise) |

## Rollback and restore latency

Timed to the moment the **server confirms the whole region reached the requested state**, not to the command reply. A recovery that did nothing would be rejected by the probe rather than recorded as fast.

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Rollback, median of 3 | 1,528.700 ms | not reported | n/a |
| Restore, median | 1,526.700 ms | not reported | n/a |
| Rollback ms/block | 0.995 ms | not reported | n/a |
Blocks per recovery: 1,536

## Queue behaviour under sustained load

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Peak queue depth | 3,887 | 3,821 | -1.7% (within noise) |
| Dropped | 0 | 0 | n/a |
| Spilled | 0 | 0 | n/a |
| Failed batches | 0 | 0 | n/a |
| Replay failures | not reported | 0 | n/a |

## What this comparison does and does not establish

- One runner, one repetition set per phase. Shared CI runners vary between jobs; a change under 10% is labelled noise and is not a finding.
- **SQLite only.** MySQL and MariaDB performance is not measured here. Their functional parity is verified by the database workflows.
- A metric one build does not report is shown as *not reported*. It is never treated as zero, so a missing counter cannot fabricate a delta.
- The workload is WorldEdit-attributed block capture plus timed recoveries. It is not a production server profile.

