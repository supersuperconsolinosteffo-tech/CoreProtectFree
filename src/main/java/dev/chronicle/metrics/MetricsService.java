package dev.chronicle.metrics;

import dev.chronicle.capture.Recorder;
import dev.chronicle.model.Category;
import dev.chronicle.storage.Database;
import dev.chronicle.storage.LoggingPipeline;
import java.lang.management.ManagementFactory;
import java.lang.management.MemoryMXBean;
import java.util.EnumMap;
import java.util.Map;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitTask;

/**
 * Lightweight, always-on operational metrics.
 *
 * <p>Sampling happens once per second on the server thread but only reads counters and
 * cheap JVM gauges; it performs no database work. The values are what {@code /chronicle
 * status} and the optional dashboard report.</p>
 */
public final class MetricsService {

    /** Immutable metrics snapshot. */
    public record Snapshot(long uptimeMs, long submitted, long written, long dropped,
                           long spilled, long replayed, long failedBatches,
                           int queueDepth, int overflowDepth, double lastBatchMs,
                           double eventsPerSecond, long heapUsedMb, long heapMaxMb,
                           double msptAverage, Map<Category, Long> byCategory,
                           long filtered, int poolSize) {
    }

    private final Plugin plugin;
    private final LoggingPipeline pipeline;
    private final Recorder recorder;
    private final Database database;
    private final MemoryMXBean memory = ManagementFactory.getMemoryMXBean();
    private final long startedAt = System.currentTimeMillis();

    private volatile Snapshot latest;
    private long lastSubmitted;
    private double eventsPerSecond;
    private BukkitTask task;

    public MetricsService(Plugin plugin, LoggingPipeline pipeline, Recorder recorder,
                          Database database) {
        this.plugin = plugin;
        this.pipeline = pipeline;
        this.recorder = recorder;
        this.database = database;
    }

    public void start() {
        task = plugin.getServer().getScheduler().runTaskTimer(plugin, this::sample, 20L, 20L);
    }

    public void stop() {
        if (task != null) {
            task.cancel();
            task = null;
        }
    }

    private void sample() {
        long submitted = pipeline.submittedCount();
        long delta = submitted - lastSubmitted;
        lastSubmitted = submitted;
        // Exponential moving average keeps the rate stable without storing a window.
        eventsPerSecond = eventsPerSecond * 0.7 + delta * 0.3;
        Map<Category, Long> byCategory = new EnumMap<>(Category.class);
        for (Category category : Category.values()) {
            byCategory.put(category, recorder.categoryCount(category));
        }
        double mspt = 0;
        try {
            mspt = plugin.getServer().getAverageTickTime();
        } catch (Throwable ignored) {
            // Not available on some forks; reported as zero rather than guessed.
        }
        latest = new Snapshot(System.currentTimeMillis() - startedAt, submitted,
                pipeline.writtenCount(), pipeline.droppedCount(), pipeline.spilledCount(),
                pipeline.replayedCount(), pipeline.failedBatchCount(), pipeline.queueDepth(),
                pipeline.overflowDepth(), pipeline.lastBatchMillis(), eventsPerSecond,
                memory.getHeapMemoryUsage().getUsed() / (1024 * 1024),
                memory.getHeapMemoryUsage().getMax() / (1024 * 1024),
                mspt, byCategory, recorder.filteredCount(), database.poolSize());
    }

    public Snapshot snapshot() {
        Snapshot s = latest;
        if (s != null) {
            return s;
        }
        Map<Category, Long> byCategory = new EnumMap<>(Category.class);
        for (Category category : Category.values()) {
            byCategory.put(category, recorder.categoryCount(category));
        }
        return new Snapshot(System.currentTimeMillis() - startedAt, pipeline.submittedCount(),
                pipeline.writtenCount(), pipeline.droppedCount(), pipeline.spilledCount(),
                pipeline.replayedCount(), pipeline.failedBatchCount(), pipeline.queueDepth(),
                pipeline.overflowDepth(), pipeline.lastBatchMillis(), 0,
                memory.getHeapMemoryUsage().getUsed() / (1024 * 1024),
                memory.getHeapMemoryUsage().getMax() / (1024 * 1024), 0, byCategory,
                recorder.filteredCount(), database.poolSize());
    }
}
