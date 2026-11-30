# Troubleshooting

## Start here

```
/chronicle status
```

It reports the plugin version, backend, schema version, queue depth, captured/filtered/
dropped counters, WorldEdit attachment state and the last error. Most questions are
answered by that output.

Then:

```
/chronicle verify
```

## Nothing is being logged

| Check | Why |
|---|---|
| Is the category enabled? | `logging.chat`, `commands`, `interactions`, `entity-spawns` are **off by default** |
| Is the world in `logging.disabled-worlds`? | Nothing is logged there |
| Is the player in `logging.excluded-players`? | Their actions are skipped |
| Material filters | A non-empty `included-materials` acts as an allow-list and ignores `excluded-materials` |
| `blacklist.txt` | An extra material blacklist |
| Was the event cancelled? | Listeners use `ignoreCancelled = true`; a protection plugin cancelling the event means nothing happened to log |

The `filtered` counter in `/chronicle status` increases when a record is deliberately
skipped by configuration. If it is climbing, your filters are working as configured.

## WorldEdit edits are not captured

1. `/chronicle status` shows whether the integration attached. If not, look for
   "WorldEdit integration attached" in the startup log.
2. **Are you using FastAsyncWorldEdit?** FAWE is **unsupported**. Its pipeline differs
   and capture was never verified against it. This is the most likely cause.
3. Check the WorldEdit version. Tested: **7.3.9**. Other 7.x versions compile but were
   not runtime-tested.

Historical note: an earlier Chronicle build wrapped the wrong `EditSession` stage and
captured **zero** WorldEdit changes while CoreProtect captured all of them. That is fixed
and covered by T22. If you see zero capture on 1.0.0 with real WorldEdit, it is a new bug
— please report it with the edit size and WorldEdit version.

## A rollback did nothing

| Cause | Check |
|---|---|
| No matching records | Re-run with `#count` |
| Everything conflicted | The summary reports `skipped`. A later unrelated change protects the block under the default `SKIP` policy |
| Query was unbounded and refused | `query.require-bounded` — add `t:`, `u:`, `w:` or `r:` |
| Operation needed confirmation | Above `confirm-threshold` (5,000) you must pass `#confirm` |
| Chunks would not load | Positions are skipped after `chunk-load-timeout-ms`; the summary counts them |
| Plan was truncated | Above `max-blocks-per-operation`; the report says so |

Use `#preview` first — it builds the identical plan without applying it.

## "Rollback restored half a door / bed"

Fixed in 1.0.0 (T30). If you are on an earlier build, the partner half was never logged
and cannot be recovered from history. Update, and re-test with a fresh break.

## Permission denied

- Nothing is granted to non-operators by default.
- `chronicle.inspect` does **not** grant `chronicle.rollback`. That separation is
  intentional and tested (T15).
- `#overwrite` needs `chronicle.overwrite` **in addition to** `chronicle.rollback`, plus
  `#confirm`.
- `#global` needs `chronicle.global`.
- Category visibility needs `chronicle.lookup.<category>`.

## Radius commands fail from console

The console has **no position**. `r:` and `/chronicle near` require a player. Use explicit
coordinates or `#global` from console.

## Database is locked / slow

- SQLite: only one process should write the file. Do not point two servers at the same
  SQLite file — use MySQL/MariaDB for a shared database and give each server a distinct
  `cluster.server-id`.
- Do not copy just `chronicle.db` while the server runs; WAL means recent commits live in
  `-wal`. Checkpoint first or copy all three files.
- Raise `database.pool-size` for a remote MySQL. It is a **[restart]** key.

## The plugin disabled itself at startup

| Message | Meaning |
|---|---|
| Folia detected | **Unsupported.** Chronicle needs a single main thread; it disables rather than misbehaving |
| Schema version newer than build | The database was written by a newer Chronicle. Refusing to start prevents data loss. Restore the matching version or a backup |
| Dashboard token too short | The dashboard needs a token of at least 24 characters, or `enabled: false` |

## Dashboard will not start

- `dashboard.token` must be at least 24 characters. Generate: `openssl rand -hex 32`.
- It binds `127.0.0.1` by default. From another machine you need a reverse proxy or an
  explicit bind change — and TLS, because it speaks plain HTTP.
- It is **read-only**. There is no rollback button, by design.

## Imported CoreProtect history looks wrong

- Container/item **metadata is preserved but not restorable**. Imported container rows
  are queryable history, not rollback targets. See [MIGRATION.md](MIGRATION.md).
- Re-running an import does nothing new: watermarks make it resumable and deduplicated.
  That is correct behaviour, not a failure.
- Time is converted from CoreProtect's seconds to milliseconds. If timestamps look
  wrong by a factor of 1000, you are reading the raw column, not the UI.

## Interrupted operation after a crash

On startup Chronicle marks any operation left `RUNNING`/`PENDING` as `INTERRUPTED` and
logs a warning. This is expected after a hard kill.

```
/chronicle history
```

The journal is preserved. Chronicle does **not** auto-resume; inspect and decide. Verified
by a real `kill -9` (T28/T29).

## Getting useful bug reports

Include: `/chronicle status` output, the relevant `config.yml` sections, the server
version (`/version`), the plugin version, WorldEdit/FAWE version if relevant, and the
exact command you ran. If history looks corrupt, include `/chronicle verify` output.
