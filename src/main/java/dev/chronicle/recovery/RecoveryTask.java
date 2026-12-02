package dev.chronicle.recovery;

import dev.chronicle.model.Category;
import dev.chronicle.query.EventRow;
import dev.chronicle.serialize.BlockImage;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;

/**
 * Executes a recovery plan on the server thread, a bounded number of changes per tick.
 *
 * <p>Safety properties:</p>
 * <ul>
 *   <li>Never touches an unloaded chunk; it requests an async load and retries, giving up
 *       after a bounded time so a missing region cannot stall the operation forever.</li>
 *   <li>Never performs database I/O on the server thread; journal images are handed to a
 *       background executor.</li>
 *   <li>The whole plan is journaled <b>before</b> anything is applied, and each row is
 *       flagged as it lands. An interrupted operation therefore has a durable record of
 *       the work that never happened, which is what makes it resumable. Recording only
 *       applied changes -- the previous behaviour -- left the remainder nowhere.</li>
 *   <li>Images are written with the plan and rewritten only when the observed state
 *       differed, so undo still reverses to what was really there.</li>
 * </ul>
 */
public final class RecoveryTask extends BukkitRunnable {

    /** One unit of executable work: either a history record or a journaled undo image. */
    public record WorkItem(EventRow event, OperationJournal.JournalRecord journal,
                           boolean rollback, String worldName, int x, int y, int z,
                           Category category) {

        public static WorkItem of(EventRow row, boolean rollback) {
            return new WorkItem(row, null, rollback, row.worldName(), row.x(), row.y(), row.z(),
                    row.category());
        }

        public static WorkItem of(OperationJournal.JournalRecord rec, String worldName) {
            return new WorkItem(null, rec, true, worldName, rec.x(), rec.y(), rec.z(),
                    Category.byId(rec.category()));
        }
    }

    private final Plugin plugin;
    private final OperationJournal journal;
    private final Executor dbExecutor;
    private final long operationId;
    private final CommandSender requester;
    private final RecoveryPlan.Kind kind;
    private final ConflictPolicy policy;
    private final ArrayDeque<WorkItem> queue = new ArrayDeque<>();
    private final Set<Long> selectionIds = new HashSet<>();
    private final List<OperationJournal.AppliedMark> journalBuffer = new ArrayList<>();
    /**
     * Plan row per work item, with the images already encoded.
     *
     * <p>Identity-keyed because WorkItem holds arrays. The images are cached rather than
     * recomputed at apply time: deriving them decodes the event payload, and doing that a
     * second time for every block would put a avoidable cost on the server thread.</p>
     */
    private record PlanRow(long rowId, byte[] before, byte[] after) {
    }

    private final java.util.IdentityHashMap<WorkItem, PlanRow> planRows =
            new java.util.IdentityHashMap<>();
    /** Rows of the operation being resumed, flagged on that operation as they land. */
    private final List<Long> resumeSourceMarks = new ArrayList<>();
    private long resumeSourceOp = -1;
    private boolean scheduled;
    private final int budgetPerTick;
    private final long chunkTimeoutMs;
    private final dev.chronicle.i18n.Messages messages;
    private final Runnable onComplete;

    private int applied;
    private int skipped;
    private int conflicts;
    /**
     * Changes the planner already decided not to apply, carried into the final report.
     *
     * <p>{@code execute()} builds work items only from applicable changes, so a
     * CONFLICT_SKIP, ALREADY_REVERTED, WORLD_MISSING or UNSUPPORTED decision never reaches
     * the applier and was never counted. The operation then finished with
     * {@code skipped=0 conflicts=0} while positions had in fact been left alone -- a silent
     * skip reported as full success. These counts close that gap: the durable operation row
     * and the completion message account for every matched record, not just the ones the
     * applier touched.</p>
     */
    private int planSkipped;
    private int planConflicts;
    private int total;
    private int processed;
    private long startedAt;
    private long lastProgressAt;
    private volatile boolean cancelled;
    private boolean finished;
    private final java.util.Map<Long, Long> chunkRequests = new java.util.HashMap<>();
    private int unavailable;
    private long blockingOp = -1L;
    private Runnable claimReleaser = () -> { };

    /**
     * Records how many applicable records this operation could not own because another
     * operation claimed them first, and which operation that was.
     */
    public void setUnavailable(int count, long ownerOperation) {
        this.unavailable = Math.max(0, count);
        this.blockingOp = ownerOperation;
    }

    /** Releases this operation's record claims on every terminal state. */
    public void setClaimReleaser(Runnable releaser) {
        this.claimReleaser = releaser == null ? () -> { } : releaser;
    }

    public int unavailableCount() {
        return unavailable;
    }

    public RecoveryTask(Plugin plugin, OperationJournal journal, Executor dbExecutor,
                        long operationId, CommandSender requester, RecoveryPlan.Kind kind,
                        ConflictPolicy policy, List<WorkItem> items, int budgetPerTick,
                        long chunkTimeoutMs, dev.chronicle.i18n.Messages messages,
                        Runnable onComplete) {
        this.plugin = plugin;
        this.journal = journal;
        this.dbExecutor = dbExecutor;
        this.operationId = operationId;
        this.requester = requester;
        this.kind = kind;
        this.policy = policy;
        this.budgetPerTick = budgetPerTick;
        this.chunkTimeoutMs = chunkTimeoutMs;
        this.messages = messages;
        this.onComplete = onComplete;
        this.queue.addAll(items);
        this.total = items.size();
        for (WorkItem item : items) {
            if (item.event() != null) {
                selectionIds.add(item.event().id());
            }
        }
    }

    /**
     * Records what the planner excluded before the applier started. Must be called before
     * {@link #begin()}; counted into the final skipped/conflict totals.
     */
    public void setPlanExclusions(int skipped, int conflicts) {
        this.planSkipped = Math.max(0, skipped);
        this.planConflicts = Math.max(0, Math.min(conflicts, skipped));
    }

    public long operationId() {
        return operationId;
    }

    public int appliedCount() {
        return applied;
    }

    public int totalCount() {
        return total;
    }

    public int processedCount() {
        return processed;
    }

    public boolean isFinished() {
        return finished;
    }

    public void cancelOperation() {
        cancelled = true;
    }

    public void begin() {
        startedAt = System.currentTimeMillis();
        lastProgressAt = startedAt;
        List<WorkItem> items = new ArrayList<>(queue);
        // Plan images are encoded here, on the server thread. WorldApplier.targetImage can
        // fall back to Material.createBlockData(), which is a Bukkit call, so it is not
        // handed to the database executor. Only the I/O below is asynchronous.
        List<OperationJournal.PlanRecord> plan = new ArrayList<>(items.size());
        for (WorkItem item : items) {
            plan.add(planRecord(item));
        }
        // Write-ahead: the plan must be durable before the first block is touched, and the
        // applier is only scheduled once the rows exist -- otherwise a crash in the window
        // between "started" and "planned" would leave nothing to resume from.
        dbExecutor.execute(() -> {
            try {
                journal.markRunning(operationId);
                journal.writePlan(operationId, plan);
                List<Long> ids = journal.recordIds(operationId);
                if (ids.size() != items.size()) {
                    plugin.getLogger().severe("recovery plan journal mismatch for operation "
                            + operationId + ": planned " + items.size() + ", stored "
                            + ids.size() + "; the operation will not be resumable");
                }
                Bukkit.getScheduler().runTask(plugin, () -> {
                    for (int i = 0; i < items.size() && i < ids.size(); i++) {
                        OperationJournal.PlanRecord pr = plan.get(i);
                        planRows.put(items.get(i),
                                new PlanRow(ids.get(i), pr.before(), pr.after()));
                    }
                    if (cancelled) {
                        finish(OperationJournal.STATE_CANCELLED);
                        return;
                    }
                    scheduled = true;
                    runTaskTimer(plugin, 1L, 1L);
                });
            } catch (Throwable t) {
                plugin.getLogger().severe("could not journal the recovery plan for operation "
                        + operationId + ": " + t);
                try {
                    Bukkit.getScheduler().runTask(plugin,
                            () -> finish(OperationJournal.STATE_FAILED));
                } catch (Throwable ignored) {
                    // Plugin is disabling; the startup recovery pass will reconcile the row.
                }
            }
        });
    }

    /**
     * The planned before/after images for one work item.
     *
     * <p>For a block both directions are pure functions of the history record, so the plan
     * can state exactly what it expects to find and what it intends to leave. For other
     * categories the images are container/entity encodings that only exist once the change
     * has been applied, so the plan leaves them null and the apply fills them in. Resume
     * classifies those by category and refuses them rather than guessing.</p>
     */
    private OperationJournal.PlanRecord planRecord(WorkItem item) {
        long eventId = item.event() != null ? item.event().id() : item.journal().eventId();
        int worldId = item.event() != null ? item.event().worldId() : item.journal().worldId();
        byte[] before = null;
        byte[] after = null;
        if (item.category() == Category.BLOCK) {
            if (item.event() != null) {
                before = WorldApplier.encodeImage(
                        WorldApplier.targetImage(item.event(), !item.rollback()));
                after = WorldApplier.encodeImage(
                        WorldApplier.targetImage(item.event(), item.rollback()));
            } else {
                // A resume walks forward to the journal's after image.
                before = item.journal().before();
                after = item.journal().after();
            }
        }
        return new OperationJournal.PlanRecord(eventId, worldId, item.x(), item.y(), item.z(),
                item.category().id, before, after);
    }

    @Override
    public void run() {
        if (finished) {
            return;
        }
        if (cancelled) {
            finish(OperationJournal.STATE_CANCELLED);
            return;
        }
        int budget = budgetPerTick;
        int requeued = 0;
        int queueSize = queue.size();
        while (budget > 0 && !queue.isEmpty() && requeued < queueSize) {
            WorkItem item = queue.pollFirst();
            if (item == null) {
                break;
            }
            World world = Bukkit.getWorld(item.worldName());
            if (world == null) {
                skipped++;
                processed++;
                continue;
            }
            int cx = item.x() >> 4;
            int cz = item.z() >> 4;
            if (!world.isChunkLoaded(cx, cz)) {
                long key = ((long) cx << 32) ^ (cz & 0xFFFFFFFFL);
                long now = System.currentTimeMillis();
                Long requested = chunkRequests.get(key);
                if (requested == null) {
                    chunkRequests.put(key, now);
                    world.getChunkAtAsync(cx, cz);
                    queue.addLast(item);
                    requeued++;
                    continue;
                }
                if (now - requested < chunkTimeoutMs) {
                    queue.addLast(item);
                    requeued++;
                    continue;
                }
                skipped++;
                processed++;
                continue;
            }
            budget--;
            applyOne(world, item);
            processed++;
        }
        flushJournal(false);
        long now = System.currentTimeMillis();
        if (now - lastProgressAt > 3000L && !queue.isEmpty()) {
            lastProgressAt = now;
            if (requester != null) {
                requester.sendMessage(messages.prefixed("recovery.progress",
                        processed, total, applied, skipped));
            }
        }
        if (queue.isEmpty()) {
            finish(OperationJournal.STATE_COMPLETED);
        }
    }

    private void applyOne(World world, WorkItem item) {
        try {
            WorldApplier.Result result;
            if (item.journal() != null) {
                result = applyJournal(world, item);
            } else {
                result = applyEvent(world, item);
            }
            if (result.applied()) {
                applied++;
                PlanRow planned = planRows.get(item);
                if (planned != null) {
                    boolean differs = !java.util.Arrays.equals(planned.before(), result.before())
                            || !java.util.Arrays.equals(planned.after(), result.after());
                    journalBuffer.add(new OperationJournal.AppliedMark(
                            planned.rowId(), result.before(), result.after(), differs));
                }
                if (resumeSourceOp > 0 && item.journal() != null) {
                    // Flag the ORIGINAL operation's row too, so a second resume of it finds
                    // one fewer pending record even if this resume is itself interrupted.
                    resumeSourceMarks.add(item.journal().id());
                }
                if (item.event() != null) {
                    // Mark the history record so subsequent queries can show its state,
                    // and so the planner's ALREADY_REVERTED exclusion can see it.
                    //
                    // This used to be gated on Category.BLOCK, which meant a recovered
                    // inventory, container, entity or sign record was never flagged. The
                    // planner then matched it again on the next request and applied it a
                    // second time: repeating an inventory rollback handed the player a
                    // second copy of the same items, and repeating an entity rollback
                    // could spawn a second entity. T56 measured exactly that, 4 items
                    // becoming 8. Every applied record is now marked, whatever its
                    // category, and a restore clears the mark again symmetrically.
                    pendingRevertIds.add(item.event().id());
                }
            } else {
                skipped++;
                if (result.conflict()
                        || (result.detail() != null && result.detail().contains("slot"))) {
                    conflicts++;
                }
            }
        } catch (Throwable t) {
            skipped++;
            plugin.getLogger().warning("recovery change failed at "
                    + item.worldName() + " " + item.x() + "," + item.y() + "," + item.z()
                    + ": " + t);
        }
    }

    private final List<Long> pendingRevertIds = new ArrayList<>();

    private WorldApplier.Result applyJournal(World world, WorkItem item) {
        OperationJournal.JournalRecord rec = item.journal();
        if (item.category() == Category.BLOCK) {
            // Undo walks back to the before image; resume walks forward to the after
            // image. Both come from the journal, so neither re-queries history and
            // neither can pick up a different record than the one originally applied.
            byte[] raw = item.rollback() ? rec.before() : rec.after();
            if (raw == null) {
                return WorldApplier.Result.skipped("no journaled image for this direction");
            }
            BlockImage target = WorldApplier.decodeImage(raw);
            return WorldApplier.applyBlock(world, rec.x(), rec.y(), rec.z(), target);
        }
        if (item.category() == Category.CONTAINER) {
            org.bukkit.block.BlockState state = world.getBlockAt(rec.x(), rec.y(), rec.z())
                    .getState();
            if (state instanceof org.bukkit.block.Container container) {
                byte[] raw = item.rollback() ? rec.before() : rec.after();
                if (raw == null) {
                    return WorldApplier.Result.skipped("no journaled image for this direction");
                }
                byte[] current = WorldApplier.encodeInventory(container.getInventory());
                WorldApplier.restoreInventory(container.getInventory(), raw);
                container.update(true, false);
                return new WorldApplier.Result(true, current, raw, "");
            }
            return WorldApplier.Result.skipped("container gone");
        }
        if (item.category() == Category.INVENTORY) {
            // The inventory owner is the actor of the ORIGINAL event, never the player
            // who typed /chronicle undo. Falling back to the requesting administrator
            // would overwrite the admin's own inventory with someone else's items.
            String owner = item.event() != null ? item.event().actorName() : null;
            if (owner == null && eventResolver != null && rec != null) {
                EventRow original = eventResolver.apply(rec.eventId());
                if (original != null) {
                    owner = original.actorName();
                }
            }
            if (owner == null || owner.isBlank()) {
                return WorldApplier.Result.skipped("inventory owner unknown");
            }
            Player player = Bukkit.getPlayerExact(owner);
            if (player == null) {
                return WorldApplier.Result.skipped("player offline");
            }
            byte[] raw = item.rollback() ? rec.before() : rec.after();
            if (raw == null) {
                return WorldApplier.Result.skipped("no journaled image for this direction");
            }
            byte[] current = WorldApplier.encodeInventory(player.getInventory());
            WorldApplier.restoreInventory(player.getInventory(), raw);
            return new WorldApplier.Result(true, current, raw, "");
        }
        return WorldApplier.Result.skipped("category not reversible from the journal");
    }

    private java.util.function.Function<Long, EventRow> eventResolver;

    /**
     * Resolves the original event behind a journal record, so an undo can identify the
     * true owner of an inventory change instead of assuming it was the requester.
     */
    public void setEventResolver(java.util.function.Function<Long, EventRow> resolver) {
        this.eventResolver = resolver;
    }

    /**
     * Refuses to write a block entity whose contents for the requested direction were never
     * captured.
     *
     * <p>FAWE hands Chronicle vanilla NBT for tile state and there is no public Bukkit API
     * to write it back, so a FAWE record can carry the block type and block data but not the
     * container inventory, sign text or spawner settings. Applying such a record would
     * place an <em>empty</em> container over the original contents and report success. That
     * is silent data loss, so the change is refused and counted as a conflict instead.</p>
     *
     * <p>The check is direction-aware. Rolling back needs the <em>before</em> contents;
     * restoring needs the <em>after</em> contents. A FAWE edit that merely removed a chest
     * is still fully rollbackable, because the target image is plain stone.</p>
     */
    private WorldApplier.Result refuseUncapturedTile(EventRow row, boolean rollback,
                                                     BlockImage target) {
        if (target == null || target.tile() != null
                || !dev.chronicle.serialize.TileIndex.isTile(target.material())) {
            return null;
        }
        java.util.Map<String, Object> data = row.data();
        if (data == null) {
            return null;
        }
        String key = rollback ? "tileBeforeUnknown" : "tileAfterUnknown";
        if (!Boolean.TRUE.equals(data.get(key))) {
            return null;
        }
        return WorldApplier.Result.conflict("original block entity contents were not captured"
                + " (FAWE edit); refusing to write an empty " + target.materialKey());
    }

    private WorldApplier.Result applyEvent(World world, WorkItem item) {
        EventRow row = item.event();
        switch (item.category()) {
            case BLOCK -> {
                BlockImage target = WorldApplier.targetImage(row, item.rollback());
                WorldApplier.Result refusal = refuseUncapturedTile(row, item.rollback(), target);
                if (refusal != null) {
                    return refusal;
                }
                return WorldApplier.applyBlock(world, row.x(), row.y(), row.z(), target);
            }
            case CONTAINER -> {
                return WorldApplier.applyContainer(world, row.x(), row.y(), row.z(), row,
                        item.rollback());
            }
            case INVENTORY -> {
                Player player = Bukkit.getPlayerExact(row.actorName());
                return WorldApplier.applyPlayerInventory(player, row, item.rollback());
            }
            case ENTITY -> {
                return WorldApplier.applyEntity(world, row, item.rollback());
            }
            default -> {
                return WorldApplier.Result.skipped("category is not reversible");
            }
        }
    }

    private int worldId(World world) {
        return worldIdCache.computeIfAbsent(world.getName(),
                n -> engineWorldId.apply(world));
    }

    private final java.util.Map<String, Integer> worldIdCache = new java.util.HashMap<>();
    private java.util.function.Function<World, Integer> engineWorldId = w -> -1;

    public void setWorldIdResolver(java.util.function.Function<World, Integer> resolver) {
        this.engineWorldId = resolver;
    }

    private void flushJournal(boolean force) {
        if (journalBuffer.isEmpty()) {
            return;
        }
        if (!force && journalBuffer.size() < 256) {
            return;
        }
        List<OperationJournal.AppliedMark> batch = new ArrayList<>(journalBuffer);
        journalBuffer.clear();
        List<Long> sourceMarks = new ArrayList<>(resumeSourceMarks);
        resumeSourceMarks.clear();
        long op = operationId;
        long sourceOp = resumeSourceOp;
        dbExecutor.execute(() -> {
            try {
                journal.markApplied(op, batch);
                if (sourceOp > 0 && !sourceMarks.isEmpty()) {
                    List<OperationJournal.AppliedMark> marks = new ArrayList<>(sourceMarks.size());
                    for (Long id : sourceMarks) {
                        marks.add(new OperationJournal.AppliedMark(id, null, null, false));
                    }
                    journal.markApplied(sourceOp, marks);
                }
            } catch (Throwable t) {
                plugin.getLogger().severe("journal flush failed: " + t);
            }
        });
        if (!pendingRevertIds.isEmpty()) {
            List<Long> ids = new ArrayList<>(pendingRevertIds);
            pendingRevertIds.clear();
            dbExecutor.execute(() -> {
                try {
                    revertMarker.accept(ids, kind != RecoveryPlan.Kind.RESTORE);
                } catch (Throwable t) {
                    plugin.getLogger().warning("revert marker update failed: " + t);
                }
            });
        }
    }

    private java.util.function.BiConsumer<List<Long>, Boolean> revertMarker =
            (ids, reverted) -> { };

    public void setRevertMarker(java.util.function.BiConsumer<List<Long>, Boolean> marker) {
        this.revertMarker = marker;
    }

    /** Names the operation whose remainder this task is applying. */
    public void setResumeSource(long operationId) {
        this.resumeSourceOp = operationId;
    }

    private void finish(String state) {
        if (finished) {
            return;
        }
        finished = true;
        flushJournal(true);
        if (scheduled) {
            cancel();
        }
        int a = applied;
        int s = skipped + planSkipped;
        int c = conflicts + planConflicts;
        // An operation that owned nothing and applied nothing did not succeed. Reporting
        // COMPLETED here is what made two concurrent rollbacks look like two clean
        // successes while every block had been applied twice.
        String effectiveState = state;
        if (unavailable > 0 && a == 0 && OperationJournal.STATE_COMPLETED.equals(state)) {
            effectiveState = OperationJournal.STATE_ABORTED;
        }
        String summary = kind.name().toLowerCase(java.util.Locale.ROOT)
                + " applied=" + a + " skipped=" + s + " conflicts=" + c
                + " unavailable=" + unavailable
                + (planSkipped > 0 ? " (" + planSkipped + " excluded at plan time)" : "")
                + (unavailable > 0 ? " (" + unavailable + " record(s) owned by operation "
                        + blockingOp + ")" : "");
        final String terminalState = effectiveState;
        dbExecutor.execute(() -> {
            try {
                journal.finish(operationId, terminalState, a, s, c, unavailable, summary);
            } finally {
                // Release in a finally: a claim that outlives its operation would make the
                // record permanently unrollbackable. Startup purges whatever a crash left.
                try {
                    claimReleaser.run();
                } catch (Throwable t) {
                    plugin.getLogger().warning("could not release record claims for operation "
                            + operationId + ": " + t);
                }
                if (onComplete != null) {
                    onComplete.run();
                }
            }
        });
        if (requester != null) {
            requester.sendMessage(messages.prefixed("recovery.complete",
                    a, s, c, operationId, terminalState.toLowerCase(java.util.Locale.ROOT)));
            if (unavailable > 0) {
                requester.sendMessage(messages.prefixed("recovery.unavailable",
                        unavailable, blockingOp));
            }
        }
    }
}
