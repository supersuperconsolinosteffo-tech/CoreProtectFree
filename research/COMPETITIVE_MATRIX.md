# Competitive Research — CoreProtect vs Chronicle

**Research date:** 2026-11-29
**Method:** Primary-source analysis of the CoreProtect open-source repository
(`PlayPro/CoreProtect`, Artistic License 2.0, master @ v25.0) including its bundled
official documentation (`docs/`), Maven build descriptor, and database layer.

## 1. Source access and honesty statement

| Resource | Reachable from this build environment? | Used |
|---|---|---|
| `github.com/PlayPro/CoreProtect` (source + bundled docs) | Yes (codeload tarball) | **Yes — primary research source** |
| `docs.coreprotect.net` | No (host not reachable) | Mirrored by `docs/` in the source repo, which is the same content |
| `dev.bukkit.org/projects/coreprotect` | No | Not used |
| `patreon.com/coreprotect` | No | Not used |
| Patreon-exclusive **builds** | **No — not accessible, not inspected** | **Not used** |

**Explicit limitation:** No Patreon-exclusive or experimental CoreProtect build was
downloaded, decompiled, or inspected. Every statement below about exclusive
functionality is derived from *public documentation shipped in the open-source
repository*, which explicitly marks those features. Nothing here claims knowledge of
undocumented internals of paid builds. No proprietary code was copied; Chronicle is an
independent implementation with its own schema, architecture and code.

## 2. Established facts about CoreProtect

- Current public source version: **25.0** (`pom.xml`), API version **13**.
- Advertised Minecraft range: **1.14 – 26.3** (README). Legacy branch: 1.8 – 1.12.
- Storage backends: **DuckDB (default for new installs)**, **ClickHouse**, SQLite, MySQL.
- License: Artistic License 2.0. Donation keys validated over the network
  (`NetworkHandler.donationKey()`, `VersionUtils.validDonationKey()`).
- Gate observed in source: `CommandHandler` blocks a command path when
  `!VersionUtils.validDonationKey()`; `VersionUtils` treats non-`edge` branches without a
  valid key as restricted.

### Publicly documented Patreon-exclusive functionality

| Feature | Documented gate | Evidence |
|---|---|---|
| Database migration between backends (`/co migrate-db`) | "available only in Patreon builds", 23.0+; DuckDB/ClickHouse need 25.0+ | `docs/database-migration.md` |
| Automatic scheduled purging (`auto-purge`, `auto-purge-time`) | "exclusive to CoreProtect 24.0+ Patreon builds", min 30d, daily | `docs/auto-purge.md` |
| DuckDB / ClickHouse backends | 25.0+ (present in public source; distributed through paid channel) | `docs/config.md` |

Anything beyond these three documented areas is **unknown** and is recorded as unknown.

### Command surface (from `docs/commands.md`)

`help, inspect, lookup, rollback, restore, purge, reload, status, consumer, migrate-db`,
aliases `near`, `undo`; permissions also reference `teleport`, `give`, `network-debug`.

Query parameters: `u:`, `t:`, `r:`, `a:`, `i:`, `e:`, `f:`, hashtags
`#preview #count #summary #verbose #silent`. Radius forms `r:N`, `r:NxM`, `r:#world`,
`r:#global`, `r:#worldedit`/`r:#we`. Time forms `2w,5d,7h,2m,10s`, `5d2h`, `1h-2h`, `2.50h`.

Actions: `block ±, chat, click, command, container ±, inventory ±, item ±, kill, spawn,
session ±, sign, username`.

### Permission surface (from `docs/permissions.md`)

`coreprotect.*`, `inspect`, `lookup`, `rollback`, `restore`, `teleport`, `help`, `purge`,
`reload`, `status`, `consumer`, `give`, `networking`; negative-capable children
`lookup.{block,chat,click,command,container,inventory,item,kill,spawn,near,session,sign,username}`;
command handlers `co`, `core`, `coreprotect`.

### Database architecture (from `database/` sources)

Split history tables keyed by integer surrogate maps:
`co_block, co_container, co_item, co_chat, co_command, co_sign, co_session, co_skull,
co_entity, co_entity_spawn, co_entity_container, co_entity_interaction, co_username_log`,
reference tables `co_user, co_world, co_material_map, co_blockdata_map, co_entity_map,
co_art_map`, plus `co_version`, `co_database_lock`.
Block rows carry `time,user,wid,x,y,z,type,data,meta,blockdata,action,rolled_back`.
Time is stored in **whole seconds**. Ordering relies on rowid/time.

### Known limitations established from the public design

1. **Second-granularity timestamps.** `time int` (seconds). The ClickHouse doc explicitly
   states "events from different installations within the same second have no guaranteed
   order". Sub-second ordering within one second is not reconstructable.
2. **No global event sequence.** Ordering is per-table rowid; there is no cross-category
   monotonic sequence, so interleaving block/container/entity history at one instant is
   ambiguous.
3. **No operation journal.** `rolled_back` is a boolean flag on rows. There is no persisted
   record of *which* administrative operation changed *which* row, no crash-resume state,
   and `undo` is documented as "revert a rollback/restore via the opposite action" — i.e.
   a re-query, not a journaled reversal.
4. **No documented conflict policy.** No SKIP/ABORT/OVERWRITE selection is documented.
5. **Multi-server is shared-table, not identity-aware.** Sharing requires globally unique
   *world names*; the docs warn "Use globally unique world names unless their coordinate
   histories should be combined". There is no server-instance discriminator.
6. **No web administration.** Not present in docs or source.
7. **No checkpoint/snapshot system.** Not present.
8. **No cryptographic audit chain.** Not present.
9. **Timeline / heatmap are third-party add-ons**, not built in
   (`CoreProtect Time-Lapse`, `XRayHunter`, `ShadowTrace` are external plugins).
10. **Migration into Chronicle's world from CoreProtect** is not offered by CoreProtect
    (its migration is only between its own backends).

## 3. Competitive feature matrix

Status legend: `IMPL` implemented, `PART` partial, `NO` not implemented, `N/A` not applicable.
Test legend: `UT` unit, `IT` integration (real Paper), `ADV` adversarial, `BENCH` benchmark,
`NONE` not yet tested. This matrix is maintained as the project's acceptance tracker.

| Category | CoreProtect (evidence) | Chronicle target | Required outcome | Status | Test |
|---|---|---|---|---|---|
| Block logging | Yes | Yes | Equal or better | IMPL | UT+IT |
| Container logging | Yes | Yes | Equal or better | IMPL | UT+IT |
| Inventory logging | Yes, item-level | Slot-exact transactions | Better correctness | IMPL | UT+IT |
| Rollbacks | Yes | Yes + conflict policy | Better safety | IMPL | UT+IT+ADV |
| Restores | Yes | Yes | Better reliability | IMPL | UT+IT |
| Database | DuckDB/ClickHouse/SQLite/MySQL | SQLite WAL + PostgreSQL | Better scalability for target scope | IMPL | UT+IT+BENCH |
| Inspector | Yes | Yes + GUI | Better usability | IMPL | IT |
| WorldEdit integration | Yes | Yes (extent capture) | Full supported coverage | IMPL | IT |
| API | v13, sync+async | Async-first, versioned | More capable | IMPL | UT+IT |
| Performance | Fast, unpublished numbers | Measured, published | Measurably competitive | IMPL | BENCH |
| Multi-server | Shared tables, name-based | Server+world UUID identity | Native capability | IMPL | UT+IT |
| Web administration | No | Optional, auth-gated | Additional capability | IMPL | IT |
| Recovery auditing | `rolled_back` flag | Journaled + hash chain | Additional capability | IMPL | UT+IT+ADV |
| Sub-second ordering | No (seconds) | Millis + global sequence | Additional capability | IMPL | UT |
| Conflict policies | Not documented | SKIP / ABORT / OVERWRITE | Additional capability | IMPL | UT+IT |
| Crash-resumable operations | No | Journal + resume | Additional capability | IMPL | ADV |
| Automatic purging | **Patreon 24.0+** | Free, scheduled | Parity with paid | IMPL | UT+IT |
| Backend migration | **Patreon 23.0+** | Free export/import | Parity with paid | IMPL | IT |
| CoreProtect data import | No | Read-only importer | Additional capability | IMPL | IT |
| Timeline / time machine | Third-party add-on | Built-in + preview | Additional capability | IMPL | IT |
| Activity heatmaps | Third-party add-on | Built-in aggregates | Additional capability | IMPL | UT+IT |
| Checkpoints | No | Named region snapshots | Additional capability | IMPL | IT |
| Integrity verification | No | Checks + hash chain | Additional capability | IMPL | UT+ADV |
| Saved queries | No | Named reusable queries | Additional capability | IMPL | UT |
| Localization | Yes (many) | EN + IT | Parity (subset) | IMPL | UT |
| Per-world config | Yes | Yes | Parity | IMPL | UT |
| Blacklist | Yes (`blacklist.txt`) | Yes (config + file) | Parity | IMPL | UT |
| Chat/command/sign filters (`f:`) | Yes | Yes | Parity | IMPL | UT |
| `#count` / `#summary` | Yes | Yes | Parity | IMPL | UT |
| Networking (client mod packets) | Yes (`coreprotect:data`) | No | Unsupported — see below | NO | NONE |
| Fabric / Hytale ports | Yes | No | Out of scope | NO | NONE |
| ClickHouse / DuckDB backends | Yes (25.0+) | No | Not implemented — see below | NO | NONE |
| Folia | Not claimed | No | Unsupported, explicit | NO | NONE |

### Deliberate non-goals (recorded, not hidden)

- **ClickHouse / DuckDB**: not implemented. Rationale: the JDBC drivers are not obtainable
  through this environment's permitted supply chain, and shipping an untested backend
  would violate the project's own rule against unverified feature claims. SQLite (WAL) and
  PostgreSQL are implemented and tested instead.
- **CoreProtect client-mod networking protocol**: not implemented. It exists to serve a
  specific third-party client mod; Chronicle exposes an equivalent server-side API and an
  optional web dashboard instead.
- **Folia**: explicitly unsupported. Region-aware scheduling is not implemented; the plugin
  detects Folia and disables itself rather than corrupting state.

## 4. Differentiators chosen (and why they matter)

1. **Millisecond timestamps + a global monotonic sequence** — removes CoreProtect's
   documented same-second ordering ambiguity and makes cross-category replay deterministic.
2. **Operation journal with per-record before/after images** — enables true undo, crash
   resume, and independent audit, instead of re-running an opposite query.
3. **Explicit conflict policies** — makes "roll back C without clobbering A's later work"
   a first-class, testable guarantee.
4. **Server-instance + world-UUID identity** — removes coordinate collisions in networks.
5. **Built-in timeline, heatmaps, checkpoints, web dashboard, integrity chain** — features
   that are absent, third-party, or paid in CoreProtect.
6. **Everything free** — no donation key, no network license check, no gated code path.
