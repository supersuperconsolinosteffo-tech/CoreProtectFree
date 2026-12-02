# Changelog

## 1.3.0 — NOT RELEASED, verification incomplete

**No 1.3.0 artifact exists.** Cycle-4 verification found two genuine defects; one is
fixed and verified, one is open and blocks the release. See `CYCLE-4-REPORT.md`.

- **Fixed and verified:** only `BLOCK` records were marked reverted, so repeating an
  inventory recovery applied it again and invented a second copy of the items
  (measured: 4 items became 8). Every applied record is now marked regardless of
  category; a restore clears the mark symmetrically. Verified by T56 on SQLite,
  MySQL 8.0.46 and MariaDB 11.4.14.
- **Open, blocks release:** two concurrent rollbacks over one region each apply the whole
  region — 9,216 applies for 4,608 blocks — and both report `COMPLETED` with zero
  conflicts. Both plans are built before either applier marks anything reverted.
  Reproduced on MySQL 8.0.46, MySQL 8.4.13 and MariaDB 11.4.14, first attempt and retry.
- **Not measured:** the performance comparison against 1.2.0 never completed a
  measurement phase. No 1.3.0 performance number is published.

### Previously in this section (unchanged)

No artifact has been published for 1.3.0. The entries below are the changes made so far
this cycle, each labelled with what was actually executed. See
[`CYCLE-4-REPORT.md`](CYCLE-4-REPORT.md) for the full evidence, including the infrastructure
blocker that stopped verification part-way through.

### Fixed — conflict detection compared coordinates instead of things

A later event at the same coordinates was treated as superseding an earlier one regardless
of what it changed. An entity dying where a block had been placed therefore blocked the
rollback of that block.

Measured on a real Paper server: a 27,648-block rollback applied 27,645 blocks. The three
unapplied positions each carried a newer `category=ENTITY` record — `cause=suffocation` and
`cause=split`, actors `#suffocation` and `#transform` — because the test client suffocated
inside the wall it had just built. The count varied between runs (1, 3, 6, 9) with the same
row ids recurring on a retry, which is what identified it as position-dependent rather than
engine-dependent.

`ConflictDomain` now decides what supersedes what: block/sign only by block/sign; a container
transaction also by block/sign, because replacing the container really does invalidate an
earlier deposit; inventory and entity only within their own domain. A later block change at
the same position still conflicts exactly as before.

**Verified**: `ConflictDomainTest` 5/5 in CI. After the fix, the SQLite crash-resume workflow
reported `resume applied=27648 of plan=27648` — full region coverage — and the MySQL 8.4.13
end-to-end job passed T49, T50 and T51.

### Fixed — a skipped record was reported as full success

`RecoveryEngine.execute()` builds work items only from applicable changes, so a
CONFLICT_SKIP, ALREADY_REVERTED, WORLD_MISSING or UNSUPPORTED decision never reached the
applier — and the operation finished with `skipped=0 conflicts=0` while matched records had
been left untouched. The plan's exclusions are now carried into the durable operation row and
the completion message. **Implemented; the dedicated end-to-end test (T52) is not yet
verified** — see the report.

### Fixed — MySQL had no bounded wait, so a locked database behaved differently

SQLite is opened with `busy_timeout=10000`: a blocked write is rejected after ten seconds and
the pipeline retries, logs and spills. MySQL inherited the server's
`innodb_lock_wait_timeout` of fifty seconds and had no socket timeout at all, so the identical
fault took five times longer to surface and a server that stopped answering could block the
writer forever.

`database.mysql` now sets `lock-wait-seconds` (default 10, derived from
`SQLITE_BUSY_TIMEOUT_MS`), `connect-timeout-ms` and `socket-timeout-ms` per session; `0`
restores the server's own behaviour. The retry/spill contract is unchanged.

**Verified**: `MysqlSessionWaitsTest` 5/5 in CI, and T39 (database unavailable) went from
timing out at 300 s on all three engines to passing on all three.

### Fixed — `awaitIdle` could report idle with a batch uncommitted

The writer moves records from the queue into a local batch list *before* adding them to
`inFlight`, so a predicate built from `queue.isEmpty() && inFlight == 0` can be satisfied while
a whole batch is still uncommitted; the spiller has the same window. Idle is now defined as
*every submitted record has reached a durable outcome* and enforced with
`written + spilled + dropped + replayFailed >= submitted` alongside the queue checks. Three
accounting paths were closed for that sum to mean anything: a record refused by a closed
pipeline is counted as submitted too; a replay re-submits its records; a partial replay is
counted in `replay_failed` and never in `replayed`.

Two durability holes were closed alongside: an interrupt during retry backoff abandoned the
batch uncounted (now spilled synchronously), and the paused writer discarded its record when
the put-back offer failed (now routed to the spill path).

**Verified**: `PipelineSettlementTest` 4/4 in CI. `/chronicle perf` exposes `idle` and
`replay_failed`.

### Added — real MySQL/MariaDB world lifecycle, and upgrade regression

The world-level suite is engine-neutral and now runs against real MySQL 8.0.46, MySQL 8.4.13
and MariaDB 11.4.14, not only SQLite. A new upgrade-regression workflow builds the released
1.2.0 jar from its tag, seeds real history with it, swaps in the current build over the same
data directory, and asserts every seeded row is byte-identical by full-column checksum, that
rollback and restore still work on those records, and that a second start neither re-migrates
nor rewrites anything.

**Verified**: upgrade regression 5/5 on SQLite, MySQL 8.0.46 and MySQL 8.4.13.

### FAWE block entities — still safely unsupported, now for sourced reasons

The earlier note that FAWE exposes no usable tile access was **wrong**: at 2.16.3 the NBT is
reachable via `IBlocks.tile(...)` and `FaweCompoundTag.linTag()`. Restoration nevertheless
stays refused, for two reasons read from the sources rather than assumed: there is no faithful
vanilla-NBT-to-Bukkit item bridge for the 1.20.5+ component model, and WorldEdit 7.3.9's
`BukkitWorld.setBlock` clears container contents *before* attempting the write and can drop
the NBT while returning `true`. See [`FAWE-INTEGRATION.md`](FAWE-INTEGRATION.md) section 5.

## 1.2.0

Released as [`v1.2.0`](https://github.com/supersuperconsolinosteffo-tech/CoreProtectFree/releases/tag/v1.2.0).
Jar `Chronicle-1.2.0.jar`, **13,237,711 bytes**, sha256
`57fc365714c804b14b536e67601387edf5601af1e15fa5a89a46a7065a4c9399` — **byte-identical** to the
artifact the real-server integration suite passed against, so the release is the tested
binary rather than a rebuild of it.

Production-readiness release. Two capabilities that were documented as unverified turned
out to be **broken**, not merely untested, and are now fixed and verified against real
servers. Schema stays **v4**; a 1.1.1 database opens unchanged.

### Fixed

- **MySQL and MariaDB could not initialise at all.** `CREATE INDEX IF NOT EXISTS` and
  `DROP INDEX IF EXISTS` are MariaDB-only; MySQL 8 rejects them with a syntax error. The
  partial index `... WHERE op >= 0` is rejected by both. Because `opIndexIsPartial()`
  answered `false` on every non-SQLite engine, `migrateTo4()` re-issued that invalid DDL on
  **every startup**. Indexes are now declared once and rendered per dialect
  (`Database.indexDdl`), with existence probed through JDBC metadata on server engines.
  Server engines get a full `(op)` index; the SQLite partial index and its measured space
  saving are unchanged.
- **No MySQL driver was bundled or probed.** A missing driver surfaced as
  `No suitable driver found` from inside a pool borrow. It is now detected before the pool
  is built and reported with the alternatives named. Chronicle still does not shade a
  MySQL driver: Paper ships `mysql-connector-j`, and a second copy would add megabytes and
  a second driver registration.
- **FAWE captured nothing, silently.** FAWE's `EditSessionBuilder.wrapExtent` discards a
  substituted extent unless its class matches `Settings.EXTENT.ALLOWED_PLUGINS`, whose
  default is `["com.example.ExamplePlugin"]`. The WorldEdit extent hook therefore ran,
  reported no error, and logged zero blocks. Chronicle now uses FAWE's own
  `IBatchProcessor` API. Two further facts were found by running it: the processor holder
  is *underneath* `ParallelQueueExtent`, not the extent itself, and the processor must be
  joined into the **shared** `BatchProcessorHolder` that FAWE hands to every worker queue.
  See [FAWE-INTEGRATION.md](FAWE-INTEGRATION.md).
- **`resume` could never have worked: the journal recorded no intended work.** Records were
  written only *after* a change was applied, so the journal described finished work and the
  remainder of an interrupted operation existed nowhere. Resume read every row, found each
  already satisfied by the world, and reported "nothing to do" while thousands of blocks
  were still unrestored. The journal is now **write-ahead**: the whole plan is persisted
  with `applied = 0` and both expected images before the first block is touched, and rows
  are flagged as they land. Resume reads the unapplied rows in plan order. Images are
  written once and rewritten only when the observed state differed, so undo fidelity is
  preserved and the common case updates a single integer. `PlanJournalTest` (2) and storage
  checks D23/D24 pin the contract, including a negative control that reproduces the old
  behaviour and asserts it yields an empty remainder.
- **Resume trusted a flag that a crash can outrun.** The journal commits synchronously;
  Minecraft saves the world periodically. A hard crash can lose world changes that were
  already flagged `applied = 1`, so verifying only unflagged rows would leave those positions
  unrestored. A real `kill -9` test showed 768 of 27,648 changes flagged applied while the
  world, reverted to its last save, had none of them. Resume now verifies **every** plan row
  against the world and re-applies any whose target is absent, in either direction of
  disagreement. The completed operation's applied total is recomputed from the journal rather
  than summed with the pre-crash counter, which would double-count those positions.
- **`awaitIdle` could report idle with records uncommitted.** It slept a fixed 40 ms after
  seeing empty queues and re-checked them. A drained batch inside an open transaction was
  counted in neither `queued` nor `written`, so the durability invariant was transiently
  false. Reproduced on MariaDB 11.4: `submitted=5000 written=4500 queued=0 spilled=0
  dropped=0`. Nothing was lost, but `onDisable` and the test harness both rely on this
  call. `LoggingPipeline` now tracks `inFlight` explicitly and `awaitIdle` requires it to
  be zero. The invariant is exact at every instant:
  `submitted = written + queued + inFlight + spilled + dropped`.

### Added

- **`FaweIntegration`** — per-session capture on FAWE worker threads with no Bukkit world
  access off-thread: world identity resolved once on the starting thread
  (`Recorder.WorldRef`), a palette→material table built at attach, block data from FAWE's
  immutable palette. Captures before **and** after state, correct attribution, one session
  id across chunks, and multi-chunk batches. Identical section re-submissions are
  suppressed by a before+after fingerprint; every position is still compared exactly.
- **`/chronicle resume <id>`** — applies the verified remainder of an interrupted
  operation, reconstructed from the write-ahead plan journal. A position already holding the after image is skipped; one holding the before
  image is applied in journal order; one holding neither is a **conflict that refuses the
  whole resume** with an explanation. Container/inventory/entity records are reported as
  not verifiable rather than guessed at. Every attempt is journalled, including one that
  applies nothing.
- **Block-entity honesty for FAWE edits.** Records are tagged `tileBeforeUnknown` /
  `tileAfterUnknown`, and recovery **refuses** the affected direction as a conflict instead
  of writing an empty container over the original contents. The refusal is direction-aware:
  `stone → chest` is still fully rollbackable.
- **`WorldApplier.Result.conflict(...)`** — a deliberate refusal is now counted and reported
  separately from an ordinary skip.
- **Integration visibility in `/chronicle status`** — which editor integration attached and
  its live counters (captured, sessions, duplicate sections, tileUnknown, errors,
  unsupported extents).
- **`in_flight` in `/chronicle perf`**, and `engine_product` / `engine_version` recorded in
  `chr_meta` and logged at startup.
- **Real-engine storage verification** — `tools/verify/DatabaseCompatVerify.java`, 22 checks
  against the production storage classes, run by a new workflow on SQLite, MySQL 8.0,
  MySQL 8.4 and MariaDB 11.4 service containers.
- **FAWE real-server workflow** — Paper + the pinned, checksum-verified FAWE 2.16.3 Paper
  asset, installed *instead of* WorldEdit, running T43–T48.
- **Regression tests** — `DialectPortabilityTest` (4) asserts the DDL rule without a
  database and includes a negative control against the old form; `PipelineIdleTest` (2)
  takes the SQLite write lock so the mid-transaction window is deterministic rather than
  timing-dependent.

### Verified

All seven workflows green on the released commit.

| Suite | Result | Evidence |
|---|---|---|
| Build (Maven, Java 21) | PASSED | — |
| Unit tests | **61 passed**, 0 failures | `ci-reports/unit-tests.md` |
| Paper API matrix + hygiene | PASSED | `ci-reports/compat-*.md` |
| Real-server integration | **45 tests, 45 passed** (T33 needed one disclosed retry) | `ci-reports/integration.md` |
| FAWE real-server (Paper 1.21-130 + FAWE 2.16.3) | **7/7**, no retries | `ci-reports/fawe-integration.md` |
| Crash-resume real-server | **5/5**, no retries | `ci-reports/resume-integration.md` |
| Storage — MySQL 8.0.46 | **24 passed, 0 failed** | `ci-reports/db-mysql-8.0.md` |
| Storage — MySQL 8.4.13 | **24 passed, 0 failed** | `ci-reports/db-mysql-8.4.md` |
| Storage — MariaDB 11.4.14 | **24 passed, 0 failed** | `ci-reports/db-mariadb-11.4.md` |
| Storage — SQLite 3.41.2 | **22 passed, 0 failed, 2 not run** (server-only checks) | `ci-reports/db-sqlite.md` |

The crash-resume evidence, verbatim:

```
[PASS] T49-resume-after-crash
       op=1 plan=27648 applied=768 pending=26880   (flags at the moment of the kill)
       region fully air=False, centre still bricks=True
       "Operation 1 (INTERRUPTED): 27648 pending, 0 already applied, 0 conflicts"
       "Resume started as operation 2, applying 27648 verified change(s)"
       resume applied=27648 of plan=27648         (whole-region comparison: every block)
[PASS] T50-resume-idempotent
       "Operation 1 (COMPLETED): 0 pending, 27648 already applied, 0 conflicts"
       "Only an INTERRUPTED operation can be resumed."   world unchanged
[PASS] T51-resume-refuses-conflict
       "Operation 3 (INTERRUPTED): 27647 pending, 0 already applied, 1 conflicts"
       "record 82944 at world 1212,-57,1200: world holds minecraft:gold_block,
        expected either minecraft:bricks or minecraft:air"
       "Refusing to resume: the world no longer matches the journal..."
```

### Not changed

- Schema version **4**. No table, column or row change. A 1.1.1 database opens unchanged.
- Folia, Spigot/Bukkit and MultiPaper remain **unsupported**; the safe self-disable is
  untouched.
- FAWE stays **optional**. Nothing from it is shaded; the class is never loaded when absent.
- The cycle-2 performance work is untouched on the capture path. The FAWE path is new code
  and is **not** claimed to match the WorldEdit path's per-event cost.

## 1.1.1 — superseded

Released as [`v1.1.1`](https://github.com/supersuperconsolinosteffo-tech/CoreProtectFree/releases/tag/v1.1.1).
Jar `Chronicle-1.1.1.jar`, 13,206,082 bytes, sha256
`239d5cd1f192832f34d76f150369366effc73271026f942cd8be081c60a9e5c6` — byte-identical to the
artifact the CI real-server suite passed 41/41 against with no retries.

Correctness release for the **measurement** path, plus a test-harness fix. No change to
capture, storage, schema or any logged record: schema stays **v4** and a 1.1.0 database
opens unchanged.

### Fixed

- **`perf reset` produced understated per-event costs.** It cleared `enqueueNanos` and the
  allocation baselines but not the denominators, which are lifetime counters. Every
  window after the first divided a one-window numerator by a count covering all windows
  so far — understated by exactly 2× on the second and 3× on the third. `enqueue_us` now
  divides by `enqueue_samples`, cleared by the same reset. `submitted` is untouched, so
  the durability invariant `submitted = written + queued + spilled + dropped` is
  unaffected.
- **The published cycle-2 figures were corrected.** Allocation/event is
  5,015.15 → 3,542.46 (**−29.4%**, unchanged — the ratio cancelled). Producer cost/event
  is 1.811 → 0.494 µs (**−72.7%**, previously published as −77.2%, which also quoted rep 3
  as a median). Absolute bytes/event were about half their true value. Disk, table size,
  query latency, migration and all correctness results are unaffected. Full account and
  the old values: [METRIC-CORRECTION.md](../benchmarks/cycle2/METRIC-CORRECTION.md).

### Added

- `perf` exposes `enqueue_samples` and `enqueue_nanos`, so `enqueue_us` can be verified:
  it must equal `enqueue_nanos / enqueue_samples / 1000`.
- `PerfWindowTest` pins that identity exactly. A negative control against the old code
  fails it by ~101×; the first version of the test did not, and was replaced.

### Harness

- `dig()` now treats the server as the oracle: it confirms with `/execute if block` that
  the block is gone, instead of trusting the client's `ok` flag. `bot.dig()` resolves
  happily on a stale cached target without breaking anything. Retries step outside view
  distance and back, because re-teleporting to the same spot resends no chunks.
- T30/T12 assert world state through the server rather than the client cache, which reads
  `None` for a chunk never sent to the client and stale for one already seen.

## 1.1.0


Released as [`v1.1.0`](https://github.com/supersuperconsolinosteffo-tech/CoreProtectFree/releases/tag/v1.1.0).
Superseded by 1.1.1, which corrects the measurement window; the performance figures below
are the corrected ones.
Jar `Chronicle-1.1.0.jar`, 13,205,927 bytes, sha256
`f2267af7d2b1c102460a4dc93da5e947298125b4e65f69c3f78c0b059ae20e3e` — byte-identical to the
artifact the CI real-server suite passed 39/39 against. Builds are reproducible
(`project.build.outputTimestamp`), so the checksum ties to the tested commit.

Performance release. **Schema v4** — indexes only; no table, column or row is altered, and
a 1.0.1 database is migrated automatically on first start. Every existing record stays
byte-identical, queryable and reversible.

### Performance (measured, median of 3, fresh database)

| Metric | 1.0.1 | 1.1.0 | Change |
|---|---|---|---|
| Bytes allocated / event | 5,015.2 | 3,542.5 | **−29.4%** |
| Marginal disk bytes / row | 354.2 | 254.6 | **−28.1%** |
| Producer cost / event | 1.811 µs | 0.494 µs | **−72.7%** |
| Event table bytes (~463k rows) | 92.7 MB | 44.1 MB | **−52.5%** |
| Actor lookup, newest 200 | 612.082 ms | 0.486 ms | **1,259× faster** |

Whole-process CPU and throughput did **not** improve measurably; Chronicle frames were
only 4.21% of baseline execution samples. No overall-server speedup is claimed.

These per-event figures are **corrected**: `perf reset` cleared the numerators but not the
lifetime denominators, understating repetitions 2 and 3 by 2× and 3×. The allocation
reduction is unchanged; the producer reduction is −72.7%, not the −77.2% first published.
See [METRIC-CORRECTION.md](../benchmarks/cycle2/METRIC-CORRECTION.md).

### Changed

- **Payload format v2.** One-byte keys for known fields, varint lengths and integers,
  elided `minecraft:` namespace, and canonical UUID text stored as 16 raw bytes. A
  WorldEdit payload went 131 → 32 bytes. The format is self-describing: the version byte
  is the first byte of every payload, so **v1 and v2 rows coexist in one column with no
  schema change and no rewrite**. The v1 reader is retained verbatim.
- **Default block-data strings are omitted** when provably equal to the material's default
  state. `WorldApplier.targetImage` already reconstructs exactly that string from the
  material id, so restore output is unchanged. Non-default states (orientation, open, lit,
  waterlogged, …) are stored verbatim; T33 proves this end-to-end with exact rollback.
- **Schema v4:** `ix_event_op` is now partial (`WHERE op >= 0`), and
  `ix_event_actor_seq (actor, seq)` was added alongside `(actor, time)`. Queries touching
  `op` now state `op >= 0` so the planner can use the partial index.
- Per-event allocation removed from the capture path: material keys and default block-data
  strings cached per material; world identity cached per world; actor/world lookups use a
  field-comparing memo; the activity aggregate uses a typed key instead of a concatenated
  String that was split and parsed back into six integers.

### Fixed

Both are pre-existing defects in the overflow path (present since 1.0.0), found by the
new failure-injection tests. See `benchmarks/cycle2/STAGE5-FAILURE-INJECTION.md`.

- **A spill/replay restart could issue the same sequence number twice.** The capture
  counter was re-seeded from `MAX(seq)` in the database, but spilled records never
  reached the database, so the seed sat below numbers already handed to records in the
  spill file. After replay, new captures reused those numbers: a measured episode left
  6 duplicate `seq` values (619 in an earlier, longer run). `seq` is the ordering key for
  rollback, restore and `seq > ?` windows, so duplicates made that order ambiguous.
  Replayed numbers are now claimed before any new capture, monotonically.
- **A full disk reported lost records as both spilled and dropped.** `spilled` was
  incremented before the buffered stream was flushed, so records that a failing close
  then lost were counted as saved *and* as dropped, and the counters could not be
  reconciled. Records are now counted as spilled only after a successful flush, `sync()`
  and close — which also makes the spill durable against power loss rather than merely
  handed to the page cache. Failure path only; the happy path is unchanged.

### Added

- **`/chronicle perf`** (permission `chronicle.perf`, default op): machine-readable
  pipeline counters — queue depth and peak, batch and capture-to-commit latency
  percentiles, drop/spill/failure counts, and exact per-thread allocation. `perf reset`
  clears the windows without touching records.
- Write-latency percentiles and queue-pressure metrics, which 1.0.1 could not report at
  all (it exposed only `lastBatchMs`).
- Offline verifiers: `tools/verify/CodecVerify.java` (22,136 checks),
  `HistogramVerify.java` (210,233 checks), `MigrationVerify.java` (4,864 checks on a copy
  of a real 1.0.1 database).
- `tools/index_study.py`, `tools/storage_report.py`, `tools/payload.py` (an independent
  payload decoder used by tests), `tools/instrument-baseline.py`.
- Real-server tests T33–T38: non-default block-state fidelity with exact rollback, v1/v2
  coexistence, an 8,192-block burst with exact accounting, two concurrent actors, perf
  counter reconciliation, and burst durability across a graceful restart.
- Real-server failure-injection tests T39–T42: database held unwritable by another
  process, a worker exception raised inside the writer's transaction, a genuinely full
  spill sink (`/dev/full`, real ENOSPC), and sequence-uniqueness across a replay
  restart. The recoverable cases must lose **zero** records; the unrecoverable case must
  report every lost record at ERROR/SEVERE and keep the server up.
- The suite now restarts the server itself after the tests that stop it, so all 42 tests
  run in a single invocation, locally and in CI.

### Upgrade notes

- Drop in the jar and restart. The migration runs automatically and is **resumable**: an
  interrupted migration is detected from the stored index DDL, not from the version
  marker, and completed on the next start.
- **Back up first**, as with any release. The migration only touches indexes, and the
  verification proves row-level identity, but a backup is still the right practice.
- Downgrade is data-safe: a 1.0.1 build reads every v4 record normally. Its unguarded
  `WHERE op = ?` query would not use the partial index and would scan — a performance
  difference on a rare query, not a correctness problem. **v2 payloads are not readable by
  1.0.1**, so a downgrade after new events have been written loses access to those
  payloads. Treat 1.1.0 as a one-way upgrade for newly captured data.

## 1.0.1 — superseded

Correctness release. **No schema change** — a 1.0.0 database is opened unchanged.

### Fixed

- **Inventory undo could overwrite the wrong player's inventory.** Journal replay fell
  back to the name of whoever ran `/chronicle undo` when the journal record carried no
  event, so an administrator undoing another player's inventory transaction had their
  **own** inventory replaced with the other player's items. The owner is now resolved
  from the original event id; an unresolvable owner is skipped, never guessed. (T32)
- **Inventory changes were settled one tick late.** `runTask` fires on the following
  tick, widening the attribution window by up to 50 ms, so a hopper or another plugin
  mutating the same inventory could be blamed on the clicking player. Settling now uses
  Paper's `ServerTickEndEvent`, with the scheduled task kept only as a fallback.
- **Manual purge bypassed the retention interlock.** The command constructed a throwaway
  `RetentionService`, leaving the running flag false and the purged-since-start counter
  untouched, so a scheduled purge could overlap a manual one and `/chronicle status`
  never reflected manual deletions. Both paths now share one instance guarded by an
  atomic interlock; a busy purge reports a clear message instead of throwing.

### Verified

30/30 unit tests, **32/32 real-server tests** (T32 added), 26/26 CI integration tests on
a clean runner, SpotBugs 283 findings with `MT_CORRECTNESS` empty. The 1.0.0 benchmark
figures are retained as-measured and have not been re-run.

## 1.0.0 — superseded by 1.0.1

**Superseded.** This build predates the three fixes above; in particular, undoing
another player's inventory transaction could overwrite an administrator's own
inventory. Use 1.0.1. It already contained the write-lock fix, `/chronicle version`,
the release workflow and the reproducible offline jar.

First public release. Everything is free: no donation keys, licence checks, paid
unlocks or artificial restrictions.

### Added

- Block, natural-process, container, inventory, item, entity, sign, session and
  username capture with explicit causation. Environment actors are used when causation
  is unknown; nearby players are never guessed.
- Inspector with configurable tool, block/adjacent/container inspection and clickable
  paginated chat output.
- Lookup with multi-actor, time (absolute, relative, ranged), world, radius, coordinate,
  material, category, action and text filters; include/exclude; safe limits; saved
  named queries.
- Rollback and restore with sequence-based chronological ordering, dry-run previews,
  conflict detection and `SKIP`/`ABORT`/`OVERWRITE` policies, batching, progress,
  cancellation, journaling and undo.
- Slot-exact inventory restore with item components preserved.
- Named checkpoints (create/list/restore/delete/verify).
- Heatmaps and top-actor aggregation.
- Read-only web dashboard, off by default, token-authenticated with sessions, rate
  limiting, CSRF protection and a strict CSP.
- Integrity verification and an append-only-style SHA-256 operation chain (tamper
  **evidence**, not tamper proofing).
- Read-only CoreProtect SQLite import with dry run, resumable watermarks, dedupe and
  post-import checks.
- Retention and manual purge — equivalent to CoreProtect's donation-gated auto-purge,
  free here.
- Public async API with explicit threading contracts.
- Full English and Italian localization (156 keys each, no hardcoded messages).
- WorldEdit 7.3.9 integration, tested.
- SQLite (WAL) backend; MySQL/MariaDB implemented but untested.

### Fixed during development (found by testing, not by inspection)

1. **WorldEdit captured nothing** — wrong `EditSession` stage (`BEFORE_HISTORY` instead
   of `BEFORE_CHANGE`). A 75-block edit logged 75 rows in CoreProtect and 0 here.
2. **Container double-counting** on same-tick multi-click interactions.
3. **Whole-stack REMOVE+ADD** emitted for a simple count change; now a signed delta.
4. **Audit chain broke under concurrency** — the chain hashed counters that `finish()`
   rewrites, orphaning successors. Chain now covers immutable identity; outcome sealed
   separately (schema v2). Legacy rows keep the v1 formula so their tamper evidence is
   preserved rather than laundered.
5. **Imported rows all had `seq = 0`** — the importer now merge-sorts source tables by
   `(time, rowid)` and assigns real global sequences.
6. **Import failed on a real CoreProtect 24.1 database** — `co_sign` has no `rolled_back`
   column and carries 8 lines plus colour/waxed/face. Projections are now schema-adaptive.
7. **`rowid` lookup threw** on tables with an `INTEGER PRIMARY KEY`; aliased explicitly
   and read positionally.
8. **Multi-block partner loss** — breaking a door logged only the broken half, making the
   other half unrecoverable.
9. **Two query-plan defects** found by the benchmark: a full index scan on point lookups
   (9.967 ms → 0.008 ms) and a regression on time-filtered counts (13.012 ms → 1.839 ms
   after a covering index). Both indexes ship in schema v3.
10. **Write-path deadlock risk** found by SpotBugs: the global write lock was released
    *after* connection cleanup, so a throwing rollback or pool release would skip the
    unlock and silently stop all logging. The unlock now sits in its own outer `finally`.
11. **Inventory undo targeted the wrong player** — journal replay used the name of
    whoever typed `/chronicle undo` when the record carried no event, so undoing another
    player's inventory transaction would overwrite the *administrator's* inventory.
    The owner is now resolved from the original event id, or the change is skipped.
12. **Inventory settle point was one tick late** — `runTask` fires on the next tick,
    widening the attribution window by up to 50 ms. Settling now uses Paper's
    `ServerTickEndEvent`, with the scheduled task as a fallback only.
13. **Manual purge bypassed the retention interlock** — the command built a throwaway
    service, so a scheduled purge could overlap it and status counters missed manual
    deletions. One shared instance, an atomic interlock, and a `purge.busy` message.

### Added after the first release candidate

- `/chronicle version` (aliases `ver`, `v`), readable by everyone, reporting plugin
  version, schema version, storage backend, server build and active integrations.
- `release.yml`: tag/pom version agreement gate, `mvn verify`, per-jar SHA-256 checked
  with `sha256sum -c` before upload, generated notes stating runtime vs compile-only
  coverage.
- Byte-reproducible offline jar (`tools/package.py` pins entry timestamps and modes).

### Known limitations at release

- Folia, Spigot/Bukkit, MultiPaper: **unsupported**.
- FastAsyncWorldEdit: **unsupported** (softdepend only, capture unverified).
- PostgreSQL, DuckDB, ClickHouse: **unsupported**.
- MySQL/MariaDB: implemented, **untested**.
- Imported CoreProtect container/item metadata: preserved but **not restorable**.
- Interrupted operations are marked and preserved, **not auto-resumed**.
- Queue saturation/spill replay, disk-full, DB-loss, world-unload and API-flood
  scenarios have **no automated tests**.
- The public API has no external-consumer test.

See [TESTING.md](TESTING.md) for the full pass/fail/not-run table.
