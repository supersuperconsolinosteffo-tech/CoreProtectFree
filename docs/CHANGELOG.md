# Changelog

## 1.0.0 — unreleased

First public release. Everything is free: no donation keys, licence checks, paid
unlocks or artificial restrictions.

### Added

- Block, natural-process, container, inventory, item, entity, sign, session and
  username capture with explicit causation. Environment actors are used when causation
  is unknown; nearby players are never guessed.
- Inspector with configurable tool, block/adjacent/container inspection and clickable
  paginated chat output.
- Lookup with multi-actor, time (absolute, relative, ranged), world, radius, coordinate,
  material, category, action and text filters; include/exclude; safe limits; saved
  named queries.
- Rollback and restore with sequence-based chronological ordering, dry-run previews,
  conflict detection and `SKIP`/`ABORT`/`OVERWRITE` policies, batching, progress,
  cancellation, journaling and undo.
- Slot-exact inventory restore with item components preserved.
- Named checkpoints (create/list/restore/delete/verify).
- Heatmaps and top-actor aggregation.
- Read-only web dashboard, off by default, token-authenticated with sessions, rate
  limiting, CSRF protection and a strict CSP.
- Integrity verification and an append-only-style SHA-256 operation chain (tamper
  **evidence**, not tamper proofing).
- Read-only CoreProtect SQLite import with dry run, resumable watermarks, dedupe and
  post-import checks.
- Retention and manual purge — equivalent to CoreProtect's donation-gated auto-purge,
  free here.
- Public async API with explicit threading contracts.
- Full English and Italian localization (156 keys each, no hardcoded messages).
- WorldEdit 7.3.9 integration, tested.
- SQLite (WAL) backend; MySQL/MariaDB implemented but untested.

### Fixed during development (found by testing, not by inspection)

1. **WorldEdit captured nothing** — wrong `EditSession` stage (`BEFORE_HISTORY` instead
   of `BEFORE_CHANGE`). A 75-block edit logged 75 rows in CoreProtect and 0 here.
2. **Container double-counting** on same-tick multi-click interactions.
3. **Whole-stack REMOVE+ADD** emitted for a simple count change; now a signed delta.
4. **Audit chain broke under concurrency** — the chain hashed counters that `finish()`
   rewrites, orphaning successors. Chain now covers immutable identity; outcome sealed
   separately (schema v2). Legacy rows keep the v1 formula so their tamper evidence is
   preserved rather than laundered.
5. **Imported rows all had `seq = 0`** — the importer now merge-sorts source tables by
   `(time, rowid)` and assigns real global sequences.
6. **Import failed on a real CoreProtect 24.1 database** — `co_sign` has no `rolled_back`
   column and carries 8 lines plus colour/waxed/face. Projections are now schema-adaptive.
7. **`rowid` lookup threw** on tables with an `INTEGER PRIMARY KEY`; aliased explicitly
   and read positionally.
8. **Multi-block partner loss** — breaking a door logged only the broken half, making the
   other half unrecoverable.
9. **Two query-plan defects** found by the benchmark: a full index scan on point lookups
   (9.967 ms → 0.008 ms) and a regression on time-filtered counts (13.012 ms → 1.839 ms
   after a covering index). Both indexes ship in schema v3.
10. **Write-path deadlock risk** found by SpotBugs: the global write lock was released
    *after* connection cleanup, so a throwing rollback or pool release would skip the
    unlock and silently stop all logging. The unlock now sits in its own outer `finally`.
11. **Inventory undo targeted the wrong player** — journal replay used the name of
    whoever typed `/chronicle undo` when the record carried no event, so undoing another
    player's inventory transaction would overwrite the *administrator's* inventory.
    The owner is now resolved from the original event id, or the change is skipped.
12. **Inventory settle point was one tick late** — `runTask` fires on the next tick,
    widening the attribution window by up to 50 ms. Settling now uses Paper's
    `ServerTickEndEvent`, with the scheduled task as a fallback only.
13. **Manual purge bypassed the retention interlock** — the command built a throwaway
    service, so a scheduled purge could overlap it and status counters missed manual
    deletions. One shared instance, an atomic interlock, and a `purge.busy` message.

### Added after the first release candidate

- `/chronicle version` (aliases `ver`, `v`), readable by everyone, reporting plugin
  version, schema version, storage backend, server build and active integrations.
- `release.yml`: tag/pom version agreement gate, `mvn verify`, per-jar SHA-256 checked
  with `sha256sum -c` before upload, generated notes stating runtime vs compile-only
  coverage.
- Byte-reproducible offline jar (`tools/package.py` pins entry timestamps and modes).

### Known limitations at release

- Folia, Spigot/Bukkit, MultiPaper: **unsupported**.
- FastAsyncWorldEdit: **unsupported** (softdepend only, capture unverified).
- PostgreSQL, DuckDB, ClickHouse: **unsupported**.
- MySQL/MariaDB: implemented, **untested**.
- Imported CoreProtect container/item metadata: preserved but **not restorable**.
- Interrupted operations are marked and preserved, **not auto-resumed**.
- Queue saturation/spill replay, disk-full, DB-loss, world-unload and API-flood
  scenarios have **no automated tests**.
- The public API has no external-consumer test.

See [TESTING.md](TESTING.md) for the full pass/fail/not-run table.
