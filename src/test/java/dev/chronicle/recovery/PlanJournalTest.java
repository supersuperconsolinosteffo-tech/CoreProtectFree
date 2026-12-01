package dev.chronicle.recovery;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.chronicle.storage.Database;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/**
 * The operation journal must record intended work, not only completed work.
 *
 * <p>The first resume implementation read every journal row and asked the world whether
 * each change was present. Because the journal was written <em>after</em> a change was
 * applied, every row it could see was already satisfied: the remainder of an interrupted
 * operation existed nowhere, so {@code resume} reported "nothing to do" while thousands of
 * blocks were still unrestored. The feature could not work, and no amount of world
 * verification could fix it.</p>
 *
 * <p>These tests pin the write-ahead contract that makes a remainder exist at all. They run
 * against the real {@link Database} and {@link OperationJournal} on SQLite — no mocks, no
 * substituted SQL — and include a crash (close and reopen) plus a negative control that
 * reproduces the old behaviour and shows it yields an empty remainder.</p>
 */
class PlanJournalTest {

    private static byte[] image(String s) {
        return s.getBytes(StandardCharsets.UTF_8);
    }

    private static OperationJournal.JournalRecord byId(OperationJournal journal, long op,
                                                       long rowId) {
        for (OperationJournal.JournalRecord rec : journal.records(op)) {
            if (rec.id() == rowId) {
                return rec;
            }
        }
        throw new AssertionError("journal row " + rowId + " is missing");
    }

    private static OperationJournal.PlanRecord plan(int i) {
        return new OperationJournal.PlanRecord(1000 + i, 1, i, 64, i, 0,
                image("bricks-" + i), image("air-" + i));
    }

    @Test
    void unappliedPlanRowsAreTheRemainderAndSurviveACrash(@TempDir Path dir) throws Exception {
        File file = dir.resolve("plan.db").toFile();
        Logger log = Logger.getLogger("PlanJournalTest");
        Database db = Database.sqlite(log, file, 2, "chr_");
        db.initialize();
        OperationJournal journal = new OperationJournal(db);
        long op = journal.begin("ROLLBACK", "tester", "", "u:tester");
        journal.markRunning(op);

        List<OperationJournal.PlanRecord> plan = new ArrayList<>();
        for (int i = 0; i < 50; i++) {
            plan.add(plan(i));
        }
        journal.writePlan(op, plan);

        // Before anything is applied the whole plan is outstanding. This is the state a
        // crash immediately after planning must leave behind.
        assertEquals(50, journal.pendingRecords(op).size(),
                "a freshly written plan must be entirely pending");
        assertEquals(50, journal.recordCount(op));
        for (OperationJournal.JournalRecord rec : journal.records(op)) {
            assertFalse(rec.applied(), "no plan row may be marked applied before it is applied");
        }

        // Plan order must be preserved: a remainder is applied in the order the original
        // operation would have used, not newest-first as history display orders it.
        List<Long> ids = journal.recordIds(op);
        assertEquals(50, ids.size());
        List<OperationJournal.JournalRecord> pending = journal.pendingRecords(op);
        for (int i = 0; i < 50; i++) {
            assertEquals(i, pending.get(i).x(), "pending rows must be in plan order");
            assertEquals(ids.get(i), pending.get(i).id());
        }

        // Apply the first 20. The images were written with the plan, so the common case
        // updates only the flag.
        List<OperationJournal.AppliedMark> marks = new ArrayList<>();
        for (int i = 0; i < 20; i++) {
            marks.add(new OperationJournal.AppliedMark(ids.get(i), null, null, false));
        }
        journal.markApplied(op, marks);
        assertEquals(30, journal.pendingRecords(op).size(), "the remainder must shrink");
        assertEquals(20, journal.pendingRecords(op).get(0).x(),
                "the remainder must start at the first unapplied row");
        assertArrayEquals(image("bricks-0"), byId(journal, op, ids.get(0)).before(),
                "flagging a row must not rewrite its images");

        // A row whose observed state differed from the plan must have its images corrected,
        // so undo reverses to what was really there rather than to what was expected.
        journal.markApplied(op, List.of(new OperationJournal.AppliedMark(
                ids.get(20), image("observed-before"), image("observed-after"), true)));
        assertEquals(29, journal.pendingRecords(op).size());
        OperationJournal.JournalRecord corrected = byId(journal, op, ids.get(20));
        assertTrue(corrected.applied());
        assertArrayEquals(image("observed-before"), corrected.before());
        assertArrayEquals(image("observed-after"), corrected.after());

        // Crash: close the database and reopen it. The remainder must still be there.
        db.close();
        Database reopened = Database.sqlite(log, file, 2, "chr_");
        reopened.initialize();
        OperationJournal after = new OperationJournal(reopened);
        List<OperationJournal.JournalRecord> survived = after.pendingRecords(op);
        assertEquals(29, survived.size(), "the remainder must be durable across a restart");
        assertEquals(21, survived.get(0).x(), "the first pending row must be x=21");
        for (OperationJournal.JournalRecord rec : survived) {
            assertFalse(rec.applied());
            assertArrayEquals(image("bricks-" + rec.x()), rec.before(),
                    "a pending row must still carry the state it expects to find");
            assertArrayEquals(image("air-" + rec.x()), rec.after(),
                    "a pending row must still carry the state it intends to leave");
        }
        reopened.close();
    }

    @Test
    void anApplyOnlyJournalHasNoRemainderWhichIsWhyResumeCouldNotWork(@TempDir Path dir)
            throws Exception {
        // Negative control. This reproduces the previous behaviour exactly: rows written
        // only after the change was applied. The remainder is empty even though most of
        // the operation never ran, which is the defect the write-ahead plan fixes.
        File file = dir.resolve("applyonly.db").toFile();
        Logger log = Logger.getLogger("PlanJournalTest");
        Database db = Database.sqlite(log, file, 2, "chr_");
        db.initialize();
        OperationJournal journal = new OperationJournal(db);
        long op = journal.begin("ROLLBACK", "tester", "", "u:tester");
        journal.markRunning(op);

        List<OperationJournal.PendingRecord> appliedOnly = new ArrayList<>();
        for (int i = 0; i < 20; i++) {
            appliedOnly.add(new OperationJournal.PendingRecord(1000 + i, 1, i, 64, i, 0,
                    image("bricks-" + i), image("air-" + i), true));
        }
        journal.flushRecords(op, appliedOnly);

        assertEquals(20, journal.recordCount(op), "the applied work is journalled");
        assertEquals(0, journal.pendingRecords(op).size(),
                "an apply-only journal records no intended work, so there is no remainder"
                        + " to resume -- this is the defect, asserted so it cannot return");
        db.close();
    }
}
