package dev.chronicle.storage;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.chronicle.model.Action;
import dev.chronicle.model.ActorKind;
import dev.chronicle.model.Category;
import dev.chronicle.model.LogEvent;
import java.io.File;
import java.nio.file.Path;
import java.sql.Statement;
import java.util.UUID;
import java.util.logging.Logger;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/**
 * The durability accounting must survive the paths that are not the happy path.
 *
 * <p>{@code awaitIdle} is defined as "every submitted record has reached a durable outcome",
 * and it is enforced by comparing {@code submitted} against the sum of the terminal
 * counters. That only works if <em>every</em> path settles a record exactly once. Three
 * paths did not:</p>
 *
 * <ul>
 *   <li>a record offered to a closed pipeline was counted as dropped but never as submitted,
 *       so the settled sum exceeded {@code submitted} permanently;</li>
 *   <li>a replay incremented {@code written} without incrementing {@code submitted}, so
 *       {@code written > submitted} after every spill/replay episode;</li>
 *   <li>a replay that recovered only some records reported them all as replayed.</li>
 * </ul>
 *
 * <p>Each is reproduced here against a real SQLite database, with a real engine-level insert
 * rejection rather than a mock, so the same catch/retry/spill code runs.</p>
 */
class PipelineSettlementTest {

    private static LogEvent event(long seq, int i) {
        LogEvent e = new LogEvent(Category.BLOCK, Action.PLACE);
        e.seq = seq;
        e.time = System.currentTimeMillis();
        e.server = "test";
        e.worldName = "world";
        e.worldUuid = new UUID(0, 1).toString();
        e.dimension = "NORMAL";
        e.x = i;
        e.y = 64;
        e.z = i;
        e.actor(ActorKind.PLAYER, "tester", new UUID(1, 1).toString());
        e.materials("minecraft:air", "minecraft:stone");
        e.cause("test");
        return e;
    }

    /**
     * submitted = written + queued + overflow + inFlight + spilled + dropped + replayFailed.
     *
     * <p>{@code replayFailed} is a terminal outcome of its own: the record was not
     * re-inserted, and the kept archive is its only copy. Omitting it from the sum would
     * make a failed replay look like 50 records vanishing.</p>
     */
    private static void assertReconciles(LoggingPipeline p, String when) {
        assertEquals(p.submittedCount(),
                p.writtenCount() + p.queueDepth() + p.overflowDepth() + p.inFlightCount()
                        + p.spilledCount() + p.droppedCount() + p.replayFailedCount(),
                "the accounting invariant must hold " + when);
    }

    private static void rejectInserts(Database db) throws Exception {
        db.writeAutoCommit(c -> {
            try (Statement st = c.createStatement()) {
                st.execute("CREATE TRIGGER chr_settle_fail BEFORE INSERT ON chr_event"
                        + " BEGIN SELECT RAISE(ABORT, 'settlement test rejection'); END");
            }
            return null;
        });
    }

    @Test
    void aRecordRefusedByAClosedPipelineIsStillAccountedFor(@TempDir Path dir) throws Exception {
        Logger log = Logger.getLogger("PipelineSettlementTest");
        Database db = Database.sqlite(log, dir.resolve("closed.db").toFile(), 2, "chr_");
        db.initialize();
        EventStore store = new EventStore(db);
        store.initialize();
        LoggingPipeline p = new LoggingPipeline(log, store, dir.resolve("closed.spill").toFile(),
                1000, 500, 20L, LoggingPipeline.SaturationPolicy.SPILL, 1000L);
        p.start();
        p.close();

        for (int i = 0; i < 10; i++) {
            p.submit(event(p.nextSequence(), i));
        }
        assertEquals(10, p.droppedCount(), "a refused record must be counted as dropped");
        assertReconciles(p, "after submission to a closed pipeline");
        assertTrue(p.isIdleNow(),
                "a refused record is settled, so it must not keep the pipeline busy forever");
        db.close();
    }

    @Test
    void aFailedReplayIsNeverReportedAsReplayed(@TempDir Path dir) throws Exception {
        Logger log = Logger.getLogger("PipelineSettlementTest");
        File file = dir.resolve("replay.db").toFile();
        File spill = dir.resolve("replay.spill").toFile();
        Database db = Database.sqlite(log, file, 2, "chr_");
        db.initialize();
        EventStore store = new EventStore(db);
        store.initialize();
        rejectInserts(db);

        // Produce a real spill file through the real failure path.
        LoggingPipeline writer = new LoggingPipeline(log, store, spill, 10_000, 500, 20L,
                LoggingPipeline.SaturationPolicy.SPILL, 1000L);
        writer.start();
        for (int i = 0; i < 50; i++) {
            writer.submit(event(writer.nextSequence(), i));
        }
        long deadline = System.currentTimeMillis() + 60_000;
        while (System.currentTimeMillis() < deadline && writer.spilledCount() < 50) {
            Thread.sleep(20);
        }
        assertEquals(50, writer.spilledCount(), "the rejected records must reach the disk");
        assertEquals(0, writer.droppedCount());
        writer.close();
        assertTrue(spill.length() > 0, "the spill file must hold the records");

        // A fresh pipeline replays them, and the engine rejects them again.
        LoggingPipeline replayer = new LoggingPipeline(log, store, spill, 10_000, 500, 20L,
                LoggingPipeline.SaturationPolicy.SPILL, 1000L);
        replayer.start();
        int ok = replayer.replaySpill();
        assertEquals(0, ok, "no record was re-inserted, so none may be reported as replayed");
        assertEquals(0, replayer.replayedCount());
        assertEquals(50, replayer.replayFailedCount(),
                "every unrecovered record must be counted as a replay failure, not hidden");
        assertEquals(50, replayer.submittedCount(),
                "a replay re-submits records; without this written would exceed submitted");
        assertReconciles(replayer, "after a failed replay");
        assertTrue(replayer.isIdleNow(),
                "a failed replay is a settled outcome, so idle must still be reachable");
        replayer.close();
        db.close();
    }

    @Test
    void aSuccessfulReplayKeepsSubmittedAheadOfWritten(@TempDir Path dir) throws Exception {
        Logger log = Logger.getLogger("PipelineSettlementTest");
        File file = dir.resolve("replay-ok.db").toFile();
        File spill = dir.resolve("replay-ok.spill").toFile();
        Database db = Database.sqlite(log, file, 2, "chr_");
        db.initialize();
        EventStore store = new EventStore(db);
        store.initialize();
        rejectInserts(db);

        LoggingPipeline writer = new LoggingPipeline(log, store, spill, 10_000, 500, 20L,
                LoggingPipeline.SaturationPolicy.SPILL, 1000L);
        writer.start();
        for (int i = 0; i < 40; i++) {
            writer.submit(event(writer.nextSequence(), i));
        }
        long deadline = System.currentTimeMillis() + 60_000;
        while (System.currentTimeMillis() < deadline && writer.spilledCount() < 40) {
            Thread.sleep(20);
        }
        assertEquals(40, writer.spilledCount());
        writer.close();

        // Lift the rejection: the replay must now succeed and stay reconciled.
        db.writeAutoCommit(c -> {
            try (Statement st = c.createStatement()) {
                st.execute("DROP TRIGGER chr_settle_fail");
            }
            return null;
        });
        LoggingPipeline replayer = new LoggingPipeline(log, store, spill, 10_000, 500, 20L,
                LoggingPipeline.SaturationPolicy.SPILL, 1000L);
        replayer.start();
        assertEquals(40, replayer.replaySpill());
        assertEquals(40, replayer.replayedCount());
        assertEquals(0, replayer.replayFailedCount());
        assertEquals(40, replayer.writtenCount());
        assertTrue(replayer.submittedCount() >= replayer.writtenCount(),
                "submitted must never fall below written, including across a replay");
        assertReconciles(replayer, "after a successful replay");
        assertTrue(replayer.awaitIdle(10_000));
        replayer.close();
        db.close();
    }

    @Test
    void pausingUnderLoadNeverLosesARecordSilently(@TempDir Path dir) throws Exception {
        Logger log = Logger.getLogger("PipelineSettlementTest");
        Database db = Database.sqlite(log, dir.resolve("paused.db").toFile(), 2, "chr_");
        db.initialize();
        EventStore store = new EventStore(db);
        store.initialize();
        // A small queue makes the paused writer's put-back fail often, which is the case
        // that used to discard a record through an ignored offer() return value.
        LoggingPipeline p = new LoggingPipeline(log, store, dir.resolve("paused.spill").toFile(),
                64, 16, 5L, LoggingPipeline.SaturationPolicy.SPILL, 50L);
        p.start();
        p.pause();
        Thread producer = new Thread(() -> {
            for (int i = 0; i < 3000; i++) {
                p.submit(event(p.nextSequence(), i));
            }
        }, "settlement-producer");
        producer.start();
        producer.join(60_000);
        p.resume();
        assertTrue(p.awaitIdle(60_000), "the pipeline must drain after resuming");
        assertReconciles(p, "after a pause/resume episode under load");
        assertEquals(p.submittedCount(),
                p.writtenCount() + p.spilledCount() + p.droppedCount()
                        + p.replayFailedCount(),
                "every record must be written, spilled or explicitly dropped -- never lost"
                        + " between the queue and the writer");
        p.close();
        db.close();
    }
}
