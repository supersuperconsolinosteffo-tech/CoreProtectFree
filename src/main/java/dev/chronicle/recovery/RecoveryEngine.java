package dev.chronicle.recovery;

import dev.chronicle.config.ChronicleConfig;
import dev.chronicle.i18n.Messages;
import dev.chronicle.model.Category;
import dev.chronicle.query.EventRow;
import dev.chronicle.query.QuerySpec;
import dev.chronicle.storage.EventStore;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.command.CommandSender;
import org.bukkit.plugin.Plugin;

/**
 * Plans and orchestrates rollback, restore and undo operations.
 *
 * <p>Planning runs off the server thread and performs explicit conflict detection against
 * the current history, so a preview reports exactly what execution would do. Execution is
 * handed to a {@link RecoveryTask} which applies changes on the server thread.</p>
 */
public final class RecoveryEngine {

    private static final Set<Category> REVERSIBLE = Set.of(
            Category.BLOCK, Category.CONTAINER, Category.INVENTORY, Category.ENTITY, Category.SIGN);

    private final Plugin plugin;
    private final EventStore store;
    private final OperationJournal journal;
    private final ExecutorService dbExecutor;
    private final Messages messages;
    private volatile ChronicleConfig config;

    private final Map<Long, RecoveryTask> active = new ConcurrentHashMap<>();

    public RecoveryEngine(Plugin plugin, EventStore store, OperationJournal journal,
                          ExecutorService dbExecutor, Messages messages, ChronicleConfig config) {
        this.plugin = plugin;
        this.store = store;
        this.journal = journal;
        this.dbExecutor = dbExecutor;
        this.messages = messages;
        this.config = config;
    }

    public void updateConfig(ChronicleConfig config) {
        this.config = config;
    }

    public OperationJournal journal() {
        return journal;
    }

    public Collection<RecoveryTask> activeOperations() {
        return active.values();
    }

    public boolean cancel(long operationId) {
        RecoveryTask task = active.get(operationId);
        if (task == null) {
            return false;
        }
        task.cancelOperation();
        return true;
    }

    /** Plans a recovery without touching the world. Safe to call for previews. */
    public CompletableFuture<RecoveryPlan> plan(QuerySpec spec, RecoveryPlan.Kind kind,
                                                ConflictPolicy policy, int limit) {
        return CompletableFuture.supplyAsync(() -> planSync(spec, kind, policy, limit), dbExecutor);
    }

    public RecoveryPlan planSync(QuerySpec spec, RecoveryPlan.Kind kind, ConflictPolicy policy,
                                 int limit) {
        QuerySpec q = spec.copy();
        // Rollback walks newest first so later changes are undone before earlier ones;
        // restore walks oldest first so changes re-apply in their original order.
        q.newestFirst = kind != RecoveryPlan.Kind.RESTORE;
        q.limit = Math.max(1, limit);
        q.offset = 0;
        List<EventRow> rows = store.query(q);
        RecoveryPlan plan = new RecoveryPlan(kind, spec, policy);
        plan.totalMatched = rows.size();
        if (rows.size() >= limit) {
            plan.truncated = true;
        }

        Set<Long> selected = new HashSet<>();
        for (EventRow row : rows) {
            selected.add(row.id());
        }

        // Conflict detection is done per distinct location, not per record, so a large
        // rollback does not issue one query per block.
        Map<String, List<EventRow>> neighbourhood = new HashMap<>();
        for (EventRow row : rows) {
            if (!REVERSIBLE.contains(row.category())) {
                continue;
            }
            String key = row.locationKey();
            if (neighbourhood.containsKey(key)) {
                continue;
            }
            neighbourhood.put(key, store.atLocation(row.worldId(), row.x(), row.y(), row.z(), 512));
        }

        for (EventRow row : rows) {
            PlannedChange change = new PlannedChange(row);
            if (!REVERSIBLE.contains(row.category())) {
                change.disposition = PlannedChange.Disposition.UNSUPPORTED;
                change.detail = "category " + row.category().key + " is not reversible";
                plan.add(change);
                continue;
            }
            if (kind == RecoveryPlan.Kind.ROLLBACK && row.reverted()) {
                change.disposition = PlannedChange.Disposition.ALREADY_REVERTED;
                change.detail = "already reversed";
                plan.add(change);
                continue;
            }
            if (Bukkit.getWorld(row.worldName()) == null) {
                change.disposition = PlannedChange.Disposition.WORLD_MISSING;
                change.detail = "world " + row.worldName() + " is not loaded";
                plan.add(change);
                continue;
            }
            EventRow conflict = findConflict(neighbourhood.get(row.locationKey()), row, selected);
            if (conflict != null) {
                change.conflictingEventId = conflict.id();
                if (policy == ConflictPolicy.OVERWRITE) {
                    change.detail = "overwriting newer change by " + conflict.actorName();
                } else {
                    change.disposition = PlannedChange.Disposition.CONFLICT_SKIP;
                    change.detail = "superseded by " + conflict.actorName() + " at seq "
                            + conflict.seq();
                }
            }
            plan.add(change);
        }
        return plan;
    }

    private EventRow findConflict(List<EventRow> atLocation, EventRow target, Set<Long> selected) {
        if (atLocation == null) {
            return null;
        }
        for (EventRow other : atLocation) {
            if (other.seq() <= target.seq()) {
                continue;
            }
            if (selected.contains(other.id())) {
                continue;
            }
            if (other.reverted()) {
                continue;
            }
            if (!REVERSIBLE.contains(other.category())) {
                continue;
            }
            return other;
        }
        return null;
    }

    /** Begins executing a plan. Must be called on the server thread. */
    public RecoveryTask execute(RecoveryPlan plan, CommandSender requester, String actorName,
                                String actorUuid) {
        List<RecoveryTask.WorkItem> items = new ArrayList<>();
        for (PlannedChange change : plan.changes) {
            if (change.applicable()) {
                items.add(RecoveryTask.WorkItem.of(change.event,
                        plan.kind != RecoveryPlan.Kind.RESTORE));
            }
        }
        long opId = journal.begin(plan.kind.name(), actorName, actorUuid, plan.spec.describe());
        RecoveryTask task = new RecoveryTask(plugin, journal, dbExecutor, opId, requester,
                plan.kind, plan.policy, items, config.blocksPerTick, config.chunkLoadTimeoutMs,
                messages, () -> active.remove(opId));
        task.setWorldIdResolver(world -> store.resolveWorldId(config.serverId, world.getName()));
        task.setRevertMarker((ids, reverted) -> store.markReverted(ids, reverted));
        task.setEventResolver(store::byId);
        active.put(opId, task);
        task.begin();
        return task;
    }

    /** Plans an undo of a previously journaled operation. */
    public CompletableFuture<List<RecoveryTask.WorkItem>> planUndo(long operationId) {
        return CompletableFuture.supplyAsync(() -> {
            OperationJournal.Operation op = journal.byId(operationId);
            if (op == null) {
                return null;
            }
            List<OperationJournal.JournalRecord> records = journal.records(operationId);
            List<RecoveryTask.WorkItem> items = new ArrayList<>();
            for (OperationJournal.JournalRecord rec : records) {
                if (!rec.applied() || rec.before() == null) {
                    continue;
                }
                String worldName = store.worldName(rec.worldId());
                if (worldName == null) {
                    continue;
                }
                items.add(RecoveryTask.WorkItem.of(rec, worldName));
            }
            return items;
        }, dbExecutor);
    }

    /** Executes a journaled undo on the server thread. */
    public RecoveryTask executeUndo(long operationId, List<RecoveryTask.WorkItem> items,
                                    CommandSender requester, String actorName, String actorUuid) {
        long opId = journal.begin("UNDO", actorName, actorUuid, "undo-of:" + operationId);
        RecoveryTask task = new RecoveryTask(plugin, journal, dbExecutor, opId, requester,
                RecoveryPlan.Kind.UNDO, ConflictPolicy.OVERWRITE, items, config.blocksPerTick,
                config.chunkLoadTimeoutMs, messages, () -> active.remove(opId));
        task.setWorldIdResolver(world -> store.resolveWorldId(config.serverId, world.getName()));
        task.setRevertMarker((ids, reverted) -> store.markReverted(ids, reverted));
        task.setEventResolver(store::byId);
        active.put(opId, task);
        task.begin();
        return task;
    }

    public void cancelAll() {
        for (RecoveryTask task : active.values()) {
            task.cancelOperation();
        }
    }

    public int maxBlocks() {
        return config.maxBlocksPerOperation;
    }

    public int confirmThreshold() {
        return config.confirmThreshold;
    }

    public ConflictPolicy defaultPolicy() {
        return ConflictPolicy.parse(config.defaultConflictPolicy, ConflictPolicy.SKIP);
    }

    public List<World> loadedWorlds() {
        return Bukkit.getWorlds();
    }
}
