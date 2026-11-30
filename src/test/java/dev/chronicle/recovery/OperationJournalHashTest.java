package dev.chronicle.recovery;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Regression tests for the audit chain.
 *
 * <p>The chain must cover only immutable fields. An earlier version hashed the
 * applied/skipped/conflict counters, which {@code finish()} rewrites; two overlapping
 * operations then broke the successor's predecessor link. These tests pin that fix.</p>
 */
class OperationJournalHashTest {

    private static final String PREV = "a".repeat(64);
    private static final String UUID = "88ad2f7a-d3b0-48f4-9c3d-6610b72d5f18";

    private static String sha256(String s) throws Exception {
        byte[] d = MessageDigest.getInstance("SHA-256").digest(s.getBytes(StandardCharsets.UTF_8));
        StringBuilder sb = new StringBuilder();
        for (byte b : d) {
            sb.append(Character.forDigit((b >> 4) & 0xF, 16));
            sb.append(Character.forDigit(b & 0xF, 16));
        }
        return sb.toString();
    }

    @Test
    @DisplayName("the chained hash matches the documented canonical formula")
    void canonicalFormula() throws Exception {
        String expected = sha256(String.join("|", PREV, UUID, "ROLLBACK", "TestBot",
                "1795994606671", "u:TestBot r:24"));
        assertEquals(expected, OperationJournal.computeHash(PREV, UUID, "ROLLBACK",
                "TestBot", 1795994606671L, "u:TestBot r:24"));
    }

    @Test
    @DisplayName("the chained hash is stable across outcome changes (the concurrency fix)")
    void chainIgnoresMutableOutcome() {
        // Same identity, different eventual outcomes: the chain hash must not move,
        // otherwise a successor created mid-operation would be orphaned.
        String h = OperationJournal.computeHash(PREV, UUID, "ROLLBACK", "TestBot", 1L, "p");
        assertEquals(h, OperationJournal.computeHash(PREV, UUID, "ROLLBACK", "TestBot", 1L, "p"));
        // The outcome seal, by contrast, must change with the counters.
        String o1 = OperationJournal.computeOutcomeHash(UUID, "RUNNING", 0, 0, 0, "");
        String o2 = OperationJournal.computeOutcomeHash(UUID, "COMPLETED", 10, 2, 1, "done");
        assertNotEquals(o1, o2);
    }

    @Test
    @DisplayName("every identity field participates in the chain hash")
    void allIdentityFieldsMatter() {
        String base = OperationJournal.computeHash(PREV, UUID, "ROLLBACK", "TestBot", 1L, "p");
        assertNotEquals(base, OperationJournal.computeHash("b".repeat(64), UUID, "ROLLBACK",
                "TestBot", 1L, "p"));
        assertNotEquals(base, OperationJournal.computeHash(PREV, "other", "ROLLBACK",
                "TestBot", 1L, "p"));
        assertNotEquals(base, OperationJournal.computeHash(PREV, UUID, "RESTORE",
                "TestBot", 1L, "p"));
        assertNotEquals(base, OperationJournal.computeHash(PREV, UUID, "ROLLBACK",
                "OtherBot", 1L, "p"));
        assertNotEquals(base, OperationJournal.computeHash(PREV, UUID, "ROLLBACK",
                "TestBot", 2L, "p"));
        assertNotEquals(base, OperationJournal.computeHash(PREV, UUID, "ROLLBACK",
                "TestBot", 1L, "q"));
    }

    @Test
    @DisplayName("the outcome seal covers state, counters and summary")
    void outcomeSealCoversEverything() {
        String base = OperationJournal.computeOutcomeHash(UUID, "COMPLETED", 5, 0, 0, "s");
        assertNotEquals(base, OperationJournal.computeOutcomeHash(UUID, "INTERRUPTED", 5, 0, 0, "s"));
        assertNotEquals(base, OperationJournal.computeOutcomeHash(UUID, "COMPLETED", 6, 0, 0, "s"));
        assertNotEquals(base, OperationJournal.computeOutcomeHash(UUID, "COMPLETED", 5, 1, 0, "s"));
        assertNotEquals(base, OperationJournal.computeOutcomeHash(UUID, "COMPLETED", 5, 0, 1, "s"));
        assertNotEquals(base, OperationJournal.computeOutcomeHash(UUID, "COMPLETED", 5, 0, 0, "t"));
    }

    @Test
    @DisplayName("the legacy v1 formula is retained so migrated rows stay verifiable")
    void legacyFormulaRetained() throws Exception {
        String expected = sha256(String.join("|", PREV, UUID, "ROLLBACK", "TestBot", "1",
                "p", "5", "0", "0"));
        assertEquals(expected, OperationJournal.computeHashV1(PREV, UUID, "ROLLBACK",
                "TestBot", 1L, "p", 5, 0, 0));
        // v1 and v2 must differ, otherwise the version column would be meaningless.
        assertNotEquals(expected,
                OperationJournal.computeHash(PREV, UUID, "ROLLBACK", "TestBot", 1L, "p"));
    }

    @Test
    @DisplayName("null params and summary are canonicalised, not stringified as 'null'")
    void nullCanonicalisation() throws Exception {
        assertEquals(sha256(String.join("|", PREV, UUID, "ROLLBACK", "TestBot", "1", "")),
                OperationJournal.computeHash(PREV, UUID, "ROLLBACK", "TestBot", 1L, null));
        assertEquals(OperationJournal.computeOutcomeHash(UUID, "COMPLETED", 1, 0, 0, null),
                OperationJournal.computeOutcomeHash(UUID, "COMPLETED", 1, 0, 0, ""));
    }

    @Test
    @DisplayName("hashes are 64 lowercase hex characters")
    void hashShape() {
        String h = OperationJournal.computeHash(PREV, UUID, "ROLLBACK", "TestBot", 1L, "p");
        assertEquals(64, h.length());
        assertTrue(h.matches("[0-9a-f]{64}"));
    }

    @Test
    @DisplayName("conflict policy parsing is case-insensitive and falls back safely")
    void conflictPolicyParsing() {
        assertEquals(ConflictPolicy.OVERWRITE, ConflictPolicy.parse("overwrite", ConflictPolicy.SKIP));
        assertEquals(ConflictPolicy.ABORT, ConflictPolicy.parse(" ABORT ", ConflictPolicy.SKIP));
        // An unknown policy must never escalate to the destructive one.
        assertEquals(ConflictPolicy.SKIP, ConflictPolicy.parse("nonsense", ConflictPolicy.SKIP));
        assertEquals(ConflictPolicy.SKIP, ConflictPolicy.parse(null, ConflictPolicy.SKIP));
    }
}
