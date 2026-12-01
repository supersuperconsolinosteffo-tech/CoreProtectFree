# FastAsyncWorldEdit integration

This page documents what Chronicle actually does under FAWE, why the ordinary WorldEdit
hook does not work there, and precisely where the integration stops.

Everything below about FAWE's internals was read from the **2.16.3** tag of
`IntellectualSites/FastAsyncWorldEdit`, not inferred from behaviour. File and line
references are to that tag.

## 1. Why the WorldEdit extent hook captures nothing under FAWE

Chronicle's WorldEdit integration wraps the edit session's extent at
`EditSessionEvent.Stage.BEFORE_CHANGE`. That is the correct hook for upstream WorldEdit.

FAWE **replaces** `EditSession` and `EditSessionBuilder` with its own forks. Its builder
still fires `EditSessionEvent` at `BEFORE_CHANGE`
(`worldedit-core/.../EditSessionBuilder.java:529`), so a listener does get called — but the
extent it returns is then filtered:

```java
// EditSessionBuilder.wrapExtent, FAWE 2.16.3
final Extent toReturn = event.getExtent();
...
if (toReturn != extent) {
    String className = toReturn.getClass().getName().toLowerCase(Locale.ROOT);
    for (String allowed : Settings.settings().EXTENT.ALLOWED_PLUGINS) {
        if (className.contains(allowed.toLowerCase(Locale.ROOT))) {
            this.wrapped = true;
            return toReturn;
        }
    }
    ...
}
return extent;   // the substituted extent is DISCARDED
```

The default allowlist is a placeholder
(`worldedit-core/.../configuration/Settings.java:773`):

```java
public List<String> ALLOWED_PLUGINS =
        new ArrayList<>(Collections.singleton(("com.example.ExamplePlugin")));
```

So on a stock FAWE install, a block logger's extent is thrown away and **zero blocks are
captured**. The listener runs, reports no error, and nothing is logged. FAWE's own
diagnostic says as much:

> `- For area restrictions and block logging, it is recommended that third party plugins
> use the FAWE API`

That is the failure this integration exists to fix. It is also why "the plugin enabled
without errors" was never evidence of FAWE support.

## 2. The hook Chronicle uses instead

`Extent.addProcessor(IBatchProcessor)` is a **default method on FAWE's `Extent`
interface** (`worldedit-core/.../extent/Extent.java:1179`). On a queue extent it is
overridden by `ExtentBatchProcessorHolder.addProcessor`, which *joins the processor into
the extent's own holder* and returns `this`:

```java
@Override
public Extent addProcessor(IBatchProcessor processor) {
    join(processor);
    return this;
}
```

Because the extent instance is not replaced, the allowlist check never applies. This is
the supported path FAWE's message points at.

Chronicle attaches one processor per edit session from the `BEFORE_CHANGE` subscriber.

Two details matter, and both were found by running the suite rather than by reading:

**The holder is not the outermost extent.** With parallel queueing (the normal case) the
event's extent is a `ParallelQueueExtent`, which is a `PassthroughExtent` and **not** an
`IBatchProcessorHolder`. The holder is the queue extent underneath. Chronicle walks the
`AbstractDelegateExtent` chain to find it. An `instanceof` test on the outermost extent
alone reported a clean attach and captured nothing.

**The processor must go into the *shared* holder.** `ParallelQueueExtent` captures its
queue's `BatchProcessorHolder` at construction and passes that same object to every
per-thread queue it creates:

```java
// ParallelQueueExtent, FAWE 2.16.3
this.processor = (BatchProcessorHolder) getExtent().getProcessor();
...
SingleThreadQueueExtent queue = (SingleThreadQueueExtent)
        handler.getQueue(world, this.processor, this.postProcessor);
```

Replacing the template queue's processor would be invisible to those workers. Chronicle
therefore joins into the nested holder, mutating the shared object in place:

```java
IBatchProcessor inner = holder.getProcessor();
if (inner instanceof IBatchProcessorHolder shared) {
    shared.join(processor);      // setProcessor(getProcessor().join(other)) -- mutates
} else {
    holder.join(processor);
}
```

`IBatchProcessorHolder.join` is the mutating form. `IBatchProcessor.join` only *returns* a
combined processor, so calling that would be a no-op.

The plugin logs where the processor landed once per session lifetime, so a future FAWE
change that moves the holder is diagnosable from a log instead of a silent zero-capture run.

FAWE then calls `processSet(IChunk chunk, IChunkGet get, IChunkSet set)` once per chunk
section batch, handing over **both** the original chunk and the pending writes. That is
exactly the before/after pair a block log needs, and it works for chunks that are not
loaded in Bukkit at all — which the old extent hook could not observe.

The processor returns `set` unchanged. Capture cannot alter an edit.

## 3. Threading

`processSet` runs on **FAWE worker threads**. The integration never touches Bukkit world
state there:

| Need | How it is satisfied off-thread |
|---|---|
| World identity | Resolved once on the thread that started the edit, via `Recorder.worldRef(World)`, and passed in as an immutable `Recorder.WorldRef` |
| Bukkit material | A palette-ordinal → `Material` table built once at attach time on the server thread; capture is an array index |
| Block data string | Computed from FAWE's own immutable `BlockState`; cached per ordinal in an array whose slots are filled idempotently |
| Before state | `IChunkGet.getBlock(...)`, FAWE's own accessor, which loads through FAWE's queue |
| Persistence | `Recorder.blockChange(actor, WorldRef, ...)` → the existing logging pipeline |

No task is scheduled onto the main thread, no worker waits on the database, and no
`Bukkit.getWorld(...).getBlockAt(...)` call appears in the capture path.

The `Material` table is built at attach because it consults the Bukkit material registry.
That registry is immutable after startup and is not world state; nothing in the table
build reads a world.

## 4. What is captured

For every position whose pending state differs from the original:

- world, x, y, z
- before material **and** full block data (orientation, half, facing, waterlogged, …)
- after material and full block data
- the commanding actor (player name and UUID), or `plugin:fawe` for a console/API edit
- one session UUID shared by every record of that edit, including across chunks
- `source=fawe`, `cause=fawe`
- a monotonic sequence number and wall-clock timestamp assigned at enqueue

A state equal to its block type's default is stored as the bare namespaced id, which
`Recorder` then omits from the payload entirely — the same space optimisation the
WorldEdit path uses.

### Duplicate suppression

FAWE can submit the same section more than once (for example a second pass for block
re-ordering). Re-emitting those records would double-count an edit.

Each captured section is fingerprinted with FNV-1a over **both** the before and after
arrays. An identical re-submission is skipped and counted. A genuine second write to the
same section changes the fingerprint and is still recorded.

This is not positional or time-window filtering: **every position is still compared
exactly**, and the fingerprint only recognises a byte-identical repeat. The counter is
exposed so an operator can see how often it fired.

## 5. Where it stops: block entities

FAWE exposes tile state as **vanilla NBT**. There is no public Bukkit API to write vanilla
NBT back into a block entity, and Chronicle's tile codec is built on the Bukkit
`BlockState` API, which cannot be called from a FAWE worker.

Chronicle therefore does **not** claim to restore container contents, sign text or
spawner settings from a FAWE edit. Instead:

- a record whose **before** state carries a block entity is tagged `tileBeforeUnknown`
- a record whose **after** state carries one is tagged `tileAfterUnknown`
- recovery **refuses** such a record in the affected direction and counts it as a
  **conflict**, with the reason in the operation summary

The refusal is direction-aware, which matters:

| Edit | Rollback target | Rollback |
|---|---|---|
| `chest → air` | the chest **and its contents** | **Refused** — contents were never captured |
| `stone → chest` | plain stone | **Allowed** — nothing to reconstruct |
| `air → chest` | air | **Allowed** |

Writing an empty chest over the original contents and reporting success would be silent
data loss. The refusal is the honest outcome, and it is visible rather than silent.

`tileUnknownCount()` is reported so the scale of the limitation is measurable on a real
server rather than hypothetical.

## 6. Coexistence with WorldEdit

FAWE ships WorldEdit's classes and event bus, so the two plugins are never installed
together. Chronicle attaches **exactly one** editor integration:

- FAWE present and `integrations.fawe: true` → `FaweIntegration`
- FAWE present and the processor API missing, or the flag off → **no editor capture**, with
  an explicit warning at startup
- FAWE absent, WorldEdit present → `WorldEditIntegration`

Mutual exclusion is deliberate. If both were attached and an operator added Chronicle to
FAWE's `allowed-plugins`, every edit would be recorded twice. The design removes that
failure mode rather than filtering duplicates afterwards.

## 7. Configuration

```yaml
integrations:
  fawe: true    # [restart]
```

Setting this to `false` while FAWE is installed means FAWE edits are **not logged**, and
the plugin says so at startup. It does not fall back to the extent hook, because that hook
does not work under FAWE.

No FAWE configuration change is required. In particular Chronicle does **not** need to be
added to FAWE's `allowed-plugins`, and does not ask you to weaken that safety setting.

## 8. Optional dependency

FAWE is a `softdepend`. `FastAsyncWorldEdit-Core` is a `provided` + `optional` Maven
dependency used only to compile; nothing from FAWE is shaded into the Chronicle jar.
`FaweIntegration` is only constructed after the plugin manager confirms FAWE is present
and `FaweIntegration.isAvailable()` has loaded the processor classes successfully. With
FAWE absent the class is never loaded.

## 9. Version scope

The integration is compiled against **FAWE 2.16.3** and the real-server suite runs that
exact build (Paper asset, sha256 `ee8c30a18bfc0909cb708f45a6d33c64c3e47b48b5b10d98673987b2cbdc3bce`).

Other FAWE versions are **unverified**. The APIs used (`IBatchProcessor`, `IChunkGet`,
`IChunkSet`, `BlockTypesCache`, `Extent.addProcessor`) are FAWE-specific and have changed
between minor versions in the past; a different version may fail to attach, which the
startup warning reports rather than hiding.

See [`COMPATIBILITY.md`](COMPATIBILITY.md) for the current tested/untested status and the
evidence behind it.
