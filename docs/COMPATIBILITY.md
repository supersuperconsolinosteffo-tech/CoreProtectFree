# Compatibility

A jar that merely *enables* on a platform is not compatible with it. This page separates
what was compiled, what was run, and what was never tested.

## Platform matrix

| Platform | Status | Evidence |
|---|---|---|
| **Paper 1.21** (build 99) | **Implemented + tested** | The full 30-test real-server suite runs on it |
| Paper 1.21.4 API | **Compiles** | `ci-reports/compat-1.21.4-R0.1-SNAPSHOT.md` — PASSED |
| Paper 1.21.8 API | **Compiles** | `ci-reports/compat-1.21.8-R0.1-SNAPSHOT.md` — PASSED |
| Paper 1.21.x runtime (other builds) | **Implemented, untested** | Compiles against the APIs; not exercised at runtime |
| **Folia** | **Unsupported** | `folia-supported: false`; the plugin disables itself with a clear log message |
| Spigot / Bukkit | **Unsupported** | Uses Paper-only API; not tested, not advertised |
| Purpur | **Implemented, untested** | Purpur is a Paper superset, but no Purpur runtime was tested |
| MultiPaper | **Unsupported** | Distributed tick model untested |
| Minecraft < 1.21 | **Unsupported** | `api-version: 1.21` |

Compiling against an API is a **necessary but not sufficient** condition for runtime
support. Only Paper 1.21-99 has been exercised by the suite.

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
| **FastAsyncWorldEdit** | **Unsupported** | Declared as a `softdepend` only. FAWE replaces the edit pipeline; the `EditSession` wrapping point was never verified against it. No capture is claimed. |
| CoreProtect (coexistence) | **Implemented + tested** | Both plugins ran together on the same server; `/co` is not aliased |
| CoreProtect import | **Implemented + tested** | T23 against a real CE 24.1 database |
| Vault / economy | **Unsupported** | Not implemented |
| Discord / webhook export | **Planned** | Not implemented |

The FAWE `softdepend` entry exists so load order is sane if FAWE is present. **It is not
a claim of support.** If you run FAWE, verify capture yourself before relying on it.

## Java

| Version | Status |
|---|---|
| 21 | **Implemented + tested** — CI and the real-server rig both use Temurin 21.0.3 |
| 22+ | **Implemented, untested** — bytecode targets 21 |
| < 21 | **Unsupported** — compiled with `--release 21` |

## Database

| Backend | Status |
|---|---|
| SQLite | **Implemented + tested** |
| MySQL / MariaDB | **Implemented, untested** |
| PostgreSQL, DuckDB, ClickHouse | **Unsupported** |

## What was never inspected

CoreProtect's **Patreon and experimental builds were not accessible**. They were never
downloaded, decompiled or inspected. Every comparison in this repository is against the
free **Community Edition 24.1** obtained from Modrinth, plus the public `master` source
on GitHub. Claims about Patreon-only behaviour are drawn from CoreProtect's public
documentation and are labelled as such in
[`research/COMPETITIVE_MATRIX.md`](../research/COMPETITIVE_MATRIX.md).
