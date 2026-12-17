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
| Version | [1.3.0](../../releases/tag/v1.3.0) |
| Schema | v5 (auto-migrated from v1–v4) |
| Platform | Paper 1.21 (Java 21) — verified baseline; other versions pending |
| Storage | SQLite, **MySQL 8.0/8.4 and MariaDB 11.4 — tested on the 1.3.0 baseline** |
| Editors | WorldEdit 7.3.9 and **FAWE 2.16.3 — tested on Paper 1.21 only** |
| Unit tests | **59 passed** — [evidence](ci-reports/unit-tests.md) |
| Real-server tests | Paper 1.21-130 — [details](docs/TESTING.md) |
| FAWE real-server tests | **7/7** — [evidence](ci-reports/fawe-integration.md) |
| Crash-resume tests | **5/5** — [evidence](ci-reports/resume-integration.md) |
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
  one player does not clobber another player's later work. An operation interrupted by a
  crash can be **resumed** against the live world: already-applied changes are skipped,
  pending ones applied, and a position that changed in the meantime refuses the whole
  resume rather than overwriting it.
- **Editor integration** — WorldEdit and FastAsyncWorldEdit, each through its own native
  hook, with before *and* after state, correct attribution and one session id per edit.
  Exactly one attaches, so an edit is never logged twice.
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
- **FAWE block-entity contents are not restorable.** FAWE exposes vanilla NBT and there is
  no public Bukkit API to write it back. Chronicle records the edit, tags it, and
  **refuses** recovery of the affected container rather than emptying it. WorldEdit 7.3.9
  captures tile data and restores it.
- **FAWE is verified only at 2.16.3** on the Paper asset, on Paper 1.21-130. The APIs used
  are FAWE-specific and have changed between minor versions.
- **MySQL/MariaDB storage is tested at 8.0.46, 8.4.13 and 11.4.14.** Those runs verify the
  storage contract; block application on those engines is **not** covered by the
  real-server suite, which runs on SQLite.
- **Item-category recovery is unsupported.** Chronicle records item events (such as drops,
  pickups, consumption and item breakage) for investigation, but `Category.ITEM` is not a
  reversible category: those events are not restored by rollback or restore. This is
  distinct from `Category.INVENTORY`, which is a supported recovery category for the
  inventory changes Chronicle captures. Unsupported matches are reported as skipped, not
  counted as successful restorations; use `#verbose` to see the unsupported category.
  Recovery support is category- and payload-specific, not a promise that every inventory
  or item operation can be reversed. Imported CoreProtect container/item metadata is
  preserved but not restorable; imported block history is restorable, not old chest contents.
- **Interrupted operations are never auto-resumed on startup.** `/chronicle resume <id>`
  is explicit and verifies every planned position against the world first — including ones
  already marked applied, because a crash can lose world changes the journal recorded.
  Container, inventory and entity records are reported as not verifiable rather than guessed
  at, and a single conflicting position refuses the whole resume.
- The hash chain is **tamper evidence, not tamper proofing**. It cannot defend against
  an administrator with write access to the database.
- Queue saturation, DB-loss with spill/replay, server-killed connections, authentication
  failure and corrupted payloads **are** covered by the storage verification suite.
  Disk-full (`SQLITE_FULL`), true power-loss and world-unload are **not** covered.

Every feature is labelled *implemented + tested*, *implemented untested*, *partial*,
*unsupported* or *planned* in the docs. See [the legend](docs/STATUS-LEGEND.md).

## Install

1. Download `Chronicle-1.2.0.jar` from [Releases](../../releases/tag/v1.2.0).
2. `sha256sum -c Chronicle-1.2.0.jar.sha256`

   Expected: `239d5cd1f192832f34d76f150369366effc73271026f942cd8be081c60a9e5c6`
   (13,206,082 bytes). Builds are reproducible, so this is **byte-identical to the jar the
   CI real-server suite passed 41/41 against, with no retries** — not merely a jar built
   from the same commit. See the [final report](docs/FINAL-REPORT.md).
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
| [1.4.0 compatibility matrix (pending)](docs/COMPATIBILITY-MATRIX-1.4.md) | [Cycle 5 release validation](docs/CYCLE-5-REPORT.md) |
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
sha256sum build/Chronicle-1.3.0.jar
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
sha256sum -c Chronicle-1.2.0.jar.sha256
```

## Development story

Twelve real defects were found by asserting on behaviour rather than reading code —
including WorldEdit capturing **zero** edits while CoreProtect captured all of them,
imported rows sharing sequence 0, and a door's unbroken half never being logged. Each is
fixed and covered by a regression test. They are listed in
[docs/TESTING.md](docs/TESTING.md) and [docs/CHANGELOG.md](docs/CHANGELOG.md), not hidden.
