# Chronicle cycle 4 — progress report

**Status: in progress. Verification is blocked by GitHub Actions infrastructure.**
No 1.3.0 artifact has been released, and none is claimed to be verified.

This report separates what executed and was checked from what merely exists. The vocabulary
is used strictly:

- **Passed** — executed, result verified from committed evidence.
- **Failed** — executed, assertion did not hold.
- **Not run** — deliberately not executed on that platform, with a reason.
- **Blocked** — could not execute because of infrastructure.
- **Not tested** — code exists, no execution evidence.

## 1. The blocker, precisely

Every workflow triggered by commit `6dd95dc` failed **two seconds after starting, with no
runner assigned and zero steps executed**:

```
MySQL 8.4.13    started=2026-12-01T23:00:19Z  completed=2026-12-01T23:00:21Z
MySQL 8.0.46    started=2026-12-01T23:00:19Z  completed=2026-12-01T23:00:21Z
MariaDB 11.4.14 started=2026-12-01T23:00:19Z  completed=2026-12-01T23:00:21Z
runner_name: ""      steps: []      message: null
```

All nine workflows behaved identically — including Compatibility, FAWE integration and
Database compatibility, which this commit did not touch.

Evidence that this is not a code or workflow defect:

1. `git show --name-only 6dd95dc -- .github/` is **empty**. The commit changed exactly one
   file, `tools/testsuite.py`. No workflow definition was modified.
2. The immediately preceding commit `307bdf6` **did** modify workflow files, and its runs
   executed normally: Build, Quality, Compatibility, Database compatibility, FAWE integration
   and Crash resume all completed `success`.
3. `gh run rerun` refuses with *"cannot be rerun; its workflow file may be broken"*, which is
   also what GitHub reports for a job that never reached a runner.
4. The repository is **private**, so Actions minutes are metered. The billing endpoints are
   not readable with the available token (`403 Resource not accessible by integration`), and
   `gh workflow run` is refused with the same 403, so the quota cannot be confirmed or reset
   from here.

5. The blocker **persisted across a second, unrelated commit**. `bc99f3a` (documentation plus
   a counter read-order change, no workflow edits) triggered all nine workflows again, and all
   nine failed the same way — Build run **46827554280**, job `Maven compile + unit tests
   (JDK 21)`, `runner_name: ""`, `steps: 0`, `started 2026-12-02T06:48:38Z`,
   `completed 2026-12-02T06:48:40Z`. Roughly eight hours after the first failure, so this is
   not a transient dispatch hiccup.
6. `GET /repos/{owner}/{repo}/actions/permissions` also returns
   `403 Resource not accessible by integration`, so the Actions policy itself cannot be read
   with this token either.

The signature — every job, no runner, two seconds, immediately after several long matrix runs
— is consistent with the Actions minutes allowance or spending limit being exhausted. **The
exact billing message could not be retrieved**, so this is stated as the observed behaviour
and its most likely cause, not as a confirmed diagnosis.

**What is needed to unblock:** restore the repository's GitHub Actions minutes allowance or
spending limit. Nothing in the repository needs to change.

## 2. Verified results (executed, evidence committed)

All figures below come from runs that actually executed. Run ids are given so each can be
re-checked.

### Unit tests — Passed

Run **46759990351** (Build), commit `307bdf6`: **75 tests, 0 failures, 0 errors, 0 skipped.**

| Class | Tests | New this cycle |
|---|---|---|
| `TimeParserTest` | 9 | |
| `PayloadCodecTest` | 9 | |
| `PayloadFormatCompatTest` | 19 | |
| `PersistedIdTest` | 4 | |
| `OperationJournalHashTest` | 8 | |
| `PlanJournalTest` | 2 | |
| `DialectPortabilityTest` | 4 | |
| `PerfWindowTest` | 4 | |
| `PipelineIdleTest` | 2 | |
| `MysqlSessionWaitsTest` | 5 | yes |
| `PipelineSettlementTest` | 4 | yes |
| `ConflictDomainTest` | 5 | yes |

The baseline was 61. An earlier attempt in this cycle failed one of the new tests (70 run,
1 failure) because the accounting identity omitted `replay_failed`; Build correctly reported
FAILED and the identity was corrected. That first attempt is disclosed rather than replaced.

### Storage contract on real engines — Passed

Run **46759990316**: SQLite 22 passed / 0 failed / 2 not run; MySQL 8.0.46, MySQL 8.4.13 and
MariaDB 11.4.14 each **24 passed / 0 failed / 0 not run**. Unchanged from the baseline.

### Crash resume on SQLite — Passed, and improved

Run **46759990286**: **5/5 passed in 185.9 s**, with
`resume applied=27648 of plan=27648` — the whole 27,648-block region accounted for. Before the
conflict-domain fix the same test could not reach full coverage on any engine.

### FAWE integration — Passed

Run **46759990547**: **7/7 passed in 162.8 s**, FAWE 2.16.3 on Paper 1.21 build 130.

### Upgrade regression — Passed on three of four engines

Run **46759990749**. The 1.2.0 jar was compiled from the `v1.2.0` tag and its digest matched
the released artifact exactly (`57fc365714c804b14b536e67601387edf5601af1e15fa5a89a46a7065a4c9399`),
so the seed data provably came from the released build.

| Engine | Result |
|---|---|
| SQLite | **5/5 passed** in 294.0 s |
| MySQL 8.0.46 | **5/5 passed** in 299.1 s |
| MySQL 8.4.13 | **5/5 passed** in 279.3 s |
| MariaDB 11.4.14 | **0/5 — Failed** (harness defect, see §4) |

The passing runs prove: history preserved byte-for-byte by full-column checksum, rollback and
restore of pre-upgrade records still work on a real world, and a second start neither
re-migrates nor rewrites anything. 1.2.0 is already schema v4, so **no migration was expected
and none occurred** — the test proves the absence of schema drift.

### World lifecycle on real MySQL/MariaDB — Partially passed

Run **46759990356**, 46 tests selected:

| Engine | First attempt | Retried failures |
|---|---|---|
| MySQL 8.0.46 | 42/46 | 2/5 |
| MySQL 8.4.13 | **44/46** | 1/2 |
| MariaDB 11.4.14 | 42/46 | 1/4 |

Progress across the cycle, same suite, same engines:

| Run | MySQL 8.0 | MySQL 8.4 | MariaDB |
|---|---|---|---|
| 46740801342 (first ever) | 38/45 | 40/45 | 39/45 |
| 46748157863 | 41/45 | 40/45 | 41/45 |
| 46754107225 | 43/46 | — | — |
| 46759990356 | 42/46 | **44/46** | 42/46 |

**T49, T50 and T51 (crash resume, idempotency, conflict refusal) passed on MySQL 8.4.13.**
T39, T40 and T42 (database unavailable, worker exception, sequence monotonicity across
spill/replay) passed on all three engines after the lock-wait fix.

## 3. What changed, and why

### Conflict detection compared coordinates instead of things — fixed, verified

The decisive diagnostic added this cycle printed, for each uncovered position, the newer
events at that exact coordinate with no cause filter:

```
[coverage] region events=27648 plan rows=27645 uncovered=3
           distinct positions=27648 expected volume=27648
[coverage] uncovered {id: 35451, x: 710, y: -59, z: 784, category: 0, action: 0,
                      cause: 'worldedit', actor: 'TestBot', reverted: 0}
[coverage] newer events at that position:
           {category: 4, action: 6, cause: 'suffocation', actor: '#suffocation'}
           {category: 4, action: 7, cause: 'split',       actor: '#transform'}
```

Capture was exact — 27,648 events, 27,648 distinct positions, expected volume 27,648. The
planner skipped three blocks because the test client **suffocated inside the wall it had just
built**, and `Category.ENTITY` is reversible, so an entity death was treated as superseding the
block. The block was never in dispute.

`ConflictDomain` now restricts supersession to the same domain. A later block change at the
same position still conflicts exactly as before; the change removes false positives only.

### Skipped records were reported as full success — fixed, end-to-end test not verified

`execute()` builds work items only from applicable changes, so plan-level exclusions never
reached the applier and the operation finished with `skipped=0 conflicts=0`. They are now
carried into the operation row and the completion message. **T52 exists but has not passed
yet** (§4).

### MySQL had no bounded wait — fixed, verified

SQLite's `busy_timeout` is 10 s; MySQL inherited 50 s and had no socket timeout. T39 timed out
at 300 s on all three engines while passing on SQLite. `lock-wait-seconds`,
`connect-timeout-ms` and `socket-timeout-ms` are now set per session. T39 passes on all three.

### `awaitIdle` — defined precisely and enforced, verified by unit tests

Idle means *every submitted record has reached a durable outcome*, enforced as
`written + spilled + dropped + replayFailed >= submitted` plus empty queues and no in-flight
work. This closes the transfer window that a queue/`inFlight` predicate cannot: the writer
drains into a local list before counting, and the spiller drains before acknowledging.

Three accounting paths and two durability holes were closed at the same time (closed-pipeline
submission, replay re-submission, partial replay, interrupt during backoff, paused put-back).

### FAWE block entities — safely unsupported, decision now sourced

The earlier claim that FAWE exposes no usable tile access was wrong; the NBT **is** reachable
at 2.16.3. Restoration stays refused because there is no faithful vanilla-NBT-to-Bukkit item
bridge for the 1.20.5+ component model, and WorldEdit 7.3.9's `BukkitWorld.setBlock` clears
container contents before attempting the write and can drop the NBT while returning `true`.
Full reasoning and the requirements to lift it are in `FAWE-INTEGRATION.md` §5.

## 4. Failed or not verified — stated plainly

| Item | Status | Detail |
|---|---|---|
| T52 conflict-skip reporting | **Failed, then fixed, not re-verified** | The test's own premise was wrong: with every matched record a conflict, nothing is applicable and the plugin correctly creates no operation. It now places two blocks and supersedes one. Fix is in `6dd95dc`, **Blocked** from verification. |
| T49 on MySQL 8.0 / MariaDB / SQLite-integration | **Failed, then fixed, not re-verified** | Resume used a 5 s reply window and 120 s deadline; verifying a 27,648-row plan on a remote engine outlasts both. Now 20 s / 240 s. **Blocked**. |
| MariaDB upgrade regression | **Failed, then fixed, not re-verified** | Seed aborted with `item not in inventory: oak_sign` — a fixed sleep after `/give`. `give_and_wait` now polls the real inventory. **Blocked**. |
| T33 non-default blockstate dig | **Failed (known unstable fixture)** | Client-side dig, disclosed since cycle 3. Not a storage or recovery defect. |
| T42 on MySQL 8.4 (one attempt) | **Failed (bot timeout)** | Passed on the other engines and on earlier attempts. |
| Counter-snapshot read order | **Not tested** | `submitted` is now read last so a mid-build capture cannot make the sum exceed it. Compiles; no CI run. |
| Inventory / entity recovery (priority 3) | **Not implemented** | Not started this cycle. The existing safe refusal is unchanged. |
| Fault-injection suite breadth (priority 4) | **Partially implemented** | Queue saturation, spill/replay, disk-full, DB lock, worker exception, crash resume and duplicate submission are covered. World unload/reload, concurrent rollback and API flood are **not implemented**. |
| Performance regression vs 1.2.0 | **Not tested** | No benchmark run this cycle. No numbers are claimed. |
| 1.3.0 release artifact | **Not produced** | No version bump, no tag, no release. |

## 5. Local verification that was possible

The sandbox has no `java`, `javac`, `mvn`, MySQL server or Docker, and the vendored jars
cannot be fetched as real blobs, so a server cannot be run locally. What was done:

- A **19-file subset** — all of `storage`, `model` and `query`, plus `AllocationMeter`,
  `LatencyHistogram`, `OperationJournal` and `ConflictDomain` — compiles cleanly with the
  vendored ECJ against JDK 21, with no errors and no warnings suppressed by `-proceedOnError`.
- `ChronicleCommand` was compiled against those classes: **no syntax errors and no unresolved
  `submittedCount` / `replayFailedCount` / `isIdleNow` symbols**, so the read-order change and
  the new counters resolve against the real pipeline API.
- Every new test source resolves against those classes with **no syntax errors**; the only
  unresolved symbols are JUnit, which is not vendored. JUnit execution happens in CI.
- Every workflow YAML parses, and the config-rewrite heredocs were **executed locally** for
  both the `mysql` and `sqlite` paths, producing valid config with the intended values.
- `tools/testsuite.py` passes `ast.parse` after every edit.

Compilation is not evidence of behaviour, and none of the above is presented as a passing
test.

## 6. Recommended next steps, in order

1. Restore the Actions allowance, then re-run the nine workflows on the current commit.
2. Confirm T52, T49 on all engines, and the MariaDB upgrade leg.
3. Re-run the cycle-2 benchmark harness and compare against `benchmarks/cycle2/window-corrected.json`.
4. Implement the remaining fault-injection cases (world unload/reload, concurrent rollback,
   API flood) and priority 3, keeping safe refusal wherever state cannot be established.
5. Only then consider a version bump and a release, with the artifact digest taken from the
   run that passed final verification.
