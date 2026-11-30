# Migration

## Chronicle schema upgrades (1.0.1 → 1.1.0, v3 → v4)

Automatic on first start. **Indexes only** — no table, column or row is altered.

| Step | Action | Idempotent |
|---|---|---|
| 1 | `CREATE INDEX IF NOT EXISTS ix_event_actor_seq (actor, seq)` | yes |
| 2 | In one transaction: `DROP INDEX IF EXISTS ix_event_op`, then create it partial (`WHERE op >= 0`) | yes |
| 3 | Write `schema_version = 4` | yes |

The version marker is written only after both steps succeed. The partial index is
detected from its stored DDL (`sqlite_master.sql` contains `WHERE`), **not** from the
marker, so a database interrupted between the steps is repaired on the next start even
though its marker never advanced.

### Proven on a copy of a real 1.0.1 database

`tools/verify/MigrationVerify.java` against a 27,914,240-byte, 95,278-row production copy:
**4,864 checks, 0 failures.**

| Scenario | Result |
|---|---|
| Normal migration | version → 4; **every event row byte-identical** (SHA-256 over all 20 columns of all 95,278 rows); all 8 other tables identical; `integrity_check` ok |
| Historical payloads | 5,000 real v1 payloads decoded after migration; 4,832 session UUIDs intact |
| Crash after step 1, before step 2 | reopen completes the swap; no rows changed |
| Crash after the swap, before the version write | reopen advances the version; exactly one op index |
| Re-running `initialize()` twice | idempotent; still byte-identical |
| Fresh database | created directly at v4 |
| **Source database** | **still v3, fingerprint unchanged — never written** |

### Payload formats coexist

Payload format v2 is additive and self-describing. Old v1 payloads are **not** rewritten;
the v1 reader is retained verbatim. Both formats live in the same column and both decode.
T34 asserts this on the live database.

### Downgrade

A 1.0.1 build reads every v4 **row** normally, because no row or column changed. Two
caveats:

- Its unguarded `WHERE op = ?` cannot use the partial index and will scan. Performance,
  not correctness.
- **1.0.1 cannot decode v2 payloads.** Events captured after the upgrade carry v2, so
  downgrading loses access to their block-data and session detail. Treat 1.1.0 as a
  one-way upgrade for newly captured data and keep a pre-upgrade backup.

### Size note

On the 95,278-row copy the migration grew the file 27,914,240 → 29,106,176 bytes (+4.3%):
at that row count the old op index was only ~1 MB, so the new actor/seq index costs more
than the partial index saves. On a 462,974-row database the net index change is +1.30%
against a VACUUM-only control. The read-path benefit applies at any size.

---

# Migrating from CoreProtect

**The source database is never modified.** It is opened with SQLite's read-only flag
(`open_mode=1`) *and* `Connection.setReadOnly(true)`, and only `SELECT` statements are
issued. **T23** asserts the source is byte-for-byte untouched after an import.

## Usage

```
# 1. See what would happen. Imports nothing.
/chronicle migrate path:plugins/CoreProtect/database.db #dryrun

# 2. Import.
/chronicle migrate path:plugins/CoreProtect/database.db #confirm

# Custom table prefix
/chronicle migrate path:... prefix:co_ #confirm
```

Both plugins can run at the same time: Chronicle does not alias `/co`.

## What is imported

| Source table | Target category | Notes |
|---|---|---|
| `co_block` | BLOCK | Material + block data; fully restorable |
| `co_container` | CONTAINER | Signed amount; metadata preserved as raw bytes |
| `co_item` | ITEM | Action mapped; metadata preserved as raw bytes |
| `co_chat` | CHAT | Text |
| `co_command` | COMMAND | Text |
| `co_sign` | SIGN | Up to 8 lines plus colour/waxed/face when present |
| `co_session` | SESSION | Login/logout |
| `co_username_log` | USERNAME | Name changes |
| `co_entity_spawn` / `co_entity_interaction` | ENTITY | When the source has them |

Tables absent from the source are reported as "absent in source", not treated as errors.

## Mapping details

- **Time**: CoreProtect stores seconds; Chronicle stores milliseconds. Multiplied by 1000.
- **Actors**: `co_user` ids resolved to name + UUID.
- **Worlds**: `co_world` ids resolved to names, then re-keyed as
  `(server, name, uuid, dimension)` in `chr_world`.
- **Materials**: `co_material_map` resolved to namespaced ids.
- **Block data**: `co_blockdata_map` resolved to `BlockData` strings.
- **Actions**: CoreProtect's numeric action ids are mapped explicitly, not by ordinal
  coincidence.
- **Provenance**: every imported row carries `cause = coreprotect-import` and payload
  keys `srcTable` / `srcRow`, so an import is always identifiable and auditable.
- **Raw metadata**: `cpMeta`, `cpItem`, `cpBlockData`, `cpSignLine1..8` preserve the
  original bytes.

## Ordering

The importer **merge-sorts every source table by `(time, rowid)`** and assigns real
global sequence numbers as it goes.

This matters: an earlier version imported table by table and left every imported row at
`seq = 0`. That broke global ordering and would have made chronological recovery
nonsensical — every block change would have appeared to precede every container change
regardless of when it happened. **T23** now asserts imported rows have unique, non-zero
sequences.

## Resumability and dedupe

Each source table has a watermark stored in `chr_meta`, keyed by a hash of the source
path plus the table name. Re-running the same import **does not duplicate records**;
it resumes from the watermark. **T23** asserts the row count is unchanged on a second run.

Because the watermark is per source *file*, importing a fresh copy of the same database
at a new path is treated as a new source. That is intentional and is what the test uses.

## Schema drift

CoreProtect's schema has changed between releases. The importer builds its projection
from the columns **actually present**, rather than a fixed list.

Real example found by testing against CE 24.1: `co_sign` has **no `rolled_back` column**
but does carry `line_5..line_8`, `color`, `color_secondary`, `waxed` and `face`. A fixed
projection failed outright. The importer now includes optional columns only when they
exist, and preserves the modern sign styling.

A second real defect: on tables with an `INTEGER PRIMARY KEY` (`co_username_log`,
`co_entity`) SQLite reports the `rowid` column label as `id`, so a by-name JDBC lookup
threw. The projection now aliases `rowid` explicitly and the cursor reads positionally.

## Post-import checks

The report lists, per table: rows scanned, imported, skipped, and a note. After the
import, run:

```
/chronicle verify
```

**T23** additionally asserts sequence uniqueness across the whole database and that the
source file is unchanged.

## Limitations — read this before relying on an import

| Limitation | Detail |
|---|---|
| **Container and item metadata is preserved but NOT restorable** | The original bytes are stored (`cpItem`, `cpMeta`), but Chronicle cannot reconstruct a CoreProtect-serialised item stack. Imported container/item rows are queryable history, not rollback targets. Only **block material and block data** are restorable from an import. |
| MySQL/MariaDB sources | **Unsupported.** The importer reads SQLite files only. Export to SQLite first, or keep CoreProtect for that history. |
| Rollback of imported block rows | Works, but conflicts are computed against imported ordering; verify with `#preview` first. |
| Patreon/experimental schemas | Never inspected. If a paid build adds columns, they are ignored, not interpreted. |

The container/item limitation is the important one. If your rollback workflow depends on
restoring chest contents from *before* the migration, keep the CoreProtect database and
plugin until that history ages out.
