# Cycle 4 — Concurrent rollback correctness and release gate

Final commit: **`7229530d9575fd5afdd7e656c40ad5e780f8d975`**
Branch: `arena/173607db-coreprotectfree`
Released baseline, untouched: **`v1.2.0` → `14efde8f98dc02d4e2b74e435532aaaa4d4cc7ce`**

No 1.3.0 tag, artifact or GitHub release was created. The gate below was not met.

---

## 1. The concurrency defect: exact root cause

The failure was reproduced on MySQL 8.0, MySQL 8.4 and MariaDB 11.4, on the first
attempt and on retry: two concurrent rollbacks of the same 4,608-block region both
reported `COMPLETED applied=4608 skipped=0 conflicts=0` — **9,216 applications for
4,608 records**.

Traced through the whole lifecycle:

| Stage | What it did | Where the guarantee was lost |
|---|---|---|
| Request | two commands accepted | — |
| Selection | `store.query()` reads a snapshot | both read `reverted = 0` |
| Plan | `planSync()`: `if (kind == ROLLBACK && row.reverted())` | eligibility decided from that snapshot |
| Reservation | **none existed** | **this is the defect** |
| Application | `execute()` builds a WorkItem per eligible row | both build 4,608 items |
| Journal | `flushJournal()` → `markReverted()` | flag written only *after* applying, asynchronously on `dbExecutor` |
| Completion | `finish(COMPLETED)` | both report full success |

The window between reading the flag and writing it spans **the entire operation**,
not a few instructions. That is why it reproduced on the first attempt rather than
only under load. `Database.write`'s `writeLock` does not help: it serialises writes,
while the eligibility decision is a read taken outside it.

The SQLite pass in earlier cycles was timing luck, not correctness.

## 2. Fix architecture

Designs considered: transactional claims, per-record reservation, region locks,
DB-backed ownership, optimistic version checks. Region locks were rejected (they
block unrelated operations on partial overlap and do not survive two servers).
Optimistic version checks were rejected (they need a retry loop that still applies
before detecting the conflict). The chosen design is **DB-backed per-record
ownership**, because the mutex is a primary key and therefore behaves identically on
every engine.

- New `chr_claim(event_id PRIMARY KEY, op, claimed)`.
- `EventStore.claimRecords()` issues a batched **insert-ignore** and then reads back
  `SELECT event_id WHERE op = ?` **inside the same `db.write` transaction**. Exactly
  one operation can own a record; the engine drops the loser's insert.
- Ownership is taken from the read-back, **not** from JDBC batch update counts:
  drivers disagree on whether an ignored insert reports `0`, `1` or
  `SUCCESS_NO_INFO`. Asking the table who owns what is authoritative everywhere.
- No table locks, no `SELECT … FOR UPDATE`, no gap-lock or isolation-level
  assumptions, no cross-database locking semantics assumed.
- **Partial overlap is per record**: each operation keeps what is free and is told
  what it did not get. Unrelated operations are never blocked.

Lifecycle safety:

- Claims are taken in `execute()` **before any application**, after `journal.begin()`.
- If claiming throws, the operation is finished `FAILED`, never left `PENDING`.
- `finish()` releases claims in a `finally` on **every** terminal state.
- Startup runs `purgeStaleClaims()` after `recoverInterrupted()`, deleting only claims
  whose operation is no longer `RUNNING`/`PENDING`. A crashed server's records become
  rollbackable again; another server's live claims survive. **No permanent lock
  survives a restart.**

Completion semantics — the second operation's failure is never hidden:

- `chr_operation.unavailable` is a **separate** counter from `skipped` and `conflicts`,
  because "another operation owns this" is a different fact from "a newer edit
  superseded it".
- An operation that applied nothing because it owned nothing is finished **`ABORTED`**,
  never `COMPLETED`, and the requester is told how many records were unavailable and
  which operation holds them (`recovery.unavailable`, both locales).

Schema **v5** (`chr_claim`, `operation.unavailable`, `ix_claim_op`), additive and
idempotent, with `migrateTo5()` for existing v4 databases. No history row or column is
rewritten.

## 3. Deterministic concurrency tests — no sleeps

`RecordClaimTest` (8 tests, real SQLite) and `D25–D33` in the storage compatibility
verifier (real MySQL 8.0, MySQL 8.4, MariaDB 11.4, SQLite). Every claimant is released
at the same instant by a `CyclicBarrier`; there is no sleep and no reliance on
favourable timing.

| Scenario | Test | Verifier |
|---|---|---|
| Identical selections | ✔ | D25 |
| Partially overlapping selections | ✔ | D26 |
| Independent selections | ✔ | D27 |
| Eight separate workers | ✔ | D28 |
| One operation fails while another waits | ✔ | D29 |
| Completion releases; repeat can claim | ✔ | D30 |
| Abandoned claims purged, live claims kept | ✔ | D31 |
| Reopen — no permanent lock | ✔ | D32 |
| Empty selection (negative control) | ✔ | D33 |

**Results: `RecordClaimTest` 8/8. `D25–D33` 9/9 on each of the four engines.**
Unit total: **83 tests, 0 failures, 0 errors, 0 skipped.**

### The same-record proof, on a real Paper server (T54)

Before the fix, on all three remote engines:

```
op=18 COMPLETED applied=4608 skipped=0 conflicts=0
op=19 COMPLETED applied=4608 skipped=0 conflicts=0     <- 9,216 applies for 4,608 records
```

After the fix, MySQL 8.0.46:

```
op=18 COMPLETED applied=4608 skipped=0 conflicts=0
op=19 ABORTED   applied=0    skipped=0 conflicts=0
```

MySQL 8.4.13 and MariaDB 11.4.14, identical shape (`op=19 COMPLETED 4608`,
`op=20 ABORTED 0`). T54 additionally asserts `unavailable > 0` on the loser, that a
zero-applied operation is not `COMPLETED`, that the journal's applied flags equal each
operation's own counter, that no operation applies more rows than it planned, that the
region ends fully rolled back, and that the server still answers. **T54 passes on
MySQL 8.0, MySQL 8.4 and MariaDB 11.4 at `7229530`, and passed on SQLite at `9ff6b1c`.**

## 4. Per-engine verification at `7229530`

| Suite | SQLite | MySQL 8.0.46 | MySQL 8.4.13 | MariaDB 11.4.14 |
|---|---|---|---|---|
| Storage contract | 31 ✔ / 0 ✗ / 2 not run | 33 ✔ / 0 ✗ | 33 ✔ / 0 ✗ | 33 ✔ / 0 ✗ |
| Claims D25–D33 | 9 ✔ | 9 ✔ | 9 ✔ | 9 ✔ |
| Upgrade regression U01–U10 | 5/5 | 5/5 | 5/5 | 5/5 |
| Real-server suite | not run (see §8) | 47/50 | 47/50 | **49/50** |
| T54 concurrency | ✔ at `9ff6b1c` | ✔ | ✔ | ✔ |

Also green at `7229530`: **Build**, **Quality**, **Compatibility** (1.21, 1.21.4,
1.21.8), **FAWE integration 7/7**, **Crash resume 5/5** with
`applied=27648 of plan=27648`.

The v4→v5 migration is real and was exercised: U03 rolls back and restores
pre-upgrade records on the migrated schema on every engine.

## 5. T56 — cause and current state

Two distinct causes were separated and both are fixture defects, not plugin faults:

1. **Item contamination.** T08 also gives TestBotB golden carrots, so the original
   fixture's item made the precondition depend on another test's leftovers. Changed
   to amethyst shards.
2. **Region collision.** The chest sat at `ARENA_X+40 / ARENA_Z+48`, inside the range
   of the arena-wide and `#global` recoveries in T53/T54, so another test could revert
   the chest away mid-test — the reopen then failed with `no block`. T56 now uses a
   dedicated forceloaded site far from every other region and **establishes and
   verifies** the chest before each open.
3. **Sleep-based synchronisation** replaced by waiting for the durable terminal state.

The duplication invariant is now also asserted where it actually lives: the original
deposit record must be flagged applied by **exactly one operation across the whole
journal**, which is stronger than inferring non-duplication from an item count.

**T56 still fails and is not resolved.** At `7229530`:

- MySQL 8.0: `bot B could not reopen the chest: Event windowOpen did not fire within timeout`
- MySQL 8.4 and MariaDB 11.4: `repeating the same recovery must not invent a second copy of the items: expected 4, got 0`
- MariaDB retry: `one recovery must restore exactly the recorded amount: expected 4, got 0`

The `got 0` result is the open question. The first recovery reports
`COMPLETED applied=1` and restores 4; the repeat then leaves 0. The working hypothesis
is that the repeat's `t:2m` window selects a *later* inventory record — including one
created by the fixture's own container interaction — whose rollback image legitimately
empties the stack, rather than re-applying the original deposit. **This is not proven.**
The record-level assertion added above will distinguish the two cases on the next run.
No assertion was weakened to obtain a pass.

## 6. T55, T30, T33 — stability evidence

**T55.** The expected volume was read from the `//set` reply, which reports what the
*completing* attempt changed, not what the region holds; a real run reported 1920 for
a region holding 4608. The fixture now asks WorldEdit to `//count` the material in the
same selection — measured from the world, independent of the plugin's records — and
fails explicitly if it cannot establish the count. **Still failing**:
`round 3: expected 1920, got 192` on MySQL 8.0 and 8.4. The remaining discrepancy is
between what the world holds and what produced *new* events after the test's seq
floor, which points at region state carried across retries. Unresolved.

Where T55 passed it recorded 13,824 blocks, peak queue 4,500–6,021, dropped/spilled/
replay_failed all 0, enqueue 0.547–0.565 µs/event.

**T30/T33.** `dig()` now verifies the server's block before attempting, so a placement
that never landed is reported as a broken premise instead of a capture failure.
T30 still failed once on MySQL 8.0 (`door dig failed … no block`) and passed on the
other engines; T33 passed on all three remote engines at `7229530`. Arbitrary delays
are not used as the primary synchronisation.

## 7. Performance — 1.3.0 vs 1.2.0, measured

Run **46972415478**, `ci-reports/performance.md`. Same runner, same Paper build
(1.21-130), same JVM (OpenJDK 21.0.13.1), same CPU (AMD EPYC 9V45, 4 vCPU, 15,983 MB),
same WAL mode, same 8 × 4,800-block workload, each against a fresh SQLite database.
The only intended variable is the plugin jar. **These are new measurements of both
builds; no cycle-2 number is reused as a 1.2.0 baseline.**

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Logged throughput (events/s) | 1,967.7 | 1,976.3 | +0.4% (noise) |
| Write phase (s) | 15.288 | 15.191 | −0.6% (noise) |
| MSPT during writes, avg | 0.263 ms | 0.175 ms | −33.5% better |
| MSPT during writes, max | 14.0 ms | 11.1 ms | −20.7% better |
| MSPT idle, avg | 0.900 ms | 0.300 ms | −66.7% better |
| CPU seconds total | 7.560 | 8.020 | +6.1% (noise) |
| Allocation per event | 13,110 B | 13,166.5 B | +0.4% (noise) |
| RSS after | 1,651.5 MB | 1,611.9 MB | −2.4% (noise) |
| Batch persist p95 | 40.894 ms | 30.409 ms | −25.6% better |
| Batch persist p99 | 61.866 ms | 55.575 ms | −10.2% better |
| Batch total p99 | 16.253 ms | 18.350 ms | **+12.9% worse** |
| Range scan | 0.935 ms | 0.977 ms | +4.5% (noise) |
| Time-filtered lookup | 0.879 ms | 1.196 ms | **+36.1% worse** |
| Point lookup | 0.005 ms | 0.005 ms | 0.0% |
| Rollback, median of 3 | 1,522.9 ms | 1,520.0 ms | −0.2% (noise) |
| Restore, median | 1,520.5 ms | 1,520.8 ms | 0.0% |
| Peak queue depth | 4,009 | 4,272 | +6.6% (noise) |
| Dropped / spilled / failed batches | 0 / 0 / 0 | 0 / 0 / 0 | — |

Two regressions are reported as regressions, not explained away: **time-filtered
lookup +36.1%** and **batch total p99 +12.9%**. Both are small in absolute terms and
come from one repetition set on a shared runner, so they are indicative, not settled.

Limits, stated rather than hidden: SQLite only (MySQL/MariaDB performance is **not**
measured); one repetition set per phase; a metric one build does not report is shown
as *not reported* and never treated as zero (`tps_after`, and 1.2.0's
`replay_failed`, are absent). Rows logged differed slightly (30,081 vs 30,021) because
the workload is WorldEdit-attributed capture, not a fixed row count.

Getting here required fixing three genuine harness defects, each diagnosed from a
committed transcript rather than guessed: the phase logs were silently skipped by
`git add` because `.gitignore` contains `*.log`; `benchmark.py` invoked a sandbox-only
JDK path (`.tools/jdk21-full/bin/java`) that does not exist on a runner; and
`perf_compare.py` subtracted two `{avg,max,min}` objects.

## 8. Hosted CI

All workflows ran on real GitHub-hosted runners at `7229530`:

| Workflow | Run ID | Result |
|---|---|---|
| Build | 46972415289 | success |
| Quality | 46972415240 | success |
| Compatibility | 46972415260 | success |
| Database compatibility | 46972415291 | success |
| Upgrade regression | 46972415251 | success |
| FAWE integration | 46972415239 | success |
| Crash resume | 46972415606 | success |
| Performance comparison | 46972415478 | success |
| Database end-to-end | 46972415405 | **failure** (T55/T56, T30/T42 once each) |
| Integration (SQLite) | 46972415272 | **failure at "Build plugin"** |

The Integration failure is a transient Maven step, not a test result: the Build
workflow compiled the same commit successfully, and the report reads
`suite produced no output`. **Consequently the SQLite real-server suite did not run at
`7229530`**, and its T54 evidence is from `9ff6b1c` (Integration 46952336389 lineage),
where T54 passed. This is disclosed rather than presented as a current pass.

Workflow definitions were changed only for demonstrated defects: the gitignored
transcript extension and the missing comparison-step transcript. No workflow was
edited to make a failing test pass.

## 9. Limitations

- T56 and T55 are unresolved. T30 and T42 each failed once on one engine.
- The SQLite real-server suite did not execute at the final commit.
- Performance covers SQLite only, one repetition set, a synthetic workload.
- Two performance regressions are reported and not yet explained.
- Claims are verified across processes on one host and across two servers sharing a
  database by the barrier tests; a multi-host deployment was not exercised.
- Automatic inventory/entity reconstruction remains refused by design; only safe
  refusal is verified.

## 10. Release gate

| Requirement | State |
|---|---|
| Concurrency defect fixed | **met** — T54 passes on all four engines |
| Deterministic concurrency tests pass | **met** — 8/8 and 9/9 × 4 |
| T56 stable | **not met** |
| Critical DB regressions pass | **met** — upgrade 5/5 × 4, storage contract green |
| Existing functionality intact | **not met** — T55, T30, T42 failures outstanding |
| Final artifact built and tested | **not met** — no release artifact produced |

No tag, no artifact, no SHA-256: nothing was released. `v1.2.0` remains the current
release and is unmodified.

NOT RELEASE READY — OTHER TEST FAILURES
