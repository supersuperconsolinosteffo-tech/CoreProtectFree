# Chronicle cycle 4 — final verification report

**Branch:** `arena/173607db-coreprotectfree`
**Status: verification complete enough to decide. Two genuine defects were found. No
release was made and no 1.3.0 artifact exists.**

Vocabulary used strictly throughout:

- **Passed** — executed, result read from committed evidence.
- **Failed** — executed, an assertion did not hold.
- **Not run** — deliberately not executed, with a reason.
- **Not measured** — no execution produced a number.

---

## 1. Security preflight (repository temporarily public)

Performed **before** any other work, because the repository had just been made public.

`tools/secret_scan.py` was added so the check is repeatable rather than asserted. It
reports **category, path and line only — never a matched value**; a scanner that echoes
what it found into a CI log creates the leak it was meant to prevent. `--history` walks
every blob reachable from any ref, because deleting a file in a later commit does not
remove it from history.

| Scope | Result |
|---|---|
| Text blobs scanned across all refs | **1,407** |
| Categories checked | 15 (cloud keys, GitHub/Slack/Google/Stripe/OpenAI tokens, private-key blocks, credential URLs, JDBC credentials, password assignments, env secrets, tunnel hosts, RFC1918 addresses) |
| Real credentials found | **0** |
| Sensitive files ever committed (`.env`, `.pem`, `.key`, `.p12`, keystore, `id_rsa`, credentials, `server.properties`, `ops.json`, whitelist, server logs, `.sql`, `.db`) | **none** |
| Unreviewed candidates | **0** |

Ten candidates matched, all ephemeral CI fixtures, each recorded in `KNOWN_FIXTURES` with
the reason it is not a credential: passwords for the MySQL/MariaDB containers and the RCON
password of the Paper test server — all created and destroyed inside a single job on the
runner's loopback — env-var reads with empty defaults, and Docker bridge addresses inside
access-denied error text. **Nothing authenticates to anything outside its own job, so no
rotation or revocation is required.** Anything not on that list is reported `UNREVIEWED`
and fails the scan, so a future leak cannot hide behind this allowlist.

**No Git history was rewritten and no file was removed.**

## 2. GitHub Actions

The runner-assignment failure is **gone**. Making the repository public restored
availability; **no workflow definition was changed to achieve it**, because none was
defective.

Proof that real work executed, not just that jobs were created:

```
Build run 46924347825
runner_name = "GitHub Actions 1000001098"
steps       = 13
conclusion  = success
```

Earlier, at `6dd95dc` and `bc99f3a`, every job failed in ~2 s with `runner_name: ""` and
`steps: []`. That contrast is the evidence, not an assumption.

Limits that remained: `gh workflow run` and `gh run rerun` are refused for the available
token (403 / "workflow file may be broken"), `/actions/permissions` and billing are
unreadable, and the job-log endpoint redirects to a host this environment cannot reach.
**Push was therefore the only trigger, and committed `ci-reports/` files are the only
readable evidence.** Several workflows were extended to commit their own transcripts for
exactly this reason.

### Run ids at the final tested commit `4dd8620`

| Workflow | Run | Result |
|---|---|---|
| Build (unit gate) | 46937605xxx | **success — 75 tests, 0 failures, 0 errors, 0 skipped** |
| Quality | — | success |
| Compatibility | — | success |
| Database compatibility | — | success |
| FAWE integration | — | success |
| Crash resume | — | success |
| Upgrade regression | — | success (all four engines) |
| Integration (SQLite) | 46937604960 | **failure** — see §5 |
| Database end-to-end | 46937605011 (8.0) | **failure** — see §5 |
| Performance comparison | 46937604604 | **failure** — no measurements produced |

## 3. Database verification — completed

### Upgrade regression, including the `give_and_wait` fix — Passed on all four engines

| Engine | Result |
|---|---|
| SQLite (bundled driver) | **5/5 passed** |
| MySQL 8.0.46 | **5/5 passed** |
| MySQL 8.4.13 | **5/5 passed** |
| **MariaDB 11.4.14** | **5/5 passed** — was 0/5 before the fix |

The MariaDB failure was a harness race (`item not in inventory: oak_sign` after a fixed
sleep following `/give`). `give_and_wait` polls the real inventory. **The fix is now
verified, not merely implemented.**

The 1.2.0 jar was compiled from the `v1.2.0` tag and its digest matched the released
artifact (`57fc365714c804b14b536e67601387edf5601af1e15fa5a89a46a7065a4c9399`), so the seed
data provably came from the released build. 1.2.0 is already schema v4: **no migration was
expected and none occurred**; the test proves the absence of schema drift.

### Storage contract on real engines — Passed

SQLite 22/0/2-not-run; MySQL 8.0.46, MySQL 8.4.13 and MariaDB 11.4.14 each **24/0/0**.

### T49 and T52 — now Passed on every engine

At `0387beb`, on **MySQL 8.0.46**: `T49 PASS (162 s)`, `T50 PASS`, `T51 PASS`,
`T52 PASS (19.5 s)`, `T33 PASS`, `T42 PASS`; 45/46 with only the T30 door-dig fixture
failing, which passed on retry. MySQL 8.4.13 reached 45/46 + retry 1/1, MariaDB 44/46 +
retry 1/2. **The previously outstanding T49/T52 items are closed.**

### BLOCK versus ENTITY ConflictDomain — Passed

`ConflictDomainTest` (5 tests including negative controls) is part of the 75-test unit
gate and passes. The end-to-end consequence is verified by crash resume:
`resume applied=27648 of plan=27648`, whole-region coverage, run 46924347883 success.

## 4. Fault injection — implemented and executed

Three new tests were written and run against real Paper servers and real databases.

| Test | SQLite | MySQL 8.0.46 | MySQL 8.4.13 | MariaDB 11.4.14 |
|---|---|---|---|---|
| **T53** unloaded chunks during an operation | **PASS** | **PASS** | fail (retry) | fail (retry) |
| **T54** concurrent rollback requests | PASS | **FAIL** | **FAIL** | **FAIL** |
| **T55** API flood / backpressure | fail | **PASS** | fail | **PASS** |
| **T56** unsupported recovery refused | fail | fail | fail | **PASS** |

**T53 — what it proves.** Both clients are parked thousands of blocks away and every
forceload on the target region is dropped, so work items genuinely arrive at absent
chunks. Applied == 2048, skipped == 0, journal plan rows == applied flags == 2048, the
whole region verified air by server-side comparison, and the same records restored
afterwards. Its first failures were **this report's own harness defect**: `execute if
blocks` cannot be relied on over an unloaded region, so the oracle timed out *after* every
plugin assertion had passed. The region is now forceloaded **after** the operation, for
the comparison only. The fault is still injected while the work runs.

**T55 — what it proves where it passed.** 13,824 blocks submitted with no flush between
rounds; peak queue 4,500–6,021; **0 dropped, 0 spilled, 0 replay failures**; producer
enqueue **0.547–0.565 µs/event**; queue, overflow and in-flight all drain to 0 at idle; the
server stayed responsive throughout. Where it failed the message was
`round 3: expected 4608, got 192` — WorldEdit created only 192 of the 4,608 blocks in that
round, so the durability assertion had nothing complete to check. **That is a partial
edit fixture problem, not evidence of record loss**, and it is not claimed as a pass.

## 5. Genuine defects found

### 5.1 Fixed and verified — only BLOCK records were marked reverted

`RecoveryTask` collected revert marks only when `item.category() == Category.BLOCK`. An
applied INVENTORY, CONTAINER, ENTITY or SIGN record was never flagged, so the planner's
`ALREADY_REVERTED` exclusion could not see it, matched it again and applied it a second
time.

**Measured:** repeating one inventory rollback turned **4 golden carrots into 8**.

The gate was removed; every applied record is now marked, and a restore clears the mark
symmetrically. **Verified:** T56 passed on SQLite, MySQL 8.0.46 and MariaDB 11.4.14 at
`a5478ba` — the duplication is gone.

### 5.2 OPEN — concurrent rollbacks double-apply and both report full success

**This is the release blocker.**

```
T54, MySQL 8.0.46 / 8.4.13 / MariaDB 11.4.14, first attempt AND retry:
  op=18 state=COMPLETED applied=4608 skipped=0 conflicts=0
  op=19 state=COMPLETED applied=4608 skipped=0 conflicts=0
  each block may be rolled back at most once:
    applied 9216 across 2 operations for a volume of 4608
```

Two administrators rolled back the same 4,608-block region concurrently. **Every block
was applied twice, and both operations reported COMPLETED with zero conflicts and zero
skips** — a duplicated operation reported as two clean successes.

Cause: both plans are built before either applier marks anything reverted, so neither
plan sees the other. Nothing serialises recovery operations and nothing claims records at
plan time. The fix in §5.1 does not close this window; it only makes the marks exist.

It passed on SQLite at `4dd8620` because planning there was fast enough for the second
request to see the first one's marks. **That is timing luck, not correctness**, and it is
reported as a pass on that engine without being treated as evidence the defect is absent.

For a rollback-to-air the world state is idempotent, so the damage is invisible in the
world while the counters lie. For the non-idempotent categories — inventory add, entity
spawn — the same race duplicates contents. Recommended fix: claim the selected records
atomically at plan time, or refuse a new operation whose selection overlaps a running
one. **Not implemented in this cycle**; it is a concurrency design change, not a
one-line correction, and rushing it would be worse than reporting it.

The assertion was deliberately left failing rather than relaxed.

### 5.3 OPEN — T56 regressed to restoring nothing

At `4dd8620` T56 reports `one recovery must restore exactly the recorded amount: expected
4, got 0` on SQLite and MySQL, where it had passed at `a5478ba`. The only changes between
those commits were the T53 oracle fix and T55's actor change, both in the harness, which
altered the world state T56 inherits. **Not diagnosed.** It is not claimed as a pass and
it is not attributed to the plugin without evidence.

### 5.4 Known unstable fixtures — Failed, disclosed

- **T33** non-default blockstate dig: the client reports `ok=True` while the server oracle
  still finds the block, at a different position each run. The bots are creative, so break
  time is not a variable; a stale client chunk cache is. The retry now waits until the
  client has actually forgotten the block instead of sleeping 0.8 s, and makes four
  attempts. It still fails intermittently. **No console fallback was added** — a console
  `setblock` is not a captured player edit and would invalidate the test.
- **T30** door dig: same family, passes on retry.

## 6. Inventory and entity recovery — refusal guarantees

No automatic inventory or entity recovery was added to this release. Existing behaviour
was inspected and regression coverage added:

| Situation | Behaviour | Where |
|---|---|---|
| Owner offline | `skipped("player offline")` | `WorldApplier.applyPlayerInventory` |
| No item image | `skipped("no item image")` | same |
| Slot holds a different stack | conflict, **not applied** | `addToSlot` |
| Slot no longer holds the recorded stack | conflict, **not applied** | `removeFromSlot` |
| Entity type not spawnable/alive | `skipped("entity type is not reconstructible")` | `applyEntity` |
| Entity gone | `skipped("entity no longer present")` | same |
| World unloaded | `skipped("world unloaded")` | same |
| FAWE tile contents never captured | explicit refusal, never an empty chest | `refuseUncapturedTile` |

The administrator's own inventory is never a fallback: the owner is resolved from the
original event, never from the requester. T56 asserts administrator isolation and
no-invention **whether or not the offline race is won**, and records explicitly when the
offline branch was not reached instead of implying it passed. The offline case uses a
**kick**, not the bot's `quit` op — `quit` exits the client process permanently.

T56's status is in §4 and §5.3: the duplication guarantee was verified fixed; the test as a
whole is currently failing and is not claimed green.

## 7. Performance — NOT MEASURED

A reproducible comparison was built: `.github/workflows/performance.yml` compiles the
current jar and the `v1.2.0` tag on **one runner**, and measures both against fresh SQLite
databases with the same Paper build, JVM flags and workload. `tools/perf_probe.py` adds
rollback and restore timing, recorded **only once the server confirms the whole region
reached the requested state** — timing the command reply would measure acceptance, not
completion, and a no-op rollback would look very fast. `tools/perf_compare.py` prints
*not reported* for counters 1.2.0 lacks rather than treating them as zero, and labels
sub-10% deltas as noise.

**The job never completed a measurement phase.** Three attempts:

1. `46929537578` — failed in *Measure 1.2.0*: the workflow did not install WorldEdit,
   which the entire workload depends on. Fixed.
2. `46933689891` — failed in *Build the current jar* while the Build workflow compiled and
   passed 75 tests at the same commit, so not a compile error. Transient; undiagnosable
   because the log endpoint is unreachable. Maven output is now committed.
3. `46937604604` — build succeeded, *Measure 1.2.0* failed again. Full per-phase command
   transcripts are now committed so the next run is readable.

**No throughput, latency, memory, tick-cost or queue number is reported for 1.3.0, because
none was measured.** The cycle-2 figures in `benchmarks/cycle2/window-corrected.json` are
from a different environment and are **not** presented as a 1.2.0-vs-1.3.0 comparison.
SQLite was the only intended scope; MySQL/MariaDB performance was never in scope.

## 8. Build and artifact

- Clean Maven build: **Passed**, `mvn -B -ntp verify`, JDK 21 (Temurin 21.0.13.1),
  Maven 3.9.15.
- Unit tests: **75 / 0 failures / 0 errors / 0 skipped.**
- Static analysis / compiler checks (Quality, Compatibility): **Passed.**
- **No 1.3.0 jar was produced, no SHA-256 is published, no version bump, no tag, no
  release.** The only released artifact remains **v1.2.0**, jar 13,237,711 B,
  sha256 `57fc365714c804b14b536e67601387edf5601af1e15fa5a89a46a7065a4c9399`.

## 9. Remaining limitations

- **Concurrent recovery double-applies (§5.2). Open.**
- T56 restoring nothing (§5.3). Open, undiagnosed.
- T55's round-3 volume partially created by WorldEdit on two engines. Open fixture issue.
- T33 / T30 client-side dig fixtures remain intermittently unstable.
- Performance versus 1.2.0 **not measured** (§7).
- FAWE block-entity contents remain safely unsupported: NBT *is* reachable at 2.16.3, but
  there is no faithful vanilla-NBT→Bukkit bridge for 1.20.5+ components, and WorldEdit
  7.3.9 clears container contents before writing and can return `true` with the NBT
  dropped.
- Purpur untested. Folia, Spigot, Bukkit and MultiPaper unsupported.
- A MySQL JDBC driver must be supplied by the server.
- Job logs remain unreadable from this environment; committed evidence is the only source.

## 10. Release decision

Mandatory verification is **not** satisfied:

1. A genuine duplication defect reproduces on three of four engines, both attempts
   (§5.2), and the test that catches it is failing.
2. T56 is failing (§5.3).
3. The performance comparison produced no measurements (§7).

No tag was created, no release published, and no artifact claimed verified.

**NOT RELEASE READY — TEST FAILURES**
