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
                            int conflicts, String prevHash, String hash) {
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
            String hash = computeHash(prevHash, uuid, kind, actor, created, params, 0, 0, 0);
            try (PreparedStatement ps = c.prepareStatement("INSERT INTO " + db.table("operation")
                    + " (uuid, kind, actor, actor_uuid, created, started, finished, state,"
                    + " params, summary, applied, skipped, conflicts, prev_hash, hash)"
                    + " VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)", Statement.RETURN_GENERATED_KEYS)) {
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
        db.write(c -> {
            Operation op = readOperation(c, id);
            if (op == null) {
                return null;
            }
            String hash = computeHash(op.prevHash(), op.uuid(), op.kind(), op.actor(),
                    op.created(), op.params(), applied, skipped, conflicts);
            try (PreparedStatement ps = c.prepareStatement("UPDATE " + db.table("operation")
                    + " SET state = ?, finished = ?, applied = ?, skipped = ?, conflicts = ?,"
                    + " summary = ?, hash = ? WHERE id = ?")) {
                int i = 1;
                ps.setString(i++, state);
                ps.setLong(i++, System.currentTimeMillis());
                ps.setInt(i++, applied);
                ps.setInt(i++, skipped);
                ps.setInt(i++, conflicts);
                ps.setString(i++, summary == null ? "" : summary);
                ps.setString(i++, hash);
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
                        rs.getString("hash"));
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

    public static String computeHash(String prevHash, String uuid, String kind, String actor,
                                     long created, String params, int applied, int skipped,
                                     int conflicts) {
        String canonical = String.join("|", prevHash, uuid, kind, actor,
                Long.toString(created), params == null ? "" : params,
                Integer.toString(applied), Integer.toString(skipped),
                Integer.toString(conflicts));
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
            String recomputed = computeHash(op.prevHash(), op.uuid(), op.kind(), op.actor(),
                    op.created(), op.params(), op.applied(), op.skipped(), op.conflicts());
            if (!recomputed.equals(op.hash())) {
                return "operation " + op.id() + " hash mismatch (record was modified)";
            }
            expectedPrev = op.hash();
        }
        return null;
    }

    public long count() {
        return db.tableCount("operation");
    }
}
