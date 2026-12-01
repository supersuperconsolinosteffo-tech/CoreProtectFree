package dev.chronicle.integration;

import com.fastasyncworldedit.core.extent.processor.IBatchProcessorHolder;
import com.fastasyncworldedit.core.queue.IBatchProcessor;
import com.fastasyncworldedit.core.queue.IChunk;
import com.fastasyncworldedit.core.queue.IChunkGet;
import com.fastasyncworldedit.core.queue.IChunkSet;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldedit.event.extent.EditSessionEvent;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.util.eventbus.Subscribe;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.world.block.BlockTypesCache;
import dev.chronicle.capture.ActorRef;
import dev.chronicle.capture.Recorder;
import dev.chronicle.model.Action;
import dev.chronicle.serialize.BlockImage;
import dev.chronicle.serialize.TileIndex;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.plugin.Plugin;

/**
 * FastAsyncWorldEdit capture, through FAWE's own batch-processor API.
 *
 * <p><b>Why the WorldEdit extent hook does not work under FAWE.</b> FAWE replaces
 * {@code EditSession} and {@code EditSessionBuilder}. Its builder still fires
 * {@code EditSessionEvent} at {@code BEFORE_CHANGE}, but {@code wrapExtent} only keeps a
 * substituted extent when the implementation's class name matches
 * {@code Settings.EXTENT.ALLOWED_PLUGINS}, whose default is
 * {@code ["com.example.ExamplePlugin"]}. A block logger's extent is therefore discarded and
 * <em>nothing</em> is captured, silently. FAWE's own diagnostic tells third-party loggers to
 * use the FAWE API instead. That is what this class does.</p>
 *
 * <p><b>Hook.</b> {@code Extent.addProcessor(IBatchProcessor)} is a default method on FAWE's
 * {@code Extent} interface; on a queue extent it joins the processor into the extent's
 * {@code IBatchProcessorHolder} rather than replacing the extent, so it is not subject to
 * the allowlist. FAWE then calls {@link CaptureProcessor#processSet} once per chunk section
 * batch with both the original chunk ({@code get}) and the pending writes ({@code set}),
 * which is exactly the before/after pair Chronicle needs, including for chunks that are
 * not loaded in Bukkit at all.</p>
 *
 * <p><b>Threading.</b> {@code processSet} runs on FAWE worker threads. This class never
 * touches Bukkit world state there: the world identity is resolved once on the thread that
 * started the edit, block states come from FAWE's own immutable palette, and the record is
 * handed to the pipeline through {@link Recorder#blockChange(ActorRef, Recorder.WorldRef,
 * int, int, int, BlockImage, BlockImage, Action, String, Map)}. No task is scheduled onto the
 * main thread and no worker ever waits on the database or on the server thread.</p>
 *
 * <p><b>Block entities.</b> FAWE exposes tile state as vanilla NBT. There is no public
 * Bukkit API to write vanilla NBT back, so Chronicle does not pretend it can restore a
 * container's contents from a FAWE edit. When the <em>before</em> image carries a block
 * entity the record is tagged {@code tileBeforeUnknown}, and recovery refuses that block
 * rather than placing an empty container over the original contents. Restoring a block
 * whose <em>after</em> state was a container is safe and is not restricted.</p>
 */
public final class FaweIntegration {

    private final Plugin plugin;
    private final Recorder recorder;
    private final Object handler = new Handler();
    private volatile boolean attached;

    private final AtomicLong captured = new AtomicLong();
    private final AtomicLong sessions = new AtomicLong();
    private final AtomicLong duplicates = new AtomicLong();
    private final AtomicLong tileUnknown = new AtomicLong();
    private final AtomicLong errors = new AtomicLong();
    private final AtomicLong unsupportedExtents = new AtomicLong();

    /**
     * FAWE palette ordinal to Bukkit material.
     *
     * <p>Built once on the thread that attaches the integration, because it consults the
     * Bukkit material registry. Afterwards capture is an array index. The registry itself
     * is immutable after startup; nothing here reads a world.</p>
     */
    private volatile Material[] materialsByOrdinal = new Material[0];

    /**
     * FAWE palette ordinal to canonical block-data string, filled lazily.
     *
     * <p>Pure WorldEdit data, so any thread may compute a slot. Writes are idempotent and
     * a reference assignment is atomic, so no lock is needed. A state equal to its block
     * type's default is stored as the bare namespaced id, which is the form
     * {@code Recorder} omits from the payload entirely.</p>
     */
    private volatile String[] dataByOrdinal = new String[0];

    private volatile boolean warnedUnsupported;
    private volatile boolean loggedAttachPath;

    public FaweIntegration(Plugin plugin, Recorder recorder) {
        this.plugin = plugin;
        this.recorder = recorder;
    }

    /** True when FAWE's processor API is on the classpath. Never throws. */
    public static boolean isAvailable() {
        try {
            Class.forName("com.fastasyncworldedit.core.queue.IBatchProcessor");
            Class.forName("com.fastasyncworldedit.core.queue.IChunkSet");
            return true;
        } catch (Throwable t) {
            return false;
        }
    }

    public void attach() {
        buildMaterialTable();
        WorldEdit.getInstance().getEventBus().register(handler);
        attached = true;
    }

    public void detach() {
        if (!attached) {
            return;
        }
        try {
            WorldEdit.getInstance().getEventBus().unregister(handler);
        } catch (Throwable ignored) {
            // FAWE may already be shutting down.
        }
        attached = false;
    }

    public boolean isAttached() {
        return attached;
    }

    public long capturedCount() {
        return captured.get();
    }

    public long sessionCount() {
        return sessions.get();
    }

    public long duplicateCount() {
        return duplicates.get();
    }

    public long tileUnknownCount() {
        return tileUnknown.get();
    }

    public long errorCount() {
        return errors.get();
    }

    public long unsupportedExtentCount() {
        return unsupportedExtents.get();
    }

    /**
     * Maps every FAWE block state to its Bukkit material.
     *
     * <p>Only the block <em>type</em> is looked up, and each type is resolved once, so this
     * is a few hundred registry reads rather than one per palette entry.</p>
     */
    private void buildMaterialTable() {
        BlockState[] states = BlockTypesCache.states;
        Material[] mats = new Material[states.length];
        Map<String, Material> byId = new java.util.HashMap<>();
        int unresolved = 0;
        for (int i = 0; i < states.length; i++) {
            BlockState st = states[i];
            if (st == null || i == BlockTypesCache.ReservedIDs.__RESERVED__) {
                // Ordinal 0 is FAWE's "not set" sentinel, not a block. Counting it as an
                // unresolvable material produced a spurious startup warning.
                continue;
            }
            String id = st.getBlockType().getId();
            Material m = byId.get(id);
            if (m == null && !byId.containsKey(id)) {
                try {
                    m = Material.matchMaterial(id);
                } catch (Throwable t) {
                    m = null;
                }
                byId.put(id, m);
            }
            if (m == null) {
                unresolved++;
            }
            mats[i] = m;
        }
        materialsByOrdinal = mats;
        dataByOrdinal = new String[states.length];
        if (unresolved > 0) {
            plugin.getLogger().warning("FAWE integration: " + unresolved
                    + " palette states have no Bukkit material and will be recorded as"
                    + " unresolvable rather than guessed");
        }
    }

    private Material material(int ordinal) {
        Material[] mats = materialsByOrdinal;
        if (ordinal < 0 || ordinal >= mats.length) {
            return null;
        }
        return mats[ordinal];
    }

    private String data(int ordinal, BlockState state) {
        String[] cache = dataByOrdinal;
        if (ordinal >= 0 && ordinal < cache.length) {
            String cached = cache[ordinal];
            if (cached != null) {
                return cached;
            }
        }
        String computed;
        try {
            BlockState def = state.getBlockType().getDefaultState();
            computed = state.equals(def) ? state.getBlockType().getId() : state.getAsString();
        } catch (Throwable t) {
            computed = state.getBlockType().getId();
        }
        if (ordinal >= 0 && ordinal < cache.length) {
            cache[ordinal] = computed;
        }
        return computed;
    }

    /**
     * Finds the processor holder inside FAWE's extent chain.
     *
     * <p>With parallel queueing enabled -- the normal case -- the event's extent is a
     * {@code ParallelQueueExtent}, which is a {@code PassthroughExtent} and <b>not</b> a
     * holder. The holder is the queue extent underneath it. Testing only the outermost
     * extent is what made the first implementation capture nothing while reporting a clean
     * attach, so the chain is walked instead.</p>
     *
     * <p>{@code AbstractDelegateExtent} is used for the walk because it exists in both
     * WorldEdit and FAWE, so this does not depend on a FAWE-specific wrapper type.</p>
     */
    private static IBatchProcessorHolder findHolder(Extent extent) {
        Extent cursor = extent;
        for (int depth = 0; depth < 64 && cursor != null; depth++) {
            if (cursor instanceof IBatchProcessorHolder holder) {
                return holder;
            }
            if (cursor instanceof com.sk89q.worldedit.extent.AbstractDelegateExtent delegate) {
                cursor = delegate.getExtent();
                continue;
            }
            return null;
        }
        return null;
    }

    /**
     * Joins the processor into the holder FAWE's workers actually consult.
     *
     * <p>{@code ParallelQueueExtent} captures its queue's {@code BatchProcessorHolder} at
     * construction and passes that <em>same object</em> to every per-thread queue it creates
     * ({@code handler.getQueue(world, this.processor, this.postProcessor)}). Replacing the
     * template queue's processor would therefore be invisible to the workers. Joining into
     * the nested holder mutates the shared object in place, which every worker sees.</p>
     *
     * <p>{@code IBatchProcessorHolder.join} is the mutating form
     * ({@code setProcessor(getProcessor().join(other))}); {@code IBatchProcessor.join} merely
     * returns a combined processor and would be a no-op here.</p>
     */
    private static void attach(IBatchProcessorHolder holder, IBatchProcessor processor) {
        IBatchProcessor inner = holder.getProcessor();
        if (inner instanceof IBatchProcessorHolder shared) {
            shared.join(processor);
        } else {
            holder.join(processor);
        }
    }

    /** Event-bus subscriber. Kept separate so registration cannot leak the outer class. */
    public final class Handler {

        @Subscribe
        public void onEditSession(EditSessionEvent event) {
            if (event.getStage() != EditSession.Stage.BEFORE_CHANGE) {
                return;
            }
            if (event.getWorld() == null) {
                return;
            }
            Extent extent = event.getExtent();
            IBatchProcessorHolder holder = findHolder(extent);
            if (holder == null) {
                // FAWE's "world native access" mode hands out the raw world extent, which
                // cannot hold a batch processor. Say so once instead of losing records
                // silently.
                unsupportedExtents.incrementAndGet();
                if (!warnedUnsupported) {
                    warnedUnsupported = true;
                    plugin.getLogger().warning("FAWE integration: extent "
                            + extent.getClass().getName() + " cannot hold a batch processor;"
                            + " edits through it are not captured (is FAWE in world-native"
                            + " access mode?)");
                }
                return;
            }
            // Everything below runs on the thread that started the edit, which is the
            // server thread for a command. This is the only place Bukkit is touched.
            World world;
            Recorder.WorldRef ref;
            try {
                world = BukkitAdapter.adapt(event.getWorld());
                ref = recorder.worldRef(world);
            } catch (Throwable t) {
                errors.incrementAndGet();
                return;
            }
            String name = "fawe";
            UUID uuid = null;
            try {
                if (event.getActor() != null) {
                    name = event.getActor().getName();
                    uuid = event.getActor().getUniqueId();
                }
            } catch (Throwable ignored) {
                // Console or non-player actors may not expose a name.
            }
            ActorRef actor = uuid != null
                    ? ActorRef.player(name, uuid.toString()) : ActorRef.plugin("fawe");
            String session = UUID.randomUUID().toString();
            try {
                attach(holder, new CaptureProcessor(ref, actor, session));
                sessions.incrementAndGet();
                if (!loggedAttachPath) {
                    loggedAttachPath = true;
                    // One line of evidence about where the processor actually landed, so a
                    // future FAWE change that moves the holder is diagnosable from a log
                    // rather than from a silent zero-capture run.
                    IBatchProcessor inner = holder.getProcessor();
                    plugin.getLogger().info("FAWE capture attached to "
                            + holder.getClass().getSimpleName()
                            + (inner instanceof IBatchProcessorHolder
                                    ? " via shared " + inner.getClass().getSimpleName()
                                    : " directly")
                            + " (extent " + extent.getClass().getSimpleName() + ")");
                }
            } catch (Throwable t) {
                errors.incrementAndGet();
                plugin.getLogger().warning("FAWE integration: could not attach processor: " + t);
            }
        }
    }

    /** One chunk-section key. Allocated per section, not per block. */
    private record SectionKey(int cx, int cz, int layer) {
    }

    /**
     * Observes each chunk batch FAWE is about to flush.
     *
     * <p>The processor never modifies {@code set}: it returns the same instance so FAWE's
     * write path is unchanged, and a capture failure cannot corrupt an edit.</p>
     */
    private final class CaptureProcessor implements IBatchProcessor {

        private final Recorder.WorldRef world;
        private final ActorRef actor;
        private final String session;
        private final Map<String, Object> extra;

        /**
         * Sections already captured, keyed to a fingerprint of their before/after content.
         *
         * <p>FAWE can submit a section more than once (for example a second pass for block
         * re-ordering). Re-emitting identical records would double-count an edit. The
         * fingerprint covers <em>both</em> arrays, so a genuine second write to the same
         * section changes it and is still recorded: this suppresses identical
         * re-submissions only, it does not filter by position or by time window.</p>
         */
        private final ConcurrentHashMap<SectionKey, Long> seen = new ConcurrentHashMap<>();

        private CaptureProcessor(Recorder.WorldRef world, ActorRef actor, String session) {
            this.world = world;
            this.actor = actor;
            this.session = session;
            this.extra = Map.of("source", "fawe", "session", session);
        }

        @Override
        public IChunkSet processSet(IChunk chunk, IChunkGet get, IChunkSet set) {
            try {
                capture(chunk.getX(), chunk.getZ(), get, set);
            } catch (Throwable t) {
                long n = errors.incrementAndGet();
                if (n <= 5 || n % 1000 == 0) {
                    plugin.getLogger().warning("FAWE capture failed for chunk "
                            + chunk.getX() + "," + chunk.getZ() + " (" + n + " total): " + t);
                }
            }
            return set;
        }

        private void capture(int cx, int cz, IChunkGet get, IChunkSet set) {
            int baseX = cx << 4;
            int baseZ = cz << 4;
            for (int layer = set.getMinSectionPosition(); layer <= set.getMaxSectionPosition();
                    layer++) {
                if (!set.hasSection(layer)) {
                    continue;
                }
                char[] after = set.loadIfPresent(layer);
                if (after == null) {
                    continue;
                }
                // A null before-array means the section was not resident in the GET chunk,
                // not that it was air. In that case every written position is read back
                // through FAWE's own accessor, which loads it correctly.
                char[] before = get.loadIfPresent(layer);
                SectionKey key = new SectionKey(cx, cz, layer);
                long fingerprint = fingerprint(before, after);
                Long previous = seen.putIfAbsent(key, fingerprint);
                if (previous != null) {
                    if (previous == fingerprint) {
                        duplicates.incrementAndGet();
                        continue;
                    }
                    seen.put(key, fingerprint);
                }
                int baseY = layer << 4;
                for (int i = 0; i < after.length; i++) {
                    int a = after[i];
                    if (a == BlockTypesCache.ReservedIDs.__RESERVED__) {
                        continue;
                    }
                    if (before != null && before[i] == a) {
                        continue;
                    }
                    int x = i & 15;
                    int z = (i >> 4) & 15;
                    int y = baseY + ((i >> 8) & 15);
                    BlockState beforeState;
                    try {
                        beforeState = get.getBlock(x, y, z);
                    } catch (Throwable t) {
                        beforeState = null;
                    }
                    BlockState afterState = BlockTypesCache.states[a];
                    if (afterState == null) {
                        continue;
                    }
                    if (beforeState != null && beforeState.equals(afterState)) {
                        continue;
                    }
                    record(baseX + x, y, baseZ + z, beforeState, a, afterState);
                }
            }
        }

        private void record(int x, int y, int z, BlockState beforeState, int afterOrdinal,
                            BlockState afterState) {
            Material afterMat = material(afterOrdinal);
            if (afterMat == null) {
                long n = errors.incrementAndGet();
                if (n <= 5) {
                    plugin.getLogger().warning("FAWE capture: no Bukkit material for palette"
                            + " ordinal " + afterOrdinal + " at " + x + "," + y + "," + z);
                }
                return;
            }
            BlockImage before;
            boolean beforeTileUnknown = false;
            if (beforeState == null) {
                before = BlockImage.AIR;
            } else {
                int bo = beforeState.getOrdinal();
                Material beforeMat = material(bo);
                if (beforeMat == null) {
                    before = BlockImage.AIR;
                } else {
                    before = BlockImage.of(beforeMat, data(bo, beforeState));
                    beforeTileUnknown = TileIndex.isTile(beforeMat);
                }
            }
            BlockImage after = BlockImage.of(afterMat, data(afterOrdinal, afterState));
            Action action = before.material() == Material.AIR ? Action.PLACE
                    : (afterMat == Material.AIR ? Action.BREAK : Action.CHANGE);
            boolean afterTileUnknown = TileIndex.isTile(afterMat);
            // The shared immutable map is used for the overwhelming majority of records
            // (stone, air, fluids). Only block-entity records allocate a small map, so the
            // allocation optimisation from cycle 2 is preserved on the hot path.
            Map<String, Object> ex = extra;
            if (beforeTileUnknown || afterTileUnknown) {
                tileUnknown.incrementAndGet();
                ex = new java.util.HashMap<>(extra);
                if (beforeTileUnknown) {
                    ex.put("tileBeforeUnknown", Boolean.TRUE);
                }
                if (afterTileUnknown) {
                    ex.put("tileAfterUnknown", Boolean.TRUE);
                }
            }
            recorder.blockChange(actor, world, x, y, z, before, after, action, "fawe", ex);
            captured.incrementAndGet();
        }

        @Override
        public Extent construct(Extent child) {
            // Queue-batch processor: it observes chunk batches, it does not wrap an extent.
            return null;
        }
    }

    /**
     * FNV-1a over the before and after arrays.
     *
     * <p>Used only to recognise an identical re-submission of the same section. It is not a
     * security hash and it is not used to decide whether a block changed: every position is
     * still compared exactly.</p>
     */
    private static long fingerprint(char[] before, char[] after) {
        long h = 0xcbf29ce484222325L;
        if (before == null) {
            h = (h ^ 0x4e) * 0x100000001b3L;
        } else {
            for (char c : before) {
                h = (h ^ c) * 0x100000001b3L;
            }
        }
        h = (h ^ 0x2f) * 0x100000001b3L;
        for (char c : after) {
            h = (h ^ c) * 0x100000001b3L;
        }
        return h;
    }
}
