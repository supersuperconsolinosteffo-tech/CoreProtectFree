# Testing

Every result below was produced by running the code. Nothing here is inferred from
reading it. See [STATUS-LEGEND.md](STATUS-LEGEND.md) for what the labels mean.

## Three layers

| Layer | Where it runs | What it proves |
|---|---|---|
| Unit | GitHub Actions, Temurin 21, `mvn verify` | Pure logic: parsing, codecs, hashing, persisted ids |
| Real-server integration | Paper 1.21-99, real protocol client | Capture, attribution, rollback, permissions, crash recovery |
| CI integration | GitHub Actions, Paper 1.21 downloaded at run time | The same suite on a clean machine |

Mocks are never substituted for the real server. The integration client is
[mineflayer](https://github.com/PrismarineJS/mineflayer) speaking the real 1.21 protocol
(`.testbot/bot.js`); the server sees an ordinary player, and assertions read both the
live world (via the client) and the SQLite database (opened read-only).

## Unit tests — 61 tests, PASSED

Evidence: [`ci-reports/unit-tests.md`](../ci-reports/unit-tests.md), committed by CI.

| Suite | Tests | Result |
|---|---|---|
| `dev.chronicle.command.TimeParserTest` | 9 | PASSED |
| `dev.chronicle.model.PayloadCodecTest` | 9 | PASSED |
| `dev.chronicle.model.PayloadFormatCompatTest` | 19 | PASSED |
| `dev.chronicle.model.PersistedIdTest` | 4 | PASSED |
| `dev.chronicle.recovery.OperationJournalHashTest` | 8 | PASSED |
| `dev.chronicle.recovery.PlanJournalTest` | 2 | PASSED |
| `dev.chronicle.storage.DialectPortabilityTest` | 4 | PASSED |
| `dev.chronicle.storage.PerfWindowTest` | 4 | PASSED |
| `dev.chronicle.storage.PipelineIdleTest` | 2 | PASSED |
| **Total** | **61** | **0 failures, 0 errors, 0 skipped** |

What they pin:

- Relative/compound/ranged time parsing, and refusal of garbage instead of a silent zero.
- Payload round-trips for every supported type, unicode, 70 KB blobs; refusal of
  unsupported types, foreign format versions and truncated input.
- The numeric `Category`/`Action` ids written to every row. Renumbering them would
  reinterpret existing history, so the values are frozen by assertion.
- The audit chain: the chained hash ignores mutable counters (the concurrency fix),
  the outcome seal covers them, and the legacy v1 formula still verifies migrated rows.
- **The write-ahead plan journal** (`PlanJournalTest`): a fresh plan is entirely pending and
  in plan order; flagging rows shrinks the remainder without rewriting images; a drifted row
  has its images corrected; the remainder survives a close/reopen. A **negative control**
  reproduces the old apply-only journal and asserts it yields an empty remainder — the defect
  that made resume impossible.
- **Per-dialect index DDL** (`DialectPortabilityTest`): MySQL/MariaDB never receive
  `IF NOT EXISTS` or a partial-index `WHERE`, SQLite keeps both, with a negative control
  against the form MySQL rejects.
- **`awaitIdle` means committed, not drained** (`PipelineIdleTest`): an external connection
  takes the SQLite write lock so a batch is provably mid-transaction, and the accounting
  invariant is asserted at that instant. The old sleep-as-proxy implementation fails it.
- **Performance-window counters** (`PerfWindowTest`): a reset clears numerators and
  denominators together, so per-event costs are not understated on later windows.

## Real-server suite — 51 tests

Run with `python3 tools/testsuite.py [name-filter...]`. Raw results:
`build/test-results.json`.

| Id | Scenario | Result |
|---|---|---|
| T01 | Block place captured with correct actor, coords, before/after | PASSED |
| T02 | Block break captured | PASSED |
| T03 | Block-state fidelity (facing) survives capture and restore | PASSED |
| T04 | Basic rollback returns the world to its prior state | PASSED |
| T05 | Basic restore re-applies rolled-back changes | PASSED |
| T06 | Multi-actor A/B/A ordering: rolling back B leaves A's later change | PASSED |
| T07 | Conflict policy SKIP leaves a newer unrelated change untouched | PASSED |
| T08 | Container transactions recorded as signed net deltas | PASSED |
| T09 | Lookup filters (actor, action, category, material, time) | PASSED |
| T10 | Undo reverses a completed operation via the journal | PASSED |
| T11 | Sign text captured and restored | PASSED |
| T12 | Door break removes both halves in the world | PASSED |
| T13 | Integrity verification: unique sequences, no orphans | PASSED |
| T14 | Checkpoint create/restore round trip | PASSED |
| T15 | Permission separation: inspect never grants rollback | PASSED |
| T16 | Dashboard rejects unauthenticated and destructive requests | PASSED |
| T17 | i18n completeness: every used key exists in both bundles | PASSED |
| T18 | Italian locale renders live | PASSED |
| T19 | Inventory/drop capture and slot-exact restore | PASSED |
| T20 | Queue drains fully on graceful shutdown | PASSED |
| T21 | Multi-click container interaction is not double-counted | PASSED |
| T22 | WorldEdit edits captured, grouped and attributed | PASSED |
| T23 | Real CoreProtect 24.1 migration; source untouched; sequences unique | PASSED |
| T24 | Operation hash chain and outcome seals recompute independently | PASSED |
| T25 | OVERWRITE is refused without the explicit permission | PASSED |
| T26 | An unconfirmed purge deletes nothing | PASSED |
| T27 | An unbounded query is refused rather than scanning history | PASSED |
| T28 | `kill -9` mid-operation: database intact, journal durable | PASSED |
| T29 | After restart: operation reconciled, chain intact, rollback still works | PASSED |
| T30 | Both multi-block halves logged and restored | PASSED |
| T31 | `version` reports the real build and schema; aliases resolve | PASSED |
| T32 | Undoing another player's inventory change never touches the requester | PASSED |

### How the crash test actually works

T28 builds a 4,800-block player-attributed WorldEdit edit, issues a global rollback,
then **polls the database until the operation is genuinely `RUNNING` with durable
journal records** before sending `SIGKILL`. An earlier version killed on a fixed
delay and passed trivially because the kill landed during asynchronous planning;
that version was replaced because it proved nothing.

Observed on the recorded run: operation 16 interrupted in state `RUNNING` with
**768 durable journal records**, `PRAGMA integrity_check = ok`. After restart the
server logged `1 recovery operation(s) were interrupted by a previous shutdown`,
T29 confirmed the state became `INTERRUPTED`, nothing stayed `RUNNING`, the hash
chain still verified across the crash boundary, and a fresh rollback still worked.

## Defects these tests found (all fixed)

These were found by asserting on behaviour, not by reading code.

1. **WorldEdit captured nothing.** The integration wrapped `EditSession` at
   `Stage.BEFORE_HISTORY`. A 75-block `//set` logged 75 rows in CoreProtect and **0**
   in Chronicle. Moved to `Stage.BEFORE_CHANGE`; after-state now comes from
   `BukkitAdapter.adapt(block)` rather than reading the world back. → T22
2. **Container double-counting.** Same-tick snapshots counted a multi-click
   interaction twice. Fixed with chained snapshots. → T21
3. **Whole-stack REMOVE+ADD on a count change.** Now a single signed delta. → T08
4. **Audit chain broke under concurrency.** The chained hash covered counters that
   `finish()` rewrites, orphaning a successor created mid-operation. Chain now covers
   immutable identity; outcome sealed separately. Schema v2, with the v1 formula
   retained so migrated rows keep their original tamper evidence. → T24, U:hash
5. **Imported rows had `seq = 0`.** All 344 imported records shared sequence 0,
   breaking global ordering and chronological recovery. The importer now merge-sorts
   every source table by `(time, rowid)` and assigns real sequences. → T23
6. **Migration failed on a real 24.1 database.** `co_sign` has no `rolled_back`
   column and carries `line_5..8`, `color`, `waxed`, `face`. Projections are now built
   from the columns actually present. → T23
7. **`rowid` lookup threw on `co_username_log`.** SQLite labels `rowid` as `id` on
   tables with an `INTEGER PRIMARY KEY`. Aliased explicitly and read positionally. → T23
8. **Multi-block partner loss.** Breaking a door's lower half removed both halves but
   logged only one; the upper half's history was unrecoverable. `MultiBlock.partner`
   existed but was never called. → T30
9. **Two query-plan defects** found by the benchmark, not the suite. See
   [PERFORMANCE.md](PERFORMANCE.md).
10. **Inventory undo targeted the wrong player.** Journal replay fell back to the
    name of whoever typed `/chronicle undo` when the journal record carried no event,
    so an administrator undoing someone else's inventory transaction would have their
    **own** inventory overwritten with the other player's items. The owner is now
    resolved from the original event id; an unresolvable owner is skipped, never
    guessed. → T32, which asserts the undo really applied an INVENTORY journal record
    so it cannot pass by matching nothing.
11. **Inventory settle point was one tick late.** `runTask` runs on the *next* tick,
    widening the observation window by up to 50 ms; a hopper or another plugin
    mutating the same inventory in between would be attributed to the clicking
    player. Settling now happens on Paper's `ServerTickEndEvent`, with the scheduled
    task kept only as a fallback.
12. **Manual purge bypassed the retention interlock.** The command built a throwaway
    `RetentionService`, so `running` stayed false and the purged-since-start counter
    never moved: a scheduled purge could overlap a manual one and `/chronicle status`
    was blind to manual deletions. Both paths now share one instance with an atomic
    interlock, and a busy purge reports `purge.busy` instead of throwing.
13. **Latent write-path deadlock** found by SpotBugs, not by a test. The global write
    lock was released *after* connection cleanup, so a throwing rollback or pool release
    would skip the unlock and silently stop all logging. The unlock now sits in its own
    outer `finally`. See [STATIC-ANALYSIS.md](STATIC-ANALYSIS.md).

## Adversarial coverage

| Scenario | Status |
|---|---|
| Hard crash mid-operation (`kill -9`) | **PASSED** (T28/T29) |
| Graceful shutdown drains the queue | **PASSED** (T20) |
| Permission bypass attempt (moderator → rollback) | **PASSED** (T15) |
| Destructive policy without permission | **PASSED** (T25) |
| Unconfirmed purge | **PASSED** (T26) |
| Unbounded query | **PASSED** (T27) |
| Unauthenticated dashboard access | **PASSED** (T16) |
| Truncated / foreign-version payload | **PASSED** (U:PayloadCodec) |
| Concurrent multi-actor edits | **PASSED** (T06) |
| Queue saturation / spill replay | **WAS NOT RUN** — no automated test yet |
| Disk full | **WAS NOT RUN** |
| Database loss while running | **WAS NOT RUN** |
| World unload mid-operation | **WAS NOT RUN** |
| Missing/unloaded chunks during rollback | **WAS NOT RUN** — the timeout-and-skip path exists but is unasserted |
| API flood | **WAS NOT RUN** |

The unrun rows are gaps, not passes. They are listed rather than omitted.

## Other CI jobs

| Job | Evidence | Result |
|---|---|---|
| Maven compile + unit tests | `ci-reports/unit-tests.md` | PASSED |
| Paper API matrix (1.21, 1.21.4, 1.21.8) | `ci-reports/compat-*.md` | PASSED (compile only) |
| Formatting and hygiene | `ci-reports/formatting.md` | PASSED |
| Dependency audit | `ci-reports/dependencies.md` | recorded |
| Static analysis (SpotBugs) | `ci-reports/static-analysis.md` | **283** findings (was 285), triaged in [STATIC-ANALYSIS.md](STATIC-ANALYSIS.md); the 2 unreleased-lock paths are fixed and the analyser confirms they are gone |
| Real-server integration in CI | `ci-reports/integration.md` | Paper 1.21 build 130, downloaded and SHA-256 verified at run time |
| FAWE real-server integration | `ci-reports/fawe-integration.md` | **7/7 PASSED**, Paper 1.21-130 + FAWE 2.16.3 (Paper asset, checksum-verified), WorldEdit absent |
| Crash-resume real-server | `ci-reports/resume-integration.md` | **5/5 PASSED**, real `kill -9` mid-operation, restart, resume, idempotence, conflict refusal |
| Storage on real engines | `ci-reports/db-*.md` | MySQL 8.0.46, MySQL 8.4.13 and MariaDB 11.4.14 — **24 passed, 0 failed** each; SQLite 3.41.2 — 22 passed, 2 server-only checks not run |

Compiling against a Paper API version is **not** runtime support. Only Paper 1.21 build 130
has been exercised by the suite; the workflows request build 99 and fall back to the latest
stable build, recording the build actually used. See [COMPATIBILITY.md](COMPATIBILITY.md).

### What CI runs, and what it cannot

The integration job downloads Paper at run time (SHA-256 verified), builds the jar with
Maven, starts a flat offline server, connects two real mineflayer clients and runs **45 of
the 51 tests** in one invocation. Several tests stop or kill the server and restart it
themselves (T28, T38, T39–T42, T49, T51), so the suite is not split across jobs.

| Excluded | Why |
|---|---|
| T06 | ABA ordering probe, superseded by T35's exact-count burst check |
| T20 | Idle drain check, superseded by T38 under real queue pressure |
| T23 | Needs a real CoreProtect 24.1 database, which is not redistributable |
| T43–T48 | Need FastAsyncWorldEdit **instead of** WorldEdit; run by the FAWE job |

Retries are disclosed: when a test fails, only the failed tests are re-run once, and both
attempts appear in the evidence file. A shared runner's timing occasionally defeats the
client (cold chunk view, aborted dig); that is a harness artefact, and it is reported as a
retry rather than hidden.

### How the crash-resume tests avoid measuring nothing

`kill -9` discards every **unsaved** world change, while the journal commits synchronously.
Without care, a crash test measures a world that reverted to its last save rather than the
operation's partial progress. The suite therefore:

1. Confirms the edit is in the world with a server-side oracle, then issues `save-all flush`
   so the pre-rollback state is durable and the post-crash state is deterministic.
2. Uses a 96 × 96 × 3 = 27,648-block edit — about 5.4 s of applying at 256 blocks/tick — so
   the kill lands mid-operation rather than after it. It is also under the 32,768-block ceiling
   of `execute if blocks`.
3. Requires a **RUNNING** operation with rows flagged `applied = 1` before killing, so the
   kill cannot land before any work.
4. Re-adds the `forceload` tickets after the restart and waits for the client to be ready.
5. Verifies the outcome with **one whole-region `execute if blocks … all` comparison** against
   a forceloaded all-air reference — every block, not a sample, and no dependence on the
   client's chunk cache.
6. Asserts refusals on the **chat reply** the operator receives, not on the log.

This is also what exposed a real defect: the journal reported 768 of 27,648 changes applied
while the world had none of them, proving resume must verify every plan row rather than trust
the `applied` flag.

## Reproducing the real-server suite

```bash
JAVA_HOME="$PWD/.tools/jdk21-full" ./tools/build.sh
cp build/Chronicle-1.2.0.jar .testserver/plugins/

(cd .testserver && ../.tools/jdk21-full/bin/java -Xms1G -Xmx1500M \
    -XX:+UseG1GC -jar paper.jar --nogui) &
(cd .testbot && node bot.js) &                                  # bot A, port 25580
(cd .testbot && BOT_NAME=TestBotB BOT_CONTROL_PORT=25581 node bot.js) &   # bot B

python3 tools/rcon.py "op TestBot"
python3 tools/rcon.py "op TestBotB"
python3 tools/testsuite.py            # T28 kills the server; run it last
# restart the server, then:
python3 tools/testsuite.py T29
```

T06 needs two bots. T23 needs a real CoreProtect database at
`.testserver/plugins/CoreProtect/database.db`. T28 hard-kills the server and
restarts it before T29 checks the recovery pass; T38 and T39–T42 also restart it
themselves, so the whole suite runs unattended.

---

## Cycle 2 verification (1.1.0)

### Real-server suite: 42/42

Run on jar `7f7a4e7b006c0834aaae10b454699c197eee3ea2d32233933502f1a29062a593`, schema v4,
Paper 1.21-99, WorldEdit 7.3.9, two mineflayer bots. **All 42 tests in one invocation,**
repeated on **six consecutive full runs** (834.9 s, 839.7 s, 823.5 s, 814.3 s, 824.3 s,
808.6 s) with no failures in any of them. The tests that stop the server (T28, T38) and
the failure-injection tests (T39–T42) restart it and reconnect both bots themselves, so
no manual phasing is needed.

The run started from a **copy of the real 1.0.1 database** (95,278 events, schema v3,
format-v1 payloads) which the plugin migrated to v4 on startup. Migration, v1/v2 payload
coexistence and every behavioural guarantee were therefore exercised against real
accumulated data, not a synthetic fixture.

New tests:

| Test | What it proves |
|---|---|
| T33 | Six **non-default** block states (stairs facing/half, slab type, repeater delay/facing, log axis, dispenser facing/triggered) are proven non-default, captured with `bdBefore` present, and restored **exactly** by rollback. The direct guard on default-state omission. |
| T34 | v1 and v2 payloads coexist in the live database and every version present decodes. |
| T35 | An 8,192-block burst: exact record count, unique and monotonic sequence, one row per coordinate, zero drops, zero failed batches, ordered percentiles, and a queue peak proving the burst actually queued. |
| T36 | Two concurrent actors: per-actor counts, materials never crossed, global ordering, distinct WorldEdit sessions. |
| T37 | Perf counters reconcile with the database; percentiles ordered and clamped; reset clears windows without deleting records. |
| T38 | A 3,456-block burst is fully durable across a graceful stop and restart, with integrity check. |
| T39 | The database is held unwritable by another process (`BEGIN EXCLUSIVE`) during a 1,024-block edit: every record spills, **zero** are dropped, the failure is logged with its retry count, the read path keeps answering, and after a restart all 1,024 coordinates are present exactly once. |
| T40 | A `RAISE(ABORT)` trigger makes every insert throw a real `SQLException` inside the writer's transaction. Same guarantees as T39, plus the underlying exception must appear in the log rather than being swallowed. |
| T41 | The spill sink is symlinked to `/dev/full` (real **ENOSPC**) while the database also fails. Loss is unavoidable, so the bar is visibility: every lost record counted in `dropped`, `spilled` stays 0, each loss logged at ERROR/SEVERE, server stays up, capture resumes afterwards. |
| T42 | Global `seq` uniqueness before and after a fault/replay episode, and every post-replay capture sorting strictly after everything replayed. **Fails on the pre-fix jar**, which re-issued sequence numbers. |

T03 and T22 were rewritten. They previously grepped raw payload bytes for ASCII key names,
which is meaningless under format v2 (one-byte key indices, 16-byte UUIDs). They now decode
with `tools/payload.py` — an **independent** decoder written from the format description,
not ported from the Java codec, which agrees with the Java decoder on all 95,257 real v1
payloads in the archived production database. The replacements are stronger: T22 now
asserts all 32 records share **one** canonical session UUID, where the old test only
checked that a `session` key existed.

**World assertions use the server as the oracle.** mineflayer's block cache goes stale
after teleports, so fidelity checks use `/execute if block <pos> <state> run list`, which
evaluates against the real world. A bare material in that predicate matches *any* state,
so "this fixture is non-default" assertions spell out the default explicitly.

### Offline verifiers (no JUnit needed)

| Verifier | Checks | Covers |
|---|---|---|
| `tools/verify/CodecVerify.java` | **22,136** | Three real v1 payloads from a 1.0.1 production DB; v1→v2 re-encode losslessness; full 64-bit varint range + 20,000 random longs; 2,000 UUIDs plus look-alikes and upper-case text; 40,000 concurrent encodes across 8 threads; truncation rejected at **every** byte offset; unknown version/key/tag rejected; 200 KB blob and 50 KB string |
| `tools/verify/HistogramVerify.java` | **210,233** | Every value inside its bucket bounds; buckets contiguous and monotonic across the long range; percentiles ordered and never above the exact maximum |
| `tools/verify/MigrationVerify.java` | **4,864** | Migration of a real 1.0.1 DB copy: every event row byte-identical by SHA-256 over all 20 columns, all other tables identical, 5,000 v1 payloads decodable, both interrupted-migration orderings resumable, idempotent re-run, fresh DB at v4, source provably untouched |

Run them with:

```bash
CP="build/classes:libs/sqlite-jdbc-3.46.0.0.jar:libs/slf4j-api-2.0.9.jar"
.tools/jdk21-full/bin/java -cp "$CP" MigrationVerify \
    .dbarchive/cycle2/chronicle-1.0.1-real.db /tmp/migtest
```

### Bugs these verifiers caught

Two histogram bugs were found by **inspecting output**, not by a passing build: the bucket
arithmetic produced p95 values above the observed maximum, and percentiles could overshoot
the true max by one bucket width. Three test bugs were also caught: new tests appended
after the `__main__` block never registered; T33 read block state outside mineflayer's
reach and used unstable fixtures (redstone power decays, stairs `shape` normalises);
T38 treated an empty RCON reply as a live server.

### Not verified

- MySQL/MariaDB: the v4 partial index is SQLite syntax; other dialects are untested.
- Disk-full and DB-unavailable injection: the spill/replay path exists but was not forced
  by filling a filesystem.
- T38 observed the queue already drained (depth 0, peak 1,938) when `stop` was processed,
  because WorldEdit's `//set` completes on the server thread first. It proves burst
  durability across a graceful restart, **not** a stop with a deep queue.
- Multi-hour soak; Folia; FAWE.
