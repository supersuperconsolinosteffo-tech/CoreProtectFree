package dev.chronicle.config;

import dev.chronicle.storage.LoggingPipeline;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.bukkit.Material;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

/**
 * Typed, validated view over config.yml with optional per-world overrides.
 *
 * <p>Reload safety: a new instance is built and validated before it is published to the
 * running plugin. Capture listeners read the volatile reference, so an in-flight operation
 * never observes a half-applied configuration.</p>
 */
public final class ChronicleConfig {

    // database
    public String databaseType = "sqlite";
    public String sqliteFile = "chronicle.db";
    public String mysqlHost = "localhost";
    public int mysqlPort = 3306;
    public String mysqlDatabase = "chronicle";
    public String mysqlUsername = "root";
    public String mysqlPassword = "";
    public boolean mysqlSsl;
    /**
     * Seconds an InnoDB statement waits for a row lock before the engine reports an error.
     * Ten matches SQLite's busy_timeout, so a locked database surfaces as a failed batch in
     * the same time on every engine instead of MySQL's fifty-second default. 0 keeps the
     * server's own setting.
     */
    public int mysqlLockWaitSeconds = 10;
    public int mysqlConnectTimeoutMs = 15000;
    public int mysqlSocketTimeoutMs = 120000;
    public int poolSize = 4;
    public String tablePrefix = "chr_";

    // integrations
    /** Capture FastAsyncWorldEdit edits through FAWE's batch-processor API. */
    public boolean faweEnabled = true;

    // logging categories
    public boolean logBlocks = true;
    public boolean logContainers = true;
    public boolean logInventories = true;
    public boolean logItems = true;
    public boolean logEntities = true;
    public boolean logEntitySpawns;
    public boolean logInteractions;
    public boolean logChat;
    public boolean logCommands;
    public boolean logSigns = true;
    public boolean logSessions = true;
    public boolean logUsernames = true;
    public List<String> commandPrefixes = new ArrayList<>();

    // natural / environmental
    public boolean logFluids = true;
    public boolean logGravity = true;
    public boolean logPistons = true;
    public boolean logExplosions = true;
    public boolean logFire = true;
    public boolean logGrowth = true;
    public boolean logDecay = true;
    public boolean logEntityGrief = true;
    public boolean logPortals = true;
    public boolean logSnow = true;

    public Set<String> disabledWorlds = new LinkedHashSet<>();
    public Set<Material> excludedMaterials = new LinkedHashSet<>();
    public Set<Material> includedMaterials = new LinkedHashSet<>();
    public Set<String> excludedPlayers = new LinkedHashSet<>();
    public List<String> blacklist = new ArrayList<>();

    /**
     * The material entries of {@link #blacklist}, resolved once.
     *
     * <p>Only entries whose text is exactly the canonical namespaced key are included,
     * so this is behaviourally identical to the previous
     * {@code blacklist.contains(m.getKey().toString())} check: a bare or upper-case
     * entry such as {@code STONE} never matched a material key before and still does
     * not. Player names and command prefixes stay in the string list.</p>
     */
    private java.util.Set<Material> blacklistedMaterials = java.util.Collections.emptySet();

    // queue
    public int queueCapacity = 100_000;
    public int batchSize = 500;
    public long flushIntervalMs = 50;
    public LoggingPipeline.SaturationPolicy saturationPolicy = LoggingPipeline.SaturationPolicy.SPILL;
    public long blockTimeoutMs = 25;

    // query
    public int defaultLimit = 100;
    public int maxLimit = 1000;
    public int maxRadius = 1000;
    public int pageSize = 10;
    public boolean requireBounded = true;

    // recovery
    public int blocksPerTick = 256;
    public int maxBlocksPerOperation = 250_000;
    public int confirmThreshold = 5000;
    public String defaultConflictPolicy = "skip";
    public long chunkLoadTimeoutMs = 10_000;

    // retention
    public boolean retentionEnabled;
    public String retentionKeep = "180d";
    public String retentionSchedule = "03:30";
    public int retentionChunkSize = 5000;

    // inspector
    public Material inspectorTool = Material.STICK;
    public boolean inspectorRequireTool;
    public int inspectorHistoryLines = 10;
    public boolean inspectorGui = true;

    // privacy
    public List<String> redactPatterns = new ArrayList<>();
    public int privacyRetentionDays = 30;

    // dashboard
    public boolean dashboardEnabled;
    public String dashboardBind = "127.0.0.1";
    public int dashboardPort = 8080;
    public String dashboardToken = "";
    public int dashboardRateLimit = 120;

    // cluster
    public String serverId = "server-1";
    public boolean sharedDatabase;

    // checkpoints
    public boolean checkpointsEnabled = true;
    public long checkpointMaxVolume = 2_000_000L;

    // misc
    public boolean metrics = true;
    public boolean debug;
    public String locale = "en_US";

    public final List<String> validationIssues = new ArrayList<>();

    public static ChronicleConfig load(File dataFolder, FileConfiguration yaml) {
        ChronicleConfig c = new ChronicleConfig();
        c.databaseType = yaml.getString("database.type", "sqlite").toLowerCase(Locale.ROOT);
        c.sqliteFile = yaml.getString("database.sqlite.file", "chronicle.db");
        c.mysqlHost = yaml.getString("database.mysql.host", "localhost");
        c.mysqlPort = yaml.getInt("database.mysql.port", 3306);
        c.mysqlDatabase = yaml.getString("database.mysql.database", "chronicle");
        c.mysqlUsername = yaml.getString("database.mysql.username", "root");
        c.mysqlPassword = yaml.getString("database.mysql.password", "");
        c.mysqlSsl = yaml.getBoolean("database.mysql.ssl", false);
        c.mysqlLockWaitSeconds = yaml.getInt("database.mysql.lock-wait-seconds", 10);
        c.mysqlConnectTimeoutMs = yaml.getInt("database.mysql.connect-timeout-ms", 15000);
        c.mysqlSocketTimeoutMs = yaml.getInt("database.mysql.socket-timeout-ms", 120000);
        c.poolSize = yaml.getInt("database.pool-size", 4);
        c.tablePrefix = yaml.getString("database.table-prefix", "chr_");

        c.faweEnabled = yaml.getBoolean("integrations.fawe", true);
        c.logBlocks = yaml.getBoolean("logging.blocks", true);
        c.logContainers = yaml.getBoolean("logging.containers", true);
        c.logInventories = yaml.getBoolean("logging.inventories", true);
        c.logItems = yaml.getBoolean("logging.items", true);
        c.logEntities = yaml.getBoolean("logging.entities", true);
        c.logEntitySpawns = yaml.getBoolean("logging.entity-spawns", false);
        c.logInteractions = yaml.getBoolean("logging.interactions", false);
        c.logChat = yaml.getBoolean("logging.chat", false);
        c.logCommands = yaml.getBoolean("logging.commands", false);
        c.logSigns = yaml.getBoolean("logging.signs", true);
        c.logSessions = yaml.getBoolean("logging.sessions", true);
        c.logUsernames = yaml.getBoolean("logging.usernames", true);
        c.commandPrefixes = yaml.getStringList("logging.command-prefixes");

        c.logFluids = yaml.getBoolean("logging.natural.fluids", true);
        c.logGravity = yaml.getBoolean("logging.natural.gravity", true);
        c.logPistons = yaml.getBoolean("logging.natural.pistons", true);
        c.logExplosions = yaml.getBoolean("logging.natural.explosions", true);
        c.logFire = yaml.getBoolean("logging.natural.fire", true);
        c.logGrowth = yaml.getBoolean("logging.natural.growth", true);
        c.logDecay = yaml.getBoolean("logging.natural.decay", true);
        c.logEntityGrief = yaml.getBoolean("logging.natural.entity-grief", true);
        c.logPortals = yaml.getBoolean("logging.natural.portals", true);
        c.logSnow = yaml.getBoolean("logging.natural.snow", true);

        c.disabledWorlds.addAll(yaml.getStringList("logging.disabled-worlds"));
        c.excludedPlayers.addAll(yaml.getStringList("logging.excluded-players"));
        for (String m : yaml.getStringList("logging.excluded-materials")) {
            Material mat = Material.matchMaterial(m);
            if (mat != null) {
                c.excludedMaterials.add(mat);
            } else {
                c.validationIssues.add("unknown material in logging.excluded-materials: " + m);
            }
        }
        for (String m : yaml.getStringList("logging.included-materials")) {
            Material mat = Material.matchMaterial(m);
            if (mat != null) {
                c.includedMaterials.add(mat);
            } else {
                c.validationIssues.add("unknown material in logging.included-materials: " + m);
            }
        }
        File bl = new File(dataFolder, yaml.getString("logging.blacklist-file", "blacklist.txt"));
        if (bl.isFile()) {
            try {
                for (String line : java.nio.file.Files.readAllLines(bl.toPath())) {
                    String t = line.trim();
                    if (!t.isEmpty() && !t.startsWith("#")) {
                        c.blacklist.add(t);
                    }
                }
            } catch (java.io.IOException e) {
                c.validationIssues.add("cannot read blacklist file: " + e.getMessage());
            }
        }

        c.queueCapacity = yaml.getInt("queue.capacity", 100_000);
        c.batchSize = yaml.getInt("queue.batch-size", 500);
        c.flushIntervalMs = yaml.getLong("queue.flush-interval-ms", 50);
        String pol = yaml.getString("queue.saturation-policy", "spill").toUpperCase(Locale.ROOT);
        try {
            c.saturationPolicy = LoggingPipeline.SaturationPolicy.valueOf(pol);
        } catch (IllegalArgumentException e) {
            c.validationIssues.add("unknown queue.saturation-policy '" + pol + "'; using SPILL");
            c.saturationPolicy = LoggingPipeline.SaturationPolicy.SPILL;
        }
        c.blockTimeoutMs = yaml.getLong("queue.block-timeout-ms", 25);

        c.defaultLimit = yaml.getInt("query.default-limit", 100);
        c.maxLimit = yaml.getInt("query.max-limit", 1000);
        c.maxRadius = yaml.getInt("query.max-radius", 1000);
        c.pageSize = yaml.getInt("query.page-size", 10);
        c.requireBounded = yaml.getBoolean("query.require-bounded", true);

        c.blocksPerTick = yaml.getInt("recovery.blocks-per-tick", 256);
        c.maxBlocksPerOperation = yaml.getInt("recovery.max-blocks-per-operation", 250_000);
        c.confirmThreshold = yaml.getInt("recovery.confirm-threshold", 5000);
        c.defaultConflictPolicy = yaml.getString("recovery.default-conflict-policy", "skip")
                .toLowerCase(Locale.ROOT);
        c.chunkLoadTimeoutMs = yaml.getLong("recovery.chunk-load-timeout-ms", 10_000);

        c.retentionEnabled = yaml.getBoolean("retention.enabled", false);
        c.retentionKeep = yaml.getString("retention.keep", "180d");
        c.retentionSchedule = yaml.getString("retention.schedule", "03:30");
        c.retentionChunkSize = yaml.getInt("retention.chunk-size", 5000);

        String tool = yaml.getString("inspector.tool", "STICK");
        Material tm = Material.matchMaterial(tool);
        if (tm != null && tm.isItem()) {
            c.inspectorTool = tm;
        } else {
            c.validationIssues.add("inspector.tool '" + tool + "' is not a valid item; using STICK");
        }
        c.inspectorRequireTool = yaml.getBoolean("inspector.require-tool", false);
        c.inspectorHistoryLines = yaml.getInt("inspector.history-lines", 10);
        c.inspectorGui = yaml.getBoolean("inspector.gui", true);

        c.redactPatterns = yaml.getStringList("privacy.redact-patterns");
        c.privacyRetentionDays = yaml.getInt("privacy.retention-days", 30);

        c.dashboardEnabled = yaml.getBoolean("dashboard.enabled", false);
        c.dashboardBind = yaml.getString("dashboard.bind", "127.0.0.1");
        c.dashboardPort = yaml.getInt("dashboard.port", 8080);
        c.dashboardToken = yaml.getString("dashboard.token", "");
        c.dashboardRateLimit = yaml.getInt("dashboard.rate-limit-per-minute", 120);

        c.serverId = yaml.getString("cluster.server-id", "server-1");
        c.sharedDatabase = yaml.getBoolean("cluster.shared-database", false);

        c.checkpointsEnabled = yaml.getBoolean("checkpoints.enabled", true);
        c.checkpointMaxVolume = yaml.getLong("checkpoints.max-volume", 2_000_000L);

        c.metrics = yaml.getBoolean("performance.metrics", true);
        c.debug = yaml.getBoolean("performance.debug", false);
        c.locale = yaml.getString("locale", "en_US");

        c.validate();
        return c;
    }

    /** Resolves the material subset of the blacklist. Called once, after loading. */
    private void resolveBlacklistedMaterials() {
        if (blacklist.isEmpty()) {
            blacklistedMaterials = java.util.Collections.emptySet();
            return;
        }
        java.util.Set<Material> out = java.util.EnumSet.noneOf(Material.class);
        for (String entry : blacklist) {
            Material m = Material.matchMaterial(entry);
            // Exact canonical-key match only, preserving the previous semantics.
            if (m != null && m.getKey().toString().equals(entry)) {
                out.add(m);
            }
        }
        blacklistedMaterials = out;
    }

    private void validate() {
        resolveBlacklistedMaterials();
        if (!databaseType.equals("sqlite") && !databaseType.equals("mysql")) {
            validationIssues.add("database.type '" + databaseType
                    + "' is not supported (sqlite, mysql); falling back to sqlite");
            databaseType = "sqlite";
        }
        if (poolSize < 1 || poolSize > 32) {
            validationIssues.add("database.pool-size out of range 1..32; clamped");
            poolSize = Math.min(32, Math.max(1, poolSize));
        }
        if (batchSize < 1 || batchSize > 10_000) {
            validationIssues.add("queue.batch-size out of range 1..10000; clamped");
            batchSize = Math.min(10_000, Math.max(1, batchSize));
        }
        if (queueCapacity < 100) {
            validationIssues.add("queue.capacity below 100; clamped to 100");
            queueCapacity = 100;
        }
        if (blocksPerTick < 1 || blocksPerTick > 20_000) {
            validationIssues.add("recovery.blocks-per-tick out of range 1..20000; clamped");
            blocksPerTick = Math.min(20_000, Math.max(1, blocksPerTick));
        }
        if (!List.of("skip", "abort", "overwrite").contains(defaultConflictPolicy)) {
            validationIssues.add("recovery.default-conflict-policy '" + defaultConflictPolicy
                    + "' invalid; using skip");
            defaultConflictPolicy = "skip";
        }
        if (dashboardEnabled && (dashboardToken == null || dashboardToken.length() < 24)) {
            validationIssues.add("dashboard.enabled requires a dashboard.token of at least "
                    + "24 characters; dashboard will stay disabled");
            dashboardEnabled = false;
        }
        if (dashboardEnabled && (dashboardPort < 1 || dashboardPort > 65535)) {
            validationIssues.add("dashboard.port out of range; dashboard will stay disabled");
            dashboardEnabled = false;
        }
        if (serverId == null || serverId.isBlank()) {
            validationIssues.add("cluster.server-id must not be empty; using 'server-1'");
            serverId = "server-1";
        }
        if (maxLimit < 1) {
            maxLimit = 1000;
        }
        if (defaultLimit > maxLimit) {
            defaultLimit = maxLimit;
        }
    }

    /**
     * Per-world logging control is expressed through {@code logging.disabled-worlds} rather
     * than per-world config files: a single immutable config view is shared by every
     * listener, so there is no per-world object to mutate and no risk of one world's
     * settings leaking into another's.
     */
    public boolean worldEnabled(String world) {
        return !disabledWorlds.contains(world);
    }

    public boolean materialEnabled(Material m) {
        if (excludedMaterials.contains(m)) {
            return false;
        }
        return includedMaterials.isEmpty() || includedMaterials.contains(m);
    }

    public boolean playerEnabled(String name) {
        for (String p : excludedPlayers) {
            if (p.equalsIgnoreCase(name)) {
                return false;
            }
        }
        return !blacklist.contains(name);
    }

    public boolean blockBlacklisted(Material m) {
        // Was: m.getKey().toString() + List.contains per material per event, which
        // allocated a String and scanned the whole blacklist (JFR: 2.6% of
        // Chronicle-attributed allocation). The material subset is resolved once.
        return m != null && blacklistedMaterials.contains(m);
    }

    public boolean commandLogged(String command) {
        if (!logCommands) {
            return false;
        }
        String lower = command.toLowerCase(Locale.ROOT);
        for (String b : blacklist) {
            if (b.startsWith("/") && lower.startsWith(b.toLowerCase(Locale.ROOT))) {
                return false;
            }
        }
        if (commandPrefixes.isEmpty()) {
            return true;
        }
        for (String p : commandPrefixes) {
            if (lower.startsWith(p.toLowerCase(Locale.ROOT))) {
                return true;
            }
        }
        return false;
    }
}
