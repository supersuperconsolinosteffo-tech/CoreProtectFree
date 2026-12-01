# Chronicle 1.1.0 — performance results

Cycle 2. Every number here was measured, not reasoned about. Raw machine-readable
output is in `raw/`; the workload and environment are in `../METHODOLOGY.md` and
`BASELINE.md`.

## Headline

| Metric (median of 3) | 1.0.1 | 1.1.0 | Change |
|---|---|---|---|
| Bytes allocated / event | 5,015.15 | 3,542.46 | **−29.4%** |
| — capture thread | 4,247.83 | 3,008.36 | **−29.2%** |
| — writer thread | 767.32 | 534.10 | **−30.4%** |
| Marginal disk bytes / row | 354.17 | 254.64 | **−28.1%** |
| Whole-process CPU ms / 1000 events | 67.63 | 64.52 | **−4.6%** |
| Throughput events/s | 9,565.40 | 9,614.90 | **+0.5%** |
| **Producer cost / event (seal + enqueue)** | **1.811 µs** | **0.494 µs** | **−72.7%** |
| Event table bytes (~463k rows) | 92,729,344 | 44,085,248 | **−52.5%** |
| Actor lookup, newest 200 | 612.082 ms | 0.486 ms | **1,259× faster** |

### What is NOT claimed

**Whole-process CPU did not improve measurably.** The −4.6% median is inside the
run-to-run spread (1.0.1: 58.83–126.64 ms/1000; 1.1.0: 61.28–115.65). Throughput is
likewise unchanged (+0.5%, noise). At this workload the process is dominated by
WorldEdit applying 153,600 blocks and Paper's own block, lighting and chunk work —
the baseline JFR profile found Chronicle frames in only **4.21%** of execution samples.

The CPU claim that *is* supported is the producer-side one: the work Chronicle performs
on the server thread per captured event fell **72.7%**, measured by a timer around
`seal()` + `offer()`. That is the part that competes with the tick loop.

**No claim is made that Chronicle is faster than CoreProtect.** See the comparison below.

## Measurement method

Three builds, identical conditions, fresh database each time, 3 repetitions:

| Build | sha256 | Contents |
|---|---|---|
| 1.0.1 pristine | `bdd3a158bacc…` | Rebuilt from `checkpoint-baseline`, **byte-identical** to the released offline build |
| 1.0.1 instrumented | `42b6f93b6e99…` | 1.0.1 + measurement only (`tools/instrument-baseline.py`) |
| Optimised, schema v4 (**the build actually benchmarked**) | `9f2dbdc9460f…` | All cycle-2 optimisations + the same measurement |
| Released 1.1.0 (**the build actually verified**) | `7f7a4e7b006c…` | The above, version bumped to 1.1.0, plus one help line |

The instrumented baseline is essential: comparing an optimised build against an
uninstrumented one would conflate the cost of measuring with the cost of the code.

### Which jar produced which numbers — stated plainly

The benchmark repetitions were run **before** the version bump, on
`9f2dbdc9460f3fc070ff1a7f321344c8e0813661d061753cc88ca990af1177d1`, a jar still named
`Chronicle-1.0.1.jar` because its `plugin.yml` said 1.0.1. Its *code* is the v4 code
that shipped as 1.1.0. The 38-test integration suite and all three offline verifiers
were run on the released jar
`7f7a4e7b006c0834aaae10b454699c197eee3ea2d32233933502f1a29062a593`.

Rather than assert those are "the same", the two jars were compared entry by entry.
Both contain **254 entries**, neither has an entry the other lacks, and **247 are
byte-identical**. The 7 that differ, and exactly why:

| Entry | Difference |
|---|---|
| `plugin.yml` | version string 1.0.1 → 1.1.0 |
| `lang/en_US.yml`, `lang/it_IT.yml` | one new `help.perf` line |
| `ChronicleCommand.class` | +22 B; the only added constant-pool entry is the string `help.perf` (one more element in the help array) |
| `EventStore.class` | +270 B; adds `advanceSequencePast` (`AtomicLong.accumulateAndGet`) |
| `LoggingPipeline.class` | +284 B; `flush`/`getFD`/`sync` in `appendSpill`, and the `advanceSequencePast` call in `replaySpill` |
| `EventStore$ActivityKey.class` | **same size, 7 bytes differ, all inside `LineNumberTable`** (line 290 → 305, shifted by the javadoc added above it). Bytecode identical. |

The two storage classes differ because of the **stage-5 failure-path fixes**
([STAGE5-FAILURE-INJECTION.md](STAGE5-FAILURE-INJECTION.md)), which were made after the
benchmark repetitions ran. They are not on the measured path:

- `appendSpill` is called only from `spillLoop`, i.e. only after a batch has already
  failed three times or the queue has overflowed;
- `advanceSequencePast` has exactly one call site, inside `replaySpill`;
- `replaySpill` has exactly one call site, `ChroniclePlugin.onEnable`, and returns
  immediately when no spill file exists.

In a healthy run — which is what the benchmark measures, with `dropped = spilled = 0`
across all 462,691 events — none of those three methods executes. The capture, encode
and batch-write path that produced the numbers above is byte-identical between the two
jars. This is a call-site argument, not a re-measurement: **the published figures belong
to `9f2dbdc9460f…`**, and the released jar adds only failure-path code to it.

- **Allocation** is the JVM's exact per-thread counter
  (`com.sun.management.ThreadMXBean.getThreadAllocatedBytes`), not JFR's sampled and
  weighted allocation events.
- **Latency percentiles** come from a preallocated lock-free histogram on the write path.
- **Disk** is marginal bytes written by the run divided by rows written by the run, WAL
  included. The 1.0.1 harness divided a *cumulative* file size by total rows, which
  produced nonsense (343 MB per million events); that bug is fixed.
- **Query latency** is measured on archived copies with the server **stopped**, 21
  repetitions, after a WAL checkpoint. Measuring while the JVM runs on a 2-vCPU host
  produced a spurious 2× "regression" that disappeared when re-measured idle.

### Caveat on the capture-thread allocation figure

`capture_bytes` counts everything the **server thread** allocates, which includes
WorldEdit's and Paper's own work, not only Chronicle's. The absolute value is therefore
"server-thread bytes per logged event". The *difference* between builds is attributable
to Chronicle because the workload and the other plugins are identical. The writer-thread
figure is Chronicle-only.

## Per-repetition spread

| Metric | rep 1 | rep 2 | rep 3 |
|---|---|---|---|
| alloc B/event — 1.0.1 | 6,301.2 | 5,015.2 | 5,000.5 |
| alloc B/event — 1.1.0 | 4,918.5 | 3,542.5 | 3,521.3 |
| producer µs/event — 1.0.1 | 2.460 | 1.811 | 1.542 |
| producer µs/event — 1.1.0 | 1.520 | 0.494 | 0.351 |
| disk B/row — 1.0.1 | 354.17 | 357.03 | 353.56 |
| disk B/row — 1.1.0 | 251.24 | 254.64 | 255.51 |

Allocation drops from rep 1 to rep 2 as the JIT warms, then is **flat** (5,015 → 5,001
and 3,543 → 3,521). The reduction holds at every repetition (−22%, −29%, −30%). Rep 1 is
a JIT outlier in both builds and the median is reported.

> **These are corrected values.** An earlier version of this table showed allocation
> falling steadily to 1,664 and 1,172 B/event. That fall was an artefact: `perf reset`
> cleared the allocation numerator but not the cumulative `written` denominator, so
> reps 2 and 3 were understated by exactly 2× and 3×. The flat rep-2/rep-3 values above
> are what a warmed JVM actually does. See
> [METRIC-CORRECTION.md](METRIC-CORRECTION.md).

## Storage breakdown (~463k rows)

| Object | 1.0.1 | 1.1.0 |
|---|---|---|
| `chr_event` table | 92,729,344 | 44,085,248 |
| All event indexes | 68,341,760 | 69,664,768 |
| File total | 161,136,640 | 113,815,552 |
| Index share | 42.4% | 61.2% |

The table halved; indexes grew slightly because v4 adds `(actor, seq)` while making
`ix_event_op` partial. Against a **VACUUM-only control** the v4 index change costs
1,368,064 bytes (+1.30%) — it is a read-path optimisation that is roughly disk-neutral,
not a disk saving. The disk win comes from the payload encoding.

## Query latency — no regression

Server stopped, 21 reps, all queries returning real rows (154k for the scans):

| Query | 1.0.1 | 1.1.0 | Change |
|---|---|---|---|
| range_scan | 9.854 ms | 9.769 ms | −0.9% |
| time_filtered | 9.293 ms | 9.290 ms | −0.0% |
| point_lookup | 0.008 ms | 0.007 ms | −1.9% |

Read-path improvement from v4, measured on a copy of a real 462,974-row database:

| Shape | v3 | v4 |
|---|---|---|
| Actor, newest 200, no time filter | 612.082 ms | **0.486 ms** |
| Actor, narrow **old** time window | 0.010 ms | 0.010 ms (unchanged) |
| Actor count in an old window | 0.004 ms | 0.004 ms (unchanged) |
| World, old window | 50.362 ms | 43.957 ms |
| Box selection | 16.166 ms | 9.222 ms |
| Radius | 10.994 ms | 9.548 ms |

## Queue and write latency

New in 1.1.0 — 1.0.1 exposed only `lastBatchMs`, so there is no historical percentile to
compare against. Values below are from the instrumented 1.0.1 build vs 1.1.0, rep 3.

| Metric | 1.0.1 instrumented | 1.1.0 |
|---|---|---|
| Peak queue depth | 17,664 | 18,200 |
| Batches | 577 | 503 |
| Batch commit p50 / p95 / p99 / max (ms) | 5.898 / 20.447 / 28.836 / 61.710 | 7.340 / 24.642 / 31.457 / 40.977 |
| Capture→commit p50 / p95 / p99 / max (ms) | 29.36 / 352.32 / 419.43 / 447 | 92.28 / 419.43 / 486.54 / 539 |
| Dropped / spilled / failed batches | 0 / 0 / 0 | 0 / 0 / 0 |

Batch commit **max** improved (61.7 → 41.0 ms) while the median rose slightly; fewer,
larger batches (503 vs 577) shift work per batch. Capture-to-commit latency is dominated
by queue wait, not by the write, and its p50 rose. **This is reported, not hidden:** the
optimisations reduced per-event cost, not end-to-end queueing delay under a saturating
burst. Neither build dropped or spilled a single record.

## CoreProtect comparison — fair, and unfavourable on CPU

Same machine, server build, JVM flags, WorldEdit, workload script; 3 repetitions each;
153,600 block changes per repetition.

| Metric | Chronicle 1.0.1 | CoreProtect CE 24.1 |
|---|---|---|
| CPU s (median) | 13.66 | **10.77** |
| CPU ms / 1000 events | 87.96 | **70.12** |
| Events/s | 9,441.7 | 9,609.1 |
| Bytes / row | 344.8 | **84.9** |
| Point lookup | **0.014 ms** | 29.512 ms |
| Range scan | **15.615 ms** | 23.161 ms |
| Time-filtered | **16.442 ms** | 26.550 ms |

This comparison was run **before** the optimisations, on 1.0.1. Chronicle used ~1.27×
CoreProtect's CPU and ~4.06× its disk per row, while being far faster to query.

After 1.1.0, Chronicle's disk per row fell to ~254.6 B — still about **3.0×**
CoreProtect's 84.9 B. **Chronicle remains larger and does not claim parity.** The reason
is a capability difference, not waste: CoreProtect stores material ids only and cannot
restore block orientation; Chronicle stores full block state and can. The v2 encoding
removed the *redundant* part of that cost (repeated keys, namespaces, UUID text) without
removing the capability.

Chronicle also logged ~1,700 more rows per repetition than CoreProtect on the same edits
(natural-process events CoreProtect does not record in `co_block`), so the comparison is
slightly unfavourable to Chronicle rather than flattering.

**A post-optimisation CoreProtect re-run was not performed**; the 1.1.0-vs-CoreProtect
CPU comparison is therefore not measured and no claim is made about it.

## Rejected optimisations

Each was implemented or simulated and rejected on measurement. Details and numbers in
`STAGE3-INDEXES.md`.

| Candidate | Rejected because |
|---|---|
| Replace `(actor,time)` with `(actor,seq)` | Old narrow window **0.010 → 129.451 ms (12,945× worse)**; old-window count **0.004 → 56.179 ms** |
| Drop `ix_event_loc` (largest index, 12.45 MB) | Time-filtered x-range **1.9× slower** |
| Narrow `ix_event_loc` to `(world,time)` | `world_only` **2.9× slower**, world+x-range **4.5× slower** |
| Add `(world,seq)` | Old world window **50 → 130 ms** |
| Drop `ix_event_seq` | `ORDER BY seq` **0.5 → 610 ms (1,220× worse)** |
| Partial `ix_event_op` **without** guarding the query | `WHERE op = ?` cannot use a partial index: **0.006 → 134 ms**. Accepted only together with `AND op >= 0` |
| Compress every payload | Not attempted: v2 already removes the redundancy a compressor would target, so it would add per-event CPU to squeeze bytes that are no longer there |

## Verification

| Suite | Result |
|---|---|
| Real-server integration | **42/42** on the released jar `7f7a4e7b006c0834aaae10b454699c197eee3ea2d32233933502f1a29062a593` (schema v4) |
| Payload codec (`tools/verify/CodecVerify.java`) | **22,136 checks, 0 failures** |
| Latency histogram (`tools/verify/HistogramVerify.java`) | **210,233 checks, 0 failures** |
| Migration on a real 1.0.1 DB copy (`tools/verify/MigrationVerify.java`) | **4,864 checks, 0 failures** |

All four were re-run against the final jar, not an earlier build. The suite result is
recorded in `test-evidence/real-server-results.json`, where every one of the 42 records
carries that single jar hash — the file is machine-checkable evidence that no test was
run against a different build:

```bash
python3 - <<'EOF'
import json
rs=[r for r in json.load(open('test-evidence/real-server-results.json'))['results']
    if not r['test'].endswith('-note')]
assert len(rs)==42 and all(r['status']=='PASSED' for r in rs)
assert {r['jar_sha256'] for r in rs}=={
    '7f7a4e7b006c0834aaae10b454699c197eee3ea2d32233933502f1a29062a593'}
print("42/42 on one jar")
EOF
```

The archived databases behind the storage and query numbers are listed with their
SHA-256, schema version and row counts in [`DB-ARCHIVE.md`](DB-ARCHIVE.md). They are not
committed (27–162 MB each); that manifest records how to regenerate them.

The migration test proves every event row **byte-identical** (SHA-256 over all 20 columns
of all 95,278 rows), all other tables identical, 5,000 real v1 payloads still decodable,
both interrupted-migration orderings resumable, re-runs idempotent, and the source file
untouched.

The 42 tests ran in **one invocation, 834.9 s**, against a live copy of the real 1.0.1
database that the plugin migrated v3 → v4 on startup — so the migration, v1/v2 payload
coexistence and every behavioural guarantee were exercised on the same real data set.

Stress tests: an 8,192-block burst (exact counts, unique monotonic sequence, zero drops),
two concurrent actors (no crossed attribution, distinct sessions), non-default
block-state fidelity with exact rollback, and durability of a 3,456-block burst across a
graceful stop and restart.

Failure injection ([STAGE5-FAILURE-INJECTION.md](STAGE5-FAILURE-INJECTION.md)): the
database held unwritable by another process, a worker exception raised inside the
writer's transaction, and a genuinely full spill sink (`/dev/full`, real ENOSPC). The
recoverable cases lost **zero** records; the unrecoverable case reported every lost
record at ERROR/SEVERE and kept the server up. **These tests found two real pre-existing
bugs** — sequence numbers re-issued after a spill/replay restart, and a full disk
counting lost records as both spilled and dropped — both fixed and covered by a test
that fails on the pre-fix jar.

## Not verified

- Post-optimisation CoreProtect CPU comparison (only 1.0.1 was compared).
- MySQL/MariaDB: the v4 partial index is SQLite syntax; the migration returns
  conservatively on other dialects and the behaviour there is untested.
- A full **database** filesystem. `/dev/full` was used to make the spill sink return
  real ENOSPC, and the database was made unwritable with a write lock; SQLite's own
  `SQLITE_FULL` path was not forced end to end.
- Power loss. `sync()` was added to the spill path, and `kill -9` is covered by T28, but
  no physical power-cut or device-mapper fault injection was run.
- Sustained multi-hour soak; Folia (self-disables); FAWE (softdepend, untested).
- Long-run fragmentation and VACUUM scheduling.
- `T38` observed the queue already drained (depth 0, peak 2,772) by the time `stop` was
  processed, because WorldEdit's `//set` completes on the server thread first. It proves
  burst durability across a graceful restart, **not** a stop with a deep queue.
