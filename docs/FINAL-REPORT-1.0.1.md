# Final report — Chronicle 1.0.1

**Repository:** `supersuperconsolinosteffo-tech/CoreProtectFree`
**Branch:** `arena/173607db-coreprotectfree`
**Released tag:** `v1.0.1` (supersedes `v1.0.0`)
**Date:** 2026-11-30

This report states what was built, what was **proven by running it**, and what was
not. Every number below comes from an executed test, benchmark or CI job, and each
one points at the file that holds the raw result. Nothing is inferred from reading
code. Where a claim could not be verified, it is labelled rather than omitted.

Status vocabulary is defined in [STATUS-LEGEND.md](STATUS-LEGEND.md):
`TESTED` / `UNTESTED` / `PARTIAL` / `NO`.

---

## 1. What was delivered

**Chronicle** — an independent logging, investigation and recovery plugin for Paper
1.21+, package `dev.chronicle`, **all features free**, no donation key, no network
licence check, no paid tier.

| Area | Delivered |
|---|---|
| Capture | blocks, block states, natural processes, multi-block partners, containers, inventories, items, entities, signs, chat, commands, sessions, usernames, interactions |
| Investigation | inspector, lookup with filters, history, near, page, heatmap, top, GUI browser, saved queries |
| Recovery | rollback, restore, undo, cancel, conflict policies, checkpoints, dry-run preview |
| Integrity | global sequence, durable operation journal, hash chain + outcome seals, verification |
| Operations | retention/auto-purge, graceful drain, migration from CoreProtect, read-only dashboard |
| Interface | 23 subcommands, tab completion, EN + IT localisation, async-first public API |
| Storage | SQLite (WAL) tested; MySQL/MariaDB implemented but untested |

18 documents in [`docs/`](.), a rewritten [README](../README.md), and an
evidence-backed [competitive matrix](../research/COMPETITIVE_MATRIX.md).

---

## 2. Verification summary

| Layer | Result | Evidence |
|---|---|---|
| Unit tests | **30 / 30 PASSED** | [`ci-reports/unit-tests.md`](../ci-reports/unit-tests.md) |
| Real-server tests | **32 / 32 PASSED** | [`test-evidence/real-server-results.json`](../test-evidence/real-server-results.json) |
| CI integration (clean runner) | **26 / 26 PASSED** (26 of the 32; 6 need two bots or a kill/restart) | [`ci-reports/integration.md`](../ci-reports/integration.md) |
| Paper API compile matrix | 1.21, 1.21.4, 1.21.8 **PASSED** | `ci-reports/compat-*.md` |
| Formatting / hygiene | **PASSED** | [`ci-reports/formatting.md`](../ci-reports/formatting.md) |
| Static analysis | **283** findings (was 285), triaged; the 2 lock risks are confirmed gone | [STATIC-ANALYSIS.md](STATIC-ANALYSIS.md) |
| Benchmark vs CoreProtect | measured, n=3 per config | [`benchmarks/RESULTS.md`](../benchmarks/RESULTS.md) |
| Release artifacts | published with SHA-256 | GitHub releases `v1.0.0`, `v1.0.1` |

The real-server suite uses a **real Paper 1.21-99 server** and a **real protocol
client** (mineflayer). No mocks. Assertions read both the live world through the
client and the SQLite database opened read-only.

The jar under test is pinned by hash in every recorded result:
`bdd3a158bacc77f6ffbbacb5e11b3413778c33e9c682b566719b977e605159fe`.

---

## 3. Twelve defects found by asserting on behaviour

These were found by running the code and checking what it actually did — not by
review. Each is fixed and has a regression test.

| # | Defect | How it was found | Guard |
|---|---|---|---|
| 1 | WorldEdit captured **nothing** (wrong `EditSession` stage) | 75-block edit: CoreProtect 75 rows, Chronicle **0** | T22 |
| 2 | Same-tick multi-click **double-counting** | N clicks each reported the full cumulative delta | T21 |
| 3 | Whole-stack REMOVE+ADD for a count change | 1→2 logged as −1 and +2 instead of +1 | T08 |
| 4 | Audit chain **broke under concurrency** | `finish()` rewrote fields the chain hashed | T24, U: |
| 5 | Imported rows all had `seq = 0` | real CoreProtect database import | T23 |
| 6 | Import **failed** on real CoreProtect 24.1 | `co_sign` has no `rolled_back` column | T23 |
| 7 | `rowid` lookup threw on `INTEGER PRIMARY KEY` tables | only a live JDBC probe reproduced it | T23 |
| 8 | Multi-block **partner loss** | breaking a door logged only the broken half | T30 |
| 9 | Two **query-plan** defects | `EXPLAIN QUERY PLAN`: 9.967 ms → 0.008 ms point lookup | BENCH |
| 10 | Write-path **deadlock risk** | SpotBugs: unlock ran after cleanup that could throw | [STATIC-ANALYSIS](STATIC-ANALYSIS.md) |
| 11 | Inventory undo hit the **wrong player** | journal replay used the requester's name | T32 |
| 12 | Manual purge **bypassed the interlock** | throwaway service left `running` false | code + status counters |

Defect 11 is the most serious correctness bug found late: an administrator undoing
another player's inventory transaction would have had **their own inventory
overwritten** with the other player's items. T32 asserts the undo really applied an
INVENTORY journal record — an earlier version of that test passed vacuously by
matching nothing, and was rewritten.

---

## 4. Crash safety — proven, not asserted

T28 builds a 4,800-block player-attributed edit, starts a global rollback, then
**polls the database until the operation is genuinely `RUNNING` with durable journal
records** before sending `SIGKILL`. An earlier version killed on a fixed delay and
passed trivially during asynchronous planning; it was replaced because it proved
nothing.

Observed: operation interrupted in state `RUNNING`, **768 durable journal records**,
`PRAGMA integrity_check = ok`. After restart (T29): state became `INTERRUPTED`,
nothing stayed `RUNNING`, the hash chain still verified across the crash boundary,
and a fresh rollback still worked.

**Interrupted operations are marked and preserved, not auto-resumed.** That is a
deliberate limit, not an omission.

---

## 5. Performance — measured, with its limits stated

Load: 8 × 4,800 = **38,400 block changes per run**, three repetitions per config,
fresh database for the first repetition. 2 vCPU / 3.8 GiB, Paper 1.21-99, Java 21.0.3.

| Metric | No logger | CoreProtect CE 24.1 | Chronicle |
|---|---|---|---|
| Write wall s (median) | 15.085 | 15.094 | 15.092 |
| MSPT (median) | 1.038 | 1.100 | 1.050 |
| CPU s (median) | 5.14 | 6.97 | **8.52** |
| Point lookup ms (median) | — | 2.096–2.297 | **0.008** |
| Range lookup ms | — | ~2.25 | ~2.27 |
| Database bytes | — | 3,317,760 | 12,042,240 |

**Honest reading:**

- Write-phase medians are within ~0.01 s. The harness is the bottleneck (~2,500
  changes/s), so the correct conclusion is **"no difference detectable at this
  load"**, *not* "zero overhead".
- Chronicle uses **more CPU** than CoreProtect in this benchmark (8.52 s vs 6.97 s).
  This is reported, not buried.
- Chronicle's database is **3.63× larger**, the cost of storing block-state payloads
  and the journal.
- Point lookups are ~260× faster after the schema-v3 indexes, and stay flat on
  repeats where CoreProtect degrades (r3: 6.951 / 5.644 / 6.368 ms).

Full procedure and its limits: [`benchmarks/METHODOLOGY.md`](../benchmarks/METHODOLOGY.md).

---

## 6. Competitive position

CoreProtect's public source (v25.0) and its bundled documentation were the research
input. **No Patreon build was downloaded, decompiled or inspected**; every statement
about paid functionality comes from public docs that mark it as such.

**Free here, paid there:** scheduled auto-purge (CoreProtect documents it as
Patreon-only 24.0+). Chronicle's manual purge gate is tested (T26); the **scheduler
itself is UNTESTED**.

**Capabilities CoreProtect does not have:** global sequence ordering, explicit
conflict policies, durable crash journal, hash-chain tamper evidence, checkpoints,
read-only dashboard, read-only CoreProtect import.

**Where CoreProtect is ahead or Chronicle is absent:**

| Gap | Status |
|---|---|
| `/co migrate-db` backend migration | **NO** — Chronicle imports CP data, it does not migrate its own backend |
| DuckDB / ClickHouse | **NO** |
| PostgreSQL | **NO** |
| Built-in timeline / time machine | **NO** — no such code exists |
| Folia | **NO** — self-disables, deliberate |
| FastAsyncWorldEdit | **NO** — softdepend only, capture unverified |
| Client-mod networking, Fabric/Hytale ports | **NO** — out of scope |
| MySQL / MariaDB | implemented, **UNTESTED** |
| GUI, heatmaps, saved queries, top | implemented, **UNTESTED** |

The matrix was corrected twice during this work: an earlier revision marked almost
everything implemented with tests that did not exist. That was aspirational and has
been replaced with 45 evidence-backed rows.

---

## 7. Reproducibility and release

- `tools/package.py` pins every zip entry to a fixed epoch and mode and walks entries
  in sorted order. Two consecutive offline builds produce a **byte-identical jar**.
- The Maven jar is the reference build used by CI and releases. It is **not**
  byte-identical to the offline ECJ jar (different compiler and shading order), so
  checksums are only comparable within one build path. This is stated in the README.
- `release.yml` refuses to publish if the tag disagrees with the pom version, runs
  `mvn verify`, generates a `.sha256` per jar, checks it with `sha256sum -c` before
  upload, and writes release notes that state runtime vs compile-only coverage.

### Release history

**`v1.0.0` is superseded.** It was published before defects 11–13 were found. In
particular it could overwrite an administrator's own inventory when undoing another
player's inventory transaction. It is left published as the historical first build,
with a note pointing at 1.0.1.

| File | Bytes | SHA-256 |
|---|---|---|
| `Chronicle-1.0.0.jar` | 13,181,950 | `69599017e31aa10282796d1a3f03b49b649313dc628723dd5186f9fde7529e2d` |

**`v1.0.1` is the current release** (CI-verified):

| File | Bytes | SHA-256 |
|---|---|---|
| `Chronicle-1.0.1.jar` | 13,182,927 | `d64467f8dfa38bddfd63b574c0288dbad603069d482d8c5d4084458258ac3f18` |
| `Chronicle-1.0.1.jar.sha256` | 86 | — |
| `RELEASE-NOTES.md` | 803 | — |

It carries the three correctness fixes, adds no schema change, and opens a 1.0.0
database unchanged — verified by running the full 32-test suite against the existing
1.0.0 database with no migration step.

Verify any download with `sha256sum -c Chronicle-<version>.jar.sha256`.

---

## 8. CI infrastructure problems solved

The pipeline itself had defects that produced misleading results. Each was
diagnosed and fixed rather than worked around:

| Problem | Root cause | Fix |
|---|---|---|
| Paper download failed | v3 key is `server:default`, and the body was truncated before `jq` | full body → jq → SHA-256 verify → v2 fallback |
| SpotBugs tables empty | SpotBugs emits **single-quoted** XML attributes | `tr "'" '"'` before matching |
| Test results overwritten | each invocation replaced the file | merge by test name, stamp jar hash + timestamp |
| Jar hash meaningless | zip entries carried filesystem mtimes | fixed epoch/mode, sorted walk |
| Evidence commit failed | pulled with a dirty tree, then deadlocked in a conflicted rebase | `tools/ci-commit-evidence.sh`: commit first, `rebase -X theirs`, abort before retry |
| Bot install failed silently | no diagnostics | full npm logging + pinned-version fallback + load smoke check |

The evidence-commit script was verified locally against a bare remote for both a
moved-tip rejection and a conflicting evidence file before being trusted in CI.

---

## 9. What is NOT verified

Listed plainly, because a report that only lists successes is not useful:

- **MySQL/MariaDB**: dialect and pooling implemented, never run against a live server.
- **Runtime support beyond Paper 1.21**: 1.21.4 and 1.21.8 are **compile-tested only**.
- **Retention scheduler**: the manual gate is tested; the timed scheduler is not.
- **GUI, heatmap, top, saved queries**: commands exist and run, no automated assertion.
- **Public API**: used internally, no external-consumer test.
- **Multi-server identity**: schema supports it, no two-server test.
- **Queue saturation / spill replay, disk-full, database loss, world unload, API
  flood**: no automated tests.
- **Dashboard UI**: security is tested (T16), the interface is not.
- **Imported container/item metadata**: preserved but **not restorable**; only block
  material and block data restore.
- **283 SpotBugs findings**: triaged with stated rationale, not suppressed.
  Most are public-field and defensive-copy advice on hot paths; the genuinely
  suspicious ones (14 possible-null paths, 4 dead-code findings) are recorded as open.

---

## 10. How to reproduce

```bash
# Build (offline, byte-reproducible)
JAVA_HOME=/path/to/jdk21 ./tools/build.sh
sha256sum build/Chronicle-1.0.1.jar

# Or the reference build
mvn -B verify

# Real-server suite
cp build/Chronicle-1.0.1.jar .testserver/plugins/
(cd .testserver && java -Xms1G -Xmx1500M -XX:+UseG1GC -jar paper.jar --nogui) &
(cd .testbot && node bot.js) &                                        # bot A
(cd .testbot && BOT_NAME=TestBotB BOT_CONTROL_PORT=25581 node bot.js) &  # bot B
python3 tools/rcon.py "op TestBot" && python3 tools/rcon.py "op TestBotB"
python3 tools/testsuite.py          # T28 kills the server; run it last
# restart the server and bots, then:
python3 tools/testsuite.py T29
```

T06 and T32 need two bots. T23 needs a real CoreProtect database. T28 terminates the
server; T29 runs after the restart.

---

## 11. Document index

| | |
|---|---|
| [Installation](INSTALLATION.md) | [Configuration](CONFIGURATION.md) |
| [Commands](COMMANDS.md) | [Permissions](PERMISSIONS.md) |
| [Rollback & restore](ROLLBACK_AND_RESTORE.md) | [Database](DATABASE.md) |
| [Migration](MIGRATION.md) | [Integrations](INTEGRATIONS.md) |
| [Compatibility](COMPATIBILITY.md) | [Performance](PERFORMANCE.md) |
| [Security](SECURITY.md) | [Architecture](ARCHITECTURE.md) |
| [API](API.md) | [Testing](TESTING.md) |
| [Static analysis](STATIC-ANALYSIS.md) | [Troubleshooting](TROUBLESHOOTING.md) |
| [Status legend](STATUS-LEGEND.md) | [Changelog](CHANGELOG.md) |
