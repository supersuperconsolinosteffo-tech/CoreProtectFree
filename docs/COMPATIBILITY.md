# Compatibility

A jar that merely *enables* on a platform is not compatible with it. This page separates
what was compiled, what was run, and what was never tested.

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
| Minecraft < 1.21 | **Unsupported** | `api-version: 1.21` |

Compiling against an API is a **necessary but not sufficient** condition for runtime
support. Only Paper 1.21 build 130 has been exercised by the suite. The workflows request
build 99 and fall back to the latest stable build when it is unavailable; the build actually
used is recorded in each evidence file, so the number above is read from evidence rather
than assumed.

### Why Folia is unsupported rather than "probably fine"

Folia requires region-aware scheduling. Chronicle's recovery applier uses a global
per-tick batch scheduler and its pipeline assumes a single main thread. Making that
region-correct is real work that has not been done. Rather than claim untested support,
the plugin detects Folia and disables itself.

## Integrations

| Integration | Status | Evidence |
|---|---|---|
| **WorldEdit 7.3.9** | **Implemented + tested** | T22; 4,800-block edits captured and attributed |
| WorldEdit 7.4.2 | **Compile-time only** | Used as the compile dependency; runtime tested on 7.3.9 |
| **FastAsyncWorldEdit 2.16.3** (Paper asset) | **Implemented + tested** | `ci-reports/fawe-integration.md` — T43–T48, 7/7 on Paper 1.21-130. Dedicated batch-processor integration; see [FAWE-INTEGRATION.md](FAWE-INTEGRATION.md) |
| FastAsyncWorldEdit, other versions | **Implemented, untested** | Compiled against 2.16.3. The APIs used are FAWE-specific and have changed between minors; a mismatch is reported at startup, not hidden |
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

| Version | Status |
|---|---|
| 21 | **Implemented + tested** — CI and the real-server rig both use Temurin 21.0.3 |
| 22+ | **Implemented, untested** — bytecode targets 21 |
| < 21 | **Unsupported** — compiled with `--release 21` |

## Database

| Backend | Version actually run | Status | Evidence |
|---|---|---|---|
| SQLite | 3.41.2 (bundled driver) | **Implemented + tested** | `ci-reports/db-sqlite.md` — 20 passed, 0 failed, 2 not run (server-only checks); plus every real-server test |
| MySQL | **8.0.46** | **Implemented + tested** | `ci-reports/db-mysql-8.0.md` — 22 passed, 0 failed |
| MySQL | **8.4.13** | **Implemented + tested** | `ci-reports/db-mysql-8.4.md` — 22 passed, 0 failed |
| MariaDB | **11.4.14** | **Implemented + tested** | `ci-reports/db-mariadb-11.4.md` — 22 passed, 0 failed |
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
