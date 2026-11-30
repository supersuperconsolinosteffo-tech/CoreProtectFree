package dev.chronicle.migration;

import dev.chronicle.ChroniclePlugin;
import dev.chronicle.model.Action;
import dev.chronicle.model.ActorKind;
import dev.chronicle.model.Category;
import dev.chronicle.model.LogEvent;
import dev.chronicle.storage.EventStore;
import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.CompletableFuture;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;

/**
 * Read-only importer for CoreProtect history.
 *
 * <p><b>The source database is never written to.</b> It is opened with an explicit read-only
 * JDBC configuration and only {@code SELECT} statements are issued against it. The importer
 * can therefore be pointed at a live CoreProtect database without risk, although taking a
 * file copy first is still recommended for consistency.</p>
 *
 * <p>Progress is watermarked per source table in Chronicle's own {@code meta} table, so a
 * re-run resumes rather than duplicating rows. Every imported record carries its source
 * table and rowid, which makes the import auditable and re-runnable.</p>
 *
 * <p><b>Known limitation:</b> CoreProtect stores block-entity and item metadata in its own
 * Bukkit-serialised blob format. Those bytes are preserved verbatim under the
 * {@code cpMeta}/{@code cpItem} payload keys, but Chronicle cannot restore container
 * contents or item components from them. Imported block records restore material and block
 * data correctly; imported container/item records are historical evidence only. This is
 * reported in the migration summary rather than hidden.</p>
 */
public final class CoreProtectMigration {

    /** Per-table import outcome. */
    public record TableResult(String table, long scanned, long imported, long skipped,
                              String note) {
    }

    public record MigrationReport(boolean dryRun, List<TableResult> tables, long totalImported,
                                  long durationMs, String sourceDescription,
                                  List<String> warnings) {
    }

    private static final String[] TABLES = {
        "block", "container", "item", "chat", "command", "sign", "session", "username_log",
        "entity_spawn", "entity_interaction"
    };

    private CoreProtectMigration() {
    }

    /** Command entry point. Parses arguments and runs the import asynchronously. */
    public static void run(ChroniclePlugin plugin, CommandSender sender, String[] args) {
        var messages = plugin.messages();
        if (args.length == 0) {
            sender.sendMessage(messages.prefixed("migrate.usage"));
            return;
        }
        String path = args[0];
        boolean dryRun = false;
        boolean confirmed = false;
        String prefix = "co_";
        for (int i = 1; i < args.length; i++) {
            String arg = args[i].toLowerCase(Locale.ROOT);
            switch (arg) {
                case "#dryrun", "#preview" -> dryRun = true;
                case "#confirm" -> confirmed = true;
                default -> {
                    if (arg.startsWith("prefix:")) {
                        prefix = args[i].substring(7);
                    }
                }
            }
        }
        File file = new File(path);
        if (!file.isAbsolute()) {
            file = new File(plugin.getServer().getWorldContainer(), path);
        }
        if (!file.isFile()) {
            sender.sendMessage(messages.prefixed("migrate.not-found", file.getAbsolutePath()));
            return;
        }
        if (!dryRun && !confirmed) {
            sender.sendMessage(messages.prefixed("migrate.confirm", file.getName()));
            sender.sendMessage(messages.component("migrate.confirm-button")
                    .clickEvent(net.kyori.adventure.text.event.ClickEvent.runCommand(
                            "/chronicle migrate " + path + " prefix:" + prefix + " #confirm")));
            sender.sendMessage(messages.component("migrate.dryrun-button")
                    .clickEvent(net.kyori.adventure.text.event.ClickEvent.runCommand(
                            "/chronicle migrate " + path + " prefix:" + prefix + " #dryrun")));
            return;
        }
        String resolvedPath = file.getAbsolutePath();
        String resolvedPrefix = prefix;
        boolean dry = dryRun;
        sender.sendMessage(messages.prefixed("migrate.started", resolvedPath,
                dry ? "dry-run" : "import"));
        CompletableFuture.supplyAsync(() -> {
            try {
                return migrate(plugin, resolvedPath, resolvedPrefix, dry, sender);
            } catch (Throwable t) {
                throw new RuntimeException(t);
            }
        }, plugin.dbExecutor()).whenComplete((report, error) ->
                Bukkit.getScheduler().runTask(plugin, () -> {
                    if (error != null) {
                        sender.sendMessage(messages.prefixed("migrate.failed",
                                String.valueOf(error.getMessage())));
                        plugin.getLogger().warning("migration failed: " + error);
                        return;
                    }
                    sender.sendMessage(messages.prefixed("migrate.header",
                            report.dryRun() ? "DRY RUN" : "IMPORT", report.sourceDescription()));
                    for (TableResult table : report.tables()) {
                        sender.sendMessage(messages.prefixed("migrate.table", table.table(),
                                table.scanned(), table.imported(), table.skipped(), table.note()));
                    }
                    sender.sendMessage(messages.prefixed("migrate.total", report.totalImported(),
                            report.durationMs()));
                    for (String warning : report.warnings()) {
                        sender.sendMessage(messages.prefixed("migrate.warning", warning));
                    }
                    sender.sendMessage(messages.prefixed("migrate.readonly"));
                }));
    }

    /** Performs the import. Runs on a database worker, never on the server thread. */
    public static MigrationReport migrate(ChroniclePlugin plugin, String path, String prefix,
                                          boolean dryRun, CommandSender progress)
            throws SQLException {
        long start = System.currentTimeMillis();
        List<String> warnings = new ArrayList<>();
        List<TableResult> results = new ArrayList<>();
        long total = 0;

        Properties props = new Properties();
        // SQLite JDBC read-only flag: the driver refuses any write on this connection.
        props.setProperty("open_mode", "1"); // SQLITE_OPEN_READONLY
        org.sqlite.SQLiteConfig config = new org.sqlite.SQLiteConfig();
        config.setReadOnly(true);
        Properties readOnly = config.toProperties();
        readOnly.setProperty("open_mode", "1");

        String url = "jdbc:sqlite:" + path;
        try (Connection source = DriverManager.getConnection(url, readOnly)) {
            source.setReadOnly(true);
            if (!hasTable(source, prefix + "block")) {
                throw new SQLException("no CoreProtect tables found with prefix '" + prefix
                        + "'; use prefix:<name> if the source uses a custom prefix");
            }
            Map<Integer, String[]> users = loadUsers(source, prefix);
            Map<Integer, String> worlds = loadWorlds(source, prefix);
            Map<Integer, String> materials = loadMap(source, prefix + "material_map", "material");
            Map<Integer, String> blockData = loadMap(source, prefix + "blockdata_map", "data");
            Map<Integer, String> entities = loadMap(source, prefix + "entity_map", "entity");
            String version = readVersion(source, prefix);

            EventStore store = plugin.eventStore();
            String serverId = plugin.chronicleConfig().serverId;
            int batchSize = plugin.chronicleConfig().batchSize;

            // Import in source-chronological order across all tables, so the assigned
            // global sequence numbers reflect the original ordering. Reading table by
            // table would sequence every block before every container regardless of
            // when they happened, which would corrupt chronological recovery.
            String sourceKey = "migration." + Integer.toHexString(path.hashCode()) + ".";
            List<Cursor> cursors = new ArrayList<>();
            Map<String, long[]> counters = new LinkedHashMap<>();
            try {
                for (String table : TABLES) {
                    String full = prefix + table;
                    counters.put(table, new long[3]); // scanned, imported, skipped
                    if (!hasTable(source, full)) {
                        continue;
                    }
                    String watermarkKey = sourceKey + prefix + table + ".rowid";
                    long watermark = dryRun ? 0
                            : plugin.database().readIntMeta(watermarkKey, 0);
                    java.util.Set<String> columns = columnsOf(source, full);
                    PreparedStatement ps = source.prepareStatement(
                            selectFor(table, full, watermark, columns));
                    ResultSet rs = ps.executeQuery();
                    Cursor cursor = new Cursor(table, watermarkKey, watermark, columns, ps, rs);
                    if (cursor.advance()) {
                        cursors.add(cursor);
                    } else {
                        cursor.close();
                    }
                }

                List<LogEvent> batch = new ArrayList<>(batchSize);
                long sinceProgress = 0;
                while (!cursors.isEmpty()) {
                    Cursor oldest = cursors.get(0);
                    for (Cursor c : cursors) {
                        if (c.time < oldest.time
                                || (c.time == oldest.time && c.rowId < oldest.rowId)) {
                            oldest = c;
                        }
                    }
                    long[] counter = counters.get(oldest.table);
                    counter[0]++;
                    sinceProgress++;
                    LogEvent event = convert(oldest.table, oldest.rs, oldest.columns,
                            oldest.rowId, users, worlds, materials, blockData, entities,
                            serverId, prefix);
                    if (event == null) {
                        counter[2]++;
                    } else if (dryRun) {
                        counter[1]++;
                    } else {
                        // Every imported record participates in the global sequence, so
                        // queries and recovery order it correctly against live history.
                        event.seq = store.nextSequence();
                        batch.add(event);
                        if (batch.size() >= batchSize) {
                            counter[1] += store.insertBatch(batch);
                            batch.clear();
                            plugin.database().writeStringMeta(oldest.watermarkKey,
                                    Long.toString(oldest.rowId));
                        }
                    }
                    oldest.maxRowId = Math.max(oldest.maxRowId, oldest.rowId);
                    if (!oldest.advance()) {
                        cursors.remove(oldest);
                        if (!dryRun) {
                            plugin.database().writeStringMeta(oldest.watermarkKey,
                                    Long.toString(oldest.maxRowId));
                        }
                        oldest.close();
                    }
                    if (progress != null && sinceProgress >= 10_000) {
                        sinceProgress = 0;
                        long n = counter[0];
                        String name = oldest.table;
                        Bukkit.getScheduler().runTask(plugin, () ->
                                progress.sendMessage(plugin.messages()
                                        .prefixed("migrate.progress", name, n)));
                    }
                }
                if (!dryRun && !batch.isEmpty()) {
                    store.insertBatch(batch);
                    batch.clear();
                }
                if (!dryRun) {
                    for (Cursor c : cursors) {
                        plugin.database().writeStringMeta(c.watermarkKey,
                                Long.toString(c.maxRowId));
                    }
                }
            } finally {
                for (Cursor c : cursors) {
                    c.close();
                }
            }

            for (String table : TABLES) {
                long[] counter = counters.get(table);
                String note = "";
                if (!hasTable(source, prefix + table)) {
                    note = "absent in source";
                } else if (table.equals("container") || table.equals("item")) {
                    note = "metadata preserved as raw bytes, not restorable";
                }
                results.add(new TableResult(table, counter[0], counter[1], counter[2], note));
                total += counter[1];
            }
            warnings.add("source CoreProtect version: " + version);
            warnings.add("container/item metadata is preserved verbatim but cannot be restored "
                    + "by Chronicle; block material and block data are restorable");
            return new MigrationReport(dryRun, results, total, System.currentTimeMillis() - start,
                    path + " (prefix " + prefix + ", version " + version + ")", warnings);
        }
    }

    /** One forward-only reader over a source table, ordered by time then rowid. */
    private static final class Cursor {
        final String table;
        final String watermarkKey;
        final java.util.Set<String> columns;
        final PreparedStatement ps;
        final ResultSet rs;
        long maxRowId;
        long time;
        long rowId;

        Cursor(String table, String watermarkKey, long watermark,
               java.util.Set<String> columns, PreparedStatement ps, ResultSet rs) {
            this.table = table;
            this.watermarkKey = watermarkKey;
            this.columns = columns;
            this.ps = ps;
            this.rs = rs;
            this.maxRowId = watermark;
        }

        boolean advance() throws SQLException {
            if (!rs.next()) {
                return false;
            }
            // Read positionally: the projection order is fixed above, which is immune to
            // driver column-label quirks.
            rowId = rs.getLong(1);
            time = rs.getLong(2);
            return true;
        }

        void close() {
            try {
                rs.close();
            } catch (SQLException ignored) {
                // Closing a spent cursor is best effort.
            }
            try {
                ps.close();
            } catch (SQLException ignored) {
                // Closing a spent statement is best effort.
            }
        }
    }

    /**
     * Builds a projection using only columns the source actually has.
     *
     * <p>CoreProtect's schema has drifted between releases: 24.1's {@code co_sign} has no
     * {@code rolled_back} column but does carry {@code line_5..line_8}, {@code color},
     * {@code waxed} and {@code face} for hanging signs. Projecting a fixed column list
     * made the import fail outright on a real database, so optional columns are
     * included only when present.</p>
     */
    private static String selectFor(String table, String full, long watermark,
                                    java.util.Set<String> columns) {
        // The explicit alias matters: on tables with an INTEGER PRIMARY KEY (co_username_log,
        // co_entity) SQLite reports the column label as "id", not "rowid", and the JDBC
        // driver then fails a by-name lookup.
        StringBuilder cols = new StringBuilder("rowid AS rowid, time");
        java.util.List<String> wanted = switch (table) {
            case "block" -> java.util.List.of("user", "wid", "x", "y", "z", "type", "data",
                    "meta", "blockdata", "action", "rolled_back");
            case "container" -> java.util.List.of("user", "wid", "x", "y", "z", "type", "data",
                    "amount", "metadata", "action", "rolled_back");
            case "item" -> java.util.List.of("user", "wid", "x", "y", "z", "type", "data",
                    "amount", "action", "rolled_back");
            case "chat", "command" -> java.util.List.of("user", "wid", "x", "y", "z", "message");
            case "sign" -> java.util.List.of("user", "wid", "x", "y", "z", "action",
                    "line_1", "line_2", "line_3", "line_4", "line_5", "line_6", "line_7",
                    "line_8", "color", "color_secondary", "waxed", "face", "rolled_back");
            case "session" -> java.util.List.of("user", "wid", "x", "y", "z", "action");
            case "username_log" -> java.util.List.of("uuid", "user");
            case "entity_spawn" -> java.util.List.of("uuid", "wid", "x", "y", "z", "yaw",
                    "pitch", "removed");
            case "entity_interaction" -> java.util.List.of("user", "entity_spawn_rowid",
                    "wid", "x", "y", "z", "type", "action");
            default -> throw new IllegalArgumentException("unsupported table " + table);
        };
        for (String column : wanted) {
            if (columns.contains(column)) {
                cols.append(", ").append(column);
            }
        }
        return "SELECT " + cols + " FROM " + full + " WHERE rowid > " + watermark
                + " ORDER BY time ASC, rowid ASC";
    }

    /** Column names of a source table, lower-cased. */
    private static java.util.Set<String> columnsOf(Connection c, String full)
            throws SQLException {
        java.util.Set<String> columns = new java.util.HashSet<>();
        try (Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("PRAGMA table_info(" + full + ")")) {
            while (rs.next()) {
                columns.add(rs.getString(2).toLowerCase(java.util.Locale.ROOT));
            }
        }
        if (columns.isEmpty()) {
            try (Statement st = c.createStatement();
                 ResultSet rs = st.executeQuery("SELECT * FROM " + full + " LIMIT 0")) {
                java.sql.ResultSetMetaData md = rs.getMetaData();
                for (int i = 1; i <= md.getColumnCount(); i++) {
                    columns.add(md.getColumnName(i).toLowerCase(java.util.Locale.ROOT));
                }
            }
        }
        return columns;
    }

    private static int optInt(ResultSet rs, java.util.Set<String> cols, String name, int def)
            throws SQLException {
        return cols.contains(name) ? rs.getInt(name) : def;
    }

    private static String optString(ResultSet rs, java.util.Set<String> cols, String name)
            throws SQLException {
        return cols.contains(name) ? rs.getString(name) : null;
    }

    private static byte[] optBytes(ResultSet rs, java.util.Set<String> cols, String name)
            throws SQLException {
        return cols.contains(name) ? rs.getBytes(name) : null;
    }

    private static LogEvent convert(String table, ResultSet rs, java.util.Set<String> cols,
                                    long rowId,
                                    Map<Integer, String[]> users, Map<Integer, String> worlds,
                                    Map<Integer, String> materials, Map<Integer, String> blockData,
                                    Map<Integer, String> entities, String serverId, String prefix)
            throws SQLException {
        LogEvent event = new LogEvent();
        event.server = serverId;
        event.time = rs.getLong("time") * 1000L;
        if (table.equals("username_log")) {
            event.category = Category.USERNAME;
            event.action = Action.RENAME;
            event.actorKind = ActorKind.PLAYER;
            event.actorName = rs.getString("user");
            event.actorUuid = nullToEmpty(rs.getString("uuid"));
            event.message = rs.getString("user");
            event.cause = "coreprotect-import";
            event.put("srcTable", prefix + table);
            event.put("srcRow", rowId);
            return event.seal();
        }

        int userId = rs.getInt("user");
        String[] user = users.get(userId);
        event.actorName = user != null ? user[0] : "#unknown";
        event.actorUuid = user != null ? user[1] : "";
        event.actorKind = event.actorName.startsWith("#")
                ? ActorKind.ENVIRONMENT : ActorKind.PLAYER;
        String world = worlds.get(rs.getInt("wid"));
        if (world == null) {
            return null;
        }
        event.worldName = world;
        if (!table.equals("entity_spawn")) {
            event.x = rs.getInt("x");
            event.y = rs.getInt("y");
            event.z = rs.getInt("z");
        } else {
            event.x = (int) Math.floor(rs.getDouble("x"));
            event.y = (int) Math.floor(rs.getDouble("y"));
            event.z = (int) Math.floor(rs.getDouble("z"));
        }
        event.cause = "coreprotect-import";
        event.put("srcTable", prefix + table);
        event.put("srcRow", rowId);

        switch (table) {
            case "block" -> {
                event.category = Category.BLOCK;
                int action = rs.getInt("action");
                String material = materials.getOrDefault(rs.getInt("type"), "minecraft:air");
                event.action = action == 1 ? Action.PLACE : Action.BREAK;
                if (action == 1) {
                    event.matBefore = "minecraft:air";
                    event.matAfter = material;
                } else {
                    event.matBefore = material;
                    event.matAfter = "minecraft:air";
                }
                String data = blockData.get(rs.getInt("data"));
                if (data != null && !data.isEmpty()) {
                    event.put(action == 1 ? "bdAfter" : "bdBefore", data);
                }
                byte[] meta = optBytes(rs, cols, "meta");
                if (meta != null && meta.length > 0) {
                    event.put("cpMeta", meta);
                }
                byte[] rawBlockData = optBytes(rs, cols, "blockdata");
                if (rawBlockData != null && rawBlockData.length > 0) {
                    event.put("cpBlockData", rawBlockData);
                }
                event.reverted = optInt(rs, cols, "rolled_back", 0) != 0;
            }
            case "container" -> {
                event.category = Category.CONTAINER;
                int action = rs.getInt("action");
                event.action = action == 1 ? Action.ADD : Action.REMOVE;
                String material = materials.getOrDefault(rs.getInt("type"), "minecraft:air");
                event.matAfter = material;
                event.amount = rs.getInt("amount") * (action == 1 ? 1 : -1);
                byte[] metadata = optBytes(rs, cols, "metadata");
                if (metadata != null && metadata.length > 0) {
                    event.put("cpItem", metadata);
                }
                event.reverted = optInt(rs, cols, "rolled_back", 0) != 0;
            }
            case "item" -> {
                event.category = Category.ITEM;
                int action = rs.getInt("action");
                event.action = switch (action) {
                    case 1, 3, 5 -> Action.ADD;
                    default -> Action.REMOVE;
                };
                event.matAfter = materials.getOrDefault(rs.getInt("type"), "minecraft:air");
                event.amount = rs.getInt("amount");
                byte[] data = optBytes(rs, cols, "data");
                if (data != null && data.length > 0) {
                    event.put("cpItem", data);
                }
                event.put("cpItemAction", action);
                event.reverted = optInt(rs, cols, "rolled_back", 0) != 0;
            }
            case "chat" -> {
                event.category = Category.CHAT;
                event.action = Action.MESSAGE;
                event.message = rs.getString("message");
            }
            case "command" -> {
                event.category = Category.COMMAND;
                event.action = Action.MESSAGE;
                event.message = rs.getString("message");
            }
            case "sign" -> {
                event.category = Category.SIGN;
                int action = rs.getInt("action");
                event.action = action == 2 ? Action.EDIT : Action.PLACE;
                StringBuilder text = new StringBuilder();
                // 24.1 stores eight lines: four per face on hanging/double-sided signs.
                for (int i = 1; i <= 8; i++) {
                    String line = optString(rs, cols, "line_" + i);
                    if (line != null && !line.isEmpty()) {
                        if (text.length() > 0) {
                            text.append('\n');
                        }
                        text.append(line);
                        event.put("cpSignLine" + i, line);
                    }
                }
                for (String attr : new String[] {"color", "color_secondary", "waxed", "face"}) {
                    if (cols.contains(attr)) {
                        event.put("cpSign" + Character.toUpperCase(attr.charAt(0))
                                + attr.substring(1), optString(rs, cols, attr));
                    }
                }
                event.message = text.toString();
                event.reverted = optInt(rs, cols, "rolled_back", 0) != 0;
            }
            case "session" -> {
                event.category = Category.SESSION;
                event.action = rs.getInt("action") == 1 ? Action.LOGIN : Action.LOGOUT;
            }
            case "entity_spawn" -> {
                event.category = Category.ENTITY;
                event.action = Action.SPAWN;
                event.actorKind = ActorKind.ENVIRONMENT;
                event.actorName = "#spawn";
                event.actorUuid = "";
                event.put("entityUuid", nullToEmpty(rs.getString("uuid")));
                event.put("ex", rs.getDouble("x"));
                event.put("ey", rs.getDouble("y"));
                event.put("ez", rs.getDouble("z"));
            }
            case "entity_interaction" -> {
                event.category = Category.ENTITY;
                event.action = Action.INTERACT;
                event.matAfter = entities.getOrDefault(rs.getInt("type"), "minecraft:unknown");
                event.put("cpEntityAction", rs.getInt("action"));
            }
            default -> {
                return null;
            }
        }
        return event.seal();
    }

    // ------------------------------------------------------------------ source readers

    private static boolean hasTable(Connection c, String name) throws SQLException {
        try (PreparedStatement ps = c.prepareStatement(
                "SELECT name FROM sqlite_master WHERE type='table' AND name = ?")) {
            ps.setString(1, name);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    private static Map<Integer, String[]> loadUsers(Connection c, String prefix)
            throws SQLException {
        Map<Integer, String[]> out = new HashMap<>();
        if (!hasTable(c, prefix + "user")) {
            return out;
        }
        try (Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT rowid, user, uuid FROM " + prefix + "user")) {
            while (rs.next()) {
                out.put(rs.getInt(1), new String[] {rs.getString(2), nullToEmpty(rs.getString(3))});
            }
        }
        return out;
    }

    private static Map<Integer, String> loadWorlds(Connection c, String prefix)
            throws SQLException {
        Map<Integer, String> out = new HashMap<>();
        if (!hasTable(c, prefix + "world")) {
            return out;
        }
        try (Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT id, world FROM " + prefix + "world")) {
            while (rs.next()) {
                out.put(rs.getInt(1), rs.getString(2));
            }
        }
        return out;
    }

    private static Map<Integer, String> loadMap(Connection c, String table, String column)
            throws SQLException {
        Map<Integer, String> out = new LinkedHashMap<>();
        if (!hasTable(c, table)) {
            return out;
        }
        try (Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT id, " + column + " FROM " + table)) {
            while (rs.next()) {
                out.put(rs.getInt(1), rs.getString(2));
            }
        }
        return out;
    }

    private static String readVersion(Connection c, String prefix) {
        if (!hasTableSafe(c, prefix + "version")) {
            return "unknown";
        }
        try (Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT version FROM " + prefix + "version"
                     + " ORDER BY rowid DESC LIMIT 1")) {
            return rs.next() ? rs.getString(1) : "unknown";
        } catch (SQLException e) {
            return "unknown";
        }
    }

    private static boolean hasTableSafe(Connection c, String name) {
        try {
            return hasTable(c, name);
        } catch (SQLException e) {
            return false;
        }
    }

    private static String nullToEmpty(String value) {
        return value == null ? "" : value;
    }
}
