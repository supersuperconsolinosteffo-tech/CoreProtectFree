# Public API

## Dependency

The API ships inside the plugin jar. Depend on Chronicle as a `provided`/`compileOnly`
dependency and declare it in your `plugin.yml`:

```yaml
depend: [Chronicle]        # or softdepend if you degrade gracefully
```

```java
ChronicleApi api = Bukkit.getServicesManager().load(ChronicleApi.class);
if (api == null) {
    // Chronicle not present or not enabled yet
}
```

## Threading contract — read this first

**Every query and every operation-submitting method is asynchronous.** They return a
`CompletableFuture` and never block the calling thread on database I/O.

| Guaranteed | Not guaranteed |
|---|---|
| Callbacks complete on a Chronicle worker thread, **not** the main thread | That the future completes before your next line |
| World mutation happens on the main server thread | Ordering between two independently submitted operations |
| No Bukkit state is touched from a database thread | That a cancelled operation applied nothing |

**Never call Bukkit world APIs from a callback.** Hop back to the scheduler:

```java
api.lookup(spec).thenAccept(rows ->
    Bukkit.getScheduler().runTask(plugin, () -> showToPlayer(player, rows)));
```

## Queries

```java
QuerySpec spec = new QuerySpec();
spec.actors.add("Alice");
spec.categories.add(Category.BLOCK);
spec.timeFrom = System.currentTimeMillis() - Duration.ofHours(2).toMillis();
spec.world = "world";
spec.limit = 200;

api.lookup(spec).thenAccept(rows -> {
    for (EventRow row : rows) {
        // row.seq(), row.time(), row.actorName(), row.x/y/z(),
        // row.materialBefore(), row.materialAfter(), row.amount()
    }
});
```

A `QuerySpec` with no bounding filter is rejected when `query.require-bounded` is true,
exactly as the command is. Handle the exceptional completion.

## Previews and recovery

```java
api.preview(spec, RecoveryKind.ROLLBACK, ConflictPolicy.SKIP)
   .thenAccept(plan -> {
       // plan.size(), plan.conflicts(), plan.truncated()
       // Nothing has been applied.
   });

api.submitRecovery(spec, RecoveryKind.ROLLBACK, ConflictPolicy.SKIP, actorName)
   .thenAccept(status -> {
       long operationId = status.operationId();
   });
```

`ConflictPolicy.OVERWRITE` submitted through the API is subject to the same rules as the
command: it is a destructive escalation. Do not expose it to untrusted callers.

## Operation status

```java
api.operationStatus(operationId).thenAccept(status -> {
    // state: PENDING | RUNNING | COMPLETED | CANCELLED | ABORTED | FAILED | INTERRUPTED
    // applied(), skipped(), conflicts()
});
api.cancel(operationId);
```

## Events

Chronicle fires its own Bukkit events for consumers that prefer a push model:

| Event | When |
|---|---|
| `ChronicleLogEvent` | A record is captured (async) |
| `ChronicleOperationStartEvent` | An operation begins |
| `ChronicleOperationCompleteEvent` | An operation finishes, including cancellation/abort |

Register listeners normally. **Async events must not touch Bukkit state.**

## Stability and versioning

The API is version **1** and follows the plugin's semantic version. Additive changes
(new methods, new event fields) may appear in minor versions; removals or signature
changes require a major version and will be listed in
[CHANGELOG.md](CHANGELOG.md).

Persisted numeric ids (`Category`, `Action`) are **frozen** and covered by unit tests.
They will not be renumbered, because doing so would reinterpret stored history.

## Status of the API surface

| Area | Status |
|---|---|
| Queries (`QuerySpec`, `EventRow`) | **Implemented, untested** — exercised internally by every command, but no external-consumer test exists |
| Previews | **Implemented, untested** |
| Recovery submission and status | **Implemented, untested** |
| Custom events | **Implemented, untested** |
| Subscriptions / streaming | **Planned** — not implemented |
| Custom block providers | **Planned** — not implemented |
| Entity metadata extension points | **Planned** — not implemented |
| CoreProtect API compatibility bridge | **Unsupported** — deliberately not implemented |

Be aware of what that table says: the API is real and used internally, but **no test
consumes it as a third-party plugin would**. Treat it as usable but not yet hardened by
external-consumer coverage.

## Example plugin

```java
public final class MyPlugin extends JavaPlugin {
    @Override public void onEnable() {
        ChronicleApi api = Bukkit.getServicesManager().load(ChronicleApi.class);
        if (api == null) { getServer().getPluginManager().disablePlugin(this); return; }

        QuerySpec spec = new QuerySpec();
        spec.actors.add("Griefer");
        spec.timeFrom = System.currentTimeMillis() - 3_600_000L;
        spec.limit = 50;

        api.lookup(spec).whenComplete((rows, error) -> {
            if (error != null) { getLogger().warning("lookup failed: " + error); return; }
            getLogger().info("matched " + rows.size() + " records");
        });
    }
}
```
