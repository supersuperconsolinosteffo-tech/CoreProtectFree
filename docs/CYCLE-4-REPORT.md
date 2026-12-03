# Cycle 4 — Integration reliability closure and release gate

Branch: `arena/173607db-coreprotectfree` (session branch; no separate branch was created)
Latest commit: **`68f6956`**
Released baseline, untouched: **`v1.2.0` → `14efde8f98dc02d4e2b74e435532aaaa4d4cc7ce`**

No 1.3.0 tag, artifact or SHA-256 was created.

---

## 1. Root cause of the intermittent dig failures — proven, and a hypothesis disproven

The decisive evidence came from capturing the **disconnect reason** and the full
interaction trace. Every lost attempt on T30/T58 read:

```
signal = client disconnected before acknowledgement
         (kicked: multiplayer.disconnect.invalid_player_movement)
trace  = target {x:372, y:-59, z:372}
         clientPos {x:372.5, y:-60, z:374.5}      <-- one block BELOW the target
         clientOnGround=true  gameMode=survival  eyeInWater=false
         computedDigMs=4550
         packets=[block_dig status 0 @0ms, block_dig status 2 @4550ms]
server_removed = False
```

**The bot had fallen.** Tests build a floor under the *target*, but the bot stands 2.5
blocks away in `z`, and on a flat world nothing guaranteed ground at that spot. The
client falls, emits movement Paper rejects, Paper kicks it with
`invalid_player_movement`, and the in-flight dig dies with the connection: no block
change, world unchanged, nothing reaching Chronicle.

**The `onGround` hypothesis was disproven by this trace.** In every failing attempt the
server's `OnGround` and the client's agreed (`True`/`True`), the computed duration was
correct, and `FINISH_DIGGING` was sent exactly on time (4550 ms / 7500 ms). The
server never declined a premature finish — the player was disconnected. That
precondition is retained because it is correct and cheap, but it was not the cause.

**Fix (fixture precondition, not a delay):** `ensure_standing_floor()` builds and
verifies solid ground at the exact position a bot is about to occupy. Applied in
`approach()`, `approach_b()`, T58's direct teleport, `dig()`'s long retry teleport, and
the benchmark/probe teleports. `wait_grounded()` additionally requires the client's
position to agree with the server's authoritative `Pos`, which establishes that the
teleport was accepted before any interaction.

## 2. Where the operation stops — full trace, per attempt

Each dig now records: target coordinates; client position, `onGround`, game mode, held
item, eye-in-water; the computed dig duration; the outgoing `block_dig` sequence with
millisecond offsets (start 0 / finish 2 / cancel 1); the server's acknowledgement and
observed state; the server's `OnGround` precondition; and the disconnect reason when one
occurred. The attempt trail prints all of it.

This is what made the diagnosis possible: a `status 1` (cancel) at 985 ms with
`Digging aborted`, versus a clean `0 → 2` pair with a kick, are visibly different failures.

## 3. Two explicit test categories

Categories are derived from **what a test actually drives**, not from its name:
tests issuing real client interactions are `real-client`; tests using only console
fixtures and server/database assertions are `deterministic`. Both totals are printed
separately and stored per result in `test-results.json`.

**Deterministic: 14/14 passed on every engine, every run.** A deterministic pass is never
presented as proof of client reliability, and a real-client failure is never presented as
a Chronicle correctness failure.

## 4. Other blockers closed

**MySQL 8.4 upgrade regression — fixed.** U01 timed out after 204 s, cascading into
"no upgrade marker" for U02/U03/U04/U10. Cause was a harness defect I had introduced:
`place()` required a `block_change` packet, but a *correct* client prediction can be
confirmed by the server without one, so every such placement stalled for the full 15 s
bound and then reported failure. `place()` is now decided by the **authoritative server
state**, with the packet kept as an observation. **Upgrade: 5/5 on all four engines.**

**Benchmark disconnects — addressed.** The probe and benchmark teleported and then slept
1 s; mineflayer kept simulating from its old position and emitted movement the server
rejected. Both now establish the standing floor and wait for client/server ground and
position agreement before driving load, and the probe **refuses to measure** rather than
reporting a partial run if the client will not settle.

## 5. Results — first attempts and retries reported separately

| Engine | Commit | Main suite (first attempt) | deterministic | real-client | Retry |
|---|---|---|---|---|---|
| MySQL 8.0.46 | `8cb294b` | **53/53, 0 failed** | 14/14 | **35/35** | none needed |
| MySQL 8.4.13 | `8cb294b` | **53/53, 0 failed** | 14/14 | **35/35** | none needed |
| MariaDB 11.4.14 | `68f6956` | 52/53, 1 failed | 14/14 | 34/35 | 1/1 |
| SQLite | `8ca1e3a` | 52/52, 0 failed | — | — | repetition 19/20 |

MariaDB T58 detail at `68f6956`: digs 0, 2, 3 clean first attempt; dig 1 needed 3
attempts, dig 4 needed 2. **Four `invalid_player_movement` kicks remain.** The floor fix
reduced but did not eliminate them.

Repeated-run step (independent fixtures, no retry masking, any failed repetition fails
the job): SQLite at `8ca1e3a` **19/20**, T56 failing run 2 only.

Other suites at the final commits: Build, Quality, Compatibility, Database
compatibility, FAWE, Crash resume, **Upgrade regression — all success**. Storage
contract 31✔/2 not-run (SQLite) and 33✔ (each remote engine); claims D25–D33 9/9 per
engine; unit **83/0**.

## 6. Concurrency protection intact

Verified after every change:

| Engine | First operation | Second overlapping operation |
|---|---|---|
| SQLite | `COMPLETED applied=4608` | `ABORTED applied=0` |
| MySQL 8.0.46 | `COMPLETED applied=4608` | `ABORTED applied=0` |
| MySQL 8.4.13 | `COMPLETED applied=4608` | `ABORTED applied=0` |
| MariaDB 11.4.14 | `op=18 COMPLETED applied=4608` | `op=19 ABORTED applied=0` |

`chr_claim`, eligibility, ownership, cleanup and startup recovery were not modified.
T55 region-volume verification, T57 acknowledgement and T56 inventory assertions were
not weakened. **No production code changed in this cycle.**

## 7. T56 and T55

- **T55** passes; its volume assertions are untouched.
- **T56** passed on MySQL 8.0 and MySQL 8.4 in clean 53/53 runs, and on MariaDB at
  `68f6956`. It failed repetition run 2 on SQLite at `8ca1e3a`. Its assertions —
  server-side item count, exactly-one-applied journal check, no duplication and no
  erasure on repeat — are unchanged. **Not yet proven stable across repeated runs on
  every engine.**

## 8. Performance

The last **complete** comparison is at `2db1dd3` (both phases measured, same runner,
Paper 1.21-130, OpenJDK 21, fresh SQLite each):

| Metric | 1.2.0 | current | Change |
|---|---|---|---|
| Logged throughput | 1,813.7/s | 1,794.2/s | −1.1% (noise) |
| Time-filtered lookup | 3.007 ms | 2.867 ms | −4.7% (noise) |
| Batch total p99 | 17.302 ms | 19.399 ms | **+12.1% worse** |
| Rollback, median of 3 | 1,526.6 ms | 1,528.1 ms | +0.1% (noise) |

**Correction to the previous cycle's conclusion:** batch total p99 has now shown
+12.9% (`9ff6b1c`), 0.0% (`6fde61f`) and +12.1% (`2db1dd3`) — an increase in **two of
three** runs. It is therefore reported as a **recurring small regression**, not dismissed
as noise. Code inspection still finds no mechanism (the `chr_event` index set is
byte-identical to v1.2.0; claims run only in `RecoveryEngine.execute`, at startup and at
operation finish, never in the logging path), so it is unexplained and retained.
Time-filtered lookup does **not** reproduce (+36.1% → −2.8% → −4.7%).

The performance job **failed at `68f6956`**; no comparison from that commit is claimed.

## 9. Remaining limitations

- **Four `invalid_player_movement` kicks remain on MariaDB.** The standing-floor fix
  reduced them; it did not eliminate them. T58 is not clean on that engine.
- The SQLite real-server suite has **not completed at `68f6956`**; its most recent clean
  main-suite result (52/52) is at `8ca1e3a` and is attributed to that commit.
- T56 is not proven stable across repeated runs on every engine.
- Batch total p99 shows a recurring ~12% increase, unexplained.
- Performance covers SQLite only, one repetition set per phase.

## 10. Release gate

| Requirement | State |
|---|---|
| Production correctness regressions closed | **met** — no production defect found; deterministic 14/14 everywhere |
| Database upgrade and recovery tests pass | **met** — upgrade 5/5 × 4, crash resume green |
| Deterministic integration tests pass | **met** |
| Real-client tests independently verified | **partially** — 53/53 on MySQL 8.0/8.4; MariaDB T58 still fails |
| Concurrency protection intact | **met** |
| Performance complete and honestly documented | **partially** — complete at `2db1dd3`, failed at `68f6956`, p99 regression unexplained |
| Final tested commit == release commit | **not met** |
| JAR, SHA-256, release documentation | **not produced** |

The root cause is now proven and the fix is real, but the client is still kicked on one
engine and the final commit has not been fully verified. No tag, no artifact, no
SHA-256. `v1.2.0` remains the current release and is unmodified.

NOT RELEASE READY — TEST HARNESS UNRESOLVED
