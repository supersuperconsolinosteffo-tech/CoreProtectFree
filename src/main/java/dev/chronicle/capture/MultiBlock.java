package dev.chronicle.capture;

import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.block.data.Bisected;
import org.bukkit.block.data.type.Bed;
import org.bukkit.block.data.type.Door;

/**
 * Multi-block relationship helpers.
 *
 * <p>Vanilla destroys the partner half of a bed, door or tall plant without firing a second
 * {@code BlockBreakEvent}. Without explicitly recording the partner, a rollback would
 * restore only half of the structure. This helper finds the partner so capture can record
 * both halves.</p>
 */
public final class MultiBlock {

    private MultiBlock() {
    }

    /** Returns the other half of a two-block structure, or null when there is none. */
    public static Block partner(Block block) {
        if (block == null) {
            return null;
        }
        org.bukkit.block.data.BlockData data = block.getBlockData();
        if (data instanceof Bed bed) {
            BlockFace facing = bed.getFacing();
            return block.getRelative(bed.getPart() == Bed.Part.HEAD
                    ? facing.getOppositeFace() : facing);
        }
        if (data instanceof Door door) {
            return block.getRelative(door.getHalf() == Bisected.Half.TOP
                    ? BlockFace.DOWN : BlockFace.UP);
        }
        if (data instanceof Bisected bisected && isTallPlant(block)) {
            return block.getRelative(bisected.getHalf() == Bisected.Half.TOP
                    ? BlockFace.DOWN : BlockFace.UP);
        }
        return null;
    }

    private static boolean isTallPlant(Block block) {
        return switch (block.getType()) {
            case SUNFLOWER, LILAC, ROSE_BUSH, PEONY, TALL_GRASS, LARGE_FERN,
                 PITCHER_PLANT, SMALL_DRIPLEAF -> true;
            default -> false;
        };
    }

    /** True when the block is one half of a structure that vanilla removes together. */
    public static boolean isMultiBlock(Block block) {
        org.bukkit.block.data.BlockData data = block.getBlockData();
        return data instanceof Bed || data instanceof Door
                || (data instanceof Bisected && isTallPlant(block));
    }
}
