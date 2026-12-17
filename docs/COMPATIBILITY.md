# Compatibility

A jar that merely *enables* on a platform is not compatible with it. This page separates
what was compiled, what was run, and what was never tested.

> **1.4.0 compatibility expansion is in progress.** The currently released and verified
> baseline remains Paper 1.21 only. The dated 1.20.4–26.3 metadata inventory is in
> [COMPATIBILITY-MATRIX-1.4.md](COMPATIBILITY-MATRIX-1.4.md); publisher metadata is not
> runtime evidence. Do not infer support for any pending version from the matrix.

## Platform matrix

| Platform | Status | Evidence |
|---|---|---|
| **Paper 1.21** (build 130) | **Implemented + tested** | The real-server suite runs on it; `ci-reports/integration.md`, `ci-reports/fawe-integration.md` |
| Paper 1.21.4 API | **Compiles** | `ci-reports/compat-1.21.4-R0.1-SNAPSHOT.md` — PASSED |
| Paper 1.21.8 API | **Compiles** | `ci-reports/compat-1.21.8-R0.1-SNAPSHOT.md` — PASSED |
| Paper 1.21.x runtime (other builds) | **Implemented, untested** | Compiles against the APIs; not exercised at runtime |
| **Folia** | **Unsupported** | `folia-supported: false`; the plugin disables itself with a clear log message |
| Spigot / Bukkit | **Unsupported** | Uses Paper-only API; not tested, not advertised |
| Purpur | **Implemented, untested** | Purpur is a Paper superset, but no Purpur runtime was tested |
| MultiPaper | **Unsupported** | Distributed tick model untested |
| Minecraft 1.20.4–26.3 | **Pending per version** | See [the dated 1.4.0 matrix](COMPATIBILITY-MATRIX-1.4.md); no expanded runtime support is claimed yet |

Compiling against an API is a **necessary but not sufficient** condition for runtime
support. The 1.3.0 real-server baseline is Paper 1.21 build 130. The compatibility API
compile workflow is being expanded to older and newer API generations; its outcome cannot
replace runtime, editor, and database tests. Exact Paper build IDs and unresolved versions
are recorded in the matrix. No latest-build fallback is treated as a pinned version.

### Why Folia is unsupported rather than "probably fine"

Folia requires region-aware scheduling. Chronicle's recovery applier uses a global
per-tick batch scheduler and its pipeline assumes a single main thread. Making that
region-correct is real work that has not been done. Rather than claim untested support,
the plugin detects Folia and disables itself.

## Integrations

| Integration | Status | Evidence |
|---|---|---|
| **WorldEdit 7.3.9** | **Implemented + tested on Paper 1.21** | T22; large edits captured and attributed. No older/newer Minecraft compatibility implied |
| WorldEdit 7.4.2 | **Compile-time only on the existing build** | Used as the compile dependency; runtime tested on 7.3.9 only |
| **FastAsyncWorldEdit 2.16.3** (Paper asset) | **Implemented + tested on Paper 1.21** | `ci-reports/fawe-integration.md` — T43–T48, 7/7. Dedicated shared batch-processor integration; see [FAWE-INTEGRATION.md](FAWE-INTEGRATION.md) |
| Other WorldEdit/FAWE versions in the 1.4.0 inventory | **Publisher-listed only; runtime pending** | Exact candidates are version-specific in [COMPATIBILITY-MATRIX-1.4.md](COMPATIBILITY-MATRIX-1.4.md); no compatibility is inferred from matching API numbers |
| FAWE block-entity **contents** (containers, signs, spawners) | **Not restorable** | FAWE exposes vanilla NBT and there is no public Bukkit API to write it back. Affected records are tagged and recovery **refuses** them as conflicts rather than writing an empty container |
| CoreProtect (coexistence) | **Implemented + tested** | Both plugins ran together on the same server; `/co` is not aliased |
| CoreProtect import | **Implemented + tested** | T23 against a real CE 24.1 database |
| Vault / economy | **Unsupported** | Not implemented |
| Discord / webhook export | **Planned** | Not implemented |

FAWE remains **optional**: it is a `softdepend`, nothing from it is shaded into the jar, and
the integration class is never loaded when it is absent. Exactly one editor integration
attaches, so WorldEdit and FAWE cannot double-log the same edit.

`/chronicle status` reports which integration attached and its live counters, so a silent
zero-capture configuration is visible from the console rather than inferred.

## Java

Minecraft's own version metadata resolved for the 1.20.4–26.3 inventory declares Java 17
for 1.20.4, Java 21 from 1.20.5 through 1.21.11, and Java 25 for 26.x. The compatibility
build is being adjusted to emit Java 17 bytecode; this is not yet a runtime support claim.

| Server generation | Required runtime from Mojang version metadata | Chronicle status |
|---|---:|---|
| 1.20.4 | 17 | Pending real-server verification |
| 1.20.5–1.21.11 | 21 | 21 tested on the 1.3.0 Paper 1.21 baseline; each target version remains pending |
| 26.1–26.3 | 25 | Pending real-server verification |

## Database

| Backend | Version actually run | Status | Evidence |
|---|---|---|---|
| SQLite | 3.41.2 (bundled driver) | **Implemented + tested** | `ci-reports/db-sqlite.md` — 22 passed, 0 failed, 2 not run (server-only checks); plus every real-server test |
| MySQL | **8.0.46** | **Implemented + tested** | `ci-reports/db-mysql-8.0.md` — 24 passed, 0 failed |
| MySQL | **8.4.13** | **Implemented + tested** | `ci-reports/db-mysql-8.4.md` — 24 passed, 0 failed |
| MariaDB | **11.4.14** | **Implemented + tested** | `ci-reports/db-mariadb-11.4.md` — 24 passed, 0 failed |
| MySQL / MariaDB, other versions | — | **Implemented, untested** | Only the versions above were run |
| PostgreSQL, DuckDB, ClickHouse | — | **Unsupported** | Not implemented |

The engine versions are read from `DatabaseMetaData` at runtime and recorded in `chr_meta`
(`engine_product`, `engine_version`), so the claim is tied to the server that answered, not
to the config keyword. MariaDB reports its product name as `MySQL` with a
`-MariaDB-` version suffix; the container image is recorded alongside it in the evidence.

### Crash recovery and resume

| Capability | Status | Evidence |
|---|---|---|
| Interrupted operation detected and reconciled on startup | **Implemented + tested** | `ci-reports/integration.md` T28/T29 — real `kill -9`, `PRAGMA integrity_check = ok`, hash chain intact across the crash |
| Resume applies the verified remainder | **Implemented + tested** | `ci-reports/resume-integration.md` T49 — 27,648-block rollback interrupted, restarted, resumed; every block verified with one whole-region comparison |
| Resume is idempotent | **Implemented + tested** | T50 — a second resume is declined with an explanation and changes nothing |
| Resume refuses a conflicting position | **Implemented + tested** | T51 — one position overwritten with an unrelated block; the whole resume is refused, naming the position and the material found |
| Automatic resume on startup | **Not implemented, by design** | Nothing is replayed without an explicit command |
| Resuming container/inventory/entity records | **Not implemented** | Reported as *not verifiable* rather than guessed at |

The journal commits synchronously; the Minecraft world is saved periodically. A hard crash can
therefore lose changes already flagged applied, so resume verifies **every** planned position
against the world rather than trusting the flag. That asymmetry was measured, not assumed: the
journal reported 768 of 27,648 changes applied while the world, reverted to its last save, had
none of them.

### What the storage verification covers, and what it does not

`tools/verify/DatabaseCompatVerify.java` drives the **real** `Database`, `EventStore`,
`LoggingPipeline`, `ConnectionPool`, `OperationJournal` and `RetentionService` — no mocks,
no substituted SQL. It covers fresh init, idempotent re-init, v1→v4 upgrade with
byte-identical rows, interrupted migration repair, batch writes, payload fidelity, queries,
8-writer/4-reader concurrency, restart persistence, retention purge, transaction atomicity,
pool ceiling and leak checks, server-side connection kill, authentication failure, hash-chain
tamper detection, interrupted-operation reconciliation, corrupted payloads, shutdown
mid-flight, database loss with spill/replay, and 54-slot inventory payloads.

It does **not** cover world-state application or rollback, which need a live Paper server.
Those are covered by the Integration workflow. **The MySQL/MariaDB runs verify the storage
contract, not block application on those engines** — the real-server suite runs on SQLite.
See [DATABASE.md](DATABASE.md) for the engine differences that make this distinction
meaningful.

## What was never inspected

CoreProtect's **Patreon and experimental builds were not accessible**. They were never
downloaded, decompiled or inspected. Every comparison in this repository is against the
free **Community Edition 24.1** obtained from Modrinth, plus the public `master` source
on GitHub. Claims about Patreon-only behaviour are drawn from CoreProtect's public
documentation and are labelled as such in
[`research/COMPETITIVE_MATRIX.md`](../research/COMPETITIVE_MATRIX.md).
