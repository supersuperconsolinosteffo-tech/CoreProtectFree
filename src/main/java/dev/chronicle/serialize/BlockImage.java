package dev.chronicle.serialize;

import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockState;
import org.bukkit.block.TileState;

/**
 * A complete, restorable snapshot of one block: type, full block data string (orientation,
 * waterlogging, connections, half, facing, power, ...) and any block entity payload.
 */
public record BlockImage(Material material, String data, byte[] tile) {

    public static final BlockImage AIR = new BlockImage(Material.AIR, "minecraft:air", null);

    public static BlockImage of(Block block) {
        if (block == null) {
            return AIR;
        }
        Material type = block.getType();
        String data = block.getBlockData().getAsString();
        byte[] tile = null;
        if (TileIndex.isTile(type)) {
            BlockState state = block.getState();
            if (state instanceof TileState) {
                tile = TileCodec.capture(state);
            }
        }
        return new BlockImage(type, data, tile);
    }

    public static BlockImage of(BlockState state) {
        if (state == null) {
            return AIR;
        }
        byte[] tile = state instanceof TileState ? TileCodec.capture(state) : null;
        return new BlockImage(state.getType(), state.getBlockData().getAsString(), tile);
    }

    public static BlockImage of(Material type, String data) {
        return new BlockImage(type, data, null);
    }

    public String materialKey() {
        return material.getKey().toString();
    }

    public boolean isAir() {
        return material.isAir();
    }
}
