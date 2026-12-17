# Cycle 5 — Release validation after the movement fix

Branch: `arena/173607db-coreprotectfree` (session branch; no separate branch was created)
Base of this cycle: **`1b367aa`**
Released baseline, untouched: **`v1.2.0` → `14efde8f98dc02d4e2b74e435532aaaa4d4cc7ce`** (annotated tag)

**No 1.3.0 tag, artifact, or SHA-256 exists.**

---

## 1. The real-client failures were three separate harness defects

Three distinct causes were found and each was proven from packet-level evidence, not
inferred. Two of my earlier conclusions in this cycle were wrong and are retracted below.

### 1.1 Non-finite movement packets (the main cause)

Recording every outgoing packet showed what the server was actually objecting to:

```
{'packet': 'position', 'x': 'NaN', 'y': -59, 'z': 'NaN', 'yaw': 180, 'pitch': 29.25,
 'finite': False, 'onGround': False}
→ kicked: multiplayer.disconnect.invalid_player_movement
```

Paper 1.21 disconnects from `handleMovePlayer` **only** via `containsInvalidValues` — a
NaN or infinite x/y/z/yaw/pitch. Distance, `onGround` and timing never kick. That
explains why every earlier theory failed: the kick was never about any of those.

The shape matters: `y`, `yaw` and `pitch` were finite, and the entity's own position was
valid whenever it was inspected. The NaN existed only in the values being sent, so no
amount of position checking on the bot object could see it. It arises inside the client's
request-to-tick loop, between entity state and wire traffic. It also explains the old
`clientPos.y = -60` observation: that was the *previous* position being corrected.

Fix: non-finite fields are repaired from the last values that were genuinely finite and
the packet is still sent. Every repair is counted and printed.

**Rejected interim fix:** dropping the NaN packet kept the connection alive but let client
and server drift apart, which broke T56's chest interaction on all three engines. The
repaired packet preserves synchronisation instead.

### 1.2 The bot never aimed at the target

With kicks gone the failure changed to `Digging aborted` with `STATUS 1` (cancel) a few
seconds in and no server `block_change`. The bot teleported next to the block but nothing
ever pointed it at the block, so it dug into empty space. The realised rotation also lags:
`physics.js` walks yaw toward its target at `yawSpeed` per tick rather than snapping, so
after a teleport to the far side the client can face the previous direction for about a
second.

Fix: `dig` and `place` aim at the target and wait for the client to report the realised
yaw/pitch, which is part of the interaction procedure — a real client looks at what it
breaks — not a delay.

### 1.3 `wait_grounded()` never compared Y

It required agreement on x and z but not y, so a bot that had fallen one block still
passed. That is exactly the state in the traces (target `y=-59`, `clientPos.y=-60`). A
vertical fall now counts as "not settled".

## 2. What I got wrong earlier in this cycle

- **"Batch p99 is a recurring regression."** Retracted, with a mechanism. See §6.
- **"The disconnect is the client falling."** Superseded. In the traces that drove this
  cycle's work the bot was standing on a verified floor. The fall was real in the earlier
  traces and that fix stands, but it was not the whole story.
- **A previous commit asserted `ok_first == 3` in T59 while the repair counter read 0.**
  The repair does fire — 51 and 68 times in an earlier run — but it happens while the
  client settles after a teleport, not necessarily inside a three-dig window. Asserting a
  non-zero count there asserted a timing coincidence. T59 now asserts three clean first
  attempts, zero unrepairable values, and that the counter is always *reportable*.

## 3. Deterministic vs real-client categories

Categories are derived from what a test drives. **Deterministic: 14/14 on every engine,
every run reported in this cycle.** Deterministic results are never presented as evidence
of client reliability, and real-client failures are never presented as Chronicle defects.

## 4. Verified results

| Area | Result | Commit |
|---|---|---|
| Deterministic suite | **14/14 on SQLite, MySQL 8.0.46, MySQL 8.4.13, MariaDB 11.4.14** | `841c10e` |
| MySQL 8.0 real-client | 33/36 → improved, not clean | `841c10e` |
| MySQL 8.4 real-client | 34/36 | `841c10e` |
| MariaDB real-client | 34/36 | `841c10e` |
| SQLite real-client | 33/36 | `841c10e` |
| Upgrade regression | 5/5 on MySQL 8.0, 8.4, MariaDB | `c9fd462` |
| Upgrade regression, SQLite | 5/5 (`c9fd462`) after 0/5 at `841c10e` | `c9fd462` |
| Concurrency (T54) | COMPLETED 4608 / ABORTED 0, every engine | `841c10e` |
| T55, T57 assertions | unweakened | — |
| Unit tests, storage, D25–D33, claims | unchanged from the released baseline | — |

Fixed in this cycle and independently visible in evidence:

- **MariaDB upgrade 5/5** (was 0/5): the cause was `item not held` at the seed deposit.
  The window captured at `openContainer` is a snapshot of the player's inventory, and
  `place()` ran between the open and the deposit, so the mirror was stale.
- **SQLite upgrade 5/5** (was 0/5): my own new precondition read the *client's* inventory
  mirror and reported `holds 0` immediately after the server confirmed `Gave 16 [Apple]`.
  It now reads the server through `clear <player> <item> 0` and prints both sides.
- **The client is now pinned to mineflayer 4.39.0.** It was installed unpinned and its
  version was recorded nowhere, so committed evidence could not say which client produced
  it and an upstream release could change an outcome with no commit here. The installed
  version is now written into the evidence and the step fails if it is absent.

## 5. T56 — the assertion was asking the wrong question

Instrumentation showed the sequence plainly:

```
[t56] after first recovery: server=4 client=4
[t56] first op journal: plan=1 applied_rows=1 events=[... reverted=1]
[t56] second op journal: plan=0 applied_rows=0 events=[]
[t56] after repeat: server=0 client=0 second_op=None
```

Nothing wrote the player's inventory between those lines, so this was never the
duplication bug the test is named for. The fixture used a chest deposit, which produces a
*container* event; reverting that would return items to a chest, so "the player must still
hold exactly what one recovery produced" could only be satisfied by something other than
the recovery. The fixture is now a **real dropped item**, whose reversal recreates the
entity and is directly observable. The drop also now happens last, so no five-minute item
despawn timer runs between the fixture and the assertion. Assertions are made on entity
count in the world, and the duplication and administrator-isolation invariants are
unchanged in strength.

Dropped-item counting was added after the first attempt failed at `_ensure_dropped_item`;
that is the state at the last commit and **has not yet been observed by CI**.

## 6. Batch p99 — the number was below the resolution of the measurement

Four measurements of functionally unchanged batch-write code read **+12.9%, 0.0%, +12.1%,
+8.1%**. Reviewing how the value is produced explains all four: `LoggingPipeline.flushBatch`
records wall-clock milliseconds with `System.currentTimeMillis()`, so both the persist and
batch histograms are **integer-millisecond samples on a 1 ms grid**. The report already
printed `Batch persist p50 = 0.000 ms` because of it. On a p99 of ~20 ms the smallest
representable step is 5%, and a 2–3 ms shift in true cost moves the reported p99 by whole
milliseconds. Modelling a millisecond-quantised distribution reproduces it: mean shifts of
+2.5 and −2.5 ms move a 65 ms p99 to 68 and 63 ms.

**The earlier "recurring regression" characterisation is retracted as unsupportable by
this metric.** The four values are still reported as measured; none is called a regression.
The report now labels the 1 ms grid on every affected row and states which metrics do have
the resolution — producer enqueue per event, end-to-end drain, peak queue depth, write-phase
duration — and records that none of them regressed. Recording nanoseconds would require
changing production instrumentation, which is out of scope for a release-validation cycle
and is documented as a known measurement limitation of 1.3.0.

Throughput, allocation, GC and MSPT at `7de0add`: throughput +1.9%, MSPT during writes
−43.9% average, allocation per event −0.6% — all within noise or better.

## 7. Infrastructure

- **Every long run is cancelled by the next push.** `integration.yml` and
  `database-e2e.yml` use `cancel-in-progress: true` per branch, so an unrelated push kills
  a running 30-minute suite. This is why several evidence files stayed at older commits.
- **A "build failure" was a flake.** The SQLite upgrade job failed at
  `Build the current jar` with no logs; the identical source built moments earlier in the
  quality job. Build output is now committed in the upgrade evidence, and the same job
  built and passed at `c9fd462`.
- **Job logs are not retrievable** through the API in this environment.
- **The GitHub token for this session expired during this cycle.** The last commit
  (`521857b`, `place()` reference-block precondition) is committed locally but **not
  pushed**, and no CI result exists for it or for the T56 fixture change.

## 8. Evidence integrity and CI concurrency (added after the fact)

Two infrastructure defects were making every measurement harder to trust.

**Cancel-in-progress destroyed evidence.** Every long suite used a branch-scoped
concurrency group with `cancel-in-progress: true`, so any push killed a validation already
running for a *different* commit. That is why 20–40 minute runs kept ending as
`cancelled` and why several `ci-reports/` files stayed pinned to older commits: the run
that would have replaced them was killed first. The six long-running validation workflows
(`integration`, `database-e2e`, `upgrade-regression`, `resume-integration`,
`fawe-integration`, `performance`) now use

```
chronicle-validation-${{ github.workflow }}-${{ github.sha }}
cancel-in-progress: false
```

so a new commit starts its own run and leaves the running one alone, while two pushes of
the *same* commit still collapse into one. The short workflows (build, quality,
compatibility, database-compat) keep branch-scoped cancellation, which is correct for
them. `release.yml` already had `cancel-in-progress: false` and is unchanged.

**Reports did not say what they measured.** `tools/report_provenance.py` now writes a
machine-readable block at the top of every validation report: commit, run id, workflow,
engine, engine version, test category, retry policy, where first attempts are recorded, and
a tri-state `tested_rc_commit`. `unknown` is never silently reported as a match, and the
tool refuses to emit a block with no commit SHA.

## 8a. Concurrency and provenance: verified in production

Both changes were verified against real runs, not just by inspection.

**The cancellation fix works.** `e98d1b1` started all ten workflows. Two further pushes
landed while its long suites were mid-run (`845ecf3`, then `11f6c47`), and **none of
`e98d1b1`'s runs was cancelled**. The ten cancelled runs still in the run list all predate
the change (earliest `2026-12-06T18:16:07Z`) and belong to `f2f59b4`, `d44373d`,
`21b077e`, `836dd6d`, `841c10e` and `e2cfb4b`. Under the previous configuration every one
of `e98d1b1`'s long suites would have died at the first of those pushes, exactly as
happened repeatedly in earlier cycles.

**Provenance is present in every report.** Example from `e2e-mysql-8.4.md`:

```
commit=e98d1b1b56b030d1ded7f0a15b7a952be1d9547c
run_id=47790570456
workflow=Database end-to-end
engine=mysql
category=both
retries=separately reported (first attempts and retries are never merged)
rc_commit=unknown (no release candidate declared)
tested_rc_commit=unknown
```

The first real run exposed a defect in it: the upgrade matrix has `label`/`image`/`slug`,
not `engine`, so `engine=` came out blank. Fixed by passing `matrix.slug` and by making the
tool refuse to emit a block at all when the engine is empty — a blank field is precisely
what the block exists to prevent.

**MySQL 8.4's upgrade regression is fixed.** It was 0/5 at `c9fd462` on
`no reference block` at the sign placement; the reconstructed `place()` reference-block
wait took it to **5/5 at `e98d1b1`**. SQLite and MariaDB are also 5/5. MySQL 8.0 is 4/5,
failing `U03` with `rollback of a pre-upgrade record failed at 40000,-59,1000`, which is
not yet diagnosed.

**Results at `e98d1b1`, first attempts, no retry masking:**

| Engine | Main suite | deterministic | real-client |
|---|---|---|---|
| MySQL 8.0.46 | 51/53 | 14/14 | 34/36 |
| MySQL 8.4.13 | 49/53 | 14/14 | 32/36 |
| MariaDB 11.4.14 | 49/53 | 14/14 | 32/36 |
| SQLite | 49/53 | 14/14 | 32/36 |

Real-client failures remain and include `T32`, `T56`, `T58`, `T59`. They are **not**
diagnosed in this cycle, and the aim follow-up (`9ca9a74`, commit `aimTook`) has not yet
been observed by CI.

**The Integration workflow ended `cancelled`, not `failed`.** Even with per-commit groups
a run can be cancelled by something other than a push; that needs a separate look and is
not claimed as fixed.

## 9. Release gate

| Requirement | State |
|---|---|
| Deterministic integration tests pass | **met** — 14/14 on all four engines |
| Database upgrade and recovery pass | **most engines** — 5/5 on SQLite, MySQL 8.0, MariaDB at `c9fd462`; MySQL 8.4 sign placement failed |
| Concurrency intact | **met** |
| No unexplained real-client failures | **not met** — 2–4 per engine |
| SQLite final-commit verification complete | **not met** — 50/53 at `c9fd462` |
| p99 regression resolved or quantified | **met** — quantified as below measurement resolution |
| Evidence integrity | **met from this cycle's last commit** |
| Final tested commit == release commit | **not met** |

**Aim: the fix was incomplete at `c9fd462`.** Its own evidence shows the aim not working —
`aimMs=0` with `yaw=0` and the pitch the client already had, on digs that still failed.
`bot.lookAt()` can return while `physics.js` is still walking the rotation toward its
target. The aim now sets the rotation and waits until the client's actual yaw and pitch are
within a quarter radian of it, and a dig whose aim did not take is reported as retryable
instead of being attempted blindly. `aimTook` is recorded next to the rotation. **This has
not been observed by CI yet.**

No production code was changed at any point in this cycle. No tag, no artifact, no
SHA-256. `v1.2.0` is unmodified and remains the current release.

NOT RELEASE READY — REAL-CLIENT TEST FAILURE

---

## 9. What changed after section 8a, and why

### 9.1 The cancelled runs were a timeout, not concurrency

Both cancelled Integration runs ended **62 and 63 minutes** after they started, within a
minute of each other and of `integration.yml`'s `timeout-minutes: 60`. GitHub records a
timeout as `cancelled`, which is why this read as concurrency for several cycles.

The concurrency groups are correct and were never the cause: two pushes to this branch
cancelled nothing, and no workflow run was created in the window in which one of the
cancelled runs died. `workflow_run`, reusable workflows, job-level groups and external
cancellation were each checked and are not present.

The reason those runs exceeded 60 minutes is the T56 defect itself. A **failing**
interaction test is far more expensive than a passing one: a dig retries up to four times,
stepping out of view distance and back between attempts, and a failing T58 has been measured
at 266 s alone. The normally-28-minute repeated-interaction step therefore grew past the
limit on exactly the runs that had failures to report, and their partial evidence was lost.

The budget is now 90 minutes, with that reasoning recorded in the workflow. This is not a
timeout raised to hide a failure: the failing tests still fail, and the per-commit
concurrency groups still isolate the six long workflows. The first run under the new budget
reached its own verdict at 61 minutes instead of being cancelled.

### 9.2 The MySQL 8.0 upgrade job failed on Maven Central, not on MySQL

`U03` did **not** regress. Both MySQL upgrade jobs at `2e2beee` failed inside *Build the
current jar*, before any test ran, with:

```
[ERROR] ... maven-surefire-plugin:pom:3.2.5 ... from/to central: status code: 429,
        reason phrase: Too Many Requests
```

A push to this branch starts ten workflows at once; with matrices that is around twenty
cold Maven builds reaching Central in the same seconds. Central rate-limited them. A Maven
build cannot fail because of the database engine, which is what ruled out a U03 defect
before the log was even readable. Earlier evidence stands: **all four engines were 5/5 at
`11f6c47`**, including MySQL 8.0.46.

The fix is a small wrapper, `tools/mvn.sh`, which retries **only** on transient repository
failures (429/5xx, connection reset, read timeout) and exits immediately with the build's
own code on anything else, so a real compilation error still fails on its first attempt.
It also keeps the build log where the evidence step can capture it: the only copy used to
live in the job log, which is not part of the committed evidence and in one run could not
be downloaded at all afterwards.

### 9.3 T56: the selector was fixed; the failure moved to the plugin's decision

The entity-search box was centred on `cx+1` while the player stands at `cz+2.5` and drops
the item at its own feet, so the box ended half a block short. That is now fixed and
proven: the same run reports `dropped-item records present: [(104898, 4, -4)]` and
`dropped entities before the recovery: 1`, where every previous run found nothing.

T56 now fails **later**, with `the first inventory recovery must create an operation;
nothing was journalled`. That is a different failure, not a persisting one. The recovery
command's chat reply was being discarded, so the plugin's own reason -- `nothing matched`,
`nothing applicable`, or an unbounded refusal -- was invisible. Both are now printed, along
with the disposition fields of every selected record.

### 9.4 T59 is order-dependent and is now instrumented

T59 passes **3 of 3** in the isolated repeated-interaction step at 48 s, and fails in the
full suite at 88 s and 152 s. A test that passes in isolation and fails in sequence is
carrying state from the tests before it, so its time is not a property of the test. It
never exceeds `repaired=0 total=0`: the non-finite repair path is not involved.

The third repetition also failed T57, T58 and T33 together -- four unrelated tests in one
run -- which is a contaminated server, not four simultaneous defects. T58's 234 s failure
in that run is the contaminated-server timeout, not a clean measurement.

T59 now prints the full attempt trail for every dig, so the next run shows whether the lost
first attempt was a stale client target, a client that never turned, or a server
rejection.

---

## 10. T56 was asking for a feature the product never had

T56's first assertion was that recovering a **dropped item** creates an operation. It does
not, and it never has. `RecoveryEngine.REVERSIBLE` is

```java
private static final Set<Category> REVERSIBLE = Set.of(
        Category.BLOCK, Category.CONTAINER, Category.INVENTORY, Category.ENTITY, Category.SIGN);
```

`Category.ITEM` is absent, and `git log -L` on that line shows it has been absent since
`d45ed60`, the commit that first wrote the recovery layer. No code path anywhere applies an
item event. So the planner's answer to `a:item` has always been `UNSUPPORTED`, and the
operation the test waited for was never going to exist.

The evidence is the plugin's own plan row, obtained by asking for `#verbose`:

```
#115708 TestBotB item/remove  -> minecraft:amethyst_shard @ world 72000,-58,72002
        UNSUPPORTED category item is not reversible
Records matched but none can be applied.
```

Every earlier cycle was measuring this as a fixture failure. The fixture genuinely *was*
broken in one respect -- the entity search box missed the dropped item -- and fixing that
was necessary and correct. But the assertion behind it was unsatisfiable, and no amount of
fixture work could have produced a pass. The record was found, the client was where it
should be, the client never died, and no later event existed at the coordinate: the plugin
simply declines to reverse this category, deliberately.

T56 now asserts what the product actually guarantees about an item record, and asserts it
strictly:

* the record is **matched** (a run that matches nothing proves nothing and fails);
* the refusal is **visible and specific**, naming the reason;
* **no operation is created**, and the record is not marked reverted;
* **no journal row is written**, so nothing claims it;
* the world, the owner's inventory and the administrator are **unchanged**;
* and a **repeat** is refused identically.

Nothing was weakened to obtain this. The category is still refused, the drop is still really
dropped, and a silent no-op still fails.


## 11. U03 was a race in the test, not an engine defect

U03 failed on a different engine every run -- MySQL 8.0 at `e98d1b1`, MariaDB at `76d1273`,
MySQL 8.4 at `1c03c79` -- always with the same message at the same coordinate,
`restore of a pre-upgrade record failed at 40000,-59,1000`. MariaDB passed 5/5 at `e9356fa`
while 8.4 failed there. A defect that follows the engine would not move; this one moved,
which is what a race looks like.

The test issued the rollback, waited for the reply, then issued the restore. A reply means
"Planning rollback..." was accepted, not that the operation finished. Planning a restore
reads the same records the rollback is still applying, and the planner skips records that
are not free. Skipped records are never retried, so the restore is lost and the blocks stay
air.

Waiting for the blocks to become air does not close the window either: the blocks change
before the operation's journal is committed, which is precisely the interval in question.
Both steps now wait for the operation row to reach a terminal state before the next is
planned, and fail with its id, state and counters if it does not.

The engine-specific note in section 8a is superseded: the MySQL 8.0 failure was a Maven
Central 429 (section 9.2), and the remaining U03 failures were this race.

## 12. The performance job's build log was empty by construction

The Maven helper keeps Maven's output in `MVN_LOG`, and the performance step also redirected
the helper's own stdout to the same path. The redirect truncates the file after the helper
has written it, so a failed build left an empty log -- the exact undiagnosability that
step's own comment is about. Those two build steps now pass `MVN_LOG` alone. No other call
site redirects the helper's output.

## 13. Where this leaves the release gate

| Requirement | State |
| --- | --- |
| Commit history audited, no src change, aim code unique | **met** |
| Reconstruction uncertainty recorded, no rewrite | **met** |
| CI cancellation explained with evidence | **met** -- job timeout at 62-63 min, raised to 90 |
| MySQL 8.0 U03 | **met** -- 5/5 at `e9356fa` and `e9356fa`-era; cause was a Maven 429, then this race |
| Evidence per commit, no merging across commits | **met** |
| No tag, no artifact | **met** |
| Every real-client failure closed | **in progress** -- T58 and T59 closed at `76d1273`; T56's assertion corrected at `1c03c79`, awaiting a run |

A run on the exact final commit is still required before any verdict.

---

## 14. Final validation on one exact commit

Everything below executed on **`c030e18ce3cde75c948ace80557412cf947c9400`**, which is an
ancestor of `origin/arena/173607db-coreprotectfree`. No evidence from another commit is
used here.

| Suite | Commit | Run | Engine | First attempt |
| --- | --- | --- | --- | --- |
| Integration (real client, Paper 1.21-130) | `c030e18` | 49098194624 | SQLite 3.46.0 | **55/55**, real-client 36/36, deterministic 14/14 |
| Interaction stability (3 repetitions) | `c030e18` | 49098194624 | SQLite 3.46.0 | **30/30** |
| Database end-to-end MySQL 8.0.46 | `c030e18` | — | MySQL 8.0.46 | **54/54** |
| Database end-to-end MySQL 8.4.13 | `c030e18` | — | MySQL 8.4.13 | **55/55** |
| Database end-to-end MariaDB 11.4.14 | `c030e18` | — | MariaDB 11.4.14 | **55/55** |
| Upgrade regression SQLite | `c030e18` | — | SQLite | **5/5** |
| Upgrade regression MySQL 8.0.46 | `c030e18` | — | MySQL 8.0.46 | **5/5** |
| Upgrade regression MySQL 8.4.13 | `c030e18` | — | MySQL 8.4.13 | **5/5** |
| Upgrade regression MariaDB 11.4.14 | `c030e18` | — | MariaDB 11.4.14 | **5/5** |

Build, Quality, Compatibility, Database compatibility, Crash resume, FAWE integration and
Performance comparison all succeeded on the same commit.

No first-attempt failure remains on `c030e18`, and no run on it was cancelled.

### What actually closed the failures

The last three real-client failures and the last database failure had four distinct causes,
and none of them was the product:

1. **Hostile mobs.** No workflow wrote a difficulty into `server.properties` except
   Integration, and the suite's one `difficulty peaceful` command ran after the world had
   already begun ticking. The new death counter recorded `deaths=20 … 32` in the database
   suite with "slain by Zombie" alongside, and T58's trail showed the client teleported to
   the respawn point mid-dig — a teleport the harness never issued. All six workflows now set
   peaceful from world creation and the suite asserts it. **T58 and T59 closed; `deaths=0`.**
2. **T56 asserted a feature the product never had.** `Category.ITEM` has never been in
   `RecoveryEngine.REVERSIBLE`. The test now asserts the refusal the product does perform.
3. **T57 and T32 had non-deterministic fixtures** — a chunk the client had not received, and
   an administrator inventory inherited from an earlier test.
4. **U03 was a race.** The restore was planned before the rollback finished; the skipped
   records were never retried. It followed whichever engine lost the race, which is why it
   appeared engine-specific for several cycles.

### Integrity

* `git diff 5ada0d4..c030e18 -- src/` is empty: **no production code was changed at any point
  in this cycle.**
* The aim code (`aimAt`) is present in `.testbot/bot.js` at `c030e18`.
* No `v1.3.0` tag exists. `v1.2.0` is still `14efde8f98dc02d4e2b74e435532aaaa4d4cc7ce`.
* One provenance inaccuracy remains recorded and uncorrected, because correcting it would
  require rewriting history, which is not permitted: commit `9ca9a74`'s message cites
  `aimMs=0` traces as evidence from `c9fd462`, but those traces first exist at `11f6c47`.
  The technical finding is correct; the citation is not. It is disclosed rather than
  silently repaired.


## 15. Append-only provenance correction for release validation

The commit message for **`9ca9a74`** incorrectly cites `aimMs=0` traces as evidence from
**`c9fd462`**. That citation is wrong: the traces first appear in **`11f6c47`**. The
technical finding remains supported by the actual traces in `11f6c47`; only the historical
commit-message citation is inaccurate. The original commit and message have **not** been
rewritten or corrected in place. This append-only note discloses the discrepancy while
preserving every existing commit hash.
