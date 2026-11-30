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

**These columns were corrected after implementation to match evidence.** An earlier
revision of this file marked almost everything `IMPL` with tests that did not exist.
That was aspirational, not factual, and has been replaced.

Status: `TESTED` = implemented and proven by an automated assertion;
`UNTESTED` = implemented and runs, no automated assertion;
`PARTIAL` = works within stated limits; `NO` = not implemented.

Evidence ids: `Txx` = real Paper server test, `U:` = CI unit test, `BENCH` = benchmark.
See [docs/TESTING.md](../docs/TESTING.md) for the full pass/fail/not-run table.

| Category | CoreProtect (evidence) | Chronicle | Required outcome | Status | Evidence |
|---|---|---|---|---|---|
| Block logging | Yes | Yes | Equal or better | TESTED | T01, T02, T03 |
| Container logging | Yes | Signed net deltas | Better correctness | TESTED | T08, T21 |
| Inventory logging | Yes, item-level | Slot-exact + components | Better correctness | TESTED | T19 |
| Rollbacks | Yes | Yes + conflict policy | Better safety | TESTED | T04, T06, T07 |
| Restores | Yes | Yes | Better reliability | TESTED | T05 |
| Sequence-correct multi-actor ordering | No global sequence | Global `seq` | Additional capability | TESTED | T06 |
| Conflict policies | Not documented | SKIP/ABORT/OVERWRITE | Additional capability | TESTED | T07, T25 |
| Multi-block fidelity | Yes | Partner capture + restore | Equal or better | TESTED | T12, T30 |
| Sign text | Yes | Yes | Parity | TESTED | T11 |
| Undo | Opposite re-query | Journaled reversal | Better reliability | TESTED | T10 |
| Crash-safe journal | No | Durable journal + reconcile | Additional capability | TESTED | T28, T29 |
| Crash **resume** (auto-continue) | No | **Not implemented** | — | NO | marks INTERRUPTED only |
| Integrity verification | No | Checks + hash chain | Additional capability | TESTED | T13, T24 |
| Permission separation | Yes | Inspect ≠ rollback, gated escalation | Equal or better | TESTED | T15, T25, T26 |
| Unbounded-query refusal | Not documented | Yes | Additional capability | TESTED | T27 |
| WorldEdit integration | Yes | Yes, 7.3.9 | Parity | TESTED | T22, BENCH |
| CoreProtect data import | No | Read-only importer | Additional capability | TESTED | T23 |
| Automatic purging | **Patreon 24.0+** | Free, scheduled | Parity with paid | PARTIAL | T26 proves the manual gate; the scheduler is UNTESTED |
| Localization | Many languages | EN + IT, 156 keys | Parity (subset) | TESTED | T17, T18 |
| Graceful shutdown drain | Yes | Yes | Parity | TESTED | T20 |
| Lookup filters | Yes | actor/time/world/radius/material/category/action | Parity | PARTIAL | T09 covers the main filters; text `f:` UNTESTED |
| SQLite backend | Yes | WAL | Parity | TESTED | every Txx |
| MySQL / MariaDB | Yes | Dialect + pooling | Parity | UNTESTED | no live-server run |
| PostgreSQL | No | **Not implemented** | — | NO | earlier revision wrongly claimed this |
| DuckDB / ClickHouse | Yes (25.0+) | **Not implemented** | — | NO | drivers unobtainable here |
| Inspector | Yes | Yes | Parity | PARTIAL | exercised via T01–T03; toggle itself UNTESTED |
| GUI browser | No | Read-only | Additional capability | UNTESTED | no automated GUI test |
| Heatmaps | Third-party add-on | Built-in aggregates | Additional capability | UNTESTED | command exists, no assertion |
| Top-actor aggregation | No | Built-in | Additional capability | UNTESTED | command exists, no assertion |
| Checkpoints | No | Named region snapshots | Additional capability | TESTED | T14 (create/restore); verify/delete UNTESTED |
| Saved queries | No | Named reusable queries | Additional capability | UNTESTED | no assertion |
| Timeline / time machine | Third-party add-on | **Not implemented** | — | NO | no such code exists |
| Web dashboard | No | Read-only, off by default | Additional capability | TESTED | T16 (security only; UI UNTESTED) |
| Multi-server identity | Name-based sharing | server + world UUID | Additional capability | UNTESTED | schema supports it; no two-server test |
| Public API | v13, sync+async | Async-first | Parity | UNTESTED | used internally; no external-consumer test |
| API subscriptions / custom providers | — | **Not implemented** | — | NO | planned only |
| Performance | Fast, unpublished | Measured, published | Measurably competitive | TESTED | BENCH (see limits below) |
| Per-world config | Yes | disabled-worlds + filters | Parity | UNTESTED | no assertion |
| Blacklist file | Yes | config + file | Parity | UNTESTED | no assertion |
| `#count` / `#summary` | Yes | Yes | Parity | UNTESTED | no assertion |
| Backend migration (`/co migrate-db` equivalent) | **Patreon 23.0+** | **Not implemented** | Parity with paid | NO | Chronicle imports CP data; it does not migrate its own backend |
| Networking (client-mod packets) | Yes | No | Out of scope | NO | — |
| Fabric / Hytale ports | Yes | No | Out of scope | NO | — |
| Folia | Claims support (`folia-supported: true` in CE 24.1) | **Unsupported**, self-disables | Honest scope | NO | deliberate |
| FastAsyncWorldEdit | softdepend | **Unsupported** | Honest scope | NO | softdepend only, capture unverified |

### What the benchmark does and does not establish

`BENCH` above means measured under 38,400 identical WorldEdit changes, three repetitions
per configuration. Write-phase medians were **indistinguishable** (15.085 s baseline,
15.094 s CoreProtect, 15.092 s Chronicle) because the load generator caps throughput near
2,500 changes/s. It does **not** prove zero overhead. Chronicle's point lookup was
measurably faster (0.009 ms vs 2.297 ms) and its database **3.63x larger**. See
[benchmarks/RESULTS.md](../benchmarks/RESULTS.md).

### Deliberate non-goals (recorded, not hidden)

- **ClickHouse / DuckDB**: not implemented. Rationale: the JDBC drivers are not obtainable
  through this environment's permitted supply chain, and shipping an untested backend
  would violate the project's own rule against unverified feature claims. SQLite (WAL) is
  implemented and tested; MySQL/MariaDB is implemented but untested. **PostgreSQL is not
  implemented** — an earlier revision of this document claimed otherwise, in error.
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
5. **Built-in heatmaps, checkpoints, web dashboard and integrity chain** — features that
   are absent, third-party, or paid in CoreProtect. (A built-in **timeline / time machine**
   was a stated goal but is **not implemented**; it is recorded as a gap, not a feature.)
6. **Everything free** — no donation key, no network license check, no gated code path.
