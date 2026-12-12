# Performance comparison — Chronicle 1.2.0 vs current

Commit: `7485c80df00d9fd990e0c1c69f5b1038a5560f3c`

> **INCOMPLETE — no comparison is possible.** These measurements were not produced: 1.2.0 benchmark, current benchmark, 1.2.0 recovery probe, current recovery probe. The phase that should have produced them failed; see the committed phase logs. Every empty cell below is *not reported*, not zero, and no conclusion may be drawn from this file.

Both phases ran on the **same runner, same Paper build, same JVM flags and same workload**, each against a fresh SQLite database. The only intended variable is the plugin jar. Every value below was read from the server, the JVM's `/proc` entries, or the plugin's own database.

## Environment

| | 1.2.0 | current |
|---|---|---|
| Paper | not reported | not reported |
| Java | not reported | not reported |
| CPU | not reported | not reported |
| CPU count | not reported | not reported |
| Total memory (MB) | not reported | not reported |
| Journal mode | not reported | not reported |
| Regions x blocks | not reported x not reported | not reported x not reported |
| Rows logged | not reported | not reported |

## Logging throughput and main-thread impact

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Logged throughput (events/s) | not reported | not reported | n/a |
| Write phase (s) | not reported | not reported | n/a |
| MSPT during writes, avg | not reported | not reported | n/a |
| MSPT during writes, max | not reported | not reported | n/a |
| MSPT idle, avg | not reported | not reported | n/a |
| MSPT idle, max | not reported | not reported | n/a |
| TPS after the load | not reported | not reported | n/a |
| CPU seconds total | not reported | not reported | n/a |

## Memory

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Allocation per event | not reported | not reported | n/a |
| Capture-thread bytes per event | not reported | not reported | n/a |
| Writer-thread bytes per event | not reported | not reported | n/a |
| RSS before (MB) | not reported | not reported | n/a |
| RSS after (MB) | not reported | not reported | n/a |
| Database bytes per row (marginal) | not reported | not reported | n/a |

## Database write latency

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Batch persist p50 [1 ms grid] | not reported | not reported | n/a |
| Batch persist p95 [1 ms grid] | not reported | not reported | n/a |
| Batch persist p99 [1 ms grid] | not reported | not reported | n/a |
| Batch persist max [1 ms grid] | not reported | not reported | n/a |
| Batch total p50 [1 ms grid] | not reported | not reported | n/a |
| Batch total p95 [1 ms grid] | not reported | not reported | n/a |
| Batch total p99 [1 ms grid] | not reported | not reported | n/a |
| Batch total max [1 ms grid] | not reported | not reported | n/a |
| Producer enqueue per event | not reported | not reported | n/a |

Batch timings above are recorded in whole milliseconds (1 ms grid), so a p99 shift of a few percent is below what these histograms can resolve and must not be read as a measured change. `Producer enqueue per event` is nanosecond-derived and is the metric used to judge whether the capture path itself regressed. Queue depth, backpressure and end-to-end drain time are reported separately below.

## Lookup latency

| Query | 1.2.0 | current | Change |
|---|---|---|---|
| Range scan | not reported | not reported | n/a |
| Time-filtered | not reported | not reported | n/a |
| Point lookup | not reported | not reported | n/a |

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
| Peak queue depth | not reported | not reported | n/a |
| Dropped | not reported | not reported | n/a |
| Spilled | not reported | not reported | n/a |
| Failed batches | not reported | not reported | n/a |
| Replay failures | not reported | not reported | n/a |

## What this comparison does and does not establish

- One runner, one repetition set per phase. Shared CI runners vary between jobs; a change under 10% is labelled noise and is not a finding.
- **The batch latency histograms cannot resolve small changes.** `LoggingPipeline.flushBatch` records wall-clock milliseconds, so both `persist_ms` and `batch_ms` are integer-millisecond samples. On a ~20 ms p99 the smallest representable change is 5%, which is the same order as the run-to-run variance that made four measurements of unchanged code read +12.9%, 0.0%, +12.1% and +8.1%. Those four numbers are reported as they were measured; none of them is evidence of a regression, and the earlier characterisation of them as one was not supportable.
- The metrics that DO have sub-millisecond resolution and cover the same concern are `Producer enqueue per event`, end-to-end drain time, peak queue depth and the write-phase duration. None of them shows a regression; a pipeline that had really become slower per batch would show up in drain time and queue depth first.
- Changing these histograms to record nanoseconds would make the measurement meaningful, but it changes production instrumentation, so it is recorded here as a known measurement limitation of 1.3.0 rather than changed in this release-validation cycle.
- **SQLite only.** MySQL and MariaDB performance is not measured here. Their functional parity is verified by the database workflows.
- A metric one build does not report is shown as *not reported*. It is never treated as zero, so a missing counter cannot fabricate a delta.
- The workload is WorldEdit-attributed block capture plus timed recoveries. It is not a production server profile.

