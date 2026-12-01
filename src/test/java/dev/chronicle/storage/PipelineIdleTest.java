package dev.chronicle.storage;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.chronicle.model.Action;
import dev.chronicle.model.ActorKind;
import dev.chronicle.model.Category;
import dev.chronicle.model.LogEvent;
import java.io.File;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.util.UUID;
import java.util.logging.Logger;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/**
 * {@code awaitIdle} must mean "everything submitted is committed", not "the queues look
 * empty".
 *
 * <p>The previous implementation slept a fixed 40 ms after seeing empty queues and
 * re-checked them. A batch that had been drained but was still inside its transaction was
 * counted in neither {@code queued} nor {@code written}, so the call returned {@code true}
 * with records uncommitted and the accounting invariant
 * {@code submitted = written + queued + spilled + dropped} was transiently false.</p>
 *
 * <p>That is not a theoretical race: the real-engine compatibility workflow reproduced it
 * against MariaDB 11.4, where a 500-row batch commit exceeded the sleep and D07 observed
 * {@code submitted=5000 written=4500 queued=0 spilled=0 dropped=0}.</p>
 *
 * <p>This test makes the window deterministic instead of timing-dependent. An external
 * SQLite connection takes the write lock, so the writer's transaction is guaranteed to be
 * in flight while the assertions run. The old implementation fails the first assertion;
 * that is the negative control.</p>
 */
class PipelineIdleTest {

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

    @Test
    void awaitIdleDoesNotReportIdleWhileABatchIsCommitting(@TempDir Path dir) throws Exception {
        File file = dir.resolve("idle.db").toFile();
        Logger log = Logger.getLogger("PipelineIdleTest");
        Database db = Database.sqlite(log, file, 2, "chr_");
        db.initialize();
        EventStore store = new EventStore(db);
        store.initialize();
        File spill = dir.resolve("idle-spill.log").toFile();
        LoggingPipeline pipeline = new LoggingPipeline(log, store, spill, 10_000, 500, 20L,
                LoggingPipeline.SaturationPolicy.SPILL, 1000L);
        pipeline.start();

        // Hold the SQLite write lock from a connection outside the pool. WAL allows
        // readers alongside one writer, so this blocks the writer's transaction without
        // blocking the pipeline's own bookkeeping.
        try (Connection blocker = DriverManager.getConnection("jdbc:sqlite:"
                + file.getAbsolutePath())) {
            // Standard JDBC transaction control rather than raw BEGIN/COMMIT, which some
            // driver versions reject while autoCommit is true. The UPDATE takes the WAL
            // write lock, which is what blocks the pipeline's writer.
            blocker.setAutoCommit(false);
            try (Statement st = blocker.createStatement()) {
                st.execute("PRAGMA busy_timeout=15000");
                st.execute("UPDATE chr_meta SET v = v WHERE k = 'schema_version'");
            }

            for (int i = 0; i < 400; i++) {
                pipeline.submit(event(pipeline.nextSequence(), i));
            }

            // Wait until the writer has drained a batch and is inside its transaction.
            // The queue is NOT expected to be empty: with the writer blocked on the lock it
            // cannot drain further, and asserting otherwise was this test's own first
            // defect. What matters is that a batch is in flight, which is the state the old
            // implementation mistook for idle once the queues happened to look empty.
            long deadline = System.currentTimeMillis() + 15_000;
            while (System.currentTimeMillis() < deadline && pipeline.inFlightCount() == 0) {
                Thread.sleep(10);
            }
            assertTrue(pipeline.inFlightCount() > 0,
                    "writer never entered a batch; the test would be vacuous");

            assertFalse(pipeline.awaitIdle(400),
                    "awaitIdle reported idle while a batch was still committing");
            assertEquals(400, pipeline.submittedCount());
            assertEquals(400, pipeline.writtenCount() + pipeline.queueDepth()
                            + pipeline.overflowDepth() + pipeline.inFlightCount()
                            + pipeline.spilledCount() + pipeline.droppedCount(),
                    "the accounting invariant must hold at every instant, including"
                            + " mid-transaction");

            blocker.commit();
        }

        assertTrue(pipeline.awaitIdle(30_000), "pipeline never became idle after release");
        assertEquals(0, pipeline.inFlightCount());
        assertEquals(400, pipeline.writtenCount(), "every submitted record must be written");
        assertEquals(0, pipeline.droppedCount());
        assertEquals(0, pipeline.spilledCount());
        pipeline.close();
        db.close();
    }

    @Test
    void idleIsTrueForAPipelineThatNeverReceivedAnything(@TempDir Path dir) throws Exception {
        Logger log = Logger.getLogger("PipelineIdleTest");
        Database db = Database.sqlite(log, dir.resolve("empty.db").toFile(), 2, "chr_");
        db.initialize();
        EventStore store = new EventStore(db);
        store.initialize();
        LoggingPipeline pipeline = new LoggingPipeline(log, store,
                dir.resolve("empty-spill.log").toFile(), 1000, 500, 20L,
                LoggingPipeline.SaturationPolicy.SPILL, 1000L);
        pipeline.start();
        assertTrue(pipeline.awaitIdle(2000), "an untouched pipeline is idle");
        assertEquals(0, pipeline.inFlightCount());
        pipeline.close();
        db.close();
    }
}
