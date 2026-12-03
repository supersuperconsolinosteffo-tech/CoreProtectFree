# Performance comparison — Chronicle 1.2.0 vs current

Commit: `d3f407f6b0f65d0fcdf3530d59c6f13e4f5e6d0f`

Both phases ran on the **same runner, same Paper build, same JVM flags and same workload**, each against a fresh SQLite database. The only intended variable is the plugin jar. Every value below was read from the server, the JVM's `/proc` entries, or the plugin's own database.

## Environment

| | 1.2.0 | current |
|---|---|---|
| Paper | Checking version, please wait... | Checking version, please wait... |
| Java | ['openjdk version "21.0.13.1" 2026-11-17 LTS'] | ['openjdk version "21.0.13.1" 2026-11-17 LTS'] |
| CPU | INTEL(R) XEON(R) PLATINUM 8573C | INTEL(R) XEON(R) PLATINUM 8573C |
| CPU count | 4 | 4 |
| Total memory (MB) | 15,982 | 15,982 |
| Journal mode | wal | wal |
| Regions x blocks | 8 x 4,800 | 8 x 4,800 |
| Rows logged | 29,997 | 30,120 |

## Logging throughput and main-thread impact

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Logged throughput (events/s) | 1,949.200 | 1,952.500 | +0.2% (within noise) |
| Write phase (s) | 15.390 s | 15.427 s | +0.2% (within noise) |
| MSPT during writes, avg | 0.250 ms | 0.212 ms | -15.2% better |
| MSPT during writes, max | 16.900 ms | 15.100 ms | -10.7% better |
| MSPT idle, avg | 0.900 ms | 0.600 ms | -33.3% better |
| MSPT idle, max | 16.900 ms | 15.100 ms | -10.7% better |
| TPS after the load | not reported | not reported | n/a |
| CPU seconds total | 9.670 s | 11.340 s | +17.3% WORSE |

## Memory

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Allocation per event | 13,097.200 B | 13,062.600 B | -0.3% (within noise) |
| Capture-thread bytes per event | 12,480.700 B | 12,451.400 B | -0.2% (within noise) |
| Writer-thread bytes per event | 616.600 B | 611.200 B | -0.9% (within noise) |
| RSS before (MB) | 1,589.100 MB | 1,573.600 MB | -1.0% (within noise) |
| RSS after (MB) | 1,644.500 MB | 1,608.200 MB | -2.2% (within noise) |
| Database bytes per row (marginal) | 248.430 B | 247.550 B | -0.4% (within noise) |

## Database write latency

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Batch persist p50 | 1.016 ms | 1.016 ms | +0.0% (within noise) |
| Batch persist p95 | 31.457 ms | 62.915 ms | +100.0% WORSE |
| Batch persist p99 | 77.595 ms | 98.566 ms | +27.0% WORSE |
| Batch persist max | 95.000 ms | 107.000 ms | +12.6% WORSE |
| Batch total p50 | 0.360 ms | 0.352 ms | -2.2% (within noise) |
| Batch total p95 | 7.602 ms | 11.272 ms | +48.3% WORSE |
| Batch total p99 | 25.690 ms | 27.263 ms | +6.1% (within noise) |
| Batch total max | 38.007 ms | 38.072 ms | +0.2% (within noise) |
| Producer enqueue per event | 1.361 us | 1.277 us | -6.2% (within noise) |

## Lookup latency

| Query | 1.2.0 | current | Change |
|---|---|---|---|
| Range scan | 1.565 ms | 1.559 ms | -0.4% (within noise) |
| Time-filtered | 1.466 ms | 1.582 ms | +7.9% (within noise) |
| Point lookup | 0.006 ms | 0.006 ms | +0.0% (within noise) |

## Rollback and restore latency

Timed to the moment the **server confirms the whole region reached the requested state**, not to the command reply. A recovery that did nothing would be rejected by the probe rather than recorded as fast.

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Rollback, median of 3 | 1,529.100 ms | 1,528.800 ms | -0.0% (within noise) |
| Restore, median | 1,526.100 ms | 1,525.600 ms | -0.0% (within noise) |
| Rollback ms/block | 0.996 ms | 0.995 ms | -0.0% (within noise) |
Blocks per recovery: 1,536

## Queue behaviour under sustained load

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Peak queue depth | 3,428 | 4,481 | +30.7% WORSE |
| Dropped | 0 | 0 | n/a |
| Spilled | 0 | 0 | n/a |
| Failed batches | 0 | 0 | n/a |
| Replay failures | not reported | 0 | n/a |

## What this comparison does and does not establish

- One runner, one repetition set per phase. Shared CI runners vary between jobs; a change under 10% is labelled noise and is not a finding.
- **SQLite only.** MySQL and MariaDB performance is not measured here. Their functional parity is verified by the database workflows.
- A metric one build does not report is shown as *not reported*. It is never treated as zero, so a missing counter cannot fabricate a delta.
- The workload is WorldEdit-attributed block capture plus timed recoveries. It is not a production server profile.

