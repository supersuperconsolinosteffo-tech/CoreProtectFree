package dev.chronicle.analytics;

import dev.chronicle.config.ChronicleConfig;
import dev.chronicle.model.Category;
import dev.chronicle.storage.Database;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import org.bukkit.plugin.Plugin;

/**
 * Activity aggregation for heatmaps and "most modified" reporting.
 *
 * <p>Counters are folded into a per-chunk, per-day aggregate inside the same transaction as
 * the event insert, so opening a heatmap never requires scanning the history table. This is
 * the difference between an interface that is usable on a large database and one that is
 * not.</p>
 */
public final class AnalyticsService {

    /** One aggregated heat cell. */
    public record HeatCell(int worldId, String worldName, int chunkX, int chunkZ, long hits) {
    }

    /** Per-actor activity totals. */
    public record ActorActivity(String actor, long hits, long blocks, long containers) {
    }

    private final Plugin plugin;
    private final Database db;
    private volatile ChronicleConfig config;

    public AnalyticsService(Plugin plugin, Database db, ChronicleConfig config) {
        this.plugin = plugin;
        this.db = db;
        this.config = config;
    }

    public void updateConfig(ChronicleConfig config) {
        this.config = config;
    }

    /** Top chunks by activity within a day window. Uses only the aggregate table. */
    public CompletableFuture<List<HeatCell>> heatmap(int days, int limit, Category category) {
        return CompletableFuture.supplyAsync(() -> {
            int minDay = (int) (System.currentTimeMillis() / 86_400_000L) - Math.max(0, days);
            String sql = "SELECT a.world, w.name, a.cx, a.cz, SUM(a.hits) AS hits FROM "
                    + db.table("activity") + " a JOIN " + db.table("world")
                    + " w ON w.id = a.world WHERE a.day >= ?"
                    + (category == null ? "" : " AND a.category = ?")
                    + " GROUP BY a.world, w.name, a.cx, a.cz ORDER BY hits DESC LIMIT ?";
            return db.read(c -> {
                try (PreparedStatement ps = c.prepareStatement(sql)) {
                    int i = 1;
                    ps.setInt(i++, minDay);
                    if (category != null) {
                        ps.setInt(i++, category.id);
                    }
                    ps.setInt(i, limit);
                    try (ResultSet rs = ps.executeQuery()) {
                        List<HeatCell> out = new ArrayList<>();
                        while (rs.next()) {
                            out.add(new HeatCell(rs.getInt(1), rs.getString(2), rs.getInt(3),
                                    rs.getInt(4), rs.getLong(5)));
                        }
                        return out;
                    }
                }
            });
        }, ((dev.chronicle.ChroniclePlugin) plugin).dbExecutor());
    }

    /** Most active actors within a day window. */
    public CompletableFuture<List<ActorActivity>> topActors(int days, int limit) {
        return CompletableFuture.supplyAsync(() -> {
            int minDay = (int) (System.currentTimeMillis() / 86_400_000L) - Math.max(0, days);
            String sql = "SELECT ac.name, SUM(a.hits) AS hits,"
                    + " SUM(CASE WHEN a.category = 0 THEN a.hits ELSE 0 END) AS blocks,"
                    + " SUM(CASE WHEN a.category = 1 THEN a.hits ELSE 0 END) AS containers"
                    + " FROM " + db.table("activity") + " a JOIN " + db.table("actor")
                    + " ac ON ac.id = a.actor WHERE a.day >= ?"
                    + " GROUP BY ac.name ORDER BY hits DESC LIMIT ?";
            return db.read(c -> {
                try (PreparedStatement ps = c.prepareStatement(sql)) {
                    ps.setInt(1, minDay);
                    ps.setInt(2, limit);
                    try (ResultSet rs = ps.executeQuery()) {
                        List<ActorActivity> out = new ArrayList<>();
                        while (rs.next()) {
                            out.add(new ActorActivity(rs.getString(1), rs.getLong(2),
                                    rs.getLong(3), rs.getLong(4)));
                        }
                        return out;
                    }
                }
            });
        }, ((dev.chronicle.ChroniclePlugin) plugin).dbExecutor());
    }

    public long aggregateRows() {
        return db.tableCount("activity");
    }
}
