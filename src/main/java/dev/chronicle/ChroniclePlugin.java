package dev.chronicle;

import dev.chronicle.api.ChronicleAPI;
import dev.chronicle.api.ChronicleAPIProvider;
import dev.chronicle.capture.Attribution;
import dev.chronicle.capture.BlockListener;
import dev.chronicle.capture.EntityListener;
import dev.chronicle.capture.EnvironmentListener;
import dev.chronicle.capture.InventoryListener;
import dev.chronicle.capture.PlayerListener;
import dev.chronicle.capture.Recorder;
import dev.chronicle.command.ChronicleCommand;
import dev.chronicle.config.ChronicleConfig;
import dev.chronicle.i18n.Messages;
import dev.chronicle.inspect.InspectorService;
import dev.chronicle.query.EventRow;
import dev.chronicle.query.QuerySpec;
import dev.chronicle.recovery.ConflictPolicy;
import dev.chronicle.recovery.OperationJournal;
import dev.chronicle.recovery.RecoveryEngine;
import dev.chronicle.recovery.RecoveryPlan;
import dev.chronicle.recovery.RecoveryTask;
import dev.chronicle.storage.Database;
import dev.chronicle.storage.EventStore;
import dev.chronicle.storage.LoggingPipeline;
import java.io.File;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import org.bukkit.Location;
import org.bukkit.command.PluginCommand;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

/**
 * Chronicle composition root.
 *
 * <p>This class only wires services and owns their lifecycle; behaviour lives in the
 * subsystem classes. Optional integrations are attached after the core is running so a
 * missing integration can never prevent logging from starting.</p>
 */
public final class ChroniclePlugin extends JavaPlugin {

    private volatile ChronicleConfig config;
    private Messages messages;
    private Database database;
    private EventStore eventStore;
    private LoggingPipeline pipeline;
    private Attribution attribution;
    private Recorder recorder;
    private OperationJournal journal;
    private RecoveryEngine recoveryEngine;
    private InspectorService inspector;
    private InventoryListener inventoryListener;
    private ExecutorService dbExecutor;
    private final List<ChronicleAPI.LogSubscriber> subscribers = new CopyOnWriteArrayList<>();
    private dev.chronicle.integration.WorldEditIntegration worldEdit;
    private dev.chronicle.integration.FaweIntegration fawe;
    private dev.chronicle.analytics.AnalyticsService analytics;
    private dev.chronicle.integrity.IntegrityService integrity;
    private dev.chronicle.checkpoint.CheckpointService checkpoints;
    private dev.chronicle.retention.RetentionService retention;
    private dev.chronicle.web.DashboardServer dashboard;
    private dev.chronicle.metrics.MetricsService metrics;
    private volatile boolean shuttingDown;

    @Override
    public void onEnable() {
        long start = System.nanoTime();
        if (isFolia()) {
            getLogger().severe("Folia detected. Chronicle requires region-aware scheduling, "
                    + "which is not implemented in this version. Disabling to avoid unsafe "
                    + "cross-region world access. See docs/COMPATIBILITY.md.");
            getServer().getPluginManager().disablePlugin(this);
            return;
        }
        saveDefaultConfig();
        if (!loadConfiguration()) {
            getServer().getPluginManager().disablePlugin(this);
            return;
        }
        messages = new Messages(this, getLogger(), config.locale);

        dbExecutor = Executors.newFixedThreadPool(2, runnable -> {
            Thread t = new Thread(runnable, "Chronicle-DB");
            t.setDaemon(false);
            return t;
        });

        try {
            database = openDatabase();
            database.initialize();
        } catch (Throwable t) {
            getLogger().severe("Database initialisation failed: " + t.getMessage());
            t.printStackTrace();
            getServer().getPluginManager().disablePlugin(this);
            return;
        }
        eventStore = new EventStore(database);
        eventStore.initialize();

        File spill = new File(getDataFolder(), "overflow.spill");
        pipeline = new LoggingPipeline(getLogger(), eventStore, spill, config.queueCapacity,
                config.batchSize, config.flushIntervalMs, config.saturationPolicy,
                config.blockTimeoutMs);
        pipeline.start();
        int replayed = pipeline.replaySpill();
        if (replayed > 0) {
            getLogger().info("Recovered " + replayed + " records from the overflow spill file.");
        }

        attribution = new Attribution();
        recorder = new Recorder(getLogger(), pipeline, attribution, config.serverId, config);
        // onEnable runs on the server thread, which is also the capture thread.
        recorder.registerCaptureThread();
        journal = new OperationJournal(database);
        int interrupted = journal.recoverInterrupted();
        // Claims must never outlive their operation. recoverInterrupted() has just moved
        // this server's abandoned operations to INTERRUPTED, which makes their claims
        // eligible; a live operation on another server sharing the database keeps its own.
        int released = eventStore.purgeStaleClaims();
        if (released > 0) {
            getLogger().info("Released " + released + " record claim(s) abandoned by a "
                    + "previous run; those records can be rolled back again");
        }
        if (interrupted > 0) {
            getLogger().warning(interrupted + " recovery operation(s) were interrupted by a "
                    + "previous shutdown. Their journal records were preserved and nothing "
                    + "was replayed automatically. Use /chronicle operations to list them, "
                    + "/chronicle resume <id> to verify the world and apply only the "
                    + "missing remainder, or /chronicle undo <id> to reverse them.");
        }
        recoveryEngine = new RecoveryEngine(this, eventStore, journal, dbExecutor, messages, config);
        inspector = new InspectorService(this, eventStore, messages);

        registerListeners();
        registerCommands();

        analytics = new dev.chronicle.analytics.AnalyticsService(this, database, config);
        integrity = new dev.chronicle.integrity.IntegrityService(database, journal, eventStore);
        checkpoints = new dev.chronicle.checkpoint.CheckpointService(this, database, config,
                messages);
        retention = new dev.chronicle.retention.RetentionService(this, database, config, messages);
        retention.start();
        metrics = new dev.chronicle.metrics.MetricsService(this, pipeline, recorder, database);
        metrics.start();

        attachIntegrations();
        ChronicleAPIProvider.register(new ApiImpl());

        if (config.dashboardEnabled) {
            dashboard = new dev.chronicle.web.DashboardServer(this, config, metrics, journal);
            dashboard.start();
        }

        long ms = (System.nanoTime() - start) / 1_000_000L;
        getLogger().info("Chronicle " + getDescription().getVersion() + " enabled in " + ms
                + "ms (backend=" + config.databaseType + ", server-id=" + config.serverId
                + ", locale=" + config.locale + ")");
    }

    private boolean isFolia() {
        try {
            Class.forName("io.papermc.paper.threadedregions.RegionizedServer");
            return true;
        } catch (ClassNotFoundException e) {
            return false;
        }
    }

    private boolean loadConfiguration() {
        reloadConfig();
        FileConfiguration yaml = getConfig();
        config = ChronicleConfig.load(getDataFolder(), yaml);
        for (String issue : config.validationIssues) {
            getLogger().warning("config: " + issue);
        }
        return true;
    }

    private Database openDatabase() {
        if ("mysql".equals(config.databaseType)) {
            // A driver jar the administrator drops in plugins/Chronicle/lib is used when
            // the server does not supply one. This makes MySQL usable on a hosted server
            // where the server's own libraries cannot be modified.
            return Database.mysql(getLogger(), config.mysqlHost, config.mysqlPort,
                    config.mysqlDatabase, config.mysqlUsername, config.mysqlPassword,
                    config.mysqlSsl, config.poolSize, config.tablePrefix,
                    new File(getDataFolder(), "lib"), config.mysqlLockWaitSeconds,
                    config.mysqlConnectTimeoutMs, config.mysqlSocketTimeoutMs);
        }
        return Database.sqlite(getLogger(), new File(getDataFolder(), config.sqliteFile),
                config.poolSize, config.tablePrefix);
    }

    private void registerListeners() {
        var pm = getServer().getPluginManager();
        pm.registerEvents(new BlockListener(recorder), this);
        pm.registerEvents(new EnvironmentListener(recorder), this);
        inventoryListener = new InventoryListener(recorder, this);
        pm.registerEvents(inventoryListener, this);
        pm.registerEvents(new EntityListener(recorder), this);
        pm.registerEvents(new PlayerListener(recorder), this);
        pm.registerEvents(inspector, this);
        dev.chronicle.gui.InvestigationGui.registerListener(this);
    }

    private void registerCommands() {
        PluginCommand command = getCommand("chronicle");
        if (command != null) {
            ChronicleCommand handler = new ChronicleCommand(this);
            command.setExecutor(handler);
            command.setTabCompleter(handler);
        } else {
            getLogger().severe("chronicle command is not declared in plugin.yml");
        }
    }

    private void attachIntegrations() {
        boolean fawePlugin = getServer().getPluginManager().getPlugin("FastAsyncWorldEdit") != null;
        boolean wePlugin = getServer().getPluginManager().getPlugin("WorldEdit") != null;
        if (!fawePlugin && !wePlugin) {
            return;
        }
        // Exactly one integration is ever attached. FAWE ships WorldEdit's own classes and
        // event bus, so attaching both would record every edit twice -- and under FAWE the
        // extent hook is discarded anyway unless an operator allowlists Chronicle, which
        // would then double-log. Mutual exclusion removes that failure mode by design.
        if (fawePlugin) {
            if (!config.faweEnabled) {
                getLogger().warning("FAWE detected but integrations.fawe is false;"
                        + " FAWE edits will NOT be captured.");
                return;
            }
            if (dev.chronicle.integration.FaweIntegration.isAvailable()) {
                try {
                    fawe = new dev.chronicle.integration.FaweIntegration(this, recorder);
                    fawe.attach();
                    getLogger().info("FAWE integration attached (batch-processor API).");
                    return;
                } catch (Throwable t) {
                    getLogger().warning("FAWE integration unavailable: " + t);
                    fawe = null;
                }
            } else {
                getLogger().warning("FAWE detected but its batch-processor API is missing;"
                        + " FAWE edits will NOT be captured. This build was verified against"
                        + " FAWE 2.16.x; see docs/COMPATIBILITY.md.");
            }
            return;
        }
        try {
            worldEdit = new dev.chronicle.integration.WorldEditIntegration(this, recorder);
            worldEdit.attach();
            getLogger().info("WorldEdit integration attached.");
        } catch (Throwable t) {
            getLogger().warning("WorldEdit integration unavailable: " + t);
            worldEdit = null;
        }
    }

    @Override
    public void onDisable() {
        shuttingDown = true;
        ChronicleAPIProvider.unregister();
        if (dashboard != null) {
            dashboard.stop();
        }
        if (retention != null) {
            retention.stop();
        }
        if (metrics != null) {
            metrics.stop();
        }
        if (recoveryEngine != null) {
            recoveryEngine.cancelAll();
        }
        if (worldEdit != null) {
            worldEdit.detach();
        }
        if (fawe != null) {
            fawe.detach();
        }
        if (pipeline != null) {
            pipeline.awaitIdle(5000);
            pipeline.close();
        }
        if (dbExecutor != null) {
            dbExecutor.shutdown();
            try {
                if (!dbExecutor.awaitTermination(10, TimeUnit.SECONDS)) {
                    dbExecutor.shutdownNow();
                }
            } catch (InterruptedException e) {
                dbExecutor.shutdownNow();
                Thread.currentThread().interrupt();
            }
        }
        if (database != null) {
            database.close();
        }
        if (inspector != null) {
            inspector.clear();
        }
        getLogger().info("Chronicle disabled; pending records flushed.");
    }

    // ------------------------------------------------------------------ accessors

    public ChronicleConfig chronicleConfig() {
        return config;
    }

    public Messages messages() {
        return messages;
    }

    public EventStore eventStore() {
        return eventStore;
    }

    public Database database() {
        return database;
    }

    public LoggingPipeline pipeline() {
        return pipeline;
    }

    public Recorder recorder() {
        return recorder;
    }

    public RecoveryEngine recovery() {
        return recoveryEngine;
    }

    public OperationJournal journal() {
        return journal;
    }

    public InspectorService inspector() {
        return inspector;
    }

    public ExecutorService dbExecutor() {
        return dbExecutor;
    }

    public dev.chronicle.analytics.AnalyticsService analytics() {
        return analytics;
    }

    public dev.chronicle.integrity.IntegrityService integrity() {
        return integrity;
    }

    public dev.chronicle.checkpoint.CheckpointService checkpoints() {
        return checkpoints;
    }

    public dev.chronicle.metrics.MetricsService metrics() {
        return metrics;
    }

    /**
     * The single retention service, shared by the scheduler and the manual purge command.
     * Constructing a second instance per command would bypass its running-state flag and
     * its purged-since-start counter, letting a manual purge overlap a scheduled one and
     * leaving the statistics blind to manual deletions.
     */
    public dev.chronicle.retention.RetentionService retention() {
        return retention;
    }

    public dev.chronicle.integration.WorldEditIntegration worldEditIntegration() {
        return worldEdit;
    }

    /** The FAWE integration, or null when FAWE is absent or disabled. */
    public dev.chronicle.integration.FaweIntegration faweIntegration() {
        return fawe;
    }

    public boolean isShuttingDown() {
        return shuttingDown;
    }

    /** Reloads configuration without disturbing in-flight operations. */
    public void reloadChronicle() {
        loadConfiguration();
        messages = new Messages(this, getLogger(), config.locale);
        recorder.updateConfig(config);
        recoveryEngine.updateConfig(config);
        if (retention != null) {
            retention.updateConfig(config);
        }
        if (checkpoints != null) {
            checkpoints.updateConfig(config);
        }
        getLogger().info("Configuration reloaded. Queue and database settings apply on restart.");
    }

    public void notifySubscribers(EventRow row) {
        for (ChronicleAPI.LogSubscriber subscriber : subscribers) {
            try {
                subscriber.onRecord(row);
            } catch (Throwable t) {
                getLogger().warning("API subscriber threw: " + t);
            }
        }
    }

    /** Default API implementation, delegating to the subsystems. */
    private final class ApiImpl implements ChronicleAPI {

        @Override
        public CompletableFuture<List<EventRow>> query(QuerySpec spec) {
            return CompletableFuture.supplyAsync(() -> eventStore.query(spec), dbExecutor);
        }

        @Override
        public CompletableFuture<Long> count(QuerySpec spec) {
            return CompletableFuture.supplyAsync(() -> eventStore.count(spec), dbExecutor);
        }

        @Override
        public CompletableFuture<RecoveryPlan> preview(QuerySpec spec, RecoveryPlan.Kind kind,
                                                       ConflictPolicy policy) {
            return recoveryEngine.plan(spec, kind, policy, config.maxBlocksPerOperation);
        }

        @Override
        public long scheduleRollback(QuerySpec spec, ConflictPolicy policy, String actorName) {
            RecoveryPlan plan = recoveryEngine.planSync(spec, RecoveryPlan.Kind.ROLLBACK, policy,
                    config.maxBlocksPerOperation);
            if (plan.applicableCount() == 0) {
                return -1;
            }
            RecoveryTask task = recoveryEngine.execute(plan, null, actorName, "");
            return task.operationId();
        }

        @Override
        public long scheduleRestore(QuerySpec spec, ConflictPolicy policy, String actorName) {
            RecoveryPlan plan = recoveryEngine.planSync(spec, RecoveryPlan.Kind.RESTORE, policy,
                    config.maxBlocksPerOperation);
            if (plan.applicableCount() == 0) {
                return -1;
            }
            return recoveryEngine.execute(plan, null, actorName, "").operationId();
        }

        @Override
        public boolean cancelOperation(long operationId) {
            return recoveryEngine.cancel(operationId);
        }

        @Override
        public OperationStatus operationStatus(long operationId) {
            for (RecoveryTask task : recoveryEngine.activeOperations()) {
                if (task.operationId() == operationId) {
                    return new OperationStatus(operationId, "RUNNING", task.appliedCount(),
                            task.totalCount(), true);
                }
            }
            OperationJournal.Operation op = journal.byId(operationId);
            if (op == null) {
                return null;
            }
            return new OperationStatus(op.id(), op.state(), op.applied(), op.applied(), false);
        }

        @Override
        public void log(String pluginName, String type, Location location, String message,
                        byte[] data) {
            recorder.custom(pluginName, type, location, pluginName, message, data);
        }

        @Override
        public void subscribe(LogSubscriber subscriber) {
            subscribers.add(subscriber);
        }

        @Override
        public void unsubscribe(LogSubscriber subscriber) {
            subscribers.remove(subscriber);
        }
    }
}
