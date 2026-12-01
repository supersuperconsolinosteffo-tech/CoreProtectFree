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

---

## Cycle 2 additions (1.1.0)

### Payload encoding (`model/PayloadCodec`)

The payload column is **self-describing**: its first byte is a format version.

| Version | Written by | Encoding |
|---|---|---|
| 1 | ≤ 1.0.1 | Length-prefixed UTF key per entry, length-prefixed UTF strings, 8-byte longs |
| 2 | 1.1.0+ | One-byte index for known keys, varint lengths and zig-zag integers, elided `minecraft:` namespace, canonical UUID text as 16 raw bytes |

Both readers live in the same class; the v1 path is retained verbatim. **No migration
rewrites payloads** — old and new rows coexist in one column. `KNOWN_KEYS` is a persisted
contract: entries may be appended, never reordered or removed, and a unit test pins every
index.

Encoding uses a thread-local scratch buffer, so the only allocation is the exact-size
result. The previous `ByteArrayOutputStream(64)` grew 64→128→256 for a 131-byte payload
and copied again in `toByteArray()`; JFR measured it as the largest Chronicle allocation
site (19.1%).

### Default-state omission (`capture/Recorder`, `serialize/MaterialCache`)

A block-data string equal to the material's default state carries no information beyond
the material id, because `WorldApplier.targetImage` already reconstructs exactly that
string when the payload omits it. `MaterialCache` caches both spellings —
`getAsString()` and `getAsString(true)` — because capture (WorldEdit) uses the latter and
restore uses the former. Anything not recognised as a default is stored verbatim, so a
non-default state can never be dropped. T33 proves this with exact rollback.

### Per-event allocation removed

| Site | Before | After |
|---|---|---|
| `Recorder.base` | `world.getUID().toString()` + `getEnvironment().name()` per event | Identity cached per world UUID |
| `ChronicleConfig.blockBlacklisted` | `getKey().toString()` + `List.contains` scan | `EnumSet` resolved once at load |
| `BlockImage.materialKey` | `getKey().toString()` per call | Cached per material |
| `EventStore.actorId` / `worldId` | Concatenated String key on every event, even on a cache hit | Single-entry field-comparing memo in front of the map |
| `EventStore` activity fold | Concatenated String, then `split("\|")` + six `parseInt` | Typed `ActivityKey` record + consecutive-run fast path |
| `WorldEditIntegration.record` | `LinkedHashMap` per block | One immutable map per edit session |

### Measurement (`metrics/`)

- `LatencyHistogram` — preallocated `AtomicLongArray`, sub-buckets per power of two
  (~3% relative error), no allocation or lock on the write path. Percentiles are clamped
  to the exactly-tracked maximum so bucket width can never inflate a reported percentile
  above the largest sample.
- `AllocationMeter` — exact HotSpot per-thread allocation counter. Read only when metrics
  are requested, never on the capture or write path. Reports `supported:false` rather than
  guessing on a JVM without the extension.
- `LoggingPipeline` now records batch commit latency, capture-to-commit latency (including
  queue wait), peak queue depth and producer-side enqueue cost, exposed by
  `/chronicle perf`.

### Schema v4 (`storage/Database`)

Indexes only. `ix_event_op` becomes partial (`WHERE op >= 0`); `ix_event_actor_seq
(actor, seq)` is added alongside `(actor, time)`. The migration is idempotent, the index
swap is transactional, and the partial index is detected from stored DDL rather than the
version marker so an interrupted migration self-repairs. See
[`MIGRATION.md`](MIGRATION.md).

### Overflow durability and sequence ownership (`storage/LoggingPipeline`, `EventStore`)

The failure path is part of the architecture, not an afterthought, and stage 5 changed
two things there.

**A spill is acknowledged only once it is on stable storage.** `appendSpill` writes the
batch, then `flush()`es the buffer and `sync()`es the file descriptor *before* counting
the records as spilled. If any of that fails, the records are counted as `dropped` and
the loss is logged at SEVERE with the record count. Previously the counter was
incremented inside the write loop, so a failing close — what a full disk does — left the
same records counted as both saved and lost. The invariant the counters now satisfy is:

```
submitted = written + queued + inFlight + spilled + dropped + replayFailed
```

with `spilled` meaning "durable in the spill file, awaiting replay", `dropped` meaning
"could not be saved anywhere, and the operator was told", and `replayFailed` meaning "a
replay could not re-insert it; the kept archive is its only copy". Every terminal category
belongs in the sum — omitting one makes its records look as though they vanished. This costs nothing in a healthy
run: `appendSpill` is only reached after a batch has failed three times or the queue has
overflowed.

### What "idle" means, precisely

`awaitIdle(timeoutMs)` returns true only when **every record handed to the pipeline has
reached a durable terminal outcome** — committed to the database, fsynced to the spill file,
or explicitly counted as dropped — and nothing is queued, buffered or mid-commit. It returns
false on timeout; it never reports idle because the queues looked empty at one instant.

The queues alone cannot express that. The writer moves records from `queue` into a local
batch list *before* it adds them to `inFlight`, so there is a window in which a drained batch
is in neither term; the spiller has the same window between draining `overflow` and
acknowledging the bytes. A predicate built only from `queue.isEmpty() && inFlight == 0` can
therefore be satisfied while a whole batch is still uncommitted.

The condition actually enforced is:

```
queue empty AND overflow empty AND inFlight == 0
AND written + spilled + dropped + replayFailed >= submitted
```

This closes every transfer window without a lock, because the two sides are monotonic in
opposite directions: `submitted` is incremented before a record can be observed anywhere
else, and a terminal counter is incremented only after the outcome is durable. A record in
transit is always in `submitted` and not yet in the settled sum, so the comparison cannot be
satisfied early. `>=` tolerates an overshoot, never a shortfall.

Three accounting paths had to be closed for that sum to mean anything:

- **A record offered to a closed pipeline** is counted as `submitted` *and* `dropped`. It was
  offered and refused; counting only the drop made the settled sum exceed `submitted`, so
  idle became unreachable after a shutdown.
- **A replay re-submits records**, so `replaySpill` increments `submitted` by the number it
  replays. Such a record is settled twice — once as `spilled`, once as `written` — against two
  submissions. Without this, `written` exceeded `submitted` after every spill/replay episode.
- **A partial replay is never reported as a complete one.** Records it could not re-insert are
  counted in `replay_failed`, excluded from `replayed`, and named in a SEVERE line that also
  states the archive is the only remaining copy.

`/chronicle perf` exposes the predicate as `idle`, so a test or an operator asserts the same
condition the plugin waits for instead of approximating it from the queue depth.

Two durability holes on the failure path were closed at the same time:

- **An interrupt during retry backoff** (which is what shutdown delivers) used to return
  without accounting the batch at all: the records were in no queue and in no counter. The
  batch is now written to the spill file synchronously, because the spiller thread is being
  interrupted too and cannot be relied on.
- **The paused writer** put its record back with `queue.offer(first)` and ignored the result.
  A paused pipeline under load has a full queue — the case pausing is most likely to be used
  in — so the put-back failed and the record vanished. It is now routed to the spill path.

**Sequence numbers are owned by the capture counter, not by the database.** `seq` is
assigned when the event is captured, and `initialize()` re-seeds the counter from
`MAX(seq)` on startup. Spilled records never reached the database, so that seed can be
below numbers already handed out. `replaySpill()` therefore calls
`EventStore.advanceSequencePast(seq)` for every decoded record before any new capture can
happen, using `AtomicLong.accumulateAndGet(seq + 1, Math::max)` so the floor only ever
rises. Without it, a replay followed by new captures produced two rows with one `seq`,
which is ambiguous for `ORDER BY seq` and wrong for `seq > ?` windows — the ordering that
rollback and restore depend on. T42 pins this and fails on the pre-fix build.
