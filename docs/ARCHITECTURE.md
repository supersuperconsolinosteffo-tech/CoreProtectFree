# Architecture

Original implementation. Package `dev.chronicle`, plugin name **Chronicle**. No
CoreProtect code is copied; CoreProtect was studied as a public reference and compared
against as a black box.

## Composition root

`ChroniclePlugin` wires every subsystem and owns their lifecycle. Nothing else
constructs services. On Folia it **disables itself** rather than pretending to work
(`folia-supported: false` plus an explicit runtime check).

## Subsystems

| Package | Responsibility |
|---|---|
| `model` | `LogEvent`, `Category`, `Action`, `ActorKind`, `PayloadCodec` |
| `capture` | Bukkit listeners, `Attribution`, `Recorder`, `MultiBlock` |
| `storage` | `Database`, `SqlDialect`, `ConnectionPool`, `EventStore`, `LoggingPipeline` |
| `serialize` | `BlockImage`, `ItemCodec`, `TileCodec`, `TileIndex`, `EntityCodec` |
| `query` | `QuerySpec`, `EventRow`, index-aware planning |
| `recovery` | `RecoveryPlan`, `RecoveryEngine`, `RecoveryTask`, `WorldApplier`, `OperationJournal`, `ConflictPolicy` |
| `command` | `ChronicleCommand`, `QueryParser`, `TimeParser` |
| `inspect` | Inspector toggle and block/adjacent/container inspection |
| `gui` | `InvestigationGui` (read-only) |
| `api` | Public API surface and events |
| `integration` | `WorldEditIntegration`, `WorldEditSelection` |
| `migration` | `CoreProtectMigration` (read-only import) |
| `integrity` | Consistency and chain verification |
| `retention` | Scheduled and manual purge |
| `checkpoint` | Named region snapshots |
| `analytics` | Heatmaps and top-actor aggregation |
| `metrics` | Counters surfaced by `/chronicle status` |
| `web` | `DashboardServer` (read-only, off by default) |
| `config`, `i18n` | Validated config, message bundles |

The core works with **no optional integration present**. WorldEdit classes are isolated
in `integration` and loaded defensively; a missing or incompatible WorldEdit results in
a logged "not attached", never a startup failure.

## Threading contract

| Thread | Allowed work |
|---|---|
| Main server thread | Bukkit event handling, world mutation, sending messages |
| Pipeline writer | Queue drain, batched JDBC writes |
| DB executor | Queries, planning, journal writes |
| Chunk load callbacks | Async chunk requests, then hop back to main |

**Bukkit state is never touched from a database thread.** Recovery plans are built
off-thread and applied on the main thread in bounded per-tick batches.

## Capture and attribution

Listeners run at `MONITOR` with `ignoreCancelled = true`, so cancelled events are never
logged. Attribution is explicit:

- Player events attribute to the player.
- Fluid placement registers the bucket user in `Attribution` so the subsequent flow is
  credited to them, not to a nearby bystander.
- Explosions attribute to the priming entity/player where the API exposes it.
- WorldEdit edits attribute to the editing player through the `EditSession` wrapper.
- Natural processes with no actor use environment actors (`#decay`, `#gravity`, …).

**Chronicle never guesses a nearby player.** If causation is unknown, the actor is an
environment marker.

## Storage

`Database` owns schema creation and versioned migration. `SqlDialect` abstracts
SQLite/MySQL differences. `ConnectionPool` holds a bounded set of connections.
`EventStore` interns worlds, actors and materials, and assigns the global `seq`.
`LoggingPipeline` owns the bounded queue and the saturation policy.

## Recovery

`RecoveryPlan` is both the dry run and the execution plan, so a preview cannot diverge
from what will be applied. `RecoveryEngine` coordinates concurrency and cancellation;
`RecoveryTask` applies batches on the main thread; `WorldApplier` performs the actual
block/inventory mutation; `OperationJournal` records everything and maintains the chain.

See [ROLLBACK_AND_RESTORE.md](ROLLBACK_AND_RESTORE.md) for semantics and evidence.

## Serialization limits

There is **no generic block-state serialisation**: `CraftBlockState` is not
`ConfigurationSerializable`, and Chronicle avoids NMS and undocumented internals.
Block-entity fidelity is achieved through per-type Bukkit interfaces (`Sign`, `Container`,
`Banner`, `Skull`, `DecoratedPot`, …). Items use Bukkit's `serializeAsBytes`, which
preserves components.

Consequence: a block-entity type with no Bukkit interface coverage falls back to material
and block data only. That is a real limit, not a silent gap.

## Known architectural weaknesses

Listed rather than hidden:

| Issue | Impact | Status |
|---|---|---|
| `InventoryListener.resolvePending` uses `runTask` (next tick) rather than a true end-of-tick callback | A same-tick chain that spans a tick boundary could settle late. T21 covers the observed case; the general case is unproven. | **Partial** |
| `RecoveryTask.applyJournal` infers the actor name for INVENTORY records heuristically | Journal replay of inventory records may attribute imprecisely | **Partial** |
| `RetentionService.purgeBefore` is instantiated ad hoc rather than owned by the composition root | Harder to test and to coordinate with running operations | **Partial** |
| No `/chronicle version` subcommand | Version is available via `/chronicle status` | **Planned** |
| Automatic resumption of interrupted operations | Interrupted operations are marked and preserved, not auto-resumed | **Planned** |
