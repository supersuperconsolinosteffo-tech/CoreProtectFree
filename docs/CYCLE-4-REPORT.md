# Cycle 4 — Regression closure after the concurrency fix

Final candidate commit: **`6fde61f2801ad6c32b24008d85e16740cbc55c1b`**
Branch: `arena/173607db-coreprotectfree` (session branch; no separate branch was created)
Released baseline, untouched: **`v1.2.0` → `14efde8f98dc02d4e2b74e435532aaaa4d4cc7ce`**

No 1.3.0 tag, artifact or release was created.

---

## 1. The concurrency fix is preserved and re-verified

Nothing in this stabilization cycle touched `chr_claim`, the transactional
insert-ignore, the read-back ownership check, terminal-state release, or the startup
purge of abandoned claims. They are byte-for-byte the implementation that was proven
earlier, and their tests were not relaxed.

Re-run **after every change**, at the final commit `6fde61f`, on all four engines:

| Engine | First operation | Second overlapping operation |
|---|---|---|
| SQLite | `op=17 COMPLETED applied=4608` | `op=18 ABORTED applied=0` |
| MySQL 8.0.46 | `op=18 COMPLETED applied=4608` | `op=19 ABORTED applied=0` |
| MySQL 8.4.13 | `op=19 COMPLETED applied=4608` | `op=20 ABORTED applied=0` |
| MariaDB 11.4.14 | `op=18 COMPLETED applied=4608` | `op=19 ABORTED applied=0` |

4,608 records, 4,608 applications, zero double-applies, on every engine.
`RecordClaimTest` **8/8**; verifier `D25–D33` **9/9 on each engine**; unit suite
**83 tests, 0 failures, 0 errors, 0 skipped**.

## 2. T56 — root cause

The forensic dump added for this cycle produced the decisive evidence. On MySQL 8.0
at `d3f407f`:

```
id=117926 seq=113420 action=remove amount=-4 slot=0 reverted=1
          journal=[{'op': 21, 'applied': 1}]  claim=[]
op=21 ROLLBACK COMPLETED applied=1 skipped=0 conflicts=0 unavailable=0
[t56] after first recovery: server=0 client=0
```

The operation applied the correct record and reported success, yet the **server** held
zero items. Reading the bot's inventory alone could never have shown this.

Tracing the apply path explains it. `RecoveryTask.planRecord()` deliberately leaves
`before`/`after` **null for every non-BLOCK category** — the images only exist once the
change has been applied. A fresh inventory rollback therefore goes through
`WorldApplier.applyPlayerInventory`, which restores into **the slot recorded on the
event** via `addToSlot(inv, row.slot(), item, amount)`. That method succeeds only if the
target slot is empty or holds a similar stack; otherwise it refuses.

The fixture never controlled that slot. It gave four shards to a player whose hotbar
still held whatever earlier tests had left, so the slot the deposit recorded — and the
slot the rollback later restored into — depended on the rest of the suite. That is why
one commit produced 4 on three engines and 0 on the fourth.

**Classification: test fixture contamination of player inventory state, not a Chronicle
recovery defect and not an incorrect journal transition.** The journal was correct in
every captured run: the deposit record was applied exactly once and marked reverted.

Fix: the fixture clears the owner's inventory, waits until it is empty, gives the four
shards, and waits until they are actually held — so give, deposit and restore all use
one known slot. The owner's real inventory is dumped at every stage.

Assertions added, none weakened:
- the **server's** count (`/clear <player> <item> 0`, vanilla count-only mode) must be 4
  after one recovery, checked *before* the client's view;
- the applied deposit record must be flagged `reverted`;
- the deposit record must be flagged applied by **exactly one operation** across the
  whole journal;
- after the repeat, the **server** must still hold exactly what one recovery produced.

Where T56 passes, the dump records the intended proof: `second_op=None`, `server=4`,
`client=4` — the repeat creates no operation at all and the items survive.

**T56 is still not first-attempt stable.** At the final commit it passed on SQLite,
MySQL 8.0 and MariaDB, and failed on MySQL 8.4 (`expected 4, got 0` after the repeat),
passing on retry. It is not closed.

## 3. T55 — root cause and fix

Two separate fixture defects, both proven from committed output:

1. **The region was never verified as loaded and reset.** `forceload` is asynchronous
   and `fill` silently does nothing in an unloaded chunk, so the volume could be created
   partially — producing 1920 and 192 against a nominal 4608. `burst()` now probes every
   corner and the centre with `execute if block` and waits for the reset state before
   any edit, then requires `//count` to equal the full nominal volume, re-issuing the
   idempotent edit until it does. A short volume is now a reported setup failure, never
   a yield handed to the durability assertion.
2. **The count parser was wrong.** WorldEdit replies `Counted: 1024` — with a colon.
   The parser required whitespace, returned `None` for a correct count, and the new
   full-volume gate then rejected fixtures that had created their entire volume. This
   was my own regression and it failed T39/T40/T41/T42/T55 on every engine for one
   cycle. The parser accepts the colon and is verified against the exact CI replies.

**T55 passes on all four engines at the final commit**, as do T39, T40 and T41's
volume fixtures. No records were dropped: dropped/spilled/replay_failed remain 0.

## 4. T30 and T42

**T30.** Two distinct causes, neither a plugin defect:
- The door was placed at the far corner of the arena with nothing guaranteeing a solid
  block beneath it, so the lower half could break the instant it was placed. The fixture
  now forceloads the site, places and verifies the support, and verifies **both halves**
  on the server before breaking.
- `bot.dig()` returned `ok=True` while the server still held the block, because the
  client held a **stale** block from an earlier test and dug that. Non-air is not
  readiness. `dig()` now takes the expected block and waits for the client to agree,
  forcing a chunk resend otherwise.

**Not flaky-by-assertion:** at the final commit T30 failed on MySQL 8.0 (`Digging
aborted`) and MariaDB (`ok=True`, block still present) and passed on retry on both; it
passed first attempt on SQLite and MySQL 8.4. The symptom set (`no block`, `Digging
aborted`, `ok=True`) is entirely client-side. The evidence supports **harness client
synchronization**, not database-specific behaviour and not a capture defect — the
server-side assertions and the journal were correct whenever the dig landed. It is
nevertheless **not stable**, and is reported as an open failure.

**T42.** `item not in inventory: purpur_block` followed a `/give` issued 0.4 s after a
reconnect. The test now waits for the real inventory. At the final commit T42 failed on
SQLite with a different client symptom (`Cannot read properties of null`), passing on
retry. Same class: client readiness after reconnect, not a sequencing or replay defect —
the replay ordering assertions themselves passed.

## 5. SQLite verification at the final commit

The complete SQLite real-server suite **did execute** at `6fde61f` (Integration run
47006207985). The earlier transient Maven blocker was fixed with a bounded, logged
three-attempt retry; every attempt's transcript is committed.

**48/51 first attempt, then 3/3 on retry** (T33, T41, T42). Covered and passing:
storage contract, rollback and restore, inventory recovery, ConflictDomain, concurrent
rollback (T54), crash resume, world lifecycle, T49–T52, T54, T56, and the fault-injection
tests T39/T40/T41.

No result in this report is attributed to a commit on which it did not run.

## 6. All database results at `6fde61f`

| Suite | SQLite | MySQL 8.0.46 | MySQL 8.4.13 | MariaDB 11.4.14 |
|---|---|---|---|---|
| Storage contract | 31 ✔ / 0 ✗ / 2 not run | 33 ✔ / 0 ✗ | 33 ✔ / 0 ✗ | 33 ✔ / 0 ✗ |
| Claims D25–D33 | 9 ✔ | 9 ✔ | 9 ✔ | 9 ✔ |
| Upgrade regression | 5/5 | 5/5 | 5/5 | 5/5 |
| Real-server, first attempt | 48/51 | 50/51 | 49/50 | 50/51 |
| Real-server, retry | 3/3 | 1/1 | 2/2 | 1/1 |
| T54 concurrency | ✔ | ✔ | ✔ | ✔ |

Also green: **FAWE 7/7**, **Crash resume 5/5** with `applied=27648 of plan=27648`,
Build, Quality, Compatibility (1.21, 1.21.4, 1.21.8), unit 83/0.

Every workflow reported success — **because the retries passed**. The first-attempt
failures above are disclosed rather than hidden behind that green status.

## 7. Performance — the two regressions did not reproduce

Investigated before measuring again. The `chr_event` index set is **byte-identical to
v1.2.0**, and the time-filtered benchmark is a plain `COUNT(*)` over `chr_event` with no
join, so `chr_claim` cannot alter its plan. Claims execute only in
`RecoveryEngine.execute`, at startup, and at operation finish — none is in the logging
or lookup path. The write-path additions since v1.2.0 are counters and an idle
predicate. No mechanism connected the fix to either regression.

A second independent run on the same runner class settled it:

| Metric | Run at `9ff6b1c` | Run at `6fde61f` |
|---|---|---|
| Time-filtered lookup | 0.879 → 1.196 ms (**+36.1%**) | 1.803 → 1.752 ms (**−2.8%, noise**) |
| Batch total p99 | 16.253 → 18.350 ms (**+12.9%**) | 16.253 → 16.253 ms (**0.0%**) |
| Rollback, median of 3 | −0.2% (noise) | −0.1% (noise) |
| Logged throughput | +0.4% (noise) | −0.8% (noise) |

**Neither regression is consistent across runs; both are shared-runner variance.** No
optimization was made, and no ownership, transaction safety or conflict detection was
traded for performance. Note the absolute time-filtered figure differs between runs
(1.2 ms vs 1.75 ms for both builds), which is itself evidence of runner variance rather
than a code effect.

## 8. CI run IDs at `6fde61f`

| Workflow | Run ID | Result |
|---|---|---|
| Build | 47006207858 | success |
| Quality | 47006207975 | success |
| Compatibility | 47006207856 | success |
| Database compatibility | 47006207849 | success |
| Upgrade regression | 47006207942 | success |
| FAWE integration | 47006207941 | success |
| Crash resume | 47006207904 | success |
| Performance comparison | 47006207974 | success |
| Integration (SQLite) | 47006207985 | success after retry |
| Database end-to-end | 47006207928 | success after retry |

Earlier cycles in this task: `7b4959a`, `8928807`, `d3f407f`. Each report's commit is
recorded in its header; results were never carried across commits.

## 9. Remaining limitations

- **T30, T33, T41, T42 and T56 are not first-attempt stable.** Each failed on at least
  one engine at the final commit and passed on retry. The failing test differs per
  engine and per run.
- All remaining symptoms are client-side (`no block`, `Digging aborted`, `ok=True` with
  the block standing, inventory-not-yet-received). The server-side and journal
  assertions were correct whenever the action landed. This points at the mineflayer
  harness's synchronization, but it is **not proven closed**, and a retry pass is a
  single favorable run.
- Performance covers SQLite only, one repetition set per phase.
- Claims are verified across processes and across two servers sharing a database by the
  barrier tests; a multi-host deployment was not exercised.
- Automatic inventory/entity reconstruction remains refused by design.

## 10. Release gate

| Requirement | State |
|---|---|
| Concurrency fix preserved and re-verified | **met** — all four engines, final commit |
| Deterministic concurrency tests | **met** — 8/8 and 9/9 × 4 |
| Critical DB regressions | **met** — upgrade 5/5 × 4, storage green |
| SQLite suite on the final commit | **met** — executed, 48/51 + 3/3 retry |
| T56 stable | **not met** |
| T30/T33/T41/T42 stable | **not met** |
| Performance regressions assessed | **met** — not reproducible, documented |
| All mandatory tests pass without retry | **not met** |

The suites are green only because retries passed. The user's gate forbids declaring
success from a single favorable run, so no tag, artifact or SHA-256 exists. `v1.2.0`
remains the current release and is unmodified.

NOT RELEASE READY — TEST FAILURES
