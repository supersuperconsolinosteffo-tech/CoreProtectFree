# Chronicle

A Minecraft logging, investigation and rollback plugin for Paper. **Everything is free.**
No donation keys, no licence checks, no paid unlocks, no artificial restrictions.

Chronicle is an original implementation (`dev.chronicle`), written to compete with
CoreProtect — including the features CoreProtect gates behind donations. It is not a
fork, and no CoreProtect code is copied.

```
/chronicle inspect                      # click a block, see who did what
/chronicle lookup u:Alice t:2h r:30     # investigate
/chronicle rollback u:Griefer t:1d #preview
/chronicle rollback u:Griefer t:1d #confirm
```

## Status at a glance

| | |
|---|---|
| Version | 1.1.0 |
| Schema | v4 (auto-migrated from v3; indexes only) |
| Platform | Paper 1.21+ (Java 21) |
| Storage | SQLite (tested), MySQL/MariaDB (implemented, untested) |
| Unit tests | **30 passed** — [evidence](ci-reports/unit-tests.md) |
| Real-server tests | **32 passed** on Paper 1.21-99 — [details](docs/TESTING.md) |
| Languages | English, Italian (156 keys each) |
| Licence | Free, all features |

## What it does

- **Capture** — blocks, natural processes, containers, inventories, items, entities,
  signs, sessions, usernames. True causation: environment actors are used when the cause
  is unknown, and a nearby player is **never** guessed.
- **Investigate** — inspector, rich lookups, clickable pagination, read-only GUI,
  heatmaps, saved queries.
- **Recover** — rollback and restore with sequence-correct ordering, dry-run previews,
  conflict policies, batching, progress, cancellation, journaling and undo. Rolling back
  one player does not clobber another player's later work.
- **Survive failure** — bounded queue with explicit saturation policy, crash-safe
  journal, integrity verification, hash-chained audit trail.
- **Import** — read-only CoreProtect history migration with dry run and dedupe.

## Compared with CoreProtect

Measured, not asserted. Under 38,400 identical player-attributed WorldEdit changes:

| | CoreProtect CE 24.1 | Chronicle 1.0.0 |
|---|---|---|
| Changes captured | 38,400 | 38,400 |
| Median write-phase seconds | 15.094 | 15.092 |
| Point lookup (storage layer) | 2.297 ms | **0.009 ms** |
| Database size | 3.3 MB | 12.0 MB |

The write-phase times are **indistinguishable** — the load generator is the bottleneck,
so the harness cannot resolve a small logging overhead. That is reported as "no
difference detectable at this load", not "zero overhead". Chronicle's database is
**3.63x larger** because it stores before *and* after state plus richer identity.

Full methodology and raw data: [benchmarks/](benchmarks/).

Features CoreProtect gates behind donations — automatic retention/purge and database
migration — are **free** here.

**CoreProtect's Patreon and experimental builds were never accessible and were never
inspected.** All comparison is against the free Community Edition 24.1 and the public
source. See [research/COMPETITIVE_MATRIX.md](research/COMPETITIVE_MATRIX.md).

## Honest limits

Read these before deploying:

- **Folia is unsupported.** The plugin detects it and disables itself rather than
  misbehaving. Spigot/Bukkit and MultiPaper are also unsupported.
- **FastAsyncWorldEdit is unsupported.** WorldEdit 7.3.9 is tested; FAWE's pipeline
  differs and capture was never verified against it.
- **MySQL/MariaDB is implemented but untested.**
- **Imported CoreProtect container/item metadata is preserved but not restorable.**
  Imported block history is restorable; chest contents from before the migration are not.
- **Interrupted operations are marked and preserved, not auto-resumed.**
- The hash chain is **tamper evidence, not tamper proofing**. It cannot defend against
  an administrator with write access to the database.
- Queue saturation, disk-full, DB-loss, world-unload and API-flood scenarios have
  **no automated tests** yet.

Every feature is labelled *implemented + tested*, *implemented untested*, *partial*,
*unsupported* or *planned* in the docs. See [the legend](docs/STATUS-LEGEND.md).

## Install

1. Download `Chronicle-1.1.0.jar` from [Releases](../../releases/tag/v1.1.0).
2. `sha256sum -c Chronicle-1.1.0.jar.sha256`

   Expected: `f2267af7d2b1c102460a4dc93da5e947298125b4e65f69c3f78c0b059ae20e3e`
   (13,205,927 bytes). Builds are reproducible, so this is **byte-identical to the jar the
   CI real-server suite passed 39/39 tests against** — not merely a jar built from the same
   commit. See the [final report](docs/FINAL-REPORT.md#release-integrity--the-published-jar-is-the-tested-jar).
3. Put it in `plugins/`, start the server.
4. `/chronicle status`
5. Grant permissions — **nothing is granted to non-operators by default**.

Details: [docs/INSTALLATION.md](docs/INSTALLATION.md).

## Privacy defaults

Chat, command, interaction and natural mob-spawn logging are **off**. The web dashboard
is **off**, read-only, and refuses to start without a strong token. Automatic deletion is
**off**. A fresh install does not silently start collecting personal data.

See [docs/SECURITY.md](docs/SECURITY.md).

## Documentation

| | |
|---|---|
| [Installation](docs/INSTALLATION.md) | [Commands](docs/COMMANDS.md) |
| [Permissions](docs/PERMISSIONS.md) | [Configuration](docs/CONFIGURATION.md) |
| [Database](docs/DATABASE.md) | [Rollback and restore](docs/ROLLBACK_AND_RESTORE.md) |
| [API](docs/API.md) | [Integrations](docs/INTEGRATIONS.md) |
| [Migration](docs/MIGRATION.md) | [Performance](docs/PERFORMANCE.md) |
| [Troubleshooting](docs/TROUBLESHOOTING.md) | [Compatibility](docs/COMPATIBILITY.md) |
| [Security](docs/SECURITY.md) | [Architecture](docs/ARCHITECTURE.md) |
| [Testing](docs/TESTING.md) | [Changelog](docs/CHANGELOG.md) |
| [Static analysis](docs/STATIC-ANALYSIS.md) | [**Final report**](docs/FINAL-REPORT.md) |
| [Cycle-2 benchmark results](benchmarks/cycle2/RESULTS.md) | [Failure injection](benchmarks/cycle2/STAGE5-FAILURE-INJECTION.md) |

## Building

```bash
mvn -B verify        # JDK 21; compiles, runs 30 unit tests, shades the jar
```

CI runs the same command plus static analysis, formatting, dependency audit, a Paper API
compile matrix and a real-server integration suite. Evidence is committed to
[`ci-reports/`](ci-reports/) so results are verifiable without CI log access.

### Reproducible offline build

`tools/build.sh` compiles with ECJ and packages with `tools/package.py`, which pins
every zip entry to a fixed epoch and mode and walks entries in sorted order. Two
consecutive runs produce a **byte-identical jar**, so its SHA-256 is meaningful:

```bash
JAVA_HOME=/path/to/jdk21 ./tools/build.sh
sha256sum build/Chronicle-1.1.0.jar
```

The Maven build is the reference build used by CI and by releases. Its jar is
functionally the same plugin but is **not** byte-identical to the offline one
(different compiler and shading order), so compare checksums only within the same
build path.

### Releases

`.github/workflows/release.yml` runs on a `v*` tag or manual dispatch. It refuses to
publish if the tag disagrees with the pom version, runs `mvn verify` (unit tests must
pass), and attaches the jar plus a `.sha256` that is checked with `sha256sum -c`
before upload. Verify a download with:

```bash
sha256sum -c Chronicle-1.1.0.jar.sha256
```

## Development story

Twelve real defects were found by asserting on behaviour rather than reading code —
including WorldEdit capturing **zero** edits while CoreProtect captured all of them,
imported rows sharing sequence 0, and a door's unbroken half never being logged. Each is
fixed and covered by a regression test. They are listed in
[docs/TESTING.md](docs/TESTING.md) and [docs/CHANGELOG.md](docs/CHANGELOG.md), not hidden.
