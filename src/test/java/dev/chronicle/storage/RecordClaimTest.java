package dev.chronicle.storage;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.chronicle.recovery.OperationJournal;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/**
 * A history record must never be applied by two recovery operations.
 *
 * <p>The defect these tests pin down: planning decided eligibility from a query snapshot
 * ({@code row.reverted()}), and the reverted flag was only written <em>after</em> a record
 * had been applied. Two operations that planned concurrently therefore both saw every
 * record as free and both applied the whole region — measured as 9,216 applies for a
 * 4,608-block volume, with both operations reporting COMPLETED and zero conflicts. The
 * window was the entire operation, so it was not a narrow race that faster hardware would
 * hide.</p>
 *
 * <p>Ownership is now taken in the database before anything is applied: {@code event_id} is
 * the primary key of {@code chr_claim} and the insert is an insert-ignore, so exactly one
 * operation can own a record. These tests use {@link CyclicBarrier} to make the contention
 * deterministic — every claimant is released at the same instant — rather than relying on
 * sleeps or favourable timing. They run against a real SQLite engine, and the same
 * scenarios run against MySQL 8.0, MySQL 8.4 and MariaDB 11.4 in the storage compatibility
 * verifier (D25-D33).</p>
 */
class RecordClaimTest {

    private static EventStore open(Database db) {
        db.initialize();
        EventStore store = new EventStore(db);
        store.initialize();
        return store;
    }

    private static Database sqlite(Path dir, String name) {
        return Database.sqlite(Logger.getLogger("RecordClaimTest"),
                dir.resolve(name).toFile(), 4, "chr_");
    }

    private static long operation(OperationJournal journal, String actor) {
        return journal.begin("ROLLBACK", actor, new UUID(1, 1).toString(), "test");
    }

    private static List<Long> ids(int from, int count) {
        List<Long> out = new ArrayList<>(count);
        for (int i = 0; i < count; i++) {
            out.add((long) (from + i));
        }
        return out;
    }

    /** Runs every claimant simultaneously and returns what each one actually owns. */
    private static List<Set<Long>> race(EventStore store, List<Long> operationIds,
                                        List<List<Long>> wanted) throws Exception {
        int n = operationIds.size();
        CyclicBarrier start = new CyclicBarrier(n);
        ExecutorService pool = Executors.newFixedThreadPool(n);
        List<Future<Set<Long>>> futures = new ArrayList<>(n);
        try {
            for (int i = 0; i < n; i++) {
                final long op = operationIds.get(i);
                final List<Long> mine = wanted.get(i);
                futures.add(pool.submit(() -> {
                    // Every worker waits here, so all claims are attempted at the same
                    // instant. No sleep is used anywhere in this test.
                    start.await(30, TimeUnit.SECONDS);
                    return store.claimRecords(mine, op);
                }));
            }
            List<Set<Long>> got = new ArrayList<>(n);
            for (Future<Set<Long>> f : futures) {
                got.add(f.get(60, TimeUnit.SECONDS));
            }
            return got;
        } finally {
            pool.shutdownNow();
        }
    }

    private static void assertOwnedExactlyOnce(List<Set<Long>> owners, int expectedTotal) {
        Set<Long> union = new HashSet<>();
        int summed = 0;
        for (Set<Long> s : owners) {
            summed += s.size();
            union.addAll(s);
        }
        assertEquals(expectedTotal, union.size(), "every record must be owned by someone");
        assertEquals(expectedTotal, summed,
                "no record may be owned twice: summed ownership must equal the record count");
    }

    @Test
    void twoOperationsOverExactlyTheSameRecordsCannotBothOwnThem(@TempDir Path dir)
            throws Exception {
        Database db = sqlite(dir, "same.db");
        EventStore store = open(db);
        OperationJournal journal = new OperationJournal(db);
        List<Long> records = ids(1, 500);
        long a = operation(journal, "adminA");
        long b = operation(journal, "adminB");

        List<Set<Long>> got = race(store, List.of(a, b), List.of(records, records));
        assertOwnedExactlyOnce(got, records.size());

        Set<Long> shared = new HashSet<>(got.get(0));
        shared.retainAll(got.get(1));
        assertTrue(shared.isEmpty(),
                "the two operations must have no record in common, got " + shared.size());
        // Exactly one of them owns everything; the other owns nothing and must not apply.
        assertTrue(got.get(0).size() == records.size() || got.get(1).size() == records.size(),
                "one operation must own the whole selection");
        db.close();
    }

    @Test
    void partialOverlapProtectsOnlyTheSharedRecords(@TempDir Path dir) throws Exception {
        Database db = sqlite(dir, "overlap.db");
        EventStore store = open(db);
        OperationJournal journal = new OperationJournal(db);
        // A owns 1..300, B owns 201..500. 201..300 is contested; the rest is not.
        List<Long> wantA = ids(1, 300);
        List<Long> wantB = ids(201, 300);
        long a = operation(journal, "adminA");
        long b = operation(journal, "adminB");

        List<Set<Long>> got = race(store, List.of(a, b), List.of(wantA, wantB));
        assertOwnedExactlyOnce(got, 500);

        Set<Long> exclusiveA = new HashSet<>(ids(1, 200));
        Set<Long> exclusiveB = new HashSet<>(ids(301, 200));
        assertTrue(got.get(0).containsAll(exclusiveA),
                "A's uncontested records must never be blocked by B");
        assertTrue(got.get(1).containsAll(exclusiveB),
                "B's uncontested records must never be blocked by A");
        for (long id : ids(201, 100)) {
            assertTrue(got.get(0).contains(id) ^ got.get(1).contains(id),
                    "contested record " + id + " must be owned by exactly one operation");
        }
        db.close();
    }

    @Test
    void independentSelectionsDoNotInterfereAtAll(@TempDir Path dir) throws Exception {
        Database db = sqlite(dir, "independent.db");
        EventStore store = open(db);
        OperationJournal journal = new OperationJournal(db);
        List<Long> wantA = ids(1, 200);
        List<Long> wantB = ids(1000, 200);
        long a = operation(journal, "adminA");
        long b = operation(journal, "adminB");

        List<Set<Long>> got = race(store, List.of(a, b), List.of(wantA, wantB));
        assertEquals(new HashSet<>(wantA), got.get(0), "A must own its whole selection");
        assertEquals(new HashSet<>(wantB), got.get(1), "B must own its whole selection");
        db.close();
    }

    @Test
    void eightConcurrentWorkersStillOwnEachRecordOnce(@TempDir Path dir) throws Exception {
        Database db = sqlite(dir, "workers.db");
        EventStore store = open(db);
        OperationJournal journal = new OperationJournal(db);
        List<Long> records = ids(1, 400);
        List<Long> ops = new ArrayList<>();
        List<List<Long>> wanted = new ArrayList<>();
        for (int i = 0; i < 8; i++) {
            ops.add(operation(journal, "worker" + i));
            wanted.add(records);
        }
        List<Set<Long>> got = race(store, ops, wanted);
        assertOwnedExactlyOnce(got, records.size());
        int winners = 0;
        for (Set<Long> s : got) {
            if (!s.isEmpty()) {
                winners++;
            }
        }
        assertEquals(1, winners, "exactly one worker may own the contested selection");
        db.close();
    }

    @Test
    void aFailedOperationReleasesItsClaimsSoTheWaiterCanProceed(@TempDir Path dir)
            throws Exception {
        Database db = sqlite(dir, "failed.db");
        EventStore store = open(db);
        OperationJournal journal = new OperationJournal(db);
        List<Long> records = ids(1, 100);
        long failing = operation(journal, "failing");
        long waiting = operation(journal, "waiting");

        assertEquals(records.size(), store.claimRecords(records, failing).size());
        assertTrue(store.claimRecords(records, waiting).isEmpty(),
                "while the first operation holds them, the waiter must get nothing");

        // The first operation fails. Its claims must be released, not left behind.
        journal.finish(failing, OperationJournal.STATE_FAILED, 0, 0, 0, 100, "injected failure");
        store.releaseClaims(failing);
        assertEquals(records.size(), store.claimRecords(records, waiting).size(),
                "a failed operation must not block the records for ever");
        db.close();
    }

    @Test
    void claimsAreReleasedOnCompletionAndCanBeClaimedAgain(@TempDir Path dir) throws Exception {
        Database db = sqlite(dir, "repeat.db");
        EventStore store = open(db);
        OperationJournal journal = new OperationJournal(db);
        List<Long> records = ids(1, 50);
        long first = operation(journal, "first");
        assertEquals(records.size(), store.claimRecords(records, first).size());
        journal.finish(first, OperationJournal.STATE_COMPLETED, 50, 0, 0, 0, "done");
        store.releaseClaims(first);

        long second = operation(journal, "second");
        assertEquals(records.size(), store.claimRecords(records, second).size(),
                "a completed operation must not leave the records permanently locked");
        // Releasing twice is harmless: finish() may run on more than one path.
        store.releaseClaims(second);
        store.releaseClaims(second);
        assertEquals(-1L, store.claimOwner(records.get(0)), "no owner after release");
        db.close();
    }

    @Test
    void restartReleasesAbandonedClaimsAndKeepsLiveOnes(@TempDir Path dir) throws Exception {
        Path file = dir.resolve("crash.db");
        Database db = Database.sqlite(Logger.getLogger("RecordClaimTest"), file.toFile(), 4,
                "chr_");
        EventStore store = open(db);
        OperationJournal journal = new OperationJournal(db);
        List<Long> abandoned = ids(1, 60);
        List<Long> liveElsewhere = ids(500, 60);
        long crashed = operation(journal, "crashed");
        long otherServer = operation(journal, "otherServer");
        store.claimRecords(abandoned, crashed);
        store.claimRecords(liveElsewhere, otherServer);
        journal.markRunning(crashed);
        journal.markRunning(otherServer);
        // The process dies here: no finish(), no release. Claims are still on disk.
        db.close();

        Database reopened = Database.sqlite(Logger.getLogger("RecordClaimTest"), file.toFile(),
                4, "chr_");
        EventStore store2 = open(reopened);
        OperationJournal journal2 = new OperationJournal(reopened);
        // Only the crashed server's operation is reconciled at startup. The other server
        // is still running, so its operation stays RUNNING and keeps its claims.
        journal2.finish(crashed, OperationJournal.STATE_INTERRUPTED, 0, 0, 0, 0,
                "interrupted by server shutdown");
        int released = store2.purgeStaleClaims();
        assertEquals(abandoned.size(), released,
                "every claim abandoned by the crash must be released");
        for (long id : abandoned) {
            assertEquals(-1L, store2.claimOwner(id), "abandoned record must be free again");
        }
        for (long id : liveElsewhere) {
            assertEquals(otherServer, store2.claimOwner(id),
                    "a live operation on another server must keep its claims");
        }
        long afterRestart = operation(journal2, "afterRestart");
        assertEquals(abandoned.size(), store2.claimRecords(abandoned, afterRestart).size(),
                "there must be no permanent lock after a restart");
        reopened.close();
    }

    @Test
    void anEmptySelectionClaimsNothingAndDoesNotTouchTheTable(@TempDir Path dir) {
        Database db = sqlite(dir, "empty.db");
        EventStore store = open(db);
        OperationJournal journal = new OperationJournal(db);
        long op = operation(journal, "empty");
        assertTrue(store.claimRecords(Collections.emptyList(), op).isEmpty());
        assertEquals(0, store.purgeStaleClaims(), "nothing to purge");
        assertFalse(store.claimOwner(1L) >= 0, "no claim was created");
        db.close();
    }
}
