# Database

## Backends

| Backend | Status |
|---|---|
| SQLite (WAL) | **Implemented + tested** — every real-server test runs on it |
| MySQL / MariaDB | **Implemented, untested** — dialect and pooling exist; no automated run against a live server |
| PostgreSQL | **Unsupported** |
| DuckDB / ClickHouse | **Unsupported** |

Unsupported means exactly that: not implemented, not advertised, not silently
half-working. The config validator rejects an unknown `database.type`.

## Engine differences

`storage.type: mysql` deliberately covers **both MySQL and MariaDB**. They are not the
same engine, and the dialect layer has to be correct for the stricter of the two.

| Construct | SQLite | MariaDB | MySQL 8 | How Chronicle handles it |
|---|---|---|---|---|
| `CREATE INDEX IF NOT EXISTS` | yes | yes (10.1.4+) | **no** | Never emitted for a server dialect; existence is probed through JDBC metadata |
| `DROP INDEX IF EXISTS` | yes | yes | **no** | Same probe, then `DROP INDEX <name> ON <table>` |
| Partial index (`... WHERE op >= 0`) | yes | **no** | **no** | Server engines get the full `(op)` index |
| Auto-increment PK | `INTEGER PRIMARY KEY AUTOINCREMENT` | `BIGINT ... AUTO_INCREMENT` | same | `SqlDialect.pk()` |
| Insert-ignore | `INSERT OR IGNORE` | `INSERT IGNORE` | same | `SqlDialect.insertIgnore()` |
| Upsert | `ON CONFLICT ... DO UPDATE` | `ON DUPLICATE KEY UPDATE` | same | Branch in `EventStore.foldActivity` |
| Batched delete with subquery | yes | **no** (target table in subquery) | **no** | `DELETE ... WHERE time < ? LIMIT n` |

The index set is declared once (`Database.indexSpecs()`) and rendered per dialect by
`Database.indexDdl()`, which is a pure function so the rule is unit-testable without a
database (`DialectPortabilityTest`, including a negative control against the old form).

**Consequence for server engines:** the partial `op` index cannot be used, so the
space saving measured on SQLite (4,620,288 bytes → 4,096 bytes on a 462,974-row database)
does **not** apply to MySQL or MariaDB. The query plans are still available; the redundant
`op >= 0` guard in `EventStore` is harmless on a full index.

**DDL is not transactional on MySQL/MariaDB.** Each statement implicitly commits, so a
multi-step index migration cannot be atomic there the way it is on SQLite. Every step is
individually idempotent and the schema version marker is written last, so an interrupted
migration is re-attempted and repaired on the next start rather than left half-applied.

## JDBC driver

Chronicle shades the **SQLite** driver only. For MySQL/MariaDB it uses the driver the
server provides — Paper ships `mysql-connector-j` as a server library.

A missing driver is detected before the pool is built and reported with an actionable
message naming the alternatives, instead of surfacing as `No suitable driver found` from
inside a borrow. Chronicle does not bundle a second copy: it would add megabytes and a
second driver registration for no benefit.

`mysql-connector-j` is a **test-scope** Maven dependency so the compatibility harness can
drive a real server with the same driver version Paper provides. It is not shaded.

## Engine identity

At startup Chronicle reads `DatabaseMetaData.getDatabaseProductName()` and
`getDatabaseProductVersion()`, logs them, and stores them in `chr_meta` as
`engine_product` and `engine_version`. A database therefore carries the identity of the
engine that created it, and a compatibility claim can be tied to a real server rather
than to the config keyword.

## Schema

Current version: **5**. Prefix `chr_` (configurable before first start). v5 adds operation record claims and an `unavailable` counter; its additive, idempotent v4→v5 migration does not rewrite history rows.

| Table | Purpose |
|---|---|
| `chr_meta` | Schema version, creation time, migration watermarks |
| `chr_world` | World identity: `(server, name, uuid, dimension)` |
| `chr_actor` | Actor identity: name, UUID, kind |
| `chr_material` | Interned material names |
| `chr_event` | The history table |
| `chr_operation` | Operation header + audit chain |
| `chr_operation_record` | Per-record journal with before/after images |
| `chr_claim` | Exclusive ownership claims for records being recovered concurrently (v5) |
| `chr_activity` | Aggregated activity for heatmaps |
| `chr_checkpoint` | Named region snapshots |
| `chr_saved_query` | Named queries |

### `chr_event` columns

`id, seq, time, server, world, x, y, z, actor, category, action, mat_before, mat_after,
amount, slot, cause, message, payload, op, reverted`

- `time` is **milliseconds** (CoreProtect uses seconds; the importer converts).
- `seq` is a **globally unique, monotonic** sequence. Ordering never relies on `time`.
- `world`, `actor`, `mat_before`, `mat_after` are foreign keys into the intern tables;
  `-1` means "none".
- `payload` is a versioned binary blob (`PayloadCodec`) carrying `bdBefore`/`bdAfter`
  block data, item components and category-specific fields.

### Indexes

| Index | Columns | Serves |
|---|---|---|
| `ix_event_loc` | `world, x, z, y, time` | World-scoped spatial queries |
| `ix_event_xyz` | `x, z, y, seq` | Coordinate lookups with no world filter, newest-first |
| `ix_event_x_time` | `x, time` | Covering index for "recent activity in this x range" |
| `ix_event_actor` | `actor, time` | Per-player history |
| `ix_event_time` | `time` | Retention and time-window scans |
| `ix_event_cat` | `category, time` | Category filters |
| `ix_event_seq` | `seq` | Ordering and pagination |
| `ix_event_actor_seq` | `actor, seq` | Newest-first per-player pages without a sort (v4) |
| `ix_event_op` | `op` **WHERE `op >= 0`** | Journal joins; partial since v4 |

**Schema v4 (1.1.0)** changed two indexes and nothing else — no table, column or row was
altered:

- `ix_event_op` became **partial** (`WHERE op >= 0`). Every event never touched by a
  recovery operation carries `op = -1`, so the full index stored 462,974 entries to answer
  a query matching none of them: 4,624,384 bytes for zero usable entries. Queries using it
  must state `op >= 0`, because SQLite cannot prove a bound parameter satisfies a partial
  index predicate; without that literal the query degrades from 0.006 ms to 134 ms.
- `ix_event_actor_seq (actor, seq)` was **added alongside** `(actor, time)`, not instead of
  it. Newest-first actor pages went 612 ms → 0.486 ms. Replacing the time index was
  measured and rejected: a narrow *old* time window became 12,945× slower.

Against a VACUUM-only control the v4 index change costs 1,368,064 bytes (+1.30%); it is a
read-path optimisation that is roughly disk-neutral.

The last two spatial indexes were added in **schema v3** because the benchmark measured
a full index scan on point lookups. See [PERFORMANCE.md](PERFORMANCE.md).

## Migrations

Migrations run automatically at startup and are guarded by version checks.

| Version | Change |
|---|---|
| 1 | Initial schema |
| 2 | `operation.outcome_hash`, `operation.hash_version`; the chain stops covering mutable counters |
| 3 | `ix_event_xyz`, `ix_event_x_time` |

A database **newer** than the build supports causes a refusal to start, rather than
risking data loss. Migration from v1 to v2 was verified live on a database containing
existing operations; pre-existing rows keep `hash_version = 1` and remain verifiable
under the original formula, so their tamper evidence is preserved rather than laundered.

## Write path

Events go into a **bounded** queue (default capacity 100,000) and are written in batched
prepared-statement transactions (default 500 records, flushed at most every 50 ms).

When the queue fills, `queue.saturation-policy` decides:

| Policy | Behaviour | Trade-off |
|---|---|---|
| `spill` (default) | Write to a durable overflow file, replay later | No data loss; costs disk I/O |
| `block` | Block the producer up to `block-timeout-ms`, then spill | Backpressure; can stall the main thread |
| `drop` | Discard and count in `/chronicle status` | Fastest; loses history |

The queue is never allowed to grow without bound. **T20** verifies it drains fully on
graceful shutdown. Saturation/spill replay is **not** covered by an automated test yet.

## Integrity

`/chronicle verify` checks sequence uniqueness, foreign-key orphans and the operation
hash chain. **T13** verifies the checks pass on a healthy database and that the chain
recomputes independently (**T24**).

The chain is **tamper evidence, not tamper proofing**. Anyone with write access to the
database file can rewrite the whole chain. It detects accidental corruption and casual
editing; it does not defend against a hostile administrator. See [SECURITY.md](SECURITY.md).

## Retention and purge

Off by default. When enabled, deletes records older than `retention.keep` at
`retention.schedule`, in chunks of `retention.chunk-size` so live logging is never
starved. Manual purge requires `#confirm`. **T26** verifies an unconfirmed purge deletes
nothing.

This is equivalent to CoreProtect's donation-gated auto-purge, and it is free here.

## Backups

Stop the server, or use SQLite's online backup API, then copy `chronicle.db`. With WAL
enabled, copying only the `.db` file while the server runs can lose recent commits —
copy `-wal` and `-shm` too, or checkpoint first. Chronicle does not schedule its own
backups; use your normal server backup tooling.
