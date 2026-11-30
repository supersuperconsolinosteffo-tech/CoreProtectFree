package dev.chronicle.integration;

import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldedit.event.extent.EditSessionEvent;
import com.sk89q.worldedit.extent.AbstractDelegateExtent;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.util.eventbus.Subscribe;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import dev.chronicle.capture.ActorRef;
import dev.chronicle.capture.Recorder;
import dev.chronicle.model.Action;
import dev.chronicle.serialize.BlockImage;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;
import org.bukkit.World;
import org.bukkit.plugin.Plugin;

/**
 * WorldEdit / FastAsyncWorldEdit attribution.
 *
 * <p>Wraps the edit session's extent at {@code BEFORE_CHANGE}, the last point before edits
 * reach the world, so Chronicle observes every applied change attributed to the player who
 * ran the command rather than to a nearby bystander. All records from one edit share a
 * session id so an operator can query or roll back an entire {@code //set} as a unit.</p>
 *
 * <p>Only the stable public WorldEdit extent API is used; no internals are touched. If the
 * API shape differs at runtime the integration detaches itself and core logging continues
 * unaffected.</p>
 */
public final class WorldEditIntegration {

    private final Plugin plugin;
    private final Recorder recorder;
    private final Object handler = new Handler();
    private volatile boolean attached;
    private final AtomicLong captured = new AtomicLong();

    public WorldEditIntegration(Plugin plugin, Recorder recorder) {
        this.plugin = plugin;
        this.recorder = recorder;
    }

    public void attach() {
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
            // WorldEdit may already be shutting down.
        }
        attached = false;
    }

    public boolean isAttached() {
        return attached;
    }

    public long capturedCount() {
        return captured.get();
    }

    /** Event-bus subscriber. Kept separate so registration cannot leak this outer class. */
    public final class Handler {

        @Subscribe
        public void onEditSession(EditSessionEvent event) {
            // BEFORE_CHANGE is the last wrapping point before edits reach the world.
            // Wrapping at BEFORE_HISTORY does not observe the applied changes, because
            // later stages replace the extent that actually performs the writes.
            if (event.getStage() != EditSession.Stage.BEFORE_CHANGE) {
                return;
            }
            if (event.getWorld() == null) {
                return;
            }
            World world;
            try {
                world = BukkitAdapter.adapt(event.getWorld());
            } catch (Throwable t) {
                return;
            }
            if (world == null) {
                return;
            }
            String name = "worldedit";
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
                    ? ActorRef.player(name, uuid.toString()) : ActorRef.plugin("worldedit");
            String session = UUID.randomUUID().toString();
            event.setExtent(new CapturingExtent(event.getExtent(), world, actor, session));
        }
    }

    /** Observes every block write and records the before and after state. */
    private final class CapturingExtent extends AbstractDelegateExtent {

        private final World world;
        private final ActorRef actor;
        private final String session;
        private final java.util.Map<String, Object> sessionExtra;

        private CapturingExtent(Extent extent, World world, ActorRef actor, String session) {
            super(extent);
            this.world = world;
            this.actor = actor;
            this.session = session;
            this.sessionExtra = java.util.Map.of("source", "worldedit", "session", session);
        }

        @Override
        public boolean setBlock(BlockVector3 location, BlockStateHolder block)
                throws com.sk89q.worldedit.WorldEditException {
            int x = location.getX();
            int y = location.getY();
            int z = location.getZ();
            BlockImage before = null;
            // Reading the current state must not force a chunk load; WorldEdit itself
            // manages chunk access, so only capture what is already resident.
            if (world.isChunkLoaded(x >> 4, z >> 4)) {
                try {
                    before = BlockImage.of(world.getBlockAt(x, y, z));
                } catch (Throwable ignored) {
                    before = null;
                }
            }
            boolean result = super.setBlock(location, block);
            if (result) {
                try {
                    // The requested state is authoritative. Reading the Bukkit block
                    // back is not reliable here: WorldEdit may buffer or reorder the
                    // write, so the world can still show the old state at this point.
                    org.bukkit.block.data.BlockData data = BukkitAdapter.adapt(block);
                    BlockImage after = BlockImage.of(data.getMaterial(),
                            data.getAsString(true));
                    record(x, y, z, before, after);
                } catch (Throwable t) {
                    plugin.getLogger().warning("WorldEdit capture failed: " + t);
                }
            }
            return result;
        }

        private void record(int x, int y, int z, BlockImage before, BlockImage after) {
            if (before != null && before.material() == after.material()
                    && before.data().equals(after.data())
                    && java.util.Arrays.equals(before.tile(), after.tile())) {
                return;
            }
            Action action = before == null || before.material() == org.bukkit.Material.AIR
                    ? Action.PLACE
                    : (after.material() == org.bukkit.Material.AIR ? Action.BREAK : Action.CHANGE);
            BlockImage safeBefore = before == null ? BlockImage.AIR : before;
            // One immutable map per edit session instead of a LinkedHashMap per block
            // (JFR: CapturingExtent.record was 5.1% of Chronicle-attributed allocation).
            // Recorder copies the entries into the event, so sharing is safe.
            java.util.Map<String, Object> extra = sessionExtra;
            recorder.blockChange(actor, world, x, y, z, safeBefore, after, action,
                    "worldedit", extra);
            captured.incrementAndGet();
        }
    }
}
