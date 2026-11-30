# Installation

## Upgrading from 1.0.0

Replace the jar and restart. **No schema change and no migration step** — 1.0.1 opens
a 1.0.0 database unchanged. Remove the old `Chronicle-1.0.0.jar` from `plugins/` so
two versions are not loaded at once.

1.0.0 is superseded: undoing another player's inventory transaction could overwrite
the administrator's own inventory. Upgrade rather than staying on it.

## Requirements

| Item | Requirement |
|---|---|
| Server | Paper 1.21 or newer (see [COMPATIBILITY.md](COMPATIBILITY.md)) |
| Java | 21 or newer |
| Disk | ~15 MB for the plugin; history grows with activity |
| Database | SQLite (bundled, zero setup) or MySQL/MariaDB |
| Optional | WorldEdit 7.3.x for edit capture |

Nothing else to install. The SQLite JDBC driver is shaded into the jar.

## Steps

1. Download `Chronicle-1.1.0.jar` from the release page.
2. Verify it:
   ```bash
   sha256sum -c Chronicle-1.1.0.jar.sha256
   ```
3. Drop it into `plugins/`.
4. Start the server. Chronicle creates `plugins/Chronicle/` with `config.yml`,
   `lang/`, and `chronicle.db`.
5. Check it is alive:
   ```
   /chronicle status
   ```
   You should see the backend, schema version, queue depth and captured counts.
6. Grant permissions. **Nothing is granted to non-operators by default.** See
   [PERMISSIONS.md](PERMISSIONS.md).

## First-run defaults worth knowing

- Chat, command, interaction and natural mob-spawn logging are **off**. They are
  privacy-sensitive or very high volume. See [SECURITY.md](SECURITY.md).
- The web dashboard is **off** and refuses to start without a token of at least
  24 characters. It is read-only by design.
- Automatic retention/purge is **off**. Nothing is ever deleted unless you enable it.
- `require-bounded` queries are on: a lookup with no time/player/world/radius filter
  is refused rather than scanning the whole table.

## Migrating from CoreProtect

Chronicle does not alias `/co`, so both plugins can run side by side while you
compare them. To import history:

```
/chronicle migrate path:plugins/CoreProtect/database.db #dryrun
/chronicle migrate path:plugins/CoreProtect/database.db #confirm
```

The source database is opened read-only and is never modified. See
[MIGRATION.md](MIGRATION.md).

## Building from source

With Maven and JDK 21:

```bash
mvn -B verify          # compiles, runs the 30 unit tests, shades the jar
ls target/Chronicle-1.1.0.jar
```

The repository also carries an offline build path (`tools/build.sh`) that uses a
vendored ECJ compiler, for environments without Maven. It skips test compilation
when JUnit is not on the classpath; CI runs the tests through Maven.

## Uninstalling

Stop the server, remove the jar. `plugins/Chronicle/` keeps your history; delete it
only if you intend to lose it. Chronicle does not write outside its own folder.
