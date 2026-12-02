package dev.chronicle.recovery;

import dev.chronicle.storage.Database;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Durable, append-only journal of every administrative recovery operation.
 *
 * <p>Each operation stores a per-record before/after image, which is what makes true undo,
 * crash resume and independent auditing possible. Operations are hash chained so accidental
 * corruption or after-the-fact edits are detectable.</p>
 *
 * <p><b>Security scope:</b> the chain detects modification, it does not prevent it. An
 * attacker who controls both the database and the process can recompute the whole chain.
 * This is tamper <em>evidence</em>, not tamper proofing.</p>
 */
public final class OperationJournal {

    public static final String STATE_PENDING = "PENDING";
    public static final String STATE_RUNNING = "RUNNING";
    public static final String STATE_COMPLETED = "COMPLETED";
    public static final String STATE_CANCELLED = "CANCELLED";
    public static final String STATE_ABORTED = "ABORTED";
    public static final String STATE_FAILED = "FAILED";
    public static final String STATE_INTERRUPTED = "INTERRUPTED";

    public record Operation(long id, String uuid, String kind, String actor, String actorUuid,
                            long created, long started, long finished, String state,
                            String params, String summary, int applied, int skipped,
                            int conflicts, String prevHash, String hash, String outcomeHash,
                            int hashVersion) {
    }

    public record JournalRecord(long id, long operationId, long eventId, int worldId,
                                int x, int y, int z, int category,
                                byte[] before, byte[] after, boolean applied) {
    }

    /** One buffered change image awaiting flush. */
    public record PendingRecord(long eventId, int worldId, int x, int y, int z, int category,
                                byte[] before, byte[] after, boolean applied) {
    }

    private final Database db;

    public OperationJournal(Database db) {
        this.db = db;
    }

    public long begin(String kind, String actor, String actorUuid, String params) {
        String uuid = UUID.randomUUID().toString();
        long created = System.currentTimeMillis();
        return db.write(c -> {
            String prevHash = lastHash(c);
            String hash = computeHash(prevHash, uuid, kind, actor, created, params);
            try (PreparedStatement ps = c.prepareStatement("INSERT INTO " + db.table("operation")
                    + " (uuid, kind, actor, actor_uuid, created, started, finished, state,"
                    + " params, summary, applied, skipped, conflicts, prev_hash, hash,"
                    + " hash_version) VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,2)",
                    Statement.RETURN_GENERATED_KEYS)) {
                int i = 1;
                ps.setString(i++, uuid);
                ps.setString(i++, kind);
                ps.setString(i++, actor);
                ps.setString(i++, actorUuid == null ? "" : actorUuid);
                ps.setLong(i++, created);
                ps.setLong(i++, 0L);
                ps.setLong(i++, 0L);
                ps.setString(i++, STATE_PENDING);
                ps.setString(i++, params);
                ps.setString(i++, "");
                ps.setInt(i++, 0);
                ps.setInt(i++, 0);
                ps.setInt(i++, 0);
                ps.setString(i++, prevHash);
                ps.setString(i, hash);
                ps.executeUpdate();
                try (ResultSet keys = ps.getGeneratedKeys()) {
                    if (keys.next()) {
                        return keys.getLong(1);
                    }
                }
            }
            throw new SQLException("operation insert returned no key");
        });
    }

    private String lastHash(java.sql.Connection c) throws SQLException {
        try (Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT hash FROM " + db.table("operation")
                     + " ORDER BY id DESC LIMIT 1")) {
            return rs.next() ? rs.getString(1) : genesis();
        }
    }

    private static String genesis() {
        return "0".repeat(64);
    }

    public void markRunning(long id) {
        db.write(c -> {
            try (PreparedStatement ps = c.prepareStatement("UPDATE " + db.table("operation")
                    + " SET state = ?, started = ? WHERE id = ?")) {
                ps.setString(1, STATE_RUNNING);
                ps.setLong(2, System.currentTimeMillis());
                ps.setLong(3, id);
                ps.executeUpdate();
            }
            return null;
        });
    }

    /**
     * One planned change, written <b>before</b> it is applied.
     *
     * <p>{@code before} is the state the operation expects to find, {@code after} the state
     * it intends to leave behind. Both are needed to verify a remainder later: with only
     * the target, a position that something else changed would be indistinguishable from
     * one that was never touched.</p>
     */
    public record PlanRecord(long eventId, int worldId, int x, int y, int z, int category,
                             byte[] before, byte[] after) {
    }

    /** A plan row that has been applied, with the state actually observed. */
    public record AppliedMark(long rowId, byte[] before, byte[] after, boolean imagesDiffer) {
    }

    /**
     * Writes an operation's whole plan ahead of application, every row {@code applied = 0}.
     *
     * <p>This is what makes an interrupted operation resumable. The previous journal recorded
     * only changes that had <em>already</em> been applied, so the remainder existed nowhere:
     * a resume found every journalled position already correct and concluded there was
     * nothing to do, while thousands of blocks were still unrestored. A write-ahead plan is
     * the only record of intended work that survives a crash mid-operation.</p>
     *
     * <p>Rows are inserted in plan order by a single writer, so {@link #recordIds} can map
     * them back to work items by ordinal without relying on driver-generated-key behaviour,
     * which differs between SQLite and MySQL under batch rewriting.</p>
     */
    public void writePlan(long operationId, List<PlanRecord> plan) {
        if (plan.isEmpty()) {
            return;
        }
        db.write(c -> {
            try (PreparedStatement ps = c.prepareStatement("INSERT INTO "
                    + db.table("operation_record")
                    + " (op, event_id, world, x, y, z, category, before_image, after_image, applied)"
                    + " VALUES(?,?,?,?,?,?,?,?,?,0)")) {
                int n = 0;
                for (PlanRecord r : plan) {
                    int i = 1;
                    ps.setLong(i++, operationId);
                    ps.setLong(i++, r.eventId());
                    ps.setInt(i++, r.worldId());
                    ps.setInt(i++, r.x());
                    ps.setInt(i++, r.y());
                    ps.setInt(i++, r.z());
                    ps.setInt(i++, r.category());
                    ps.setBytes(i++, r.before());
                    ps.setBytes(i, r.after());
                    ps.addBatch();
                    if (++n % 1000 == 0) {
                        ps.executeBatch();
                    }
                }
                ps.executeBatch();
            }
            return null;
        });
    }

    /** Row ids for an operation in insertion (plan) order. */
    public List<Long> recordIds(long operationId) {
        return db.read(c -> {
            try (PreparedStatement ps = c.prepareStatement("SELECT id FROM "
                    + db.table("operation_record") + " WHERE op = ? ORDER BY id")) {
                ps.setLong(1, operationId);
                try (ResultSet rs = ps.executeQuery()) {
                    List<Long> out = new ArrayList<>();
                    while (rs.next()) {
                        out.add(rs.getLong(1));
                    }
                    return out;
                }
            }
        });
    }

    /**
     * Marks plan rows applied.
     *
     * <p>The common case updates a single integer: the images were already written with the
     * plan, so they are not rewritten. Images are updated only when the observed state
     * differed from what the plan expected -- a world that drifted under an overwriting
     * policy -- so {@code undo} still reverses to what was really there.</p>
     */
    public void markApplied(long operationId, List<AppliedMark> marks) {
        if (marks.isEmpty()) {
            return;
        }
        db.write(c -> {
            try (PreparedStatement flag = c.prepareStatement("UPDATE "
                    + db.table("operation_record") + " SET applied = 1 WHERE id = ? AND op = ?");
                 PreparedStatement full = c.prepareStatement("UPDATE "
                    + db.table("operation_record")
                    + " SET applied = 1, before_image = ?, after_image = ?"
                    + " WHERE id = ? AND op = ?")) {
                int n = 0;
                for (AppliedMark m : marks) {
                    if (++n % 1000 == 0) {
                        flag.executeBatch();
                        full.executeBatch();
                    }
                    if (m.imagesDiffer()) {
                        int i = 1;
                        full.setBytes(i++, m.before());
                        full.setBytes(i++, m.after());
                        full.setLong(i++, m.rowId());
                        full.setLong(i, operationId);
                        full.addBatch();
                    } else {
                        flag.setLong(1, m.rowId());
                        flag.setLong(2, operationId);
                        flag.addBatch();
                    }
                }
                flag.executeBatch();
                full.executeBatch();
            }
            return null;
        });
    }

    /**
     * Every plan row for an operation, in plan order, regardless of its applied flag.
     *
     * <p>Resume must verify <b>all</b> of them, not only the unflagged ones. The journal is
     * committed synchronously; the Minecraft world is saved periodically. A hard crash can
     * therefore lose world changes that were already flagged applied, leaving the flag
     * ahead of reality. Trusting the flag would silently leave those positions unrestored.
     * The world is the authority; the flag is only a progress marker.</p>
     *
     * <p>Ascending, unlike {@link #records}: a remainder must be applied in the same order
     * as the original plan, and {@code records} is newest-first for history display.</p>
     */
    public List<JournalRecord> planRecords(long operationId) {
        return db.read(c -> {
            try (PreparedStatement ps = c.prepareStatement("SELECT * FROM "
                    + db.table("operation_record") + " WHERE op = ? ORDER BY id")) {
                ps.setLong(1, operationId);
                try (ResultSet rs = ps.executeQuery()) {
                    List<JournalRecord> out = new ArrayList<>();
                    while (rs.next()) {
                        out.add(new JournalRecord(rs.getLong("id"), rs.getLong("op"),
                                rs.getLong("event_id"), rs.getInt("world"), rs.getInt("x"),
                                rs.getInt("y"), rs.getInt("z"), rs.getInt("category"),
                                rs.getBytes("before_image"), rs.getBytes("after_image"),
                                rs.getInt("applied") != 0));
                    }
                    return out;
                }
            }
        });
    }

    /**
     * An operation's unapplied plan rows, in plan order.
     *
     * <p>Ascending, unlike {@link #records}: a remainder must be applied in the same order
     * as the original plan, and {@code records} is newest-first for history display.</p>
     */
    public List<JournalRecord> pendingRecords(long operationId) {
        return db.read(c -> {
            try (PreparedStatement ps = c.prepareStatement("SELECT * FROM "
                    + db.table("operation_record")
                    + " WHERE op = ? AND applied = 0 ORDER BY id")) {
                ps.setLong(1, operationId);
                try (ResultSet rs = ps.executeQuery()) {
                    List<JournalRecord> out = new ArrayList<>();
                    while (rs.next()) {
                        out.add(new JournalRecord(rs.getLong("id"), rs.getLong("op"),
                                rs.getLong("event_id"), rs.getInt("world"), rs.getInt("x"),
                                rs.getInt("y"), rs.getInt("z"), rs.getInt("category"),
                                rs.getBytes("before_image"), rs.getBytes("after_image"),
                                false));
                    }
                    return out;
                }
            }
        });
    }

    public void flushRecords(long operationId, List<PendingRecord> records) {
        if (records.isEmpty()) {
            return;
        }
        db.write(c -> {
            try (PreparedStatement ps = c.prepareStatement("INSERT INTO "
                    + db.table("operation_record")
                    + " (op, event_id, world, x, y, z, category, before_image, after_image, applied)"
                    + " VALUES(?,?,?,?,?,?,?,?,?,?)")) {
                for (PendingRecord r : records) {
                    int i = 1;
                    ps.setLong(i++, operationId);
                    ps.setLong(i++, r.eventId());
                    ps.setInt(i++, r.worldId());
                    ps.setInt(i++, r.x());
                    ps.setInt(i++, r.y());
                    ps.setInt(i++, r.z());
                    ps.setInt(i++, r.category());
                    ps.setBytes(i++, r.before());
                    ps.setBytes(i++, r.after());
                    ps.setInt(i, r.applied() ? 1 : 0);
                    ps.addBatch();
                }
                ps.executeBatch();
            }
            return null;
        });
    }

    public void finish(long id, String state, int applied, int skipped, int conflicts,
                       String summary) {
        finish(id, state, applied, skipped, conflicts, 0, summary);
    }

    /**
     * Records the terminal state, including how many records were unavailable because
     * another operation owned them.
     *
     * <p>{@code unavailable} is kept separate from {@code skipped} and {@code conflicts}:
     * "another operation is applying this right now" is a different fact from "a newer
     * edit superseded it", and collapsing them would let a blocked operation look like a
     * clean success.</p>
     */
    public void finish(long id, String state, int applied, int skipped, int conflicts,
                       int unavailable, String summary) {
        db.write(c -> {
            Operation op = readOperation(c, id);
            if (op == null) {
                return null;
            }
            String outcome = computeOutcomeHash(op.uuid(), state, applied, skipped, conflicts,
                    summary);
            try (PreparedStatement ps = c.prepareStatement("UPDATE " + db.table("operation")
                    + " SET state = ?, finished = ?, applied = ?, skipped = ?, conflicts = ?,"
                    + " unavailable = ?, summary = ?, outcome_hash = ? WHERE id = ?")) {
                int i = 1;
                ps.setString(i++, state);
                ps.setLong(i++, System.currentTimeMillis());
                ps.setInt(i++, applied);
                ps.setInt(i++, skipped);
                ps.setInt(i++, conflicts);
                ps.setInt(i++, unavailable);
                ps.setString(i++, summary == null ? "" : summary);
                ps.setString(i++, outcome);
                ps.setLong(i, id);
                ps.executeUpdate();
            }
            return null;
        });
    }

    public Operation byId(long id) {
        return db.read(c -> readOperation(c, id));
    }

    public Operation byUuid(String uuid) {
        return db.read(c -> {
            try (PreparedStatement ps = c.prepareStatement("SELECT id FROM "
                    + db.table("operation") + " WHERE uuid = ?")) {
                ps.setString(1, uuid);
                try (ResultSet rs = ps.executeQuery()) {
                    return rs.next() ? readOperation(c, rs.getLong(1)) : null;
                }
            }
        });
    }

    private Operation readOperation(java.sql.Connection c, long id) throws SQLException {
        try (PreparedStatement ps = c.prepareStatement("SELECT * FROM " + db.table("operation")
                + " WHERE id = ?")) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return null;
                }
                return new Operation(rs.getLong("id"), rs.getString("uuid"), rs.getString("kind"),
                        rs.getString("actor"), rs.getString("actor_uuid"), rs.getLong("created"),
                        rs.getLong("started"), rs.getLong("finished"), rs.getString("state"),
                        rs.getString("params"), rs.getString("summary"), rs.getInt("applied"),
                        rs.getInt("skipped"), rs.getInt("conflicts"), rs.getString("prev_hash"),
                        rs.getString("hash"), rs.getString("outcome_hash"),
                        rs.getInt("hash_version"));
            }
        }
    }

    public List<Operation> recent(int limit) {
        return db.read(c -> {
            try (PreparedStatement ps = c.prepareStatement("SELECT id FROM "
                    + db.table("operation") + " ORDER BY id DESC LIMIT ?")) {
                ps.setInt(1, limit);
                List<Long> ids = new ArrayList<>();
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        ids.add(rs.getLong(1));
                    }
                }
                List<Operation> out = new ArrayList<>();
                for (Long id : ids) {
                    Operation op = readOperation(c, id);
                    if (op != null) {
                        out.add(op);
                    }
                }
                return out;
            }
        });
    }

    public List<Operation> byState(String state) {
        return db.read(c -> {
            try (PreparedStatement ps = c.prepareStatement("SELECT id FROM "
                    + db.table("operation") + " WHERE state = ? ORDER BY id")) {
                ps.setString(1, state);
                List<Long> ids = new ArrayList<>();
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        ids.add(rs.getLong(1));
                    }
                }
                List<Operation> out = new ArrayList<>();
                for (Long id : ids) {
                    Operation op = readOperation(c, id);
                    if (op != null) {
                        out.add(op);
                    }
                }
                return out;
            }
        });
    }

    public List<JournalRecord> records(long operationId) {
        return db.read(c -> {
            try (PreparedStatement ps = c.prepareStatement("SELECT * FROM "
                    + db.table("operation_record") + " WHERE op = ? ORDER BY id DESC")) {
                ps.setLong(1, operationId);
                try (ResultSet rs = ps.executeQuery()) {
                    List<JournalRecord> out = new ArrayList<>();
                    while (rs.next()) {
                        out.add(new JournalRecord(rs.getLong("id"), rs.getLong("op"),
                                rs.getLong("event_id"), rs.getInt("world"), rs.getInt("x"),
                                rs.getInt("y"), rs.getInt("z"), rs.getInt("category"),
                                rs.getBytes("before_image"), rs.getBytes("after_image"),
                                rs.getInt("applied") != 0));
                    }
                    return out;
                }
            }
        });
    }

    public int recordCount(long operationId) {
        return db.read(c -> {
            try (PreparedStatement ps = c.prepareStatement("SELECT COUNT(*) FROM "
                    + db.table("operation_record") + " WHERE op = ?")) {
                ps.setLong(1, operationId);
                try (ResultSet rs = ps.executeQuery()) {
                    return rs.next() ? rs.getInt(1) : 0;
                }
            }
        });
    }

    /** Marks operations left RUNNING by a crash so they can be inspected or reversed. */
    public int recoverInterrupted() {
        List<Operation> running = byState(STATE_RUNNING);
        running.addAll(byState(STATE_PENDING));
        for (Operation op : running) {
            finish(op.id(), STATE_INTERRUPTED, op.applied(), op.skipped(), op.conflicts(),
                    "interrupted by server shutdown; journal preserved");
        }
        return running.size();
    }

    /**
     * Chained hash over the immutable identity of an operation.
     *
     * <p>Deliberately excludes the applied/skipped/conflict counters: those are rewritten
     * when the operation finishes, and including them would break the successor's
     * predecessor link whenever two operations overlap. The mutable outcome is sealed
     * separately by {@link #computeOutcomeHash}.</p>
     */
    public static String computeHash(String prevHash, String uuid, String kind, String actor,
                                     long created, String params) {
        String canonical = String.join("|", prevHash, uuid, kind, actor,
                Long.toString(created), params == null ? "" : params);
        return sha256(canonical);
    }

    /**
     * The v1 chained formula, retained so operations written before schema v2 stay
     * verifiable against the hash they were originally sealed with.
     */
    public static String computeHashV1(String prevHash, String uuid, String kind, String actor,
                                       long created, String params, int applied, int skipped,
                                       int conflicts) {
        return sha256(String.join("|", prevHash, uuid, kind, actor, Long.toString(created),
                params == null ? "" : params, Integer.toString(applied),
                Integer.toString(skipped), Integer.toString(conflicts)));
    }

    /** Seals the final outcome of an operation. Not part of the predecessor chain. */
    public static String computeOutcomeHash(String uuid, String state, int applied, int skipped,
                                            int conflicts, String summary) {
        String canonical = String.join("|", uuid, state, Integer.toString(applied),
                Integer.toString(skipped), Integer.toString(conflicts),
                summary == null ? "" : summary);
        return sha256(canonical);
    }

    private static String sha256(String canonical) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(canonical.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder(64);
            for (byte b : hash) {
                sb.append(Character.forDigit((b >> 4) & 0xF, 16));
                sb.append(Character.forDigit(b & 0xF, 16));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 unavailable", e);
        }
    }

    /** Walks the chain and reports the first broken link, or null when intact. */
    public String verifyChain() {
        List<Operation> all = db.read(c -> {
            try (Statement st = c.createStatement();
                 ResultSet rs = st.executeQuery("SELECT id FROM " + db.table("operation")
                         + " ORDER BY id ASC")) {
                List<Long> ids = new ArrayList<>();
                while (rs.next()) {
                    ids.add(rs.getLong(1));
                }
                List<Operation> ops = new ArrayList<>();
                for (Long id : ids) {
                    Operation op = readOperation(c, id);
                    if (op != null) {
                        ops.add(op);
                    }
                }
                return ops;
            }
        });
        String expectedPrev = genesis();
        for (Operation op : all) {
            if (!expectedPrev.equals(op.prevHash())) {
                return "operation " + op.id() + " has a broken predecessor link";
            }
            String recomputed = op.hashVersion() >= 2
                    ? computeHash(op.prevHash(), op.uuid(), op.kind(), op.actor(),
                            op.created(), op.params())
                    : computeHashV1(op.prevHash(), op.uuid(), op.kind(), op.actor(),
                            op.created(), op.params(), op.applied(), op.skipped(),
                            op.conflicts());
            if (!recomputed.equals(op.hash())) {
                return "operation " + op.id() + " hash mismatch (record was modified)";
            }
            // Rows written before schema v2 have no outcome seal; that is not corruption.
            if (op.outcomeHash() != null && !op.outcomeHash().isEmpty()) {
                String outcome = computeOutcomeHash(op.uuid(), op.state(), op.applied(),
                        op.skipped(), op.conflicts(), op.summary());
                if (!outcome.equals(op.outcomeHash())) {
                    return "operation " + op.id() + " outcome mismatch (counters were modified)";
                }
            }
            expectedPrev = op.hash();
        }
        return null;
    }

    public long count() {
        return db.tableCount("operation");
    }
}
