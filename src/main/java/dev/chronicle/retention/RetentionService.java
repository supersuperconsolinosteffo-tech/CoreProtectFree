package dev.chronicle.retention;

import dev.chronicle.command.TimeParser;
import dev.chronicle.config.ChronicleConfig;
import dev.chronicle.i18n.Messages;
import dev.chronicle.storage.Database;
import java.sql.PreparedStatement;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.concurrent.atomic.AtomicLong;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitTask;

/**
 * Scheduled retention ("auto purge").
 *
 * <p>Equivalent to CoreProtect's Patreon-only automatic purging, available here without a
 * donation key. Deletion happens in bounded chunks on a database worker so a large purge
 * never blocks the server thread or holds a long write transaction.</p>
 */
public final class RetentionService {

    private final Plugin plugin;
    private final Database db;
    private final Messages messages;
    private volatile ChronicleConfig config;
    private BukkitTask task;
    private final AtomicLong purgedSinceStart = new AtomicLong();
    private volatile long nextRunAt;
    private final java.util.concurrent.atomic.AtomicBoolean running =
            new java.util.concurrent.atomic.AtomicBoolean();

    public RetentionService(Plugin plugin, Database db, ChronicleConfig config, Messages messages) {
        this.plugin = plugin;
        this.db = db;
        this.config = config;
        this.messages = messages;
    }

    public void updateConfig(ChronicleConfig config) {
        this.config = config;
        schedule();
    }

    public void start() {
        schedule();
    }

    public void stop() {
        if (task != null) {
            task.cancel();
            task = null;
        }
    }

    private void schedule() {
        if (task != null) {
            task.cancel();
            task = null;
        }
        if (!config.retentionEnabled) {
            nextRunAt = 0;
            return;
        }
        long delayMs = computeDelayMs();
        nextRunAt = System.currentTimeMillis() + delayMs;
        long delayTicks = Math.max(20L, delayMs / 50L);
        // Re-check hourly; the actual purge only fires when the scheduled instant is reached.
        task = plugin.getServer().getScheduler().runTaskTimer(plugin, this::tick,
                Math.min(delayTicks, 72000L), 72000L);
        plugin.getLogger().info("Retention enabled: keeping " + config.retentionKeep
                + ", next run at " + java.time.Instant.ofEpochMilli(nextRunAt));
    }

    private long computeDelayMs() {
        LocalTime time;
        try {
            time = LocalTime.parse(config.retentionSchedule);
        } catch (RuntimeException e) {
            plugin.getLogger().warning("invalid retention.schedule '" + config.retentionSchedule
                    + "'; using 03:30");
            time = LocalTime.of(3, 30);
        }
        LocalDateTime now = LocalDateTime.now(ZoneId.systemDefault());
        LocalDateTime next = LocalDateTime.of(LocalDate.now(), time);
        if (!next.isAfter(now)) {
            next = next.plusDays(1);
        }
        return Duration.between(now, next).toMillis();
    }

    private void tick() {
        if (!config.retentionEnabled || running.get()) {
            return;
        }
        if (System.currentTimeMillis() < nextRunAt) {
            return;
        }
        nextRunAt = System.currentTimeMillis() + computeDelayMs();
        long keepMs = TimeParser.parseDuration(config.retentionKeep);
        if (keepMs < 0) {
            plugin.getLogger().warning("invalid retention.keep: " + config.retentionKeep);
            return;
        }
        long cutoff = System.currentTimeMillis() - keepMs;
        if (!running.compareAndSet(false, true)) {
            return;
        }
        plugin.getLogger().info("Retention purge starting (removing records older than "
                + config.retentionKeep + ")");
        ((dev.chronicle.ChroniclePlugin) plugin).dbExecutor().execute(() -> {
            try {
                long removed = purgeBefore(cutoff, config.retentionChunkSize);
                purgedSinceStart.addAndGet(removed);
                plugin.getLogger().info("Retention purge finished: " + removed
                        + " records removed. Next run at "
                        + java.time.Instant.ofEpochMilli(nextRunAt));
            } catch (Throwable t) {
                plugin.getLogger().severe("Retention purge failed: " + t);
            } finally {
                running.set(false);
            }
        });
    }

    /** Deletes history older than the cutoff in bounded batches. Returns rows removed. */
    public long purgeBefore(long cutoff, int chunkSize) {
        long total = 0;
        String delete = "DELETE FROM " + db.table("event") + " WHERE id IN (SELECT id FROM "
                + db.table("event") + " WHERE time < ? LIMIT " + Math.max(1, chunkSize) + ")";
        if (!db.dialect().isSqlite()) {
            // MySQL cannot reference the target table in a subquery; delete by range instead.
            delete = "DELETE FROM " + db.table("event") + " WHERE time < ? LIMIT "
                    + Math.max(1, chunkSize);
        }
        String sql = delete;
        while (true) {
            int removed = db.write(c -> {
                try (PreparedStatement ps = c.prepareStatement(sql)) {
                    ps.setLong(1, cutoff);
                    return ps.executeUpdate();
                }
            });
            total += removed;
            if (removed < chunkSize) {
                break;
            }
            try {
                // Yield between chunks so live logging is not starved.
                Thread.sleep(20L);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        db.write(c -> {
            try (PreparedStatement ps = c.prepareStatement("DELETE FROM " + db.table("activity")
                    + " WHERE day < ?")) {
                ps.setInt(1, (int) (cutoff / 86_400_000L));
                ps.executeUpdate();
            }
            return null;
        });
        return total;
    }

    /**
     * Runs an operator-requested purge through the same accounting and interlock as the
     * scheduled one.
     *
     * <p>The manual command used to build a throwaway {@code RetentionService}, which left
     * {@code running} false and the purged-since-start counter untouched: a scheduled
     * purge could start concurrently with a manual one, and {@code /chronicle status}
     * never reflected manual deletions. Both paths now share this instance.</p>
     *
     * @throws IllegalStateException if a purge is already in progress
     */
    public long purgeManual(long cutoff, int chunkSize) {
        if (!running.compareAndSet(false, true)) {
            throw new IllegalStateException("a purge is already running");
        }
        try {
            long removed = purgeBefore(cutoff, chunkSize);
            purgedSinceStart.addAndGet(removed);
            return removed;
        } finally {
            running.set(false);
        }
    }

    public long purgedSinceStart() {
        return purgedSinceStart.get();
    }

    public long nextRunAt() {
        return nextRunAt;
    }

    public boolean isRunning() {
        return running.get();
    }
}
