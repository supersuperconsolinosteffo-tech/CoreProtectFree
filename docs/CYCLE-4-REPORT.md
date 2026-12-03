# Cycle 4 — Test harness stability and release gate

Branch: `arena/173607db-coreprotectfree` (session branch; no separate branch was created)
Latest commit: **`38fa811`**
Released baseline, untouched: **`v1.2.0` → `14efde8f98dc02d4e2b74e435532aaaa4d4cc7ce`**

No 1.3.0 tag, artifact or SHA-256 was created.

---

## 1. The harness could report success before the server applied anything — proven

The audit found the defect in the client, and it was verified against **mineflayer
4.39.0 source**, not inferred.

`lib/plugins/digging.js`, `finishDigging()`:

```js
waitTimeout = setTimeout(finishDigging, waitTime)   // a CLIENT timer
...
bot._client.write('block_dig', { status: 2, ... })  // finish digging
bot._updateBlockState(block.position, 0)            // predicts air LOCALLY
```

`_updateBlockState` writes the local world and emits `blockUpdate`. So:

- `bot.dig()` resolves when the **client's own** sequence ends, not when the server
  accepts the break;
- the client then **predicts** the block is air;
- `.testbot/bot.js` did `await bot.dig(target, true); await sleep(200); return {ok:true}`.

There was **no `blockUpdate` listener and no server acknowledgement anywhere** in the
client. `place` had the identical fire-and-forget shape. A swing the server rejected was
therefore indistinguishable from a real break — exactly the reported
`ok=True while the block remains` signature.

**Answer to the audit question: yes, the harness could and did report success for a
mutation the server never applied.**

## 2. The fix — acknowledgement from the server's own packets

`awaitBlockAck()` now waits for the raw protocol packets `block_change` and
`multi_block_change`, and resolves the new block's name from **the state id the server
supplied**, never from the local cache. Listening to mineflayer's `blockUpdate` would
have reproduced the defect, because that event fires on the client's own prediction.

- The listener is attached **before** the action, so a fast reply cannot be missed.
- Multi-block records are decoded with the same version feature flags mineflayer uses.
- The wait is bound to **its own client instance**: `bot` is reassigned on reconnect, so
  removing listeners from the global would strip them from the new client and leak them
  on the old one.
- The `minecraft-data` registry is cached per version.
- A client `end` settles the wait immediately; the timeout tolerates a client already gone.
- If no packet arrives, the interaction is reported **not acknowledged**, never success.

`dig`/`place` return `ack`, `before`, `observed`, `signal`, so the evidence records which
protocol fact decided the outcome. A client-side exception is recorded but never
overrules the server's acknowledgement.

**No production code was changed.** `chr_claim`, eligibility, ownership, cleanup,
startup recovery, T56 semantics and T55 volume assertions are untouched.

## 3. Regression test for the exact failure mode — T57

T57 exercises both directions against the real server:

- **Negative control:** a block *in view and in reach*, with the player in adventure
  mode. The client runs its whole dig sequence and predicts air; the server rejects the
  break and sends nothing. Requires `ok=false`, `ack=false`, and an unchanged
  authoritative world. An out-of-reach block was rejected as a control because the
  client has no chunk and fails earlier, for a different reason.
- **Positive control:** an in-range dig must carry `signal=server block_change` and the
  server must really hold air.

**T57 passed 3/3 independent runs on SQLite**, with the observed values recorded:

```
[ack] server-rejected dig: ok=False ack=False signal=no server block_change packet
[ack] in-range dig:        ok=True  ack=True  signal=server block_change observed=air
```

This test fails against the old fire-and-forget client.

## 4. Classification of the affected failures — evidence, not assumption

Every dig attempt is now recorded separately and printed. The trail for T30/T33:

```
attempt=1 client_ok=False server_ack=False signal='no server block_change packet'
client_before=oak_door  client_observed=oak_door  server_removed=False
```

The client held the **correct** block, ran its dig sequence, and the server **never sent
a block change and never removed the block**. The operation therefore never reached
Chronicle, and the authoritative world state stayed consistent with Chronicle having
recorded nothing.

**Classification: client interaction failure.** This meets the stated bar — the intended
operation did not reach Chronicle, and server state matched Chronicle's recorded
behaviour. It is not a fixture problem (the premise is verified on the server before the
swing), not a chunk-loading problem (the client held the right block), and not a
Chronicle defect.

An unacknowledged dig is a **proven no-op**, so it is retryable on exactly the grounds
that make retry safe: no break event exists to double-capture. Every attempt stays in
the trail with a `first_attempt` flag. My first version wrongly made this condition
terminal, which stopped the tests after one attempt; that was corrected.

## 5. Repeated runs, independent fixtures, no retry masking

A dedicated step runs `T30 T33 T41 T42 T56 T57 --repeat=3`. Each repetition is its own
recorded result; a later pass never overwrites an earlier failure, and **any** failed
repetition fails the job.

**SQLite (`acfe28c`): 19/21 passed, 2 failed.**

| Test | run1 | run2 | run3 |
|---|---|---|---|
| T30 | **FAIL** | PASS | PASS |
| T33 | PASS | PASS | **FAIL** |
| T41 | PASS | PASS | PASS |
| T42 | PASS | PASS | PASS |
| T56 | PASS | PASS | PASS |
| T57 | PASS | PASS | PASS |

The instability is therefore **quantified, not asserted**: roughly one in ten dig
interactions still fails to be applied by the server on a shared runner.

## 6. Per-engine results

| Suite | SQLite | MySQL 8.0.46 | MySQL 8.4.13 | MariaDB 11.4.14 |
|---|---|---|---|---|
| Storage contract | 31 ✔ / 0 ✗ / 2 not run | 33 ✔ / 0 ✗ | 33 ✔ / 0 ✗ | 33 ✔ / 0 ✗ |
| Claims D25–D33 | 9 ✔ | 9 ✔ | 9 ✔ | 9 ✔ |
| Unit | 83 / 0 fail | — | — | — |
| Real-server first attempt | 49/51 (`acfe28c`) | 51/52 (`38fa811`) | 50/52 (`38fa811`) | 46/52 (`acfe28c`) |
| Suite retry | 2/2 | 1/1 | 2/2 | disclosed in report |
| Repeated interaction runs | 19/21 | see `stability-e2e.txt` | see `stability-e2e.txt` | see `stability-e2e.txt` |

First-attempt failures observed: T30, T33 (all engines at various points), T41, T42,
T56, T57 (MariaDB, client-readiness premise). Every one carries an attempt trail.

Upgrade regression at `38fa811`: SQLite 5/5, MySQL 8.0 5/5, MariaDB 5/5;
**MySQL 8.4 failed**. FAWE **success**, crash resume **success**, Build, Quality,
Compatibility and Database compatibility **success**.

## 7. Concurrency proof remains intact

Re-verified after every change, on all four engines:

| Engine | First operation | Second overlapping operation |
|---|---|---|
| SQLite | `op=17 COMPLETED applied=4608` | `op=18 ABORTED applied=0` |
| MySQL 8.0.46 | `op=19 COMPLETED applied=4608` | `op=20 ABORTED applied=0` |
| MySQL 8.4.13 | `op=17 COMPLETED applied=4608` | `op=18 ABORTED applied=0` |
| MariaDB 11.4.14 | `op=17 COMPLETED applied=4608` | `op=18 ABORTED applied=0` |

4,608 records, 4,608 applications, zero double-applies. Unit 83/0, claims 8/8 and 9/9
per engine.

## 8. T56 and T55 remain correct

- **T55** passes on every engine; its volume assertions were not touched. The fixture
  still verifies the region loaded and reset, and requires the full nominal volume.
- **T56** passed 3/3 repeated runs on SQLite and passed on MySQL 8.0. Its semantics and
  assertions are unchanged, including the server-side item oracle and the
  exactly-one-applied journal check. It failed a first attempt on MySQL 8.4 at
  `acfe28c` (`expected 4, got 0` after the repeat) and on MariaDB; that first-attempt
  instability is **not closed**.

## 9. Performance

The comparison job **failed** at "Measure the current build" at both `acfe28c` and
`38fa811`. The committed transcript shows the bot being kicked repeatedly
(`invalid_player_movement`) with a `PartialReadError` on a large chunk packet during the
flood, so the current-build phase produced no measurement. The 1.2.0 phase completed
(rollback median 1525.7–1527.4 ms). **No new comparison is claimed.**

The last completed comparison (`6fde61f`, run 47006207974) stands as the most recent
valid measurement: time-filtered lookup −2.8% and batch total p99 0.0%, i.e. the earlier
+36.1% / +12.9% regressions did not reproduce. That result is not re-attributed to a
commit on which it did not run.

## 10. CI run IDs (`38fa811`)

| Workflow | Run ID | Result |
|---|---|---|
| Build | 47078951655 | success |
| Quality | 47078951712 | success |
| Compatibility | 47078951741 | success |
| Database compatibility | 47078951761 | success |
| FAWE integration | 47078951752 | success |
| Crash resume | 47078951678 | success |
| Upgrade regression | 47078951698 | failure (MySQL 8.4) |
| Performance comparison | 47078951732 | failure (current-build phase) |
| Integration (SQLite) | 47078951754 | in progress at report time |
| Database end-to-end | 47078951708 | in progress at report time |

Where a report above is labelled `acfe28c`, that is the commit it executed on; results
were never carried across commits.

## 11. What is resolved and what is not

**Resolved:** the harness can no longer report success without a server packet; the
exact failure mode has a passing regression test; every attempt is disclosed; repetition
is unmasked and gated; the concurrency proof, T55 and the storage/upgrade/crash/FAWE
suites are intact.

**Not resolved:** dig interactions still fail to reach the server roughly one run in
ten, so first-attempt failures remain on every engine. T56 is not first-attempt stable
on MySQL 8.4 / MariaDB. The performance job cannot complete its current-build phase
because the client is disconnected under flood. MySQL 8.4 upgrade failed at the final
commit. The underlying reason the server silently declines a dig that the client
believes it completed is **not yet identified** — the acknowledgement work made the
failure visible and honest, but did not eliminate it.

## 12. Release gate

| Requirement | State |
|---|---|
| Correctness tests pass | not met (first-attempt failures remain) |
| No unexplained first-attempt failures | partially met — cause classified, not eliminated |
| Concurrency proof valid on every engine | **met** |
| Final tested commit == intended release commit | not met |
| JAR built and validated for release | not met |
| SHA-256 generated and independently checked | not met |
| Accurate release notes / compatibility docs | not applicable yet |

The harness is measurably more honest and better instrumented, but it is **not stable**,
and the release gate explicitly forbids releasing in that state. No tag, no artifact, no
SHA-256. `v1.2.0` remains the current release and is unmodified.

NOT RELEASE READY — TEST HARNESS UNRESOLVED
