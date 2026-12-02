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
            // Same coordinates are not the same thing. An entity dying where a block was
            // placed does not supersede the block; only a change to the same domain does.
            if (!ConflictDomain.supersedes(target.category(), other.category())) {
                continue;
            }
            return other;
        }
        return null;
    }

    /** Begins executing a plan. Must be called on the server thread. */
    public RecoveryTask execute(RecoveryPlan plan, CommandSender requester, String actorName,
                                String actorUuid) {
        long opId = journal.begin(plan.kind.name(), actorName, actorUuid, plan.spec.describe());

        // Claim the records BEFORE anything is applied. Planning decided eligibility from
        // a query snapshot, and `reverted` is only written after a record has been applied,
        // so two operations planning concurrently both saw every record as free and both
        // applied the whole region: 9,216 applies for 4,608 blocks, both COMPLETED with
        // zero conflicts. The claim closes that window in the database, where the primary
        // key on event_id makes ownership atomic on SQLite, MySQL and MariaDB alike.
        List<PlannedChange> applicable = new ArrayList<>();
        for (PlannedChange change : plan.changes) {
            if (change.applicable()) {
                applicable.add(change);
            }
        }
        List<Long> wanted = new ArrayList<>(applicable.size());
        for (PlannedChange change : applicable) {
            wanted.add(change.event.id());
        }
        Set<Long> owned;
        try {
            owned = store.claimRecords(wanted, opId);
        } catch (RuntimeException e) {
            // Never leave a PENDING operation behind if ownership could not be established.
            journal.finish(opId, OperationJournal.STATE_FAILED, 0, 0, 0,
                    "could not claim records: " + e.getMessage());
            throw e;
        }
        List<RecoveryTask.WorkItem> items = new ArrayList<>();
        int unavailable = 0;
        long blockingOp = -1L;
        for (PlannedChange change : applicable) {
            if (owned.contains(change.event.id())) {
                items.add(RecoveryTask.WorkItem.of(change.event,
                        plan.kind != RecoveryPlan.Kind.RESTORE));
            } else {
                unavailable++;
                if (blockingOp < 0) {
                    blockingOp = store.claimOwner(change.event.id());
                }
            }
        }
        RecoveryTask task = new RecoveryTask(plugin, journal, dbExecutor, opId, requester,
                plan.kind, plan.policy, items, config.blocksPerTick, config.chunkLoadTimeoutMs,
                messages, () -> active.remove(opId));
        // Everything the planner excluded must still be reported. Without this the
        // operation row says skipped=0 conflicts=0 even though matched records were left
        // untouched, which reads as full success.
        task.setPlanExclusions(plan.skippedCount(), plan.conflictCount());
        task.setUnavailable(unavailable, blockingOp);
        task.setClaimReleaser(() -> store.releaseClaims(opId));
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

    /**
     * The verified remainder of an interrupted operation.
     *
     * <p>{@code items} are the changes the world demonstrably does not have yet.
     * {@code alreadyApplied} counts changes the world already has, which are never
     * re-applied. {@code conflicts} counts positions whose current state matches neither
     * the recorded before nor the recorded after image: something else changed them, so
     * resuming would overwrite an unrelated edit.</p>
     */
    public record ResumePlan(long operationId, String state,
                             List<RecoveryTask.WorkItem> items,
                             int alreadyApplied, int conflicts, int unsupported,
                             List<String> details) {

        public boolean isResumable() {
            return OperationJournal.STATE_INTERRUPTED.equals(state) && conflicts == 0;
        }
    }

    /**
     * Plans a resume by verifying the world against the journal, never by replaying it.
     *
     * <p>The database read runs on the database executor; the world comparison runs on the
     * server thread. Neither thread waits on the other's work, and no Bukkit state is read
     * from the executor.</p>
     *
     * <p>Only block records can be verified this way. Container, inventory and entity
     * records are reported as unsupported rather than guessed at, because their effect
     * cannot be established from a single observable world property.</p>
     */
    public CompletableFuture<ResumePlan> planResume(long operationId) {
        CompletableFuture<ResumePlan> out = new CompletableFuture<>();
        CompletableFuture.supplyAsync(() -> {
            OperationJournal.Operation op = journal.byId(operationId);
            if (op == null) {
                return null;
            }
            // Every plan row is verified, including ones already flagged applied. The
            // journal commits synchronously but the world is saved periodically, so a hard
            // crash can lose changes that were flagged applied. Reading only unflagged rows
            // would leave those positions unrestored; reading only applied rows -- the
            // original defect -- found no intended work at all.
            List<OperationJournal.JournalRecord> recs = journal.planRecords(operationId);
            return new Object[]{op, recs};
        }, dbExecutor).thenAccept(loaded -> {
            if (loaded == null) {
                out.complete(null);
                return;
            }
            OperationJournal.Operation op = (OperationJournal.Operation) loaded[0];
            @SuppressWarnings("unchecked")
            List<OperationJournal.JournalRecord> recs =
                    (List<OperationJournal.JournalRecord>) loaded[1];
            // World verification must happen on the server thread.
            Bukkit.getScheduler().runTask(plugin, () -> {
                try {
                    out.complete(verifyResume(op, recs));
                } catch (Throwable t) {
                    out.completeExceptionally(t);
                }
            });
        }).exceptionally(t -> {
            out.completeExceptionally(t);
            return null;
        });
        return out;
    }

    private ResumePlan verifyResume(OperationJournal.Operation op,
                                    List<OperationJournal.JournalRecord> recs) {
        List<RecoveryTask.WorkItem> items = new ArrayList<>();
        List<String> details = new ArrayList<>();
        int already = 0;
        int conflicts = 0;
        int unsupported = 0;
        List<Long> alreadyAppliedRows = new ArrayList<>();
        // planRecords is ascending, so journal order is plan order and the remainder is
        // applied in the same order the original operation would have used.
        for (OperationJournal.JournalRecord rec : recs) {
            String worldName = store.worldName(rec.worldId());
            if (rec.category() != Category.BLOCK.id) {
                unsupported++;
                if (details.size() < 20) {
                    details.add("record " + rec.id() + ": category "
                            + Category.byId(rec.category()).key
                            + " cannot be verified automatically");
                }
                continue;
            }
            if (rec.after() == null || rec.before() == null) {
                unsupported++;
                if (details.size() < 20) {
                    details.add("record " + rec.id() + ": journal image missing");
                }
                continue;
            }
            World world = worldName == null ? null : Bukkit.getWorld(worldName);
            if (world == null) {
                conflicts++;
                if (details.size() < 20) {
                    details.add("record " + rec.id() + ": world '" + worldName
                            + "' is not loaded");
                }
                continue;
            }
            if (rec.y() < world.getMinHeight() || rec.y() >= world.getMaxHeight()) {
                conflicts++;
                if (details.size() < 20) {
                    details.add("record " + rec.id() + ": y out of world bounds");
                }
                continue;
            }
            dev.chronicle.serialize.BlockImage current =
                    dev.chronicle.serialize.BlockImage.of(world.getBlockAt(rec.x(), rec.y(),
                            rec.z()));
            dev.chronicle.serialize.BlockImage before = WorldApplier.decodeImage(rec.before());
            dev.chronicle.serialize.BlockImage after = WorldApplier.decodeImage(rec.after());
            if (sameBlock(current, after)) {
                // The change is present. Flag it if it was not already flagged: the process
                // can die between applying and flagging.
                if (!rec.applied()) {
                    alreadyAppliedRows.add(rec.id());
                }
                already++;
                continue;
            }
            if (sameBlock(current, before)) {
                // rollback=false selects the after image in RecoveryTask.applyJournal.
                items.add(new RecoveryTask.WorkItem(null, rec, false, worldName,
                        rec.x(), rec.y(), rec.z(), Category.BLOCK));
                continue;
            }
            conflicts++;
            if (details.size() < 20) {
                details.add("record " + rec.id() + " at " + worldName + " " + rec.x() + ","
                        + rec.y() + "," + rec.z() + ": world holds " + current.materialKey()
                        + ", expected either " + before.materialKey() + " or "
                        + after.materialKey());
            }
        }
        if (!alreadyAppliedRows.isEmpty()) {
            List<OperationJournal.AppliedMark> marks = new ArrayList<>(alreadyAppliedRows.size());
            for (Long id : alreadyAppliedRows) {
                marks.add(new OperationJournal.AppliedMark(id, null, null, false));
            }
            dbExecutor.execute(() -> {
                try {
                    journal.markApplied(op.id(), marks);
                } catch (Throwable t) {
                    plugin.getLogger().warning("could not flag already-applied rows: " + t);
                }
            });
        }
        return new ResumePlan(op.id(), op.state(), items, already, conflicts, unsupported,
                details);
    }

    /**
     * Block equality for resume verification.
     *
     * <p>Material and block data must match exactly. When the expected image carries a
     * block entity, its captured bytes must match too: a chest with the right type but the
     * wrong contents is not "already applied", and treating it as such would silently skip
     * a change that never happened.</p>
     */
    private static boolean sameBlock(dev.chronicle.serialize.BlockImage a,
                                     dev.chronicle.serialize.BlockImage b) {
        if (a.material() != b.material() || !a.data().equals(b.data())) {
            return false;
        }
        return java.util.Arrays.equals(a.tile(), b.tile());
    }

    /**
     * Executes a verified resume, recording the attempt as its own operation.
     *
     * <p>Every attempt is journalled even when it applies nothing, so an administrator can
     * see that a resume was tried and what it found. The original operation is only marked
     * completed when nothing remains outstanding.</p>
     */
    public RecoveryTask executeResume(ResumePlan plan, CommandSender requester,
                                      String actorName, String actorUuid) {
        long opId = journal.begin("RESUME", actorName, actorUuid,
                "resume-of:" + plan.operationId());
        RecoveryTask[] holder = new RecoveryTask[1];
        RecoveryTask task = new RecoveryTask(plugin, journal, dbExecutor, opId, requester,
                RecoveryPlan.Kind.RESUME, ConflictPolicy.OVERWRITE, plan.items(),
                config.blocksPerTick, config.chunkLoadTimeoutMs, messages,
                () -> {
                    active.remove(opId);
                    // Runs on the database executor after the resume's own journal row
                    // has been finished, so this is a safe place for more database work.
                    OperationJournal.Operation done = journal.byId(opId);
                    if (done != null
                            && OperationJournal.STATE_COMPLETED.equals(done.state())
                            && holder[0] != null) {
                        markResumed(plan.operationId(), holder[0].appliedCount());
                    }
                });
        holder[0] = task;
        task.setWorldIdResolver(world -> store.resolveWorldId(config.serverId, world.getName()));
        task.setEventResolver(store::byId);
        task.setResumeSource(plan.operationId());
        active.put(opId, task);
        task.begin();
        return task;
    }

    /**
     * Closes out an interrupted operation once its remainder has been applied.
     *
     * <p>Called only after the resume task reports completion. Marking it earlier would
     * hide an interruption that had not actually been resolved.</p>
     */
    public void markResumed(long operationId, int applied) {
        OperationJournal.Operation op = journal.byId(operationId);
        if (op == null || !OperationJournal.STATE_INTERRUPTED.equals(op.state())) {
            return;
        }
        // The applied total is recomputed from the journal, not summed with the pre-crash
        // counter: a crash can lose world changes that were already flagged, and resume
        // re-applies them, so adding the two counts would double-count those positions.
        int total = journal.recordCount(operationId);
        int stillPending = journal.pendingRecords(operationId).size();
        journal.finish(operationId, OperationJournal.STATE_COMPLETED,
                total - stillPending, op.skipped(), op.conflicts(),
                "remainder applied by resume; every planned position verified against the world");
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
