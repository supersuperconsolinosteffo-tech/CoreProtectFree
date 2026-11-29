package dev.chronicle.integration;

import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.regions.Region;
import dev.chronicle.query.QuerySpec;
import org.bukkit.entity.Player;

/**
 * Reads a player's current WorldEdit selection.
 *
 * <p>Isolated in its own class so that the WorldEdit types are only loaded when the plugin
 * is actually present; without WorldEdit the class is never referenced and the core runs
 * normally.</p>
 */
public final class WorldEditSelection {

    private WorldEditSelection() {
    }

    /** Returns the selection as a box, or null when there is no usable selection. */
    public static QuerySpec.Box of(Player player) {
        try {
            LocalSession session = WorldEdit.getInstance().getSessionManager()
                    .get(BukkitAdapter.adapt(player));
            Region region = session.getSelection(session.getSelectionWorld());
            if (region == null) {
                return null;
            }
            BlockVector3 min = region.getMinimumPoint();
            BlockVector3 max = region.getMaximumPoint();
            String world = player.getWorld().getName();
            if (region.getWorld() != null) {
                org.bukkit.World adapted = BukkitAdapter.adapt(region.getWorld());
                if (adapted != null) {
                    world = adapted.getName();
                }
            }
            return new QuerySpec.Box(world, min.getX(), min.getY(), min.getZ(),
                    max.getX(), max.getY(), max.getZ());
        } catch (Throwable t) {
            // Incomplete selection, missing WorldEdit, or an API change: treat as absent.
            return null;
        }
    }
}
