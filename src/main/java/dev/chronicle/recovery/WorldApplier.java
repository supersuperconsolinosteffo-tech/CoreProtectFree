package dev.chronicle.recovery;

import dev.chronicle.model.Action;
import dev.chronicle.model.PayloadCodec;
import dev.chronicle.query.EventRow;
import dev.chronicle.serialize.BlockImage;
import dev.chronicle.serialize.EntityCodec;
import dev.chronicle.serialize.ItemCodec;
import dev.chronicle.serialize.TileCodec;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.BlockState;
import org.bukkit.block.Container;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

/**
 * Applies recovery changes to the live world.
 *
 * <p><b>Threading contract: every method here must run on the server thread.</b> Database
 * workers never call into this class. Each call returns the observed before image so the
 * journal records what actually happened, not what was intended.</p>
 */
public final class WorldApplier {

    /**
     * Outcome of one applied change, including the images needed to undo it.
     *
     * <p>{@code conflict} distinguishes "this block was deliberately not touched because
     * doing so would destroy data Chronicle cannot reconstruct" from an ordinary skip such
     * as an unloaded world. Both leave the world unchanged, but only the first needs an
     * operator's attention, so it is counted and reported separately.</p>
     */
    public record Result(boolean applied, byte[] before, byte[] after, String detail,
                         boolean conflict) {

        public Result(boolean applied, byte[] before, byte[] after, String detail) {
            this(applied, before, after, detail, false);
        }

        public static Result skipped(String detail) {
            return new Result(false, null, null, detail, false);
        }

        /** Refused on purpose: applying it would lose data that was never captured. */
        public static Result conflict(String detail) {
            return new Result(false, null, null, detail, true);
        }
    }

    private WorldApplier() {
    }

    public static byte[] encodeImage(BlockImage image) {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("material", image.materialKey());
        m.put("data", image.data());
        if (image.tile() != null) {
            m.put("tile", image.tile());
        }
        return PayloadCodec.encode(m);
    }

    public static BlockImage decodeImage(byte[] raw) {
        if (raw == null) {
            return BlockImage.AIR;
        }
        Map<String, Object> m = PayloadCodec.decode(raw);
        String material = PayloadCodec.str(m, "material");
        String data = PayloadCodec.str(m, "data");
        Material mat = material == null ? Material.AIR : Material.matchMaterial(material);
        if (mat == null) {
            mat = Material.AIR;
        }
        return new BlockImage(mat, data == null ? mat.createBlockData().getAsString() : data,
                PayloadCodec.bytes(m, "tile"));
    }

    /** The image a record should be reversed to (rollback) or re-applied to (restore). */
    public static BlockImage targetImage(EventRow row, boolean rollback) {
        Map<String, Object> data = row.data();
        String material = rollback ? row.matBefore() : row.matAfter();
        String blockData = PayloadCodec.str(data, rollback ? "bdBefore" : "bdAfter");
        byte[] tile = PayloadCodec.bytes(data, rollback ? "tileBefore" : "tileAfter");
        Material mat = material == null || material.isEmpty()
                ? Material.AIR : Material.matchMaterial(material);
        if (mat == null) {
            mat = Material.AIR;
        }
        if (blockData == null || blockData.isEmpty()) {
            blockData = mat.createBlockData().getAsString();
        }
        return new BlockImage(mat, blockData, tile);
    }

    public static Result applyBlock(World world, int x, int y, int z, BlockImage target) {
        if (world == null) {
            return Result.skipped("world unloaded");
        }
        if (y < world.getMinHeight() || y >= world.getMaxHeight()) {
            return Result.skipped("y out of world bounds");
        }
        Block block = world.getBlockAt(x, y, z);
        BlockImage before = BlockImage.of(block);
        try {
            org.bukkit.block.data.BlockData data = Bukkit.createBlockData(target.data());
            block.setBlockData(data, false);
            if (target.tile() != null) {
                BlockState state = block.getState();
                TileCodec.apply(state, target.tile());
                state.update(true, false);
            }
        } catch (IllegalArgumentException e) {
            // Malformed or foreign block data: fall back to the bare material so the
            // recovery still makes progress instead of aborting the whole operation.
            block.setType(target.material(), false);
        }
        BlockImage after = BlockImage.of(block);
        return new Result(true, encodeImage(before), encodeImage(after), "");
    }

    public static Result applyContainer(World world, int x, int y, int z, EventRow row,
                                        boolean rollback) {
        if (world == null) {
            return Result.skipped("world unloaded");
        }
        Block block = world.getBlockAt(x, y, z);
        BlockState state = block.getState();
        if (!(state instanceof Container container)) {
            return Result.skipped("target is no longer a container");
        }
        Inventory inv = container.getInventory();
        Map<String, Object> data = row.data();
        byte[] itemBytes = PayloadCodec.bytes(data, "item");
        if (itemBytes == null) {
            return Result.skipped("no item image");
        }
        ItemStack item = ItemCodec.decode(itemBytes);
        int amount = Math.abs(row.amount());
        boolean added = row.action() == Action.ADD;
        // Rollback undoes the recorded direction; restore re-applies it.
        boolean shouldAdd = rollback ? !added : added;
        int slot = row.slot();
        byte[] before = encodeInventory(inv);
        String detail;
        if (shouldAdd) {
            detail = addToSlot(inv, slot, item, amount);
        } else {
            detail = removeFromSlot(inv, slot, item, amount);
        }
        if (detail != null) {
            return new Result(false, before, null, detail);
        }
        container.update(true, false);
        return new Result(true, before, encodeInventory(inv), "");
    }

    public static Result applyPlayerInventory(Player player, EventRow row, boolean rollback) {
        if (player == null || !player.isOnline()) {
            return Result.skipped("player offline");
        }
        Inventory inv = player.getInventory();
        Map<String, Object> data = row.data();
        byte[] itemBytes = PayloadCodec.bytes(data, "item");
        if (itemBytes == null) {
            return Result.skipped("no item image");
        }
        ItemStack item = ItemCodec.decode(itemBytes);
        int amount = Math.abs(row.amount());
        boolean added = row.action() == Action.ADD;
        boolean shouldAdd = rollback ? !added : added;
        byte[] before = encodeInventory(inv);
        String detail = shouldAdd
                ? addToSlot(inv, row.slot(), item, amount)
                : removeFromSlot(inv, row.slot(), item, amount);
        if (detail != null) {
            return new Result(false, before, null, detail);
        }
        return new Result(true, before, encodeInventory(inv), "");
    }

    private static String addToSlot(Inventory inv, int slot, ItemStack item, int amount) {
        if (slot >= 0 && slot < inv.getSize()) {
            ItemStack current = inv.getItem(slot);
            if (current == null || current.getType().isAir()) {
                ItemStack put = item.clone();
                put.setAmount(Math.min(amount, put.getMaxStackSize()));
                inv.setItem(slot, put);
                return null;
            }
            if (current.isSimilar(item)
                    && current.getAmount() + amount <= current.getMaxStackSize()) {
                current.setAmount(current.getAmount() + amount);
                inv.setItem(slot, current);
                return null;
            }
            return "slot " + slot + " occupied by a different stack";
        }
        // No reconstructed slot: fall back to a normal add, reporting the deviation.
        Map<Integer, ItemStack> left = inv.addItem(item.asQuantity(amount));
        return left.isEmpty() ? null : "inventory full";
    }

    private static String removeFromSlot(Inventory inv, int slot, ItemStack item, int amount) {
        if (slot >= 0 && slot < inv.getSize()) {
            ItemStack current = inv.getItem(slot);
            if (current != null && current.isSimilar(item) && current.getAmount() >= amount) {
                int remaining = current.getAmount() - amount;
                inv.setItem(slot, remaining == 0 ? null : current.asQuantity(remaining));
                return null;
            }
            return "slot " + slot + " no longer holds the recorded stack";
        }
        Map<Integer, ItemStack> left = inv.removeItem(item.asQuantity(amount));
        return left.isEmpty() ? null : "recorded items no longer present";
    }

    public static byte[] encodeInventory(Inventory inv) {
        Map<String, Object> m = new LinkedHashMap<>();
        m.put("size", inv.getSize());
        for (int i = 0; i < inv.getSize(); i++) {
            byte[] item = ItemCodec.encode(inv.getItem(i));
            if (item != null) {
                m.put("s" + i, item);
            }
        }
        return PayloadCodec.encode(m);
    }

    public static void restoreInventory(Inventory inv, byte[] image) {
        if (image == null) {
            return;
        }
        Map<String, Object> m = PayloadCodec.decode(image);
        for (int i = 0; i < inv.getSize(); i++) {
            byte[] item = PayloadCodec.bytes(m, "s" + i);
            inv.setItem(i, item == null ? null : ItemCodec.decode(item));
        }
    }

    public static Result applyEntity(World world, EventRow row, boolean rollback) {
        Map<String, Object> data = row.data();
        String uuid = PayloadCodec.str(data, "entityUuid");
        byte[] snapshot = PayloadCodec.bytes(data, "entityData");
        boolean wasKill = row.action() == Action.KILL;
        boolean shouldSpawn = rollback ? wasKill : !wasKill;
        if (shouldSpawn) {
            if (world == null) {
                return Result.skipped("world unloaded");
            }
            EntityType type = EntityCodec.typeOf(snapshot);
            if (type == null || !type.isSpawnable() || !type.isAlive()) {
                return Result.skipped("entity type is not reconstructible");
            }
            double ex = PayloadCodec.num(data, "ex", row.x());
            double ey = PayloadCodec.num(data, "ey", row.y());
            double ez = PayloadCodec.num(data, "ez", row.z());
            Location loc = new Location(world, ex, ey, ez,
                    (float) PayloadCodec.num(data, "yaw", 0),
                    (float) PayloadCodec.num(data, "pitch", 0));
            Entity spawned = world.spawn(loc, type.getEntityClass());
            EntityCodec.apply(spawned, snapshot);
            Map<String, Object> after = new LinkedHashMap<>();
            after.put("entityUuid", spawned.getUniqueId().toString());
            return new Result(true, null, PayloadCodec.encode(after), "respawned");
        }
        if (uuid != null) {
            Entity entity = Bukkit.getEntity(UUID.fromString(uuid));
            if (entity != null && !entity.isDead()) {
                byte[] before = EntityCodec.capture(entity);
                entity.remove();
                return new Result(true, before, null, "removed");
            }
        }
        return Result.skipped("entity no longer present");
    }
}
