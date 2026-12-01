package dev.chronicle.capture;

import dev.chronicle.config.ChronicleConfig;
import dev.chronicle.model.Action;
import dev.chronicle.model.Category;
import dev.chronicle.model.LogEvent;
import dev.chronicle.serialize.BlockImage;
import dev.chronicle.serialize.ItemCodec;
import dev.chronicle.storage.LoggingPipeline;
import java.util.concurrent.atomic.AtomicLong;
import java.util.logging.Logger;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.Sign;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

/**
 * The single funnel every capture listener uses.
 *
 * <p>Centralising filtering, enrichment and submission here keeps the listeners thin and
 * guarantees that every record carries the same identity, ordering and privacy treatment.
 * All methods are called on the server thread and perform no database or disk I/O.</p>
 */
public final class Recorder {

    private final Logger log;
    private final LoggingPipeline pipeline;
    private final Attribution attribution;
    private final String serverId;
    private volatile ChronicleConfig config;

    private final AtomicLong[] categoryCounts = new AtomicLong[Category.values().length];
    private final AtomicLong filtered = new AtomicLong();

    /**
     * Immutable per-world identity, resolved once per world instead of per event.
     *
     * <p>JFR showed {@code Recorder.base} at 4.8% of Chronicle-attributed allocation,
     * dominated by {@code world.getUID().toString()} (a fresh 36-char String) and
     * {@code getEnvironment().name()} on <em>every</em> captured event. A world's name,
     * UUID and environment do not change while it is loaded.</p>
     *
     * <p>Keyed by UUID rather than by the World instance so a reload that hands out a
     * new World object for the same world does not leak entries. Bounded by the number
     * of worlds on the server.</p>
     */
    private record WorldIdentity(String name, String uuid, String dimension) {
    }

    private final java.util.Map<java.util.UUID, WorldIdentity> worldIdentity =
            new java.util.concurrent.ConcurrentHashMap<>();

    public Recorder(Logger log, LoggingPipeline pipeline, Attribution attribution,
                    String serverId, ChronicleConfig config) {
        this.log = log;
        this.pipeline = pipeline;
        this.attribution = attribution;
        this.serverId = serverId;
        this.config = config;
        for (int i = 0; i < categoryCounts.length; i++) {
            categoryCounts[i] = new AtomicLong();
        }
    }

    /**
     * Registers the server thread with the allocation meter. Called once from the
     * plugin's enable path so capture allocation can be measured exactly.
     */
    public void registerCaptureThread() {
        dev.chronicle.metrics.AllocationMeter.register(
                dev.chronicle.metrics.AllocationMeter.Role.CAPTURE);
    }

    public void updateConfig(ChronicleConfig config) {
        this.config = config;
    }

    public ChronicleConfig config() {
        return config;
    }

    public Attribution attribution() {
        return attribution;
    }

    public String serverId() {
        return serverId;
    }

    public long categoryCount(Category category) {
        return categoryCounts[category.id].get();
    }

    public long filteredCount() {
        return filtered.get();
    }

    public boolean categoryEnabled(Category category, String world) {
        ChronicleConfig c = config;
        if (!c.worldEnabled(world)) {
            return false;
        }
        return switch (category) {
            case BLOCK -> c.logBlocks;
            case CONTAINER -> c.logContainers;
            case INVENTORY -> c.logInventories;
            case ITEM -> c.logItems;
            case ENTITY -> c.logEntities;
            case CHAT -> c.logChat;
            case COMMAND -> c.logCommands;
            case SIGN -> c.logSigns;
            case SESSION -> c.logSessions;
            case USERNAME -> c.logUsernames;
            case INTERACTION -> c.logInteractions;
            case CUSTOM -> true;
        };
    }

    /**
     * An immutable world identity, safe to hold and read on any thread.
     *
     * <p>Async integrations (FastAsyncWorldEdit runs its chunk processors on worker
     * threads) must never call into Bukkit world state. They resolve a {@code WorldRef}
     * once, on the thread that started the edit, and pass it back with every record.</p>
     */
    public record WorldRef(String name, String uuid, String dimension) {

        public static final WorldRef UNKNOWN = new WorldRef("", "", "");
    }

    /**
     * Resolves and caches a world's identity. Call from a thread that may touch Bukkit.
     *
     * <p>Returns {@link WorldRef#UNKNOWN} for a null world so an integration can keep
     * recording coordinates rather than dropping the record.</p>
     */
    public WorldRef worldRef(World world) {
        if (world == null) {
            return WorldRef.UNKNOWN;
        }
        WorldIdentity id = worldIdentity.get(world.getUID());
        if (id == null) {
            id = new WorldIdentity(world.getName(), world.getUID().toString(),
                    world.getEnvironment().name());
            worldIdentity.put(world.getUID(), id);
        }
        return new WorldRef(id.name(), id.uuid(), id.dimension());
    }

    private LogEvent base(Category category, Action action, ActorRef actor, World world,
                          int x, int y, int z) {
        return base(category, action, actor, worldRef(world), x, y, z);
    }

    private LogEvent base(Category category, Action action, ActorRef actor, WorldRef ref,
                          int x, int y, int z) {
        LogEvent e = new LogEvent(category, action);
        e.time = System.currentTimeMillis();
        e.seq = pipeline.nextSequence();
        e.server = serverId;
        e.worldName = ref.name();
        e.worldUuid = ref.uuid();
        e.dimension = ref.dimension();
        e.x = x;
        e.y = y;
        e.z = z;
        e.actor(actor.kind(), actor.name(), actor.uuid());
        return e;
    }

    private void submit(LogEvent e) {
        categoryCounts[e.category.id].incrementAndGet();
        pipeline.submit(e);
    }

    private boolean materialAllowed(Material before, Material after) {
        ChronicleConfig c = config;
        if (before != null && (c.blockBlacklisted(before) || !c.materialEnabled(before))) {
            return false;
        }
        if (after != null && (c.blockBlacklisted(after) || !c.materialEnabled(after))) {
            return false;
        }
        return true;
    }

    // ------------------------------------------------------------------ blocks

    public void blockChange(ActorRef actor, World world, int x, int y, int z,
                            BlockImage before, BlockImage after, Action action, String cause) {
        blockChange(actor, world, x, y, z, before, after, action, cause, null);
    }

    /**
     * Block change with extra payload entries. Used by integrations that need to group
     * records, for example all blocks written by one WorldEdit edit session.
     */
    public void blockChange(ActorRef actor, World world, int x, int y, int z,
                            BlockImage before, BlockImage after, Action action, String cause,
                            java.util.Map<String, Object> extra) {
        if (!categoryEnabled(Category.BLOCK, world.getName())) {
            filtered.incrementAndGet();
            return;
        }
        if (!materialAllowed(before.material(), after.material())) {
            filtered.incrementAndGet();
            return;
        }
        if (actor.isPlayer() && !config.playerEnabled(actor.name())) {
            filtered.incrementAndGet();
            return;
        }
        LogEvent e = base(Category.BLOCK, action, actor, world, x, y, z);
        e.materials(before.materialKey(), after.materialKey());
        e.cause(cause);
        // A block-data string that is exactly the material's default state adds no
        // information: WorldApplier.targetImage already rebuilds it from the material
        // id when the payload omits it. Dropping only provably-default strings keeps
        // every non-default state (orientation, open, lit, waterlogged, ...) verbatim.
        // Measured: WorldEdit payloads were 131 B, mostly "minecraft:air" and
        // "minecraft:<material>" repeated per row.
        if (!dev.chronicle.serialize.MaterialCache.isDefaultData(before.material(), before.data())) {
            e.put("bdBefore", before.data());
        }
        if (!dev.chronicle.serialize.MaterialCache.isDefaultData(after.material(), after.data())) {
            e.put("bdAfter", after.data());
        }
        if (before.tile() != null) {
            e.put("tileBefore", before.tile());
        }
        if (after.tile() != null) {
            e.put("tileAfter", after.tile());
        }
        if (extra != null) {
            for (var entry : extra.entrySet()) {
                e.put(entry.getKey(), entry.getValue());
            }
        }
        submit(e);
    }

    /**
     * Block change against a pre-resolved world identity. Thread-safe.
     *
     * <p>This is the entry point for integrations whose capture runs off the main thread.
     * It performs no Bukkit world access: the caller supplies the {@link WorldRef} it
     * resolved when the operation began, and the images are plain values. Everything it
     * touches afterwards is the immutable config snapshot, the material cache and the
     * logging pipeline, all of which are already used concurrently.</p>
     */
    public void blockChange(ActorRef actor, WorldRef world, int x, int y, int z,
                            BlockImage before, BlockImage after, Action action, String cause,
                            java.util.Map<String, Object> extra) {
        if (!categoryEnabled(Category.BLOCK, world.name())) {
            filtered.incrementAndGet();
            return;
        }
        if (!materialAllowed(before.material(), after.material())) {
            filtered.incrementAndGet();
            return;
        }
        if (actor.isPlayer() && !config.playerEnabled(actor.name())) {
            filtered.incrementAndGet();
            return;
        }
        LogEvent e = base(Category.BLOCK, action, actor, world, x, y, z);
        e.materials(before.materialKey(), after.materialKey());
        e.cause(cause);
        if (!dev.chronicle.serialize.MaterialCache.isDefaultData(before.material(), before.data())) {
            e.put("bdBefore", before.data());
        }
        if (!dev.chronicle.serialize.MaterialCache.isDefaultData(after.material(), after.data())) {
            e.put("bdAfter", after.data());
        }
        if (before.tile() != null) {
            e.put("tileBefore", before.tile());
        }
        if (after.tile() != null) {
            e.put("tileAfter", after.tile());
        }
        if (extra != null) {
            for (var entry : extra.entrySet()) {
                e.put(entry.getKey(), entry.getValue());
            }
        }
        submit(e);
    }

    public void blockChange(ActorRef actor, Block block, BlockImage before, BlockImage after,
                            Action action, String cause) {
        blockChange(actor, block.getWorld(), block.getX(), block.getY(), block.getZ(),
                before, after, action, cause);
    }

    // ------------------------------------------------------------------ containers

    public void container(ActorRef actor, Location holder, Action action, ItemStack item,
                          int slot, String holderType, Location peer, String cause) {
        if (holder == null || holder.getWorld() == null) {
            return;
        }
        if (!categoryEnabled(Category.CONTAINER, holder.getWorld().getName())) {
            filtered.incrementAndGet();
            return;
        }
        if (item == null || item.getType().isAir()) {
            return;
        }
        if (actor.isPlayer() && !config.playerEnabled(actor.name())) {
            filtered.incrementAndGet();
            return;
        }
        LogEvent e = base(Category.CONTAINER, action, actor, holder.getWorld(),
                holder.getBlockX(), holder.getBlockY(), holder.getBlockZ());
        e.materials("", item.getType().getKey().toString());
        e.amount = action == Action.ADD ? item.getAmount() : -item.getAmount();
        e.slot = slot;
        e.cause(cause);
        e.put("item", ItemCodec.encode(item));
        e.put("holder", holderType);
        if (peer != null && peer.getWorld() != null) {
            e.put("peerWorld", peer.getWorld().getName());
            e.put("peerX", peer.getBlockX());
            e.put("peerY", peer.getBlockY());
            e.put("peerZ", peer.getBlockZ());
        }
        submit(e);
    }

    // ------------------------------------------------------------------ inventories

    public void inventory(ActorRef actor, Location loc, Action action, ItemStack item,
                          int slot, String inventoryType, String cause) {
        if (loc == null || loc.getWorld() == null) {
            return;
        }
        if (!categoryEnabled(Category.INVENTORY, loc.getWorld().getName())) {
            filtered.incrementAndGet();
            return;
        }
        if (item == null || item.getType().isAir()) {
            return;
        }
        if (actor.isPlayer() && !config.playerEnabled(actor.name())) {
            filtered.incrementAndGet();
            return;
        }
        LogEvent e = base(Category.INVENTORY, action, actor, loc.getWorld(),
                loc.getBlockX(), loc.getBlockY(), loc.getBlockZ());
        e.materials("", item.getType().getKey().toString());
        e.amount = action == Action.ADD ? item.getAmount() : -item.getAmount();
        e.slot = slot;
        e.cause(cause);
        e.put("item", ItemCodec.encode(item));
        e.put("inv", inventoryType);
        submit(e);
    }

    // ------------------------------------------------------------------ loose items

    public void item(ActorRef actor, Location loc, Action action, ItemStack item, String cause) {
        if (loc == null || loc.getWorld() == null) {
            return;
        }
        if (!categoryEnabled(Category.ITEM, loc.getWorld().getName())) {
            filtered.incrementAndGet();
            return;
        }
        if (item == null || item.getType().isAir()) {
            return;
        }
        LogEvent e = base(Category.ITEM, action, actor, loc.getWorld(),
                loc.getBlockX(), loc.getBlockY(), loc.getBlockZ());
        e.materials("", item.getType().getKey().toString());
        e.amount = action == Action.ADD ? item.getAmount() : -item.getAmount();
        e.cause(cause);
        e.put("item", ItemCodec.encode(item));
        submit(e);
    }

    // ------------------------------------------------------------------ entities

    public void entity(ActorRef actor, Entity entity, Action action, String cause,
                       byte[] snapshot) {
        if (entity == null || entity.getWorld() == null) {
            return;
        }
        if (!categoryEnabled(Category.ENTITY, entity.getWorld().getName())) {
            filtered.incrementAndGet();
            return;
        }
        if (action == Action.SPAWN && !config.logEntitySpawns) {
            filtered.incrementAndGet();
            return;
        }
        Location loc = entity.getLocation();
        LogEvent e = base(Category.ENTITY, action, actor, entity.getWorld(),
                loc.getBlockX(), loc.getBlockY(), loc.getBlockZ());
        e.materials("", entity.getType().getKey().toString());
        e.cause(cause);
        e.put("entityUuid", entity.getUniqueId().toString());
        e.put("entityType", entity.getType().name());
        e.put("ex", loc.getX());
        e.put("ey", loc.getY());
        e.put("ez", loc.getZ());
        e.put("yaw", (double) loc.getYaw());
        e.put("pitch", (double) loc.getPitch());
        if (snapshot != null) {
            e.put("entityData", snapshot);
        }
        submit(e);
    }

    // ------------------------------------------------------------------ text

    public void text(ActorRef actor, Location loc, Category category, String message,
                     String cause) {
        if (loc == null || loc.getWorld() == null) {
            return;
        }
        if (!categoryEnabled(category, loc.getWorld().getName())) {
            filtered.incrementAndGet();
            return;
        }
        String redacted = redact(message);
        LogEvent e = base(category, category == Category.USERNAME ? Action.RENAME : Action.MESSAGE,
                actor, loc.getWorld(), loc.getBlockX(), loc.getBlockY(), loc.getBlockZ());
        e.message = redacted;
        e.cause(cause);
        submit(e);
    }

    private String redact(String message) {
        if (message == null) {
            return null;
        }
        String out = message;
        for (String pattern : config.redactPatterns) {
            try {
                out = out.replaceAll(pattern, "[redacted]");
            } catch (RuntimeException e) {
                log.warning("invalid privacy.redact-patterns entry: " + pattern);
            }
        }
        return out;
    }

    public void sign(ActorRef actor, Block block, Sign sign, String cause) {
        if (!categoryEnabled(Category.SIGN, block.getWorld().getName())) {
            filtered.incrementAndGet();
            return;
        }
        LogEvent e = base(Category.SIGN, Action.EDIT, actor, block.getWorld(),
                block.getX(), block.getY(), block.getZ());
        e.materials("", block.getType().getKey().toString());
        e.cause(cause);
        StringBuilder text = new StringBuilder();
        for (org.bukkit.block.sign.Side side : org.bukkit.block.sign.Side.values()) {
            org.bukkit.block.sign.SignSide ss = sign.getSide(side);
            e.put("glow_" + side.name(), ss.isGlowingText());
            for (int i = 0; i < ss.lines().size(); i++) {
                String line = net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer
                        .plainText().serialize(ss.line(i));
                e.put("line_" + side.name() + "_" + i, line);
                if (i > 0) {
                    text.append('\n');
                }
                text.append(line);
            }
            text.append('\n');
        }
        e.put("color", sign.getColor().name());
        e.put("waxed", sign.isWaxed());
        e.put("tile", dev.chronicle.serialize.TileCodec.capture(sign));
        e.message = text.toString().trim();
        submit(e);
    }

    // ------------------------------------------------------------------ sessions

    public void session(Player player, Action action) {
        Location loc = player.getLocation();
        if (!categoryEnabled(Category.SESSION, loc.getWorld().getName())) {
            filtered.incrementAndGet();
            return;
        }
        LogEvent e = base(Category.SESSION, action,
                ActorRef.player(player.getName(), player.getUniqueId().toString()),
                loc.getWorld(), loc.getBlockX(), loc.getBlockY(), loc.getBlockZ());
        e.cause(action == Action.LOGIN ? "join" : "quit");
        submit(e);
    }

    public void usernameChange(Player player, String oldName) {
        Location loc = player.getLocation();
        if (!categoryEnabled(Category.USERNAME, loc.getWorld().getName())) {
            return;
        }
        LogEvent e = base(Category.USERNAME, Action.RENAME,
                ActorRef.player(player.getName(), player.getUniqueId().toString()),
                loc.getWorld(), loc.getBlockX(), loc.getBlockY(), loc.getBlockZ());
        e.message = oldName + " -> " + player.getName();
        e.put("oldName", oldName);
        e.put("newName", player.getName());
        e.cause("username");
        submit(e);
    }

    public void interaction(ActorRef actor, Location loc, String target, String cause) {
        if (loc == null || loc.getWorld() == null) {
            return;
        }
        if (!categoryEnabled(Category.INTERACTION, loc.getWorld().getName())) {
            filtered.incrementAndGet();
            return;
        }
        LogEvent e = base(Category.INTERACTION, Action.INTERACT, actor, loc.getWorld(),
                loc.getBlockX(), loc.getBlockY(), loc.getBlockZ());
        e.materials("", target);
        e.cause(cause);
        submit(e);
    }

    /** Public API entry point for third-party plugins. */
    public void custom(String pluginName, String type, Location loc, String actorName,
                       String message, byte[] data) {
        if (loc == null || loc.getWorld() == null) {
            return;
        }
        LogEvent e = base(Category.CUSTOM, Action.CUSTOM, ActorRef.plugin(pluginName),
                loc.getWorld(), loc.getBlockX(), loc.getBlockY(), loc.getBlockZ());
        e.materials("", type);
        e.message = message;
        e.cause(type);
        if (data != null) {
            e.put("data", data);
        }
        e.put("source", pluginName);
        e.put("customType", type);
        e.put("actorLabel", actorName == null ? pluginName : actorName);
        submit(e);
    }
}
