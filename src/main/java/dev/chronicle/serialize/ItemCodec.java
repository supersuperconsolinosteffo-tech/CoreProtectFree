package dev.chronicle.serialize;

import org.bukkit.inventory.ItemStack;

/**
 * Lossless item serialization.
 *
 * <p>Uses Paper's {@code ItemStack#serializeAsBytes()} which round-trips the full modern
 * data-component model (enchantments, custom names, lore, potion effects, custom model
 * data, persistent data containers, bundle and container contents). This is deliberately
 * not a hand rolled NBT approximation: approximations are the usual source of item loss
 * and duplication bugs in logging plugins.</p>
 */
public final class ItemCodec {

    private ItemCodec() {
    }

    /** Returns null for null/empty stacks so callers can distinguish "no item". */
    public static byte[] encode(ItemStack stack) {
        if (stack == null || stack.getType().isAir() || stack.getAmount() <= 0) {
            return null;
        }
        return stack.serializeAsBytes();
    }

    public static ItemStack decode(byte[] data) {
        if (data == null || data.length == 0) {
            return null;
        }
        try {
            return ItemStack.deserializeBytes(data);
        } catch (Throwable t) {
            // A corrupt or foreign blob must never crash a recovery pass.
            throw new IllegalArgumentException("cannot deserialize item snapshot", t);
        }
    }

    /** Defensive copy used before handing a stack to an asynchronous writer. */
    public static ItemStack copy(ItemStack stack) {
        return stack == null ? null : stack.clone();
    }

    public static String describe(ItemStack stack) {
        if (stack == null || stack.getType().isAir()) {
            return "nothing";
        }
        return stack.getAmount() + "x " + stack.getType().getKey();
    }
}
