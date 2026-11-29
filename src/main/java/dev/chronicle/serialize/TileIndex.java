package dev.chronicle.serialize;

import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Material;

/**
 * Fast, side-effect-free index of materials that carry a block entity.
 *
 * <p>{@code Block#getState()} allocates a snapshot, which is wasteful on the hot capture
 * path where the overwhelming majority of changes are non-tile blocks (fluids, growth,
 * stone). Whether a material carries a block entity is a static property, so it is decided
 * once per material from a declarative rule set and cached.</p>
 *
 * <p>This class never reads or writes world state.</p>
 */
public final class TileIndex {

    private static final Set<String> EXACT = Set.of(
            "chest", "trapped_chest", "ender_chest", "barrel", "shulker_box",
            "furnace", "blast_furnace", "smoker", "hopper", "dispenser", "dropper",
            "crafter", "brewing_stand", "lectern", "jukebox", "beehive", "bee_nest",
            "spawner", "trial_spawner", "vault", "beacon", "conduit", "bell",
            "campfire", "soul_campfire", "decorated_pot", "chiseled_bookshelf",
            "suspicious_sand", "suspicious_gravel", "enchanting_table",
            "sculk_shrieker", "sculk_catalyst", "sculk_sensor", "calibrated_sculk_sensor",
            "piston", "sticky_piston", "moving_piston", "comparator", "daylight_detector",
            "end_portal", "end_gateway", "structure_block", "jigsaw",
            "command_block", "chain_command_block", "repeating_command_block",
            "copper_chest", "exposed_copper_chest", "weathered_copper_chest",
            "oxidized_copper_chest", "waxed_copper_chest", "waxed_exposed_copper_chest",
            "waxed_weathered_copper_chest", "waxed_oxidized_copper_chest",
            "creaking_heart", "shelf", "test_block", "test_instance_block");

    private static final String[] SUFFIXES = {
            "_shulker_box", "_sign", "_wall_sign", "_hanging_sign", "_wall_hanging_sign",
            "_banner", "_wall_banner", "_head", "_skull", "_wall_head", "_wall_skull",
            "_bed", "_shelf"
    };

    private static final ConcurrentHashMap<Material, Boolean> CACHE = new ConcurrentHashMap<>();

    private TileIndex() {
    }

    public static boolean isTile(Material material) {
        if (material == null || !material.isBlock()) {
            return false;
        }
        Boolean cached = CACHE.get(material);
        if (cached != null) {
            return cached;
        }
        boolean result = compute(material);
        CACHE.put(material, result);
        return result;
    }

    private static boolean compute(Material material) {
        String name = material.getKey().getKey().toLowerCase(Locale.ROOT);
        if (EXACT.contains(name)) {
            return true;
        }
        for (String suffix : SUFFIXES) {
            if (name.endsWith(suffix)) {
                return true;
            }
        }
        return false;
    }

    /** Test hook: number of materials classified so far. */
    public static int size() {
        return CACHE.size();
    }

    public static void clear() {
        CACHE.clear();
    }
}
