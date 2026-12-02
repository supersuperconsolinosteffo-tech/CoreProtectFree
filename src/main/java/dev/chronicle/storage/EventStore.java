package dev.chronicle.storage;

import dev.chronicle.model.Action;
import dev.chronicle.model.ActorKind;
import dev.chronicle.model.Category;
import dev.chronicle.model.LogEvent;
import dev.chronicle.query.EventRow;
import dev.chronicle.query.QuerySpec;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Persistence and retrieval of history records.
 *
 * <p>All name to surrogate-id resolution happens here, on database threads, backed by
 * unbounded-but-naturally-bounded caches (the set of worlds, actors and materials on a
 * server is small and finite). The hot capture path never touches the database.</p>
 */
public final class EventStore {

    private final Database db;
    private final AtomicLong sequence = new AtomicLong(1);

    private final Map<String, Integer> worldIds = new ConcurrentHashMap<>();
    private final Map<String, Integer> actorIds = new ConcurrentHashMap<>();
    private final Map<String, Integer> materialIds = new ConcurrentHashMap<>();

    /**
     * Last resolved identity, compared field-by-field so a cache hit allocates nothing.
     *
     * <p>The previous code concatenated a 3-part String key on <em>every</em> event even
     * when the answer was already cached (JFR: actorId 3.3%, worldId 2.1% of
     * Chronicle-attributed allocation). Capture is overwhelmingly repetitive — thousands
     * of consecutive events share one actor and one world — so a single-entry memo in
     * front of the map removes almost all of that work.</p>
     *
     * <p>These fields are only read and written inside {@code db.write}, which holds the
     * global write lock, so they are confined by that lock and safely published between
     * threads by its happens-before edge. They are volatile as well so a reader outside
     * the lock can never observe a torn pair.</p>
     */
    private record ActorKey(ActorKind kind, String name, String uuid) {
    }

    private record WorldKey(String server, String uuid) {
    }

    private volatile ActorKey lastActorKey;
    private volatile int lastActorId;
    private volatile WorldKey lastWorldKey;
    private volatile int lastWorldId;

    public EventStore(Database db) {
        this.db = db;
    }

    public void initialize() {
        long max = db.read(c -> {
            try (Statement st = c.createStatement();
                 ResultSet rs = st.executeQuery(
                         "SELECT COALESCE(MAX(seq), 0) FROM " + db.table("event"))) {
                return rs.next() ? rs.getLong(1) : 0L;
            }
        });
        sequence.set(max + 1);
        // Warm the material cache; it is small and used by every query filter.
        db.read(c -> {
            try (Statement st = c.createStatement();
                 ResultSet rs = st.executeQuery(
                         "SELECT id, name FROM " + db.table("material"))) {
                while (rs.next()) {
                    materialIds.put(rs.getString(2), rs.getInt(1));
                }
            }
            return null;
        });
    }

    public long nextSequence() {
        return sequence.getAndIncrement();
    }

    /**
     * Raises the sequence floor so a replayed record's number is never handed out again.
     *
     * <p>Sequence numbers are assigned at capture time, but {@link #initialize()} seeds
     * the counter from {@code MAX(seq)} in the database. Spilled records never reached
     * the database, so after a restart that seed is <em>below</em> numbers already given
     * to records sitting in the spill file. Replaying them then left two records sharing
     * one sequence number, which makes {@code ORDER BY seq} ambiguous and can put a row
     * on the wrong side of a {@code seq > ?} window. Monotonic: this never lowers the
     * counter, so it is safe to call per replayed record and from any thread.
     */
    public void advanceSequencePast(long seq) {
        sequence.accumulateAndGet(seq + 1, Math::max);
    }

    public long currentSequence() {
        return sequence.get();
    }

    // ---------------------------------------------------------------- identity resolution

    private int worldId(Connection c, LogEvent e) throws SQLException {
        WorldKey memo = lastWorldKey;
        if (memo != null && memo.server().equals(e.server)
                && java.util.Objects.equals(memo.uuid(), e.worldUuid)) {
            return lastWorldId;
        }
        String key = e.server + "|" + e.worldUuid;
        Integer cached = worldIds.get(key);
        if (cached != null) {
            lastWorldKey = new WorldKey(e.server, e.worldUuid);
            lastWorldId = cached;
            return cached;
        }
        String uuid = e.worldUuid == null || e.worldUuid.isEmpty() ? e.worldName : e.worldUuid;
        try (PreparedStatement ps = c.prepareStatement(db.dialect().insertIgnore() + " "
                + db.table("world") + "(server, name, uuid, dimension) VALUES(?,?,?,?)")) {
            ps.setString(1, e.server);
            ps.setString(2, e.worldName);
            ps.setString(3, uuid);
            ps.setString(4, e.dimension == null ? "" : e.dimension);
            ps.executeUpdate();
        }
        try (PreparedStatement ps = c.prepareStatement("SELECT id FROM " + db.table("world")
                + " WHERE server = ? AND uuid = ?")) {
            ps.setString(1, e.server);
            ps.setString(2, uuid);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    int id = rs.getInt(1);
                    worldIds.put(key, id);
                    lastWorldKey = new WorldKey(e.server, e.worldUuid);
                    lastWorldId = id;
                    return id;
                }
            }
        }
        throw new SQLException("world row vanished after insert: " + key);
    }

    private int actorId(Connection c, LogEvent e) throws SQLException {
        ActorKey memo = lastActorKey;
        if (memo != null && memo.kind() == e.actorKind
                && java.util.Objects.equals(memo.name(), e.actorName)
                && java.util.Objects.equals(memo.uuid(), e.actorUuid)) {
            return lastActorId;
        }
        String key = e.actorKind.key + "|" + e.actorName + "|" + e.actorUuid;
        Integer cached = actorIds.get(key);
        if (cached != null) {
            lastActorKey = new ActorKey(e.actorKind, e.actorName, e.actorUuid);
            lastActorId = cached;
            return cached;
        }
        try (PreparedStatement ps = c.prepareStatement(db.dialect().insertIgnore() + " "
                + db.table("actor") + "(kind, name, uuid) VALUES(?,?,?)")) {
            ps.setString(1, e.actorKind.key);
            ps.setString(2, e.actorName);
            ps.setString(3, e.actorUuid == null ? "" : e.actorUuid);
            ps.executeUpdate();
        }
        try (PreparedStatement ps = c.prepareStatement("SELECT id FROM " + db.table("actor")
                + " WHERE kind = ? AND name = ? AND uuid = ?")) {
            ps.setString(1, e.actorKind.key);
            ps.setString(2, e.actorName);
            ps.setString(3, e.actorUuid == null ? "" : e.actorUuid);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    int id = rs.getInt(1);
                    actorIds.put(key, id);
                    lastActorKey = new ActorKey(e.actorKind, e.actorName, e.actorUuid);
                    lastActorId = id;
                    return id;
                }
            }
        }
        throw new SQLException("actor row vanished after insert: " + key);
    }

    private int materialId(Connection c, String name) throws SQLException {
        if (name == null || name.isEmpty()) {
            return -1;
        }
        Integer cached = materialIds.get(name);
        if (cached != null) {
            return cached;
        }
        try (PreparedStatement ps = c.prepareStatement(db.dialect().insertIgnore() + " "
                + db.table("material") + "(name) VALUES(?)")) {
            ps.setString(1, name);
            ps.executeUpdate();
        }
        try (PreparedStatement ps = c.prepareStatement("SELECT id FROM " + db.table("material")
                + " WHERE name = ?")) {
            ps.setString(1, name);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    int id = rs.getInt(1);
                    materialIds.put(name, id);
                    return id;
                }
            }
        }
        throw new SQLException("material row vanished after insert: " + name);
    }

    // ---------------------------------------------------------------- writes

    /** Inserts a batch atomically and folds it into the activity aggregates. */
    public int insertBatch(List<LogEvent> batch) {
        if (batch.isEmpty()) {
            return 0;
        }
        return db.write(c -> {
            String sql = "INSERT INTO " + db.table("event")
                    + " (seq, time, server, world, x, y, z, actor, category, action,"
                    + " mat_before, mat_after, amount, slot, cause, message, payload, op, reverted)"
                    + " VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            Map<ActivityKey, long[]> activity = new HashMap<>();
            ActivityKey lastKey = null;
            long[] lastCount = null;
            int n = 0;
            try (PreparedStatement ps = c.prepareStatement(sql)) {
                for (LogEvent e : batch) {
                    int wid = worldId(c, e);
                    int aid = actorId(c, e);
                    int mb = materialId(c, e.matBefore);
                    int ma = materialId(c, e.matAfter);
                    e.worldId = wid;
                    e.actorId = aid;
                    e.matBeforeId = mb;
                    e.matAfterId = ma;
                    int i = 1;
                    ps.setLong(i++, e.seq);
                    ps.setLong(i++, e.time);
                    ps.setString(i++, e.server);
                    ps.setInt(i++, wid);
                    ps.setInt(i++, e.x);
                    ps.setInt(i++, e.y);
                    ps.setInt(i++, e.z);
                    ps.setInt(i++, aid);
                    ps.setInt(i++, e.category.id);
                    ps.setInt(i++, e.action.id);
                    ps.setInt(i++, mb);
                    ps.setInt(i++, ma);
                    ps.setInt(i++, e.amount);
                    ps.setInt(i++, e.slot);
                    ps.setString(i++, e.cause == null ? "" : e.cause);
                    ps.setString(i++, e.message);
                    ps.setBytes(i++, e.payload);
                    ps.setLong(i++, e.operationId);
                    ps.setInt(i++, e.reverted ? 1 : 0);
                    ps.addBatch();
                    n++;

                    // Fold into the per-chunk/day/category/actor aggregate. The key
                    // used to be a concatenated String that foldActivity then split and
                    // parsed back into six ints, allocating a String, a String[] and
                    // six boxed Integers per event (JFR: insertBatch 14.6% of
                    // Chronicle-attributed allocation). A typed key plus a
                    // consecutive-run fast path removes nearly all of it: WorldEdit and
                    // player edits are spatially coherent, so runs share a key.
                    int cx = e.x >> 4;
                    int cz = e.z >> 4;
                    int day = (int) (e.time / 86_400_000L);
                    if (lastKey != null && lastKey.world() == wid && lastKey.cx() == cx
                            && lastKey.cz() == cz && lastKey.day() == day
                            && lastKey.category() == e.category.id && lastKey.actor() == aid) {
                        lastCount[0]++;
                    } else {
                        ActivityKey k = new ActivityKey(wid, cx, cz, day, e.category.id, aid);
                        long[] counter = activity.get(k);
                        if (counter == null) {
                            counter = new long[1];
                            activity.put(k, counter);
                        }
                        counter[0]++;
                        lastKey = k;
                        lastCount = counter;
                    }
                }
                ps.executeBatch();
            }
            foldActivity(c, activity);
            return n;
        });
    }

    /** Chunk/day/category/actor aggregate key. No String building, no parsing. */
    private record ActivityKey(int world, int cx, int cz, int day, int category, int actor) {
    }

    private void foldActivity(Connection c, Map<ActivityKey, long[]> activity) throws SQLException {
        if (activity.isEmpty()) {
            return;
        }
        String sql = db.dialect().isSqlite()
                ? "INSERT INTO " + db.table("activity")
                    + " (world, cx, cz, day, category, actor, hits) VALUES(?,?,?,?,?,?,?)"
                    + " ON CONFLICT(world, cx, cz, day, category, actor)"
                    + " DO UPDATE SET hits = hits + excluded.hits"
                : "INSERT INTO " + db.table("activity")
                    + " (world, cx, cz, day, category, actor, hits) VALUES(?,?,?,?,?,?,?)"
                    + " ON DUPLICATE KEY UPDATE hits = hits + VALUES(hits)";
        try (PreparedStatement ps = c.prepareStatement(sql)) {
            for (Map.Entry<ActivityKey, long[]> e : activity.entrySet()) {
                ActivityKey k = e.getKey();
                ps.setInt(1, k.world());
                ps.setInt(2, k.cx());
                ps.setInt(3, k.cz());
                ps.setInt(4, k.day());
                ps.setInt(5, k.category());
                ps.setInt(6, k.actor());
                ps.setLong(7, e.getValue()[0]);
                ps.addBatch();
            }
            ps.executeBatch();
        }
    }

    /**
     * Atomically takes ownership of the given history records for one operation.
     *
     * <p>This is the fix for concurrent rollbacks applying the same record twice. Planning
     * decides eligibility from a query snapshot, and the reverted flag is only written
     * after a record has been applied, so two operations that plan at the same time both
     * see {@code reverted = 0} and both apply everything. The window is the whole
     * operation, not a few instructions.</p>
     *
     * <p>Ownership is decided by the database, not by Java. {@code event_id} is the primary
     * key of {@code chr_claim}, and the insert is an insert-ignore, so exactly one
     * operation can own a record and the loser's insert is silently dropped by the engine.
     * That is atomic per statement on SQLite, MySQL and MariaDB alike, and it needs no
     * explicit table lock, no SELECT ... FOR UPDATE and no assumption about gap locking or
     * isolation levels. Two servers sharing one database are covered by the same key.</p>
     *
     * <p>The owned set is read back with a SELECT inside the same transaction rather than
     * inferred from JDBC batch update counts, because those counts are not portable:
     * drivers differ on whether an ignored insert reports 0, 1 or SUCCESS_NO_INFO. Asking
     * the table who owns what is authoritative on every engine.</p>
     *
     * <p>Partial overlap is handled per record: an operation claims the records that are
     * free and is told which ones it did not get, so unrelated work is never blocked.</p>
     *
     * @return the ids this operation now owns; everything else belongs to another operation
     */
    public Set<Long> claimRecords(Collection<Long> eventIds, long operationId) {
        Set<Long> owned = new LinkedHashSet<>();
        if (eventIds.isEmpty()) {
            return owned;
        }
        long now = System.currentTimeMillis();
        return db.write(c -> {
            try (PreparedStatement ps = c.prepareStatement(db.dialect().insertIgnore() + " "
                    + db.table("claim") + " (event_id, op, claimed) VALUES (?, ?, ?)")) {
                for (Long id : eventIds) {
                    ps.setLong(1, id);
                    ps.setLong(2, operationId);
                    ps.setLong(3, now);
                    ps.addBatch();
                }
                ps.executeBatch();
            }
            try (PreparedStatement ps = c.prepareStatement("SELECT event_id FROM "
                    + db.table("claim") + " WHERE op = ?")) {
                ps.setLong(1, operationId);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        owned.add(rs.getLong(1));
                    }
                }
            }
            return owned;
        });
    }

    /** Drops every claim held by an operation. Called on every terminal state. */
    public void releaseClaims(long operationId) {
        db.write(c -> {
            try (PreparedStatement ps = c.prepareStatement("DELETE FROM " + db.table("claim")
                    + " WHERE op = ?")) {
                ps.setLong(1, operationId);
                ps.executeUpdate();
            }
            return null;
        });
    }

    /**
     * Releases claims abandoned by a crash, at startup.
     *
     * <p>A claim must never outlive the operation that holds it, or a record would be
     * permanently unrollbackable after a kill -9. Only claims whose operation is no longer
     * RUNNING or PENDING are removed, so a second server sharing the database keeps its
     * live claims. {@code OperationJournal.recoverInterrupted()} runs first and moves this
     * server's abandoned operations to INTERRUPTED, which is what makes their claims
     * eligible here.</p>
     *
     * @return how many abandoned claims were released
     */
    public int purgeStaleClaims() {
        return db.write(c -> {
            String live = "SELECT id FROM " + db.table("operation")
                    + " WHERE state IN ('RUNNING', 'PENDING')";
            try (PreparedStatement ps = c.prepareStatement("DELETE FROM " + db.table("claim")
                    + " WHERE op NOT IN (" + live + ")")) {
                return ps.executeUpdate();
            }
        });
    }

    /** Which operation owns a record, or -1 when it is free. Used for reporting. */
    public long claimOwner(long eventId) {
        return db.read(c -> {
            try (PreparedStatement ps = c.prepareStatement("SELECT op FROM " + db.table("claim")
                    + " WHERE event_id = ?")) {
                ps.setLong(1, eventId);
                try (ResultSet rs = ps.executeQuery()) {
                    return rs.next() ? rs.getLong(1) : -1L;
                }
            }
        });
    }

    public void markReverted(Collection<Long> eventIds, boolean reverted) {
        if (eventIds.isEmpty()) {
            return;
        }
        db.write(c -> {
            try (PreparedStatement ps = c.prepareStatement("UPDATE " + db.table("event")
                    + " SET reverted = ? WHERE id = ?")) {
                for (Long id : eventIds) {
                    ps.setInt(1, reverted ? 1 : 0);
                    ps.setLong(2, id);
                    ps.addBatch();
                }
                ps.executeBatch();
            }
            return null;
        });
    }

    // ---------------------------------------------------------------- reads

    private static final String SELECT_COLUMNS =
            "e.id, e.seq, e.time, e.server, w.name, e.world, e.x, e.y, e.z,"
            + " a.name, a.uuid, a.kind, e.actor, e.category, e.action,"
            + " mb.name, ma.name, e.amount, e.slot, e.cause, e.payload, e.op, e.reverted";

    private String joinClause() {
        return " FROM " + db.table("event") + " e"
                + " JOIN " + db.table("world") + " w ON w.id = e.world"
                + " JOIN " + db.table("actor") + " a ON a.id = e.actor"
                + " LEFT JOIN " + db.table("material") + " mb ON mb.id = e.mat_before"
                + " LEFT JOIN " + db.table("material") + " ma ON ma.id = e.mat_after";
    }

    /** Resolves actor names/uuids to ids using the cache, falling back to a lookup. */
    private List<Integer> resolveActorIds(Collection<String> names, Collection<String> uuids) {
        Set<Integer> ids = new LinkedHashSet<>();
        if (names.isEmpty() && uuids.isEmpty()) {
            return List.of();
        }
        db.read(c -> {
            if (!names.isEmpty()) {
                StringBuilder sb = new StringBuilder("SELECT id FROM " + db.table("actor")
                        + " WHERE LOWER(name) IN (");
                for (int i = 0; i < names.size(); i++) {
                    sb.append(i == 0 ? "?" : ",?");
                }
                sb.append(')');
                try (PreparedStatement ps = c.prepareStatement(sb.toString())) {
                    int i = 1;
                    for (String n : names) {
                        ps.setString(i++, n.toLowerCase(Locale.ROOT));
                    }
                    try (ResultSet rs = ps.executeQuery()) {
                        while (rs.next()) {
                            ids.add(rs.getInt(1));
                        }
                    }
                }
            }
            if (!uuids.isEmpty()) {
                StringBuilder sb = new StringBuilder("SELECT id FROM " + db.table("actor")
                        + " WHERE uuid IN (");
                for (int i = 0; i < uuids.size(); i++) {
                    sb.append(i == 0 ? "?" : ",?");
                }
                sb.append(')');
                try (PreparedStatement ps = c.prepareStatement(sb.toString())) {
                    int i = 1;
                    for (String u : uuids) {
                        ps.setString(i++, u);
                    }
                    try (ResultSet rs = ps.executeQuery()) {
                        while (rs.next()) {
                            ids.add(rs.getInt(1));
                        }
                    }
                }
            }
            return null;
        });
        return new ArrayList<>(ids);
    }

    private List<Integer> resolveMaterialIds(Collection<String> names) {
        List<Integer> ids = new ArrayList<>();
        for (String n : names) {
            Integer id = materialIds.get(n);
            if (id != null) {
                ids.add(id);
            }
        }
        if (ids.size() == names.size()) {
            return ids;
        }
        // Some requested materials have never been seen; look them up once.
        ids.clear();
        db.read(c -> {
            for (String n : names) {
                Integer cached = materialIds.get(n);
                if (cached != null) {
                    ids.add(cached);
                    continue;
                }
                try (PreparedStatement ps = c.prepareStatement("SELECT id FROM "
                        + db.table("material") + " WHERE name = ?")) {
                    ps.setString(1, n);
                    try (ResultSet rs = ps.executeQuery()) {
                        if (rs.next()) {
                            int id = rs.getInt(1);
                            materialIds.put(n, id);
                            ids.add(id);
                        }
                    }
                }
            }
            return null;
        });
        return ids;
    }

    private static String placeholders(int n) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            sb.append(i == 0 ? "?" : ",?");
        }
        return sb.toString();
    }

    /** Builds the WHERE clause and its bound parameters for a spec. */
    private String buildWhere(QuerySpec q, List<Object> params) {
        StringBuilder w = new StringBuilder(" WHERE 1=1");
        if (q.timeFrom > 0) {
            w.append(" AND e.time >= ?");
            params.add(q.timeFrom);
        }
        if (q.timeTo > 0) {
            w.append(" AND e.time <= ?");
            params.add(q.timeTo);
        }
        if (q.server != null && !q.server.isEmpty()) {
            w.append(" AND e.server = ?");
            params.add(q.server);
        }
        if (q.world != null && !q.world.isEmpty()) {
            w.append(" AND w.name = ?");
            params.add(q.world);
        }
        if (!q.actors.isEmpty() || !q.actorUuids.isEmpty()) {
            List<Integer> ids = resolveActorIds(q.actors, q.actorUuids);
            if (ids.isEmpty()) {
                // No matching actor: force an empty result rather than dropping the filter.
                w.append(" AND 1=0");
            } else {
                w.append(" AND e.actor IN (").append(placeholders(ids.size())).append(')');
                params.addAll(ids);
            }
        }
        if (!q.excludeActors.isEmpty()) {
            List<Integer> ids = resolveActorIds(q.excludeActors, List.of());
            if (!ids.isEmpty()) {
                w.append(" AND e.actor NOT IN (").append(placeholders(ids.size())).append(')');
                params.addAll(ids);
            }
        }
        if (!q.categories.isEmpty()) {
            w.append(" AND e.category IN (").append(placeholders(q.categories.size())).append(')');
            for (Category cat : q.categories) {
                params.add(cat.id);
            }
        }
        if (!q.actions.isEmpty()) {
            w.append(" AND e.action IN (").append(placeholders(q.actions.size())).append(')');
            for (Action a : q.actions) {
                params.add(a.id);
            }
        }
        if (!q.includeMaterials.isEmpty()) {
            List<Integer> ids = resolveMaterialIds(q.includeMaterials);
            if (ids.isEmpty()) {
                w.append(" AND 1=0");
            } else {
                String ph = placeholders(ids.size());
                w.append(" AND (e.mat_before IN (").append(ph).append(") OR e.mat_after IN (")
                        .append(ph).append("))");
                params.addAll(ids);
                params.addAll(ids);
            }
        }
        if (!q.excludeMaterials.isEmpty()) {
            List<Integer> ids = resolveMaterialIds(q.excludeMaterials);
            if (!ids.isEmpty()) {
                String ph = placeholders(ids.size());
                w.append(" AND (e.mat_before NOT IN (").append(ph).append(") AND e.mat_after NOT IN (")
                        .append(ph).append("))");
                params.addAll(ids);
                params.addAll(ids);
            }
        }
        if (q.box != null) {
            w.append(" AND w.name = ? AND e.x >= ? AND e.x <= ? AND e.y >= ? AND e.y <= ?"
                    + " AND e.z >= ? AND e.z <= ?");
            params.add(q.box.world());
            params.add(q.box.minX());
            params.add(q.box.maxX());
            params.add(q.box.minY());
            params.add(q.box.maxY());
            params.add(q.box.minZ());
            params.add(q.box.maxZ());
        } else if (q.radius != null) {
            int r = q.radius;
            int ry = q.radiusY == null ? r : q.radiusY;
            w.append(" AND e.x >= ? AND e.x <= ? AND e.z >= ? AND e.z <= ?"
                    + " AND e.y >= ? AND e.y <= ?");
            params.add(q.centerX - r);
            params.add(q.centerX + r);
            params.add(q.centerZ - r);
            params.add(q.centerZ + r);
            params.add(q.centerY - ry);
            params.add(q.centerY + ry);
        }
        if (!q.includeReverted) {
            w.append(" AND e.reverted = 0");
        }
        if (q.operationId >= 0) {
            // "op >= 0" is redundant for correctness (operationId is already >= 0) but
            // required for the planner: SQLite cannot prove that a bound parameter
            // satisfies a partial index's WHERE clause, so without this literal the
            // partial ix_event_op is unusable and the query degrades to a full scan
            // (measured 0.006 ms -> 134 ms on 462,974 rows).
            w.append(" AND e.op >= 0 AND e.op = ?");
            params.add(q.operationId);
        }
        if (!q.textIncludePrefixes.isEmpty()) {
            w.append(" AND (");
            for (int i = 0; i < q.textIncludePrefixes.size(); i++) {
                if (i > 0) {
                    w.append(" OR ");
                }
                w.append("e.message LIKE ?");
                params.add(escapeLike(q.textIncludePrefixes.get(i)) + "%");
            }
            w.append(')');
        }
        for (String ex : q.textExcludePrefixes) {
            w.append(" AND (e.message IS NULL OR e.message NOT LIKE ?)");
            params.add(escapeLike(ex) + "%");
        }
        return w.toString();
    }

    /** LIKE metacharacters are matched literally, matching CoreProtect's documented behaviour. */
    private static String escapeLike(String s) {
        return s.replace("\\", "\\\\").replace("%", "\\%").replace("_", "\\_");
    }

    private void bind(PreparedStatement ps, List<Object> params) throws SQLException {
        for (int i = 0; i < params.size(); i++) {
            Object o = params.get(i);
            if (o instanceof Integer v) {
                ps.setInt(i + 1, v);
            } else if (o instanceof Long v) {
                ps.setLong(i + 1, v);
            } else if (o instanceof String v) {
                ps.setString(i + 1, v);
            } else {
                ps.setObject(i + 1, o);
            }
        }
    }

    public List<EventRow> query(QuerySpec spec) {
        List<Object> params = new ArrayList<>();
        String where = buildWhere(spec, params);
        String order = spec.newestFirst ? " ORDER BY e.seq DESC" : " ORDER BY e.seq ASC";
        String sql = "SELECT " + SELECT_COLUMNS + joinClause() + where + order + " LIMIT ? OFFSET ?";
        return db.read(c -> {
            try (PreparedStatement ps = c.prepareStatement(sql)) {
                bind(ps, params);
                ps.setInt(params.size() + 1, Math.max(1, spec.limit));
                ps.setInt(params.size() + 2, Math.max(0, spec.offset));
                try (ResultSet rs = ps.executeQuery()) {
                    List<EventRow> out = new ArrayList<>();
                    while (rs.next()) {
                        out.add(mapRow(rs));
                    }
                    return out;
                }
            }
        });
    }

    public long count(QuerySpec spec) {
        List<Object> params = new ArrayList<>();
        String where = buildWhere(spec, params);
        String sql = "SELECT COUNT(*)" + joinClause() + where;
        return db.read(c -> {
            try (PreparedStatement ps = c.prepareStatement(sql)) {
                bind(ps, params);
                try (ResultSet rs = ps.executeQuery()) {
                    return rs.next() ? rs.getLong(1) : 0L;
                }
            }
        });
    }

    /** Per-actor, per-material totals used by the #summary hashtag. */
    public List<Map<String, Object>> summary(QuerySpec spec, int maxRows) {
        List<Object> params = new ArrayList<>();
        String where = buildWhere(spec, params);
        String sql = "SELECT a.name AS actor, ma.name AS material, e.category AS category,"
                + " COUNT(*) AS hits, SUM(e.amount) AS total" + joinClause() + where
                + " GROUP BY a.name, ma.name, e.category ORDER BY hits DESC LIMIT ?";
        return db.read(c -> {
            try (PreparedStatement ps = c.prepareStatement(sql)) {
                bind(ps, params);
                ps.setInt(params.size() + 1, maxRows);
                try (ResultSet rs = ps.executeQuery()) {
                    List<Map<String, Object>> out = new ArrayList<>();
                    while (rs.next()) {
                        Map<String, Object> row = new HashMap<>();
                        row.put("actor", rs.getString("actor"));
                        row.put("material", rs.getString("material"));
                        row.put("category", rs.getInt("category"));
                        row.put("hits", rs.getLong("hits"));
                        row.put("total", rs.getLong("total"));
                        out.add(row);
                    }
                    return out;
                }
            }
        });
    }

    private EventRow mapRow(ResultSet rs) throws SQLException {
        int i = 1;
        long id = rs.getLong(i++);
        long seq = rs.getLong(i++);
        long time = rs.getLong(i++);
        String server = rs.getString(i++);
        String worldName = rs.getString(i++);
        int worldId = rs.getInt(i++);
        int x = rs.getInt(i++);
        int y = rs.getInt(i++);
        int z = rs.getInt(i++);
        String actorName = rs.getString(i++);
        String actorUuid = rs.getString(i++);
        ActorKind kind = ActorKind.parse(rs.getString(i++));
        int actorId = rs.getInt(i++);
        Category category = Category.byId(rs.getInt(i++));
        Action action = Action.byId(rs.getInt(i++));
        String matBefore = rs.getString(i++);
        String matAfter = rs.getString(i++);
        int amount = rs.getInt(i++);
        int slot = rs.getInt(i++);
        String cause = rs.getString(i++);
        byte[] payload = rs.getBytes(i++);
        long op = rs.getLong(i++);
        boolean reverted = rs.getInt(i) != 0;
        return new EventRow(id, seq, time, server, worldName, worldId, x, y, z, actorName,
                actorUuid, kind, actorId, category, action, matBefore == null ? "" : matBefore,
                matAfter == null ? "" : matAfter, amount, slot, cause, payload, op, reverted);
    }

    public EventRow byId(long id) {
        String sql = "SELECT " + SELECT_COLUMNS + joinClause() + " WHERE e.id = ?";
        return db.read(c -> {
            try (PreparedStatement ps = c.prepareStatement(sql)) {
                ps.setLong(1, id);
                try (ResultSet rs = ps.executeQuery()) {
                    return rs.next() ? mapRow(rs) : null;
                }
            }
        });
    }

    /**
     * Newest event at a precise location, optionally restricted to a sequence window.
     * This is the primitive the recovery engine uses for conflict detection.
     */
    public EventRow newestAt(int worldId, int x, int y, int z, Category category,
                             Long afterSeq, Long beforeSeq) {
        StringBuilder sql = new StringBuilder("SELECT " + SELECT_COLUMNS + joinClause()
                + " WHERE e.world = ? AND e.x = ? AND e.y = ? AND e.z = ?");
        List<Object> params = new ArrayList<>(List.of(worldId, x, y, z));
        if (category != null) {
            sql.append(" AND e.category = ?");
            params.add(category.id);
        }
        if (afterSeq != null) {
            sql.append(" AND e.seq > ?");
            params.add(afterSeq);
        }
        if (beforeSeq != null) {
            sql.append(" AND e.seq < ?");
            params.add(beforeSeq);
        }
        sql.append(" ORDER BY e.seq DESC LIMIT 1");
        return db.read(c -> {
            try (PreparedStatement ps = c.prepareStatement(sql.toString())) {
                bind(ps, params);
                try (ResultSet rs = ps.executeQuery()) {
                    return rs.next() ? mapRow(rs) : null;
                }
            }
        });
    }

    public List<EventRow> atLocation(int worldId, int x, int y, int z, int limit) {
        QuerySpec q = new QuerySpec();
        q.limit = limit;
        List<Object> params = new ArrayList<>(List.of(worldId, x, y, z));
        String sql = "SELECT " + SELECT_COLUMNS + joinClause()
                + " WHERE e.world = ? AND e.x = ? AND e.y = ? AND e.z = ?"
                + " ORDER BY e.seq DESC LIMIT ?";
        return db.read(c -> {
            try (PreparedStatement ps = c.prepareStatement(sql)) {
                bind(ps, params);
                ps.setInt(params.size() + 1, limit);
                try (ResultSet rs = ps.executeQuery()) {
                    List<EventRow> out = new ArrayList<>();
                    while (rs.next()) {
                        out.add(mapRow(rs));
                    }
                    return out;
                }
            }
        });
    }

    public int resolveWorldId(String server, String worldName) {
        return db.read(c -> {
            try (PreparedStatement ps = c.prepareStatement("SELECT id FROM " + db.table("world")
                    + " WHERE server = ? AND name = ? ORDER BY id DESC LIMIT 1")) {
                ps.setString(1, server);
                ps.setString(2, worldName);
                try (ResultSet rs = ps.executeQuery()) {
                    return rs.next() ? rs.getInt(1) : -1;
                }
            }
        });
    }

    public String worldName(int worldId) {
        return db.read(c -> {
            try (PreparedStatement ps = c.prepareStatement("SELECT name FROM "
                    + db.table("world") + " WHERE id = ?")) {
                ps.setInt(1, worldId);
                try (ResultSet rs = ps.executeQuery()) {
                    return rs.next() ? rs.getString(1) : null;
                }
            }
        });
    }

    public Database database() {
        return db;
    }
}
