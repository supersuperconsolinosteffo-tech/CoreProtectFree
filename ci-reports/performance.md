# Performance comparison — Chronicle 1.2.0 vs current

Commit: `f7436b02f81e8c1f1c290683da967173fa791756`

> **INCOMPLETE — no comparison is possible.** These measurements were not produced: current benchmark, 1.2.0 recovery probe, current recovery probe. The phase that should have produced them failed; see the committed phase logs. Every empty cell below is *not reported*, not zero, and no conclusion may be drawn from this file.

Both phases ran on the **same runner, same Paper build, same JVM flags and same workload**, each against a fresh SQLite database. The only intended variable is the plugin jar. Every value below was read from the server, the JVM's `/proc` entries, or the plugin's own database.

## Environment

| | 1.2.0 | current |
|---|---|---|
| Paper | Checking version, please wait... | not reported |
| Java | ['openjdk version "21.0.13.1" 2026-11-17 LTS'] | not reported |
| CPU | AMD EPYC 9V74 80-Core Processor | not reported |
| CPU count | 4 | not reported |
| Total memory (MB) | 15,983 | not reported |
| Journal mode | wal | not reported |
| Regions x blocks | 8 x 4,800 | not reported x not reported |
| Rows logged | 30,062 | not reported |

> **Warning:** the two phases report different environments. The comparison is not equivalent and the deltas below must not be read as plugin changes.

## Logging throughput and main-thread impact

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Logged throughput (events/s) | 1,975.100 | not reported | n/a |
| Write phase (s) | 15.221 s | not reported | n/a |
| MSPT during writes, avg | 0.275 ms | not reported | n/a |
| MSPT during writes, max | 16.900 ms | not reported | n/a |
| MSPT idle, avg | 0.700 ms | not reported | n/a |
| MSPT idle, max | 11.300 ms | not reported | n/a |
| TPS after the load | not reported | not reported | n/a |
| CPU seconds total | 8.780 s | not reported | n/a |

## Memory

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Allocation per event | 13,108.900 B | not reported | n/a |
| Capture-thread bytes per event | 12,501.200 B | not reported | n/a |
| Writer-thread bytes per event | 607.700 B | not reported | n/a |
| RSS before (MB) | 1,613.600 MB | not reported | n/a |
| RSS after (MB) | 1,659.700 MB | not reported | n/a |
| Database bytes per row (marginal) | 254.060 B | not reported | n/a |

## Database write latency

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Batch persist p50 | 1.016 ms | not reported | n/a |
| Batch persist p95 | 32.506 ms | not reported | n/a |
| Batch persist p99 | 75.497 ms | not reported | n/a |
| Batch persist max | 97.000 ms | not reported | n/a |
| Batch total p50 | 0.287 ms | not reported | n/a |
| Batch total p95 | 6.816 ms | not reported | n/a |
| Batch total p99 | 19.399 ms | not reported | n/a |
| Batch total max | 30.938 ms | not reported | n/a |
| Producer enqueue per event | 0.978 us | not reported | n/a |

## Lookup latency

| Query | 1.2.0 | current | Change |
|---|---|---|---|
| Range scan | 1.651 ms | not reported | n/a |
| Time-filtered | 1.575 ms | not reported | n/a |
| Point lookup | 0.010 ms | not reported | n/a |

## Rollback and restore latency

Timed to the moment the **server confirms the whole region reached the requested state**, not to the command reply. A recovery that did nothing would be rejected by the probe rather than recorded as fast.

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Rollback, median of ? | not reported | not reported | n/a |
| Restore, median | not reported | not reported | n/a |
| Rollback ms/block | not reported | not reported | n/a |
Blocks per recovery: not reported

## Queue behaviour under sustained load

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Peak queue depth | 4,031 | not reported | n/a |
| Dropped | 0 | not reported | n/a |
| Spilled | 0 | not reported | n/a |
| Failed batches | 0 | not reported | n/a |
| Replay failures | not reported | not reported | n/a |

## What this comparison does and does not establish

- One runner, one repetition set per phase. Shared CI runners vary between jobs; a change under 10% is labelled noise and is not a finding.
- **SQLite only.** MySQL and MariaDB performance is not measured here. Their functional parity is verified by the database workflows.
- A metric one build does not report is shown as *not reported*. It is never treated as zero, so a missing counter cannot fabricate a delta.
- The workload is WorldEdit-attributed block capture plus timed recoveries. It is not a production server profile.

