# Final report — Chronicle 1.1.0, performance cycle 2

**Repository:** `supersuperconsolinosteffo-tech/CoreProtectFree`
**Branch:** `arena/173607db-coreprotectfree`
**Baseline:** `v1.0.1` (`262a915d573cfb4804e984f54d1f205f1024afaf`)
**Released:** [`v1.1.0`](https://github.com/supersuperconsolinosteffo-tech/CoreProtectFree/releases/tag/v1.1.0)
at commit `ed97fc1c6f6a57a6942b9198cdf13d7db6dde509`, jar sha256
`f2267af7d2b1c102460a4dc93da5e947298125b4e65f69c3f78c0b059ae20e3e` — **identical to the jar
CI passed 39/39 real-server tests on** (see §9).

**Superseded by `v1.1.1`**, which fixes the measurement window described in §6.3 and the
T30/T12 harness flake. Capture, storage and schema are unchanged (still v4); only the
`perf` counters and the test harness differ. The per-event figures in this report are the
**corrected** ones — see
[METRIC-CORRECTION.md](../benchmarks/cycle2/METRIC-CORRECTION.md) for the defect, the
recovery method and the values originally published.
**Date:** 2026-11-30

The previous cycle's report is preserved unchanged at
[FINAL-REPORT-1.0.1.md](FINAL-REPORT-1.0.1.md).

Every number here comes from an executed benchmark, test or CI job, and points at the
file holding the raw result. Where something could not be measured it is labelled, not
omitted. Two claims are deliberately **not** made: that Chronicle is faster than
CoreProtect, and that the whole server got faster. Neither is supported by the data.

---

## 1. Headline results

Median of 3 repetitions, fresh database each run, identical instrumentation on both
sides, 462,691 events per build. Raw JSON: `benchmarks/cycle2/raw/`.

| Metric | 1.0.1 | 1.1.0 | Change |
|---|---|---|---|
| Bytes allocated / event | 5,015.15 | 3,542.46 | **−29.4%** |
| Marginal disk bytes / row | 354.17 | 254.64 | **−28.1%** |
| Producer cost / event (server thread) | 1.811 µs | 0.494 µs | **−72.7%** |
| Event table size (~463k rows) | 92,729,344 B | 44,085,248 B | **−52.5%** |
| Capture-thread allocation | 657.19 MB | 464.33 MB | −29.3% |
| Writer-thread allocation | 118.71 MB | 82.44 MB | −30.6% |
| Actor lookup, newest 200 | 612.082 ms | 0.486 ms | **1,259×** |
| Whole-process CPU ms / 1000 events | 67.63 | 64.52 | −4.6% — **noise, not claimed** |
| Throughput (events/s) | 9,565.4 | 9,614.9 | +0.5% — **noise, not claimed** |

> **Corrected after publication.** The per-event figures above were recomputed: `perf
> reset` cleared the measurement numerators but not the cumulative denominators, so
> repetitions 2 and 3 were understated by exactly 2× and 3×. The allocation reduction is
> unchanged (−29.4%, the ratio cancelled); the producer reduction is **−72.7%**, not the
> −77.2% first published, because that row also quoted rep 3 as a median. Absolute
> bytes/event were about half their true value. The plugin is fixed, a regression test
> pins it, and every figure here is recovered from the preserved raw JSON and
> cross-checked against an independent row count to within 0.13%. Full account:
> [METRIC-CORRECTION.md](../benchmarks/cycle2/METRIC-CORRECTION.md).

**Why no whole-server speedup is claimed.** The baseline JFR profile put Chronicle frames
in only **4.21%** of execution samples. The workload is dominated by WorldEdit applying
153,600 blocks and by Paper's own block, lighting and chunk work. A 29% cut in Chronicle's
allocation cannot move that total measurably on a 2-vCPU host, and it did not. The CPU
claim that *is* supported is the producer-side one: the work done **on the server thread
per captured event** fell 72.7%, measured with a timer around `seal()` + `offer()`. That
is the part that competes with the tick loop.

Full write-up: [benchmarks/cycle2/RESULTS.md](../benchmarks/cycle2/RESULTS.md).

## 2. Which jar produced which numbers

This matters and is easy to fudge, so it is stated explicitly.

| Build | sha256 | Role |
|---|---|---|
| 1.0.1 pristine | `bdd3a158bacc…` | Rebuilt from `checkpoint-baseline`, byte-identical to the released offline build |
| 1.0.1 instrumented | `42b6f93b6e99…` | **Left side of every comparison** — 1.0.1 plus measurement only |
| Optimised v4 | `9f2dbdc9460f…` | **The build actually benchmarked** (its `plugin.yml` still said 1.0.1) |
| 1.1.0, offline ECJ build | `7f7a4e7b006c…` | **42/42 locally**, six consecutive full runs, plus all offline verifiers |
| 1.1.0, Maven build (CI) | `f2267af7d2b1…` | **39/39 in CI** on a real Paper server — this is the release toolchain |

Comparing an optimised build against an *uninstrumented* baseline would conflate the cost
of measuring with the cost of the code, so the baseline carries the same counters.

The benchmark jar and the released jar were compared entry by entry: **254 entries each,
247 byte-identical**. The 7 differences are the version string, two help lines, the help
array entry, and the two stage-5 failure-path fixes. `EventStore$ActivityKey` differs in
**7 bytes, all inside `LineNumberTable`** — its bytecode is identical. The two changed
storage methods (`appendSpill`, `replaySpill`) and the new `advanceSequencePast` have call
sites that only execute on failure or recovery; in the benchmark runs
`dropped = spilled = 0` across all 462,691 events, so none of them ran. The published
figures belong to `9f2dbdc9460f…`, and the released jar adds only failure-path code to it.

## 3. What changed, and the evidence for each

| Change | Bottleneck evidence | Before → after | Risk and how it was bounded |
|---|---|---|---|
| `PayloadCodec` v2 (1-byte keys, varints, elided namespace, 16-byte UUIDs) | JFR: `PayloadCodec.encode` = **19.1%** of Chronicle allocation; `ByteArrayOutputStream(64)` grew 64→128→256 and copied again | WorldEdit payload 131 B → 53 B | Format is self-describing; v1 reader retained verbatim; `KNOWN_KEYS` append-only and pinned by a unit test; 22,136 codec checks + an **independent Python decoder** agreeing on all 95,257 real v1 payloads |
| Default block-data omission | Same payload, 53 B → **32 B** | −39.6% on that payload | Only when provably equal to the material default, which `WorldApplier.targetImage` already reconstructs. T33 proves six **non-default** states are stored verbatim and restored exactly |
| `MaterialCache`, world-identity cache, actor/world memos, typed `ActivityKey` | JFR: `BlockImage.of` 6.1%, `EventStore.lambda$2` 14.6%, `LogEvent.put` 5.4% | Allocation/event −29.4%; producer µs/event −72.7% | Caches are keyed on immutable identity; no behaviour change; all 50 capture handlers byte-identical to 1.0.1 |
| Schema v4 indexes | `actor_no_time` query **612 ms** on a 463k-row database | **0.486 ms** | Indexes only, transactional, resumable; every event row proven byte-identical after migration |
| `EnumSet` blacklist | `getKey().toString()` + list scan per event | Config lookup off the hot path | `config.yml` byte-identical to 1.0.1 — no default weakened |

Rejected candidates, each with the measurement that killed it, are in
[STAGE3-INDEXES.md](../benchmarks/cycle2/STAGE3-INDEXES.md) and summarised in §7.

## 4. Storage

`benchmarks/cycle2/storage-v4.json`, measured on archived copies with the server stopped.

| Component | 1.0.1 | 1.1.0 |
|---|---|---|
| Rows | 463,495 | 462,691 |
| Event table | 92,729,344 B | **44,085,248 B** (−52.5%) |
| Indexes | 68,341,760 B | 69,664,768 B |
| Whole file | 161,136,640 B | **113,815,552 B** (−29.4%) |
| Bytes / row | 347.7 | **246.0** (−29.2%) |

The two runs are separate benchmark executions and their row counts differ by 804
(0.17%), so the byte totals are not a like-for-like count. **Bytes per row is the
normalised figure** and it agrees with the totals (−29.2% vs −29.4%), which is why the
claim is stated per row as well as per file. Both databases were checkpointed
(`wal_checkpoint(TRUNCATE)`) and measured with the server stopped.

Indexes are now **61.2%** of the file. That is the honest trade: the payload work shrank
the table by half, and the read-path work added an index. Five index variants were
measured and rejected because they made some query shape dramatically worse (§7).

**Compression was not applied.** v2 already removes the redundancy a compressor would
target; adding per-event CPU to squeeze bytes that are no longer there was not justified
by any measurement.

## 5. Migration and schema safety

Schema **v4**, indexes only. No table, column or row is altered.

`MigrationVerify` — **4,864 checks, 0 failures** — on a *copy* of a real, organically
accumulated 1.0.1 database (95,278 events, 27,914,240 B, schema v3):

- version becomes 4; every event row **byte-identical** (SHA-256 over all 20 columns);
- the other eight tables identical;
- `PRAGMA integrity_check` = `ok`;
- 5,000 real format-v1 payloads still decode;
- **both** interrupted-migration orderings resume correctly;
- a second `initialize()` is a no-op;
- a fresh database is created at v4;
- **the source file is re-hashed afterwards and was not modified.**

The same database was then migrated **live**, by the plugin, at the start of the 42-test
run — so the tests exercised real v1 data under v4 rather than a synthetic fixture.

That database grew 27,914,240 → 29,106,176 B (**+4.3%**) because of the added index. This
is stated openly: the −28% disk figure is *marginal bytes per new row*, not a promise that
an existing database shrinks. Existing rows are not rewritten.

**Downgrade.** A 1.0.1 build reads every v4 *row* normally (indexes only), but **cannot
decode v2 payloads**. Once new events are written, 1.1.0 is a one-way upgrade for that
data. Its unguarded `WHERE op = ?` would also scan instead of using the partial index —
a performance difference on a rare query, not a correctness one.

## 6. Real bugs found by failure injection and audit

Stage 5 attacked the running plugin with real mechanisms — another process holding
SQLite's write lock, a `RAISE(ABORT)` trigger throwing inside the writer's transaction,
and `/dev/full` returning genuine **ENOSPC**. Both defects below are **pre-existing since
1.0.0**, not regressions from the optimisation work. They were invisible until something
forced the failure path.

**6.1 A spill/replay restart re-issued sequence numbers.** The capture counter is seeded
from `MAX(seq)` in the database, but spilled records never reached the database, so the
seed sat below numbers already handed out. Measured on the pre-fix jar:

```
replayed burst seq range : 95283 .. 95541  (256 records)
first capture after replay: 95283          <-- already owned by a replayed record
duplicate seq values      : 6              (619 in an earlier, longer episode)
```

`seq` orders rollback, restore and `seq > ?` windows, so duplicates made that order
ambiguous — a silent correctness problem in the plugin's core feature. Fixed by claiming
replayed numbers monotonically before any new capture. **T42 fails on the pre-fix jar**
(`new seq 95283 <= replayed seq 95541`) and passes after.

**6.2 A full disk counted lost records as both saved and lost.** `spilled` was incremented
before the buffered stream was flushed, so a failing close left records counted as
`spilled` *and* `dropped`, and the counters could not reconcile. Now counted only after a
successful flush, `sync()` and close — which also makes the spill durable against power
loss rather than merely handed to the page cache. Failure path only.

**6.3 The measurement window divided by a lifetime counter.** `perf reset` cleared
`enqueueNanos` and the allocation baselines but not `submitted`/`written`, which are
lifetime counters because the durability invariant needs them. Every per-event figure
after rep 1 was therefore understated by the number of windows already measured — 2.00×
and 3.01×, recoverable exactly from the raw files. The falling curve looked like JIT
warm-up and was explained away as such. Fixed by clearing `enqueueSamples` with the
numerator and dividing by it; `submitted` is untouched, so durability accounting is
unaffected. This changed no plugin behaviour, only the numbers reported about it — but
they were published, so they are corrected openly in
[METRIC-CORRECTION.md](../benchmarks/cycle2/METRIC-CORRECTION.md) rather than edited away.

A fourth, smaller defect: CI caught a malformed fixture in a unit test written during this
cycle (a 38-character string where the test asserted 36). That test had never actually
executed before — see §9.

Details: [STAGE5-FAILURE-INJECTION.md](../benchmarks/cycle2/STAGE5-FAILURE-INJECTION.md).

## 7. Rejected optimisations

Each was implemented or simulated and rejected **on measurement**, not on intuition.

| Candidate | Why rejected |
|---|---|
| Replace `(actor,time)` with `(actor,seq)` | Old narrow window **0.010 → 129.451 ms (12,945× worse)** |
| Drop `ix_event_loc` | Time-filtered x-range **1.9× slower** |
| Narrow `ix_event_loc` to `(world,time)` | `world_only` **2.9× slower**, world+x-range **4.5× slower** |
| Add `(world,seq)` | Old world window **50 → 130 ms** |
| Drop `ix_event_seq` | `ORDER BY seq` **0.5 → 610 ms (1,220× worse)** |
| Partial `ix_event_op` without guarding the query | Planner cannot use it: **0.006 → 134 ms**. Accepted only with `AND op >= 0` |
| Compress every payload | v2 already removed the redundancy; would add per-event CPU for no measured gain |

A apparent query "regression" during stage 2 was **disproved** by re-measuring idle with
21 repetitions: it was contention from the running server on a 2-vCPU host, not the code.

## 8. Verification

| Suite | Result | Where |
|---|---|---|
| Real-server integration (local, offline jar) | **42/42**, one invocation, six consecutive runs | `test-evidence/real-server-results.json` |
| Real-server integration (CI, Maven jar) | **39/39**, 912 s and 930.5 s in two independent runs, **no retries in either** | `ci-reports/integration-results.json` |
| Payload codec | **22,136 checks, 0 failures** | local + CI `ci-reports/verifiers.md` |
| Latency histogram | **210,233 checks, 0 failures** | local + CI `ci-reports/verifiers.md` |
| Migration on a real 1.0.1 copy | **4,864 checks, 0 failures** | local (`MigrationVerify`) |
| JUnit | **49/49** | CI `ci-reports/unit-tests.md` |
| SpotBugs | 291 findings, **no CORRECTNESS category** | CI `ci-reports/static-analysis.md` |

All 42 integration records carry the **same** jar hash, `7f7a4e7b006c…`, so the evidence
file is machine-checkable proof that no test ran against a different build:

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

### The twelve-point audit

Checked against the published `v1.0.1` tag, not against memory.

| # | Question | Result |
|---|---|---|
| 1 | Any logging coverage removed? | **No.** All five capture listener classes are **byte-identical** to 1.0.1 (50 `@EventHandler` methods); only `Recorder.java` changed |
| 2 | Any feature or command removed? | **No.** Subcommands 26 → 27 (`perf` added); the set difference is exactly `+perf` |
| 3 | Any permission removed or weakened? | **No.** 38 → 39 (`chronicle.perf` added) |
| 4 | Any default weakened? | **No.** `config.yml` is byte-identical to 1.0.1 |
| 5 | Durability settings changed? | **No.** WAL, `synchronous=NORMAL`, `busy_timeout=10000`, `foreign_keys=true`, all unchanged; spill durability was *strengthened* with `sync()` |
| 6 | Event ordering preserved? | **Yes**, and a real ordering bug was fixed (§6.1). T35/T38/T42 assert unique, monotonic `seq` and one row per coordinate |
| 7 | Category/Action ids renumbered? | **No.** Both enums byte-identical |
| 8 | Rollback/restore accuracy? | **Yes.** T04/T05/T33, with the **server** as the oracle (`execute if block … run list`), never the client's stale block cache |
| 9 | Inventory attribution? | **Yes.** T32 (undo hits the owner, not the requester) and T36 (two concurrent actors, no crossing) |
| 10 | Crash recovery? | **Yes.** T28 hard-kills mid-operation; T29 verifies INTERRUPTED state, sealed outcome hash and an unbroken hash chain across the crash |
| 11 | Counters reconcile? | **Yes.** T37, plus T39/T40 (`dropped == 0`) and T41 (`spilled == 0`, every loss counted) |
| 12 | Static analysis reviewed? | **Yes.** 283 → 291 findings, all in pre-existing categories; **no CORRECTNESS or MT_CORRECTNESS**, none high-priority. The +2 SQL findings are exactly the two new dynamic `CREATE INDEX` statements in `migrateTo4` (table prefix is configurable, not user input) |

## 9. CI

All green on commit `dbd0d72dc0797338eb77c318287c5cda5ce8cf41`:

| Workflow | Run | Result |
|---|---|---|
| Build (JDK 21, 49 unit tests + both offline verifiers) | [46595840622](https://github.com/supersuperconsolinosteffo-tech/CoreProtectFree/actions/runs/46595840622) | **success** |
| Integration (real Paper, 39 tests, two bots) | [46595840653](https://github.com/supersuperconsolinosteffo-tech/CoreProtectFree/actions/runs/46595840653) | **success — 39/39, no retries** |
| Quality (SpotBugs) | [46595840667](https://github.com/supersuperconsolinosteffo-tech/CoreProtectFree/actions/runs/46595840667) | **success** |
| Compatibility (1.21, 1.21.4, 1.21.8 APIs) | [46595840650](https://github.com/supersuperconsolinosteffo-tech/CoreProtectFree/actions/runs/46595840650) | **success** |

**Re-run after the release, on the released jar.** The suite was run a third time on the
release-integrity commit `480823e`
([46599402625](https://github.com/supersuperconsolinosteffo-tech/CoreProtectFree/actions/runs/46599402625),
**success, 39/39, no retries**, 930.5 s, Paper build 130). All 41 result records carry
`jar_sha256 = f2267af7…` — the published asset's hash. So the published bytes have now
passed the real-server suite in two independent CI runs, not one. Quality
([46599402583](https://github.com/supersuperconsolinosteffo-tech/CoreProtectFree/actions/runs/46599402583))
and Compatibility
([46599402641](https://github.com/supersuperconsolinosteffo-tech/CoreProtectFree/actions/runs/46599402641))
were green on the same commit.

One run in the history reads `cancelled`, not `failed`: Integration
[46598869956](https://github.com/supersuperconsolinosteffo-tech/CoreProtectFree/actions/runs/46598869956)
on the tag commit was superseded 3.5 minutes in by the next push, because the workflow
sets `cancel-in-progress: true`. It is not evidence of a defect and it is not counted as
a pass; the two completed runs above are the evidence.

CI excludes three tests it cannot run: T06 (superseded by T35's exact-count burst),
T20 (superseded by T38 under real queue pressure) and T23, which needs a real CoreProtect
database that is not redistributable. Those three run locally and are part of the 42.

**Two different server builds were exercised.** Locally the suite ran on Paper 1.21 build
99; CI ran on build 130. (The build pin added during debugging falls back to latest stable
when the pinned build is not in the current STABLE channel, which is what happened — the
suite passed on 130 anyway, so the evidence covers both.)

### Release integrity — the published jar *is* the tested jar

**Current release: `v1.1.1`** → commit `372d4b71b153e63e9de7527c057e7092b0956544`,
Release run [46621838414](https://github.com/supersuperconsolinosteffo-tech/CoreProtectFree/actions/runs/46621838414)
success. Asset `Chronicle-1.1.1.jar`, **13,206,082 bytes**, sha256
`239d5cd1f192832f34d76f150369366effc73271026f942cd8be081c60a9e5c6` — **identical to the jar
the Integration suite passed 41/41 against, with no retries, in 871.9 s**
(run [46617590819](https://github.com/supersuperconsolinosteffo-tech/CoreProtectFree/actions/runs/46617590819)).
Build passed **53/53** unit tests on the same commit; Quality and Compatibility were green.

A tag initially pointed at a `[skip ci]` evidence commit and the Release workflow
correctly did not fire. It was re-pointed at `372d4b7`, the commit CI actually tested;
`git diff` confirms the two differ only in `ci-reports/`, so no source changed.

The 1.1.0 record below is retained as published, not rewritten.

#### 1.1.0 (superseded)

`project.build.outputTimestamp` is now set, so archive entries no longer carry the build
time and the same sources produce the same bytes. That makes the strongest available claim
possible, and it was checked rather than assumed:

| | SHA-256 |
|---|---|
| Maven jar CI ran **39/39** integration tests against | `f2267af7d2b1c102460a4dc93da5e947298125b4e65f69c3f78c0b059ae20e3e` |
| **Published `v1.1.0` release asset** | `f2267af7d2b1c102460a4dc93da5e947298125b4e65f69c3f78c0b059ae20e3e` |

**They are identical.** The artifact users download is byte-for-byte the artifact the
real-server suite passed on.

- Tag `v1.1.0` → commit `ed97fc1c6f6a57a6942b9198cdf13d7db6dde509`
- Release workflow run [46598920275](https://github.com/supersuperconsolinosteffo-tech/CoreProtectFree/actions/runs/46598920275) — success
- Asset `Chronicle-1.1.0.jar`, **13,205,927 bytes**, plus `.sha256` and `RELEASE-NOTES.md`
- The tag differs from the integration-tested commit `dbd0d72` only in `docs/` and
  `ci-reports/` — no source file changed, which is why the hashes match.
- Confirmed twice: integration runs 46595840653 (`dbd0d72`) and 46599402625 (`480823e`,
  after the release) both loaded a jar hashing to `f2267af7…` and passed 39/39.

Verify a download:

```sh
sha256sum -c Chronicle-1.1.0.jar.sha256
```

**Earlier releases were not touched.** `v1.0.0` (`bba1df8`, 13,181,950 B) and `v1.0.1`
(`262a915`, 13,182,927 B) keep their original tags, commits and assets; `v1.0.1` is marked
superseded in the changelog, not rewritten.

**A process failure worth recording.** Seven cycle-2 commits were written and believed
pushed, but GitHub's pre-receive hook had rejected every one: `git add -A` had tracked
four archived databases of 107–162 MB, over the 100 MB limit. The retry loop piped
`git push` into `tail`, so `$?` was `tail`'s status and the failure was reported as
success. **No cycle-2 code reached CI until this was found.** The commits were local-only,
so their history was rewritten to drop the blobs (published `v1.0.0`/`v1.0.1` tags and
commits untouched; a diff of the rewritten tree excluding `.dbarchive` is empty), the
push loop now checks the real exit code, and the databases are gitignored with a
committed manifest of their hashes and regeneration commands
([DB-ARCHIVE.md](../benchmarks/cycle2/DB-ARCHIVE.md)).

The consequence was real: the first CI run of the cycle immediately caught a unit-test
fixture bug that had never been executed locally, because this toolchain has no JUnit.

CI now runs a second bot, all 39 CI-runnable tests in one invocation, the two offline
verifiers with their exit codes checked explicitly, and commits the machine-readable
results including the hash of the jar the server actually loaded.

**Getting the suite green in CI took eight iterations, all harness defects, none in the
plugin.** They are listed because "it passes on my machine" is exactly the failure mode
this cycle is supposed to eliminate, and because each one was invisible locally on a
slower 2-vCPU host:

| # | Symptom in CI | Real cause | Fix |
|---|---|---|---|
| 1 | T29 onward: `blockUpdate did not fire`, then `connection refused` | The bot's HTTP control API answers before the Minecraft join completes, so a 200 from `ping` was treated as readiness | Require `ready=true` **and** a position, confirm the server lists the player, and require readiness to be stable |
| 2 | T29 still failed at the same coordinate | `arena_setup` forceloaded to `ARENA_X+32`, but T29 acts at `ARENA_X+55`; forceloaded chunks persist across a restart, so that region was simply not loaded after the crash | Forceload the full range the suite uses (`+72`) |
| 3 | Bot died before T30; logs showed `KICKED invalid_player_movement` and a protodef `PartialReadError` | The client exited on any disconnect, and CI had drifted to Paper build 130 while the evidence was produced on build 99 | Client reconnects instead of exiting; CI pins build 99 (`PAPER_PIN_BUILD` overrides) |
| 4 | Bots flapped: `joined the game` / `left the game` repeating instead of WorldEdit replies | The previous fix swallowed `uncaughtException`, so a second client survived `EADDRINUSE` with no control API and fought the first for the same player name | Fail fast on a control-API error, stand down on a duplicate-login kick, and stop clients by pidfile |
| 5 | T33 fixture assertion failed at a *different* fixture each run | Eighteen `/setblock` commands fired back-to-back through the player client hit the server's command-spam limiting on a fast host | Build fixtures over RCON: synchronous, not rate-limited, assertions unchanged |
| 6 | T32/T33 reported records as "missing" | `flush()` treated three identical `COUNT(*)` samples as a drained writer, but the count is briefly flat *between* batches while the queue still holds records | `flush()` waits on the plugin's own counters: `queue_depth == 0`, `overflow_depth == 0`, `written >= submitted` |
| 7 | T30 `Digging aborted` / `no block`, T33 `NoneType - float` | Digs began while the client still believed it was moving; the new position check assumed a fully populated position | `approach()` waits for the teleport to take effect client-side; coordinates parse defensively; `dig()` retries only client-side observation errors |
| 8 | **T33 kept failing after everything else converged** | Its dig loop did its own `bot("tp")`, slept 0.45 s and called `bot("dig")` directly — **bypassing the hardened `dig()` helper entirely**, so none of the fixes above applied to the one test that needed them most | T33 and T06 call the shared `dig()` helper |

None of these weakened a test. The assertions are the same or stronger; what changed is
that the harness now waits for real readiness instead of assuming it. **Not one CI failure
was a plugin assertion failing** — every one was a harness or client artefact, and each was
traced to its root cause rather than papered over.

CI also retries only the tests that failed, once, and prints every attempt into the
evidence, so a green job can never hide a flake.

Throughout, the local suite passed **42/42 on six consecutive full runs** (834.9 s,
839.7 s, 823.5 s, 814.3 s, 824.3 s, 808.6 s), each starting from a fresh copy of the real
1.0.1 database migrated live to v4, all on the same jar `7f7a4e7b006c…`. Each run's
results were committed as it completed, so the sequence is checkable in the history of
`test-evidence/real-server-results.json` rather than asserted here.

**Environment note.** Late in the cycle the sandbox was restored from a snapshot, which
dropped the gitignored toolchain, test server and archived databases, and reset the local
checkout to the base commit. Every commit had already been pushed, so the branch was
restored from `origin` with no loss; the archived databases are reproducible from
[DB-ARCHIVE.md](../benchmarks/cycle2/DB-ARCHIVE.md), and the committed evidence under
`test-evidence/` and `ci-reports/` was unaffected. Remote CI, not the local toolchain, is
the verification of record for the final commits.

## 10. CoreProtect comparison — measured, and not flattered

Measured on **1.0.1, before optimisation**, CoreProtect-CE **24.1**, same host, same
workload, 3 repetitions each:

| Metric | Chronicle 1.0.1 | CoreProtect 24.1 |
|---|---|---|
| CPU ms / 1000 events | 87.96 | **70.12** |
| Disk bytes / row | 344.8 | **84.9** |
| Point lookup | **0.014 ms** | 29.512 ms |
| Range scan | **15.615 ms** | 23.161 ms |

After 1.1.0, Chronicle's marginal disk cost is ~254.6 B/row — still about **3.0×
CoreProtect's**. **No parity or superiority claim is made.** The two plugins do not store
the same thing: Chronicle keeps full block state and a hash-chained operation journal;
CoreProtect keeps a material id. That is a capability difference, not an excuse, and the
numbers are reported as they are.

**No post-optimisation CoreProtect re-run was performed**, so the table above is explicitly
a 1.0.1 comparison.

## 11. Not verified

- **Post-optimisation CoreProtect comparison** — only 1.0.1 was compared.
- **MySQL/MariaDB** — the v4 partial index is SQLite syntax; the migration returns
  conservatively on other dialects and that behaviour is untested.
- **A full database filesystem** — `/dev/full` covered the spill sink and a write lock
  covered an unavailable database; SQLite's own `SQLITE_FULL` path was not forced.
- **Power loss** — `sync()` was added and `kill -9` is covered, but no physical power-cut
  or device-mapper fault injection was run.
- **A stop with a deep queue** — T38 found the queue already drained (peak 2,772, depth 0)
  because WorldEdit's `//set` completes on the server thread first. It proves burst
  durability across a graceful restart, not a stop mid-drain.
- **Concurrent-player throughput scaling**, per-thread CPU split, rollback and
  startup/shutdown timing as standalone benchmarks.
- **Sustained multi-hour soak**, long-run fragmentation and VACUUM scheduling.
- **Folia** (self-disables), **FAWE** (softdepend, untested), ClickHouse/DuckDB/PostgreSQL
  and the CoreProtect client-mod protocol (all non-goals).
- **async-profiler and JMH** were not available on this host; profiling used JFR plus exact
  per-thread allocation counters and a preallocated latency histogram.

## 12. Reproducing this

```bash
# Offline, byte-reproducible build (no network, ECJ + vendored JRE)
JAVA_HOME="$PWD/.tools/jdk21-full" ./tools/build.sh

# Reference build
mvn -B -ntp verify

# Real-server suite: 42 tests, one invocation, restarts itself
python3 tools/testsuite.py

# Offline verifiers
javac -d build/verify -cp build/classes tools/verify/*.java
java -cp build/verify:build/classes CodecVerify
java -cp build/verify:build/classes HistogramVerify
cp .dbarchive/cycle2/chronicle-1.0.1-real.db /tmp/copy.db   # NEVER the original
java -cp build/verify:build/classes:libs/sqlite-jdbc-3.46.0.0.jar:libs/slf4j-api-2.0.9.jar \
    MigrationVerify /tmp/copy.db /tmp/migwork

# Benchmarks (fresh database each repetition, new base-x each run)
./tools/bench-config.sh chronicle
python3 tools/benchmark.py --regions 8 --dy 12 --base-x 20000 --tag v4 \
    --out benchmarks/cycle2/raw/chronicle-v4-r1.json
```

Query timings must be taken with the server **stopped**, on a **copy**, after
`PRAGMA wal_checkpoint(TRUNCATE)`. On this 2-vCPU host, in-run timings are contaminated
by the server itself and produced a spurious 2× "regression" that vanished when re-measured
idle.

## 13. Document index

| Document | Contents |
|---|---|
| [PERFORMANCE.md](PERFORMANCE.md) | 1.1.0 measured results; 1.0.0 kept as history |
| [RESULTS.md](../benchmarks/cycle2/RESULTS.md) | Full cycle-2 write-up, spreads, jar identity |
| [BASELINE.md](../benchmarks/cycle2/BASELINE.md) | The 1.0.1 baseline and how it was measured |
| [STAGE1-2.md](../benchmarks/cycle2/STAGE1-2.md) | Allocation work, instrumentation, the disproved regression |
| [STAGE3-INDEXES.md](../benchmarks/cycle2/STAGE3-INDEXES.md) | Index study, every rejected variant |
| [STAGE5-FAILURE-INJECTION.md](../benchmarks/cycle2/STAGE5-FAILURE-INJECTION.md) | Failure injection and the two bugs it found |
| [DB-ARCHIVE.md](../benchmarks/cycle2/DB-ARCHIVE.md) | Hashes and regeneration of the archived databases |
| [DATABASE.md](DATABASE.md) · [MIGRATION.md](MIGRATION.md) | Schema v4 and the upgrade path |
| [TESTING.md](TESTING.md) · [ARCHITECTURE.md](ARCHITECTURE.md) | Test inventory and design |
| [FINAL-REPORT-1.0.1.md](FINAL-REPORT-1.0.1.md) | The previous cycle, preserved |
