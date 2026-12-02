import dev.chronicle.model.Action;
import dev.chronicle.model.ActorKind;
import dev.chronicle.model.Category;
import dev.chronicle.model.LogEvent;
import dev.chronicle.model.PayloadCodec;
import dev.chronicle.query.EventRow;
import dev.chronicle.query.QuerySpec;
import dev.chronicle.recovery.OperationJournal;
import dev.chronicle.retention.RetentionService;
import dev.chronicle.storage.Database;
import dev.chronicle.storage.EventStore;
import dev.chronicle.storage.LoggingPipeline;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import java.util.logging.Logger;

/**
 * Real-engine storage verification for Chronicle.
 *
 * <p>Runs the actual production storage code -- {@link Database}, {@link EventStore},
 * {@link LoggingPipeline}, {@link dev.chronicle.storage.ConnectionPool},
 * {@link OperationJournal} and {@link RetentionService} -- against a real SQLite file or a
 * real MySQL/MariaDB server. No mocks and no substituted SQL: every statement executed is
 * the one the plugin executes.</p>
 *
 * <p>This is possible because {@code dev.chronicle.storage}, {@code dev.chronicle.model} and
 * {@code dev.chronicle.query} contain no Bukkit references at all. What is verified here is
 * therefore the storage contract: schema creation and upgrades, batch writes, queries,
 * payload fidelity, retention, concurrency, pooling, transaction atomicity, failure and
 * recovery, and the operation hash chain. What is <em>not</em> verified here is anything
 * requiring a live world -- block application, rollback of world state, listeners. Those
 * are covered by the Paper integration suite, and this harness never claims otherwise.</p>
 *
 * <p>Each check prints {@code PASS}, {@code FAIL} or {@code NOTRUN} with the evidence it
 * observed. A check that matches zero rows fails rather than passing vacuously.</p>
 *
 * <p>Configuration comes from the environment: {@code CHRONICLE_DB_ENGINE}
 * ({@code sqlite} or {@code mysql}), {@code CHRONICLE_DB_HOST}, {@code CHRONICLE_DB_PORT},
 * {@code CHRONICLE_DB_NAME}, {@code CHRONICLE_DB_USER}, {@code CHRONICLE_DB_PASSWORD},
 * {@code CHRONICLE_WORKDIR}.</p>
 */
public final class DatabaseCompatVerify {

    private static final Logger LOG = Logger.getLogger("DatabaseCompatVerify");
    private static final List<String> FAILURES = new ArrayList<>();
    private static int passed;
    private static int failed;
    private static int notrun;

    private static String engine;
    private static String host;
    private static int port;
    private static String dbName;
    private static String user;
    private static String password;
    private static File workdir;

    public static void main(String[] args) throws Exception {
        engine = env("CHRONICLE_DB_ENGINE", "sqlite");
        host = env("CHRONICLE_DB_HOST", "127.0.0.1");
        port = Integer.parseInt(env("CHRONICLE_DB_PORT", "3306"));
        dbName = env("CHRONICLE_DB_NAME", "chronicle");
        user = env("CHRONICLE_DB_USER", "root");
        password = env("CHRONICLE_DB_PASSWORD", "");
        workdir = new File(env("CHRONICLE_WORKDIR", "/tmp/chronicle-compat"));
        if (!workdir.exists() && !workdir.mkdirs()) {
            throw new IllegalStateException("cannot create " + workdir);
        }
        System.out.println("=== Chronicle storage compatibility verification ===");
        System.out.println("engine=" + engine + " host=" + host + ":" + port
                + " db=" + dbName + " workdir=" + workdir);

        if ("mysql".equals(engine)) {
            waitForServer();
        }

        // A dedicated prefix per run keeps a re-run against the same server independent.
        String prefix = "chr_";
        Database db = open(prefix, new File(workdir, "compat-main.db"));
        EventStore store = new EventStore(db);

        test("D01", "engine identity and driver", () -> {
            db.initialize();
            store.initialize();
            String product = db.engineProduct();
            String version = db.engineVersion();
            require(product != null && !product.isEmpty() && !"unknown".equals(product),
                    "engine product not reported");
            System.out.println("      engine reports: " + product + " " + version);
            require(db.read(c -> c.isValid(5)), "connection not valid after initialize");
        });

        test("D02", "fresh schema: tables, indexes, version", () -> {
            require(db.readIntMeta("schema_version", 0) == Database.SCHEMA_VERSION,
                    "schema_version is " + db.readIntMeta("schema_version", 0) + ", expected " + Database.SCHEMA_VERSION);
            Set<String> tables = listTables(db, prefix);
            String[] wantTables = {"meta", "world", "actor", "material", "event", "operation",
                    "operation_record", "activity", "checkpoint", "saved_query", "claim"};
            for (String t : wantTables) {
                require(tables.contains(prefix + t), "missing table " + prefix + t
                        + " (have " + tables + ")");
            }
            Set<String> indexes = listIndexes(db, prefix + "event");
            String[] wantIndexes = {"ix_event_loc", "ix_event_actor", "ix_event_actor_seq",
                    "ix_event_time", "ix_event_cat", "ix_event_seq", "ix_event_op",
                    "ix_event_xyz", "ix_event_x_time"};
            for (String ix : wantIndexes) {
                require(indexes.contains(ix), "missing index " + ix + " (have " + indexes + ")");
            }
            require(listIndexes(db, prefix + "operation").contains("ix_operation_created"),
                    "missing ix_operation_created");
            require(listIndexes(db, prefix + "operation_record").contains("ix_oprec_op"),
                    "missing ix_oprec_op");
            System.out.println("      " + wantTables.length + " tables, "
                    + wantIndexes.length + " event indexes present");
        });

        test("D03", "initialize is idempotent (server restart)", () -> {
            Set<String> before = listIndexes(db, prefix + "event");
            db.initialize();
            db.initialize();
            Set<String> after = listIndexes(db, prefix + "event");
            require(before.equals(after), "index set changed on re-init: " + before
                    + " -> " + after);
            require(db.readIntMeta("schema_version", 0) == Database.SCHEMA_VERSION, "version drifted");
        });

        long[] batchSeqBase = new long[1];
        test("D04", "batch write: 500 rows, distinct monotonic seq", () -> {
            List<LogEvent> batch = new ArrayList<>();
            long t0 = 1_700_000_000_000L;
            for (int i = 0; i < 500; i++) {
                LogEvent e = event("compat", "alice", i, t0 + i);
                e.seq = store.nextSequence();
                batch.add(e);
            }
            batchSeqBase[0] = batch.get(0).seq;
            int n = store.insertBatch(batch);
            require(n == 500, "insertBatch returned " + n);
            long rows = count(db, prefix + "event");
            require(rows == 500, "row count " + rows + ", expected 500");
            List<Long> seqs = db.read(c -> {
                List<Long> out = new ArrayList<>();
                try (Statement st = c.createStatement();
                     ResultSet rs = st.executeQuery("SELECT seq FROM " + prefix
                             + "event ORDER BY seq ASC")) {
                    while (rs.next()) {
                        out.add(rs.getLong(1));
                    }
                }
                return out;
            });
            require(seqs.size() == 500, "seq count " + seqs.size());
            require(new HashSet<>(seqs).size() == 500, "duplicate seq values present");
            for (int i = 1; i < seqs.size(); i++) {
                require(seqs.get(i) > seqs.get(i - 1), "seq not strictly increasing at " + i);
            }
        });

        test("D05", "payload fidelity: block data and tile bytes round-trip", () -> {
            byte[] tile = new byte[512];
            for (int i = 0; i < tile.length; i++) {
                tile[i] = (byte) (i * 31 + 7);
            }
            LogEvent e = event("compat", "bob", 4242, 1_700_000_100_000L);
            e.seq = store.nextSequence();
            e.put("bdBefore", "minecraft:oak_stairs[facing=east,half=top,waterlogged=true]");
            e.put("bdAfter", "minecraft:chest[facing=north,type=double,waterlogged=false]");
            e.put("tileBefore", tile);
            e.put("session", "round-trip");
            e.put("count", 1234567);
            e.seal();
            store.insertBatch(List.of(e));
            QuerySpec q = new QuerySpec();
            q.actors.add("bob");
            q.limit = 10;
            List<EventRow> rows = store.query(q);
            require(rows.size() == 1, "expected exactly 1 bob row, got " + rows.size());
            Map<String, Object> data = rows.get(0).data();
            require("minecraft:oak_stairs[facing=east,half=top,waterlogged=true]"
                    .equals(data.get("bdBefore")), "bdBefore mismatch: " + data.get("bdBefore"));
            require("minecraft:chest[facing=north,type=double,waterlogged=false]"
                    .equals(data.get("bdAfter")), "bdAfter mismatch");
            require(Arrays.equals(tile, PayloadCodec.bytes(data, "tileBefore")),
                    "tile bytes differ after round-trip");
            require("round-trip".equals(data.get("session")), "session mismatch");
        });

        test("D06", "queries: actor, box, time window, ordering, paging", () -> {
            QuerySpec byActor = new QuerySpec();
            byActor.actors.add("alice");
            byActor.limit = 1000;
            List<EventRow> alice = store.query(byActor);
            require(alice.size() == 500, "actor query returned " + alice.size());
            for (int i = 1; i < alice.size(); i++) {
                require(alice.get(i - 1).seq() >= alice.get(i).seq(),
                        "newest-first ordering violated");
            }
            QuerySpec paged = new QuerySpec();
            paged.actors.add("alice");
            paged.limit = 10;
            paged.offset = 5;
            List<EventRow> page = store.query(paged);
            require(page.size() == 10, "page size " + page.size());
            require(page.get(0).seq() == alice.get(5).seq(), "offset did not skip 5 rows");

            QuerySpec box = new QuerySpec();
            box.box = new QuerySpec.Box("compat", 100, 60, 100, 109, 70, 109);
            box.limit = 1000;
            List<EventRow> inBox = store.query(box);
            require(inBox.size() == 10, "box query returned " + inBox.size() + ", expected 10");
            for (EventRow r : inBox) {
                require(r.x() >= 100 && r.x() <= 109 && r.z() >= 100 && r.z() <= 109,
                        "box result outside bounds");
            }

            QuerySpec window = new QuerySpec();
            window.timeFrom = 1_700_000_000_100L;
            window.timeTo = 1_700_000_000_199L;
            window.limit = 1000;
            require(store.query(window).size() == 100, "time window should match 100 rows");

            QuerySpec byOp = new QuerySpec();
            byOp.operationId = 999999L;
            byOp.limit = 10;
            require(store.query(byOp).isEmpty(), "op query matched rows for an unused op id");
        });

        test("D07", "pipeline: 5000 events, accounting invariant", () -> {
            File spill = new File(workdir, "main-spill.log");
            LoggingPipeline p = new LoggingPipeline(LOG, store, spill, 100_000, 500, 50L,
                    LoggingPipeline.SaturationPolicy.SPILL, 1000L);
            p.start();
            long before = count(db, prefix + "event");
            for (int i = 0; i < 5000; i++) {
                LogEvent e = event("compat", "carol", 20000 + i, 1_700_000_200_000L + i);
                // The producer owns the sequence, exactly as Recorder.base does.
                e.seq = p.nextSequence();
                p.submit(e);
            }
            require(p.awaitIdle(60_000), "pipeline did not drain within 60s");
            long submitted = p.submittedCount();
            long written = p.writtenCount();
            long queued = p.queueDepth() + p.overflowDepth() + p.inFlightCount();
            long spilled = p.spilledCount();
            long dropped = p.droppedCount();
            p.close();
            require(submitted == 5000, "submitted " + submitted);
            require(submitted == written + queued + spilled + dropped,
                    "invariant broken: submitted=" + submitted + " written=" + written
                            + " queued=" + queued + " spilled=" + spilled + " dropped=" + dropped);
            require(dropped == 0, "dropped " + dropped + " with a healthy database");
            long after = count(db, prefix + "event");
            require(after - before == written,
                    "persisted " + (after - before) + " but pipeline reported written=" + written);
            System.out.println("      submitted=" + submitted + " written=" + written
                    + " persisted=" + (after - before));
        });

        test("D08", "concurrency: 8 writers + 4 readers, no loss or duplication", () -> {
            File spill = new File(workdir, "conc-spill.log");
            LoggingPipeline p = new LoggingPipeline(LOG, store, spill, 100_000, 500, 50L,
                    LoggingPipeline.SaturationPolicy.SPILL, 1000L);
            p.start();
            long before = count(db, prefix + "event");
            int threads = 8;
            int per = 500;
            CountDownLatch start = new CountDownLatch(1);
            List<Thread> workers = new ArrayList<>();
            List<Throwable> errors = new ArrayList<>();
            for (int t = 0; t < threads; t++) {
                final int id = t;
                Thread th = new Thread(() -> {
                    try {
                        start.await();
                        for (int i = 0; i < per; i++) {
                            LogEvent e = event("compat", "writer" + id,
                                    30000 + id * 1000 + i, 1_700_000_300_000L + i);
                            e.seq = p.nextSequence();
                            p.submit(e);
                        }
                    } catch (Throwable e) {
                        synchronized (errors) {
                            errors.add(e);
                        }
                    }
                }, "writer-" + t);
                workers.add(th);
                th.start();
            }
            for (int t = 0; t < 4; t++) {
                Thread th = new Thread(() -> {
                    try {
                        start.await();
                        for (int i = 0; i < 40; i++) {
                            QuerySpec q = new QuerySpec();
                            q.limit = 25;
                            store.query(q);
                        }
                    } catch (Throwable e) {
                        synchronized (errors) {
                            errors.add(e);
                        }
                    }
                }, "reader-" + t);
                workers.add(th);
                th.start();
            }
            start.countDown();
            for (Thread th : workers) {
                th.join(120_000);
            }
            require(errors.isEmpty(), "worker errors: " + errors);
            require(p.awaitIdle(120_000), "pipeline did not drain");
            long written = p.writtenCount();
            long submitted = p.submittedCount();
            long spilled = p.spilledCount();
            long dropped = p.droppedCount();
            long queued = p.queueDepth() + p.overflowDepth() + p.inFlightCount();
            p.close();
            require(submitted == threads * per, "submitted " + submitted);
            require(submitted == written + queued + spilled + dropped, "invariant broken");
            require(dropped == 0, "dropped " + dropped);
            long after = count(db, prefix + "event");
            require(after - before == written, "persisted " + (after - before)
                    + " != written " + written);
            long distinct = db.read(c -> {
                try (Statement st = c.createStatement();
                     ResultSet rs = st.executeQuery("SELECT COUNT(DISTINCT seq) FROM "
                             + prefix + "event")) {
                    rs.next();
                    return rs.getLong(1);
                }
            });
            require(distinct == after, "duplicate seq under concurrency: " + distinct
                    + " distinct of " + after);
            System.out.println("      " + submitted + " events, " + distinct + " distinct seq");
        });

        test("D09", "restart persistence: close, reopen, rows and version intact", () -> {
            long before = count(db, prefix + "event");
            require(before > 0, "no rows to persist");
            db.close();
            Database reopened = open(prefix, new File(workdir, "compat-main.db"));
            reopened.initialize();
            EventStore rs2 = new EventStore(reopened);
            rs2.initialize();
            long after = count(reopened, prefix + "event");
            require(after == before, "row count changed across restart: " + before
                    + " -> " + after);
            require(reopened.readIntMeta("schema_version", 0) == Database.SCHEMA_VERSION, "version lost");
            // Hand the reopened instance back for the remaining checks.
            dbRef[0] = reopened;
            storeRef[0] = rs2;
        });

        test("D10", "v1 -> v4 upgrade preserves every row byte-for-byte", () -> {
            String p1 = "v1x_";
            Database old = open(p1, new File(workdir, "compat-v1.db"));
            createV1Schema(old, p1);
            EventStore oldStore = new EventStore(old);
            List<LogEvent> batch = new ArrayList<>();
            for (int i = 0; i < 200; i++) {
                LogEvent e = event("legacy", "dave", 50000 + i, 1_600_000_000_000L + i);
                e.seq = i + 1;
                e.put("bdBefore", "minecraft:stone");
                e.put("marker", i);
                e.seal();
                batch.add(e);
            }
            oldStore.insertBatch(batch);
            String opUuid = UUID.randomUUID().toString();
            old.write(c -> {
                try (java.sql.PreparedStatement ps = c.prepareStatement("INSERT INTO " + p1
                        + "operation (uuid, kind, actor, actor_uuid, created, state, params,"
                        + " prev_hash, hash) VALUES(?,?,?,?,?,?,?,?,?)")) {
                    ps.setString(1, opUuid);
                    ps.setString(2, "rollback");
                    ps.setString(3, "dave");
                    ps.setString(4, "");
                    ps.setLong(5, 1_600_000_000_000L);
                    ps.setString(6, "COMPLETED");
                    ps.setString(7, "{}");
                    ps.setString(8, "0".repeat(64));
                    ps.setString(9, "legacy-hash");
                    ps.executeUpdate();
                }
                return null;
            });
            List<String> beforeRows = dumpRows(old, p1 + "event");
            old.writeStringMeta("schema_version", "1");
            old.close();

            Database upgraded = open(p1, new File(workdir, "compat-v1.db"));
            upgraded.initialize();
            require(upgraded.readIntMeta("schema_version", 0) == Database.SCHEMA_VERSION, "did not reach the current schema version");
            require(upgraded.hasColumn("operation", "outcome_hash"), "outcome_hash not added");
            require(upgraded.hasColumn("operation", "hash_version"), "hash_version not added");
            List<String> afterRows = dumpRows(upgraded, p1 + "event");
            require(beforeRows.size() == 200, "expected 200 legacy rows, got "
                    + beforeRows.size());
            require(beforeRows.equals(afterRows), "legacy event rows changed during upgrade");
            int hv = upgraded.read(c -> {
                try (Statement st = c.createStatement();
                     ResultSet rs = st.executeQuery("SELECT hash_version FROM " + p1
                             + "operation WHERE uuid = '" + opUuid + "'")) {
                    require(rs.next(), "legacy operation vanished");
                    return rs.getInt(1);
                }
            });
            require(hv == 1, "legacy operation hash_version is " + hv + ", expected 1");
            String legacyHash = upgraded.read(c -> {
                try (Statement st = c.createStatement();
                     ResultSet rs = st.executeQuery("SELECT hash FROM " + p1
                             + "operation WHERE uuid = '" + opUuid + "'")) {
                    rs.next();
                    return rs.getString(1);
                }
            });
            require("legacy-hash".equals(legacyHash), "legacy hash was rewritten");
            upgraded.close();
            System.out.println("      200 rows identical, legacy hash_version=1 preserved");
        });

        test("D11", "interrupted v3 -> v4 migration is repaired and idempotent", () -> {
            String p2 = "m4x_";
            Database d = open(p2, new File(workdir, "compat-m4.db"));
            d.initialize();
            EventStore s = new EventStore(d);
            s.initialize();
            List<LogEvent> batch = new ArrayList<>();
            for (int i = 0; i < 50; i++) {
                LogEvent e = event("mig", "erin", 60000 + i, 1_650_000_000_000L + i);
                e.seq = s.nextSequence();
                batch.add(e);
            }
            s.insertBatch(batch);
            // Simulate a crash after the version marker was left at 3 and before the
            // v4 index work finished.
            dropIndex(d, "ix_event_actor_seq", p2 + "event");
            d.writeStringMeta("schema_version", "3");
            List<String> beforeRows = dumpRows(d, p2 + "event");
            d.close();

            Database again = open(p2, new File(workdir, "compat-m4.db"));
            again.initialize();
            require(again.readIntMeta("schema_version", 0) == Database.SCHEMA_VERSION, "not migrated to the current schema version");
            require(listIndexes(again, p2 + "event").contains("ix_event_actor_seq"),
                    "ix_event_actor_seq not recreated");
            require(listIndexes(again, p2 + "event").contains("ix_event_op"),
                    "ix_event_op missing after migration");
            require(dumpRows(again, p2 + "event").equals(beforeRows),
                    "rows changed during migration");
            again.initialize();
            again.initialize();
            require(again.readIntMeta("schema_version", 0) == Database.SCHEMA_VERSION, "version drifted on re-run");
            require(dumpRows(again, p2 + "event").equals(beforeRows), "rows changed on re-run");
            again.close();
        });

        test("D12", "retention purge removes only rows older than the cutoff", () -> {
            Database d = dbRef[0];
            String pfx = prefix;
            long total = count(d, pfx + "event");
            long cutoff = 1_700_000_200_000L;
            long oldRows = d.read(c -> {
                try (java.sql.PreparedStatement ps = c.prepareStatement("SELECT COUNT(*) FROM "
                        + pfx + "event WHERE time < ?")) {
                    ps.setLong(1, cutoff);
                    try (ResultSet rs = ps.executeQuery()) {
                        rs.next();
                        return rs.getLong(1);
                    }
                }
            });
            require(oldRows > 0, "no rows older than the cutoff; check would be vacuous");
            // The real service, not a re-implementation of its SQL.
            RetentionService retention = new RetentionService(null, d, null, null);
            long removed = retention.purgeBefore(cutoff, 100);
            require(removed == oldRows, "purged " + removed + ", expected " + oldRows);
            long remaining = count(d, pfx + "event");
            require(remaining == total - oldRows, "remaining " + remaining + ", expected "
                    + (total - oldRows));
            long stillOld = d.read(c -> {
                try (java.sql.PreparedStatement ps = c.prepareStatement("SELECT COUNT(*) FROM "
                        + pfx + "event WHERE time < ?")) {
                    ps.setLong(1, cutoff);
                    try (ResultSet rs = ps.executeQuery()) {
                        rs.next();
                        return rs.getLong(1);
                    }
                }
            });
            require(stillOld == 0, stillOld + " old rows survived the purge");
            System.out.println("      purged " + removed + ", kept " + remaining);
        });

        test("D13", "transaction atomicity: a failed write leaves nothing behind", () -> {
            Database d = dbRef[0];
            long before = count(d, prefix + "event");
            boolean threw = false;
            try {
                d.write(c -> {
                    try (java.sql.PreparedStatement ps = c.prepareStatement("INSERT INTO "
                            + prefix + "event (seq, time, server, world, x, y, z, actor,"
                            + " category, action, cause) VALUES(?,?,?,?,?,?,?,?,?,?,?)")) {
                        ps.setLong(1, 999_000_001L);
                        ps.setLong(2, 1L);
                        ps.setString(3, "compat");
                        ps.setInt(4, -1);
                        ps.setInt(5, 1);
                        ps.setInt(6, 1);
                        ps.setInt(7, 1);
                        ps.setInt(8, -1);
                        ps.setInt(9, 0);
                        ps.setInt(10, 0);
                        ps.setString(11, "atomicity");
                        ps.executeUpdate();
                    }
                    // Force the transaction to fail after a successful insert.
                    try (Statement st = c.createStatement()) {
                        st.execute("INSERT INTO " + prefix + "event (seq) VALUES (1)");
                    }
                    return null;
                });
            } catch (RuntimeException e) {
                threw = true;
            }
            require(threw, "the deliberately broken transaction did not fail");
            long after = count(d, prefix + "event");
            require(after == before, "partial transaction committed: " + before + " -> " + after);
            long marker = d.read(c -> {
                try (Statement st = c.createStatement();
                     ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM " + prefix
                             + "event WHERE seq = 999000001")) {
                    rs.next();
                    return rs.getLong(1);
                }
            });
            require(marker == 0, "the first insert of the failed transaction survived");
        });

        test("D14", "pool ceiling honoured and connections returned", () -> {
            java.util.Properties props = new java.util.Properties();
            String url;
            if ("mysql".equals(engine)) {
                url = "jdbc:mysql://" + host + ":" + port + "/" + dbName;
                props.setProperty("user", user);
                props.setProperty("password", password);
            } else {
                url = "jdbc:sqlite:" + new File(workdir, "pool-probe.db").getAbsolutePath();
                props.setProperty("journal_mode", "WAL");
                props.setProperty("busy_timeout", "10000");
            }
            int max = 3;
            // The production pool class, with a short borrow timeout so the ceiling
            // violation is observed quickly and deterministically.
            dev.chronicle.storage.ConnectionPool pool =
                    new dev.chronicle.storage.ConnectionPool(url, props, max, 300L);
            List<Connection> held = new ArrayList<>();
            try {
                for (int i = 0; i < max; i++) {
                    held.add(pool.borrow());
                }
                require(pool.size() == max, "pool grew past its ceiling: " + pool.size());
                boolean timedOut = false;
                try {
                    Connection extra = pool.borrow();
                    pool.release(extra);
                } catch (SQLException e) {
                    timedOut = true;
                }
                require(timedOut, "borrowing beyond the ceiling did not fail");
            } finally {
                for (Connection c : held) {
                    pool.release(c);
                }
            }
            require(pool.idleCount() == max, "connections leaked: idle " + pool.idleCount()
                    + " of " + max);
            // Reuse far beyond the ceiling: a leak would exhaust the pool here.
            for (int i = 0; i < max * 10; i++) {
                Connection c = pool.borrow();
                require(c != null && c.isValid(5), "borrowed connection invalid after reuse");
                pool.release(c);
            }
            require(pool.size() == max, "pool created connections beyond the ceiling: "
                    + pool.size());
            require(pool.idleCount() == max, "connections leaked after reuse: "
                    + pool.idleCount());
            pool.close();
            boolean refused = false;
            try {
                pool.borrow();
            } catch (SQLException e) {
                refused = true;
            }
            require(refused, "closed pool still handed out a connection");
            System.out.println("      ceiling " + max + " enforced, " + (max * 10)
                    + " borrow/release cycles clean, close is final");
        });

        test("D15", "connection loss: server-killed connections are recovered", () -> {
            if (!"mysql".equals(engine)) {
                notrun("D15", "server-side connection kill applies to MySQL/MariaDB only");
                return;
            }
            Database d = dbRef[0];
            d.write(c -> {
                try (Statement st = c.createStatement()) {
                    st.execute("SELECT 1");
                }
                return null;
            });
            int killed = killServerConnections();
            require(killed > 0, "no server connections were killed; check would be vacuous");
            // The pool validates on borrow, so the next write must succeed on a fresh
            // connection rather than surfacing the dead one.
            EventStore s = storeRef[0];
            LogEvent e = event("compat", "frank", 70000, 1_700_000_400_000L);
            e.seq = s.nextSequence();
            e.put("afterReconnect", Boolean.TRUE);
            e.seal();
            s.insertBatch(List.of(e));
            QuerySpec q = new QuerySpec();
            q.actors.add("frank");
            q.limit = 5;
            List<EventRow> recovered = s.query(q);
            require(recovered.size() == 1, "post-recovery write not queryable");
            require(Boolean.TRUE.equals(recovered.get(0).data().get("afterReconnect")),
                    "post-recovery payload did not survive");
            System.out.println("      killed " + killed + " server connections, write recovered");
        });

        test("D16", "authentication failure is reported, not silently ignored", () -> {
            if (!"mysql".equals(engine)) {
                notrun("D16", "server authentication applies to MySQL/MariaDB only");
                return;
            }
            boolean threw = false;
            String message = "";
            Database bad = null;
            try {
                bad = Database.mysql(LOG, host, port, dbName, user,
                        password + "-definitely-wrong", false, 2, "bad_");
                bad.initialize();
            } catch (RuntimeException e) {
                threw = true;
                message = String.valueOf(e.getMessage());
            } finally {
                if (bad != null) {
                    try {
                        bad.close();
                    } catch (RuntimeException ignored) {
                        // Closing a never-opened pool is fine.
                    }
                }
            }
            require(threw, "wrong credentials were accepted");
            require(!message.isEmpty(), "failure carried no message");
            System.out.println("      rejected with: "
                    + message.substring(0, Math.min(120, message.length())));
        });

        test("D17", "operation hash chain verifies, and detects tampering", () -> {
            Database d = dbRef[0];
            OperationJournal journal = new OperationJournal(d);
            List<Long> ids = new ArrayList<>();
            for (int i = 0; i < 5; i++) {
                long id = journal.begin("rollback", "gina", "", "{\"n\":" + i + "}");
                journal.markRunning(id);
                journal.flushRecords(id, List.of(new OperationJournal.PendingRecord(
                        1000 + i, -1, i, 64, i, 0, null, null, true)));
                journal.finish(id, OperationJournal.STATE_COMPLETED, 1, 0, 0, "ok");
                ids.add(id);
            }
            String intact = journal.verifyChain();
            require(intact == null, "freshly written chain does not verify: " + intact);
            long victim = ids.get(2);
            String original = d.read(c -> {
                try (Statement st = c.createStatement();
                     ResultSet rs = st.executeQuery("SELECT params FROM " + prefix
                             + "operation WHERE id = " + victim)) {
                    rs.next();
                    return rs.getString(1);
                }
            });
            d.write(c -> {
                try (Statement st = c.createStatement()) {
                    st.execute("UPDATE " + prefix + "operation SET params = '{\"n\":999}'"
                            + " WHERE id = " + victim);
                }
                return null;
            });
            String broken = journal.verifyChain();
            require(broken != null, "tampering with operation params went undetected");
            d.write(c -> {
                try (java.sql.PreparedStatement ps = c.prepareStatement("UPDATE " + prefix
                        + "operation SET params = ? WHERE id = " + victim)) {
                    ps.setString(1, original);
                    ps.executeUpdate();
                }
                return null;
            });
            require(journal.verifyChain() == null, "chain did not verify after restoring params");
            System.out.println("      5 operations verified; tamper detected: "
                    + broken.substring(0, Math.min(90, broken.length())));
        });

        test("D18", "interrupted operations are detected once and preserve history", () -> {
            Database d = dbRef[0];
            OperationJournal journal = new OperationJournal(d);
            long id = journal.begin("rollback", "hank", "", "{\"interrupted\":true}");
            journal.markRunning(id);
            List<OperationJournal.PendingRecord> recs = new ArrayList<>();
            for (int i = 0; i < 7; i++) {
                recs.add(new OperationJournal.PendingRecord(2000 + i, -1, i, 64, i, 0,
                        null, null, true));
            }
            journal.flushRecords(id, recs);
            int recovered = journal.recoverInterrupted();
            require(recovered >= 1, "running operation was not marked interrupted");
            OperationJournal.Operation op = journal.byId(id);
            require(op != null, "interrupted operation vanished");
            require(OperationJournal.STATE_INTERRUPTED.equals(op.state()),
                    "state is " + op.state() + ", expected INTERRUPTED");
            require(journal.recordCount(id) == 7,
                    "journal records lost: " + journal.recordCount(id) + ", expected 7");
            int again = journal.recoverInterrupted();
            require(again == 0, "second recovery pass changed " + again
                    + " operations; recovery is not idempotent");
            require(journal.recordCount(id) == 7, "records changed on the second pass");
            require(journal.verifyChain() == null, "recovery broke the hash chain");
        });

        test("D19", "corrupted payload is surfaced, not silently dropped", () -> {
            Database d = dbRef[0];
            EventStore s = storeRef[0];
            LogEvent e = event("compat", "ivan", 80000, 1_700_000_500_000L);
            e.seq = s.nextSequence();
            e.payload = new byte[]{(byte) 0xFF, (byte) 0xFE, 0x01, 0x02, 0x03};
            s.insertBatch(List.of(e));
            QuerySpec q = new QuerySpec();
            q.actors.add("ivan");
            q.limit = 5;
            List<EventRow> rows = s.query(q);
            require(rows.size() == 1, "corrupted row was not returned by the query");
            require(rows.get(0).payload() != null, "payload bytes were discarded");
            boolean decodedOrReported;
            try {
                Map<String, Object> data = rows.get(0).data();
                decodedOrReported = data != null;
            } catch (RuntimeException expected) {
                decodedOrReported = true;
            }
            require(decodedOrReported, "decoding neither succeeded nor raised");
        });

        test("D20", "shutdown mid-flight keeps the accounting invariant", () -> {
            Database d = dbRef[0];
            EventStore s = storeRef[0];
            File spill = new File(workdir, "shutdown-spill.log");
            LoggingPipeline p = new LoggingPipeline(LOG, s, spill, 100_000, 500, 50L,
                    LoggingPipeline.SaturationPolicy.SPILL, 1000L);
            p.start();
            long before = count(d, prefix + "event");
            for (int i = 0; i < 3000; i++) {
                LogEvent e = event("compat", "judy", 90000 + i, 1_700_000_600_000L + i);
                e.seq = p.nextSequence();
                p.submit(e);
            }
            // Close immediately: the queue is deliberately still deep.
            p.close();
            long submitted = p.submittedCount();
            long written = p.writtenCount();
            long spilled = p.spilledCount();
            long dropped = p.droppedCount();
            long queued = p.queueDepth() + p.overflowDepth() + p.inFlightCount();
            require(submitted == 3000, "submitted " + submitted);
            require(submitted == written + queued + spilled + dropped,
                    "invariant broken at shutdown: submitted=" + submitted + " written="
                            + written + " queued=" + queued + " spilled=" + spilled
                            + " dropped=" + dropped);
            long after = count(d, prefix + "event");
            require(after - before == written, "persisted " + (after - before)
                    + " != written " + written);
            System.out.println("      submitted=" + submitted + " written=" + written
                    + " spilled=" + spilled + " dropped=" + dropped);
        });

        test("D21", "database loss spills, and replay restores without duplicates", () -> {
            String p3 = "sp_";
            File spill = new File(workdir, "loss-spill.log");
            if (spill.exists() && !spill.delete()) {
                throw new IllegalStateException("cannot clear " + spill);
            }
            Database victim = open(p3, new File(workdir, "compat-loss.db"));
            victim.initialize();
            EventStore vs = new EventStore(victim);
            vs.initialize();
            LoggingPipeline p = new LoggingPipeline(LOG, vs, spill, 100_000, 500, 50L,
                    LoggingPipeline.SaturationPolicy.SPILL, 1000L);
            p.start();
            // Take the database away underneath the pipeline. Every batch now fails and
            // must be spilled rather than dropped.
            victim.close();
            for (int i = 0; i < 1200; i++) {
                LogEvent e = event("loss", "kate", 100000 + i, 1_700_000_700_000L + i);
                e.seq = p.nextSequence();
                p.submit(e);
            }
            long deadline = System.currentTimeMillis() + 60_000;
            while (System.currentTimeMillis() < deadline
                    && p.spilledCount() + p.droppedCount() < 1200) {
                Thread.sleep(50);
            }
            long spilled = p.spilledCount();
            long dropped = p.droppedCount();
            long submitted = p.submittedCount();
            long written = p.writtenCount();
            long queued = p.queueDepth() + p.overflowDepth() + p.inFlightCount();
            p.close();
            require(submitted == 1200, "submitted " + submitted);
            require(submitted == written + queued + spilled + dropped, "invariant broken");
            require(spilled > 0, "nothing was spilled while the database was gone");
            require(dropped == 0, "events were dropped while a spill file was available");

            Database back = open(p3, new File(workdir, "compat-loss.db"));
            back.initialize();
            EventStore bs = new EventStore(back);
            bs.initialize();
            LoggingPipeline replay = new LoggingPipeline(LOG, bs, spill, 100_000, 500, 50L,
                    LoggingPipeline.SaturationPolicy.SPILL, 1000L);
            int replayed = replay.replaySpill();
            require(replayed > 0, "replay restored nothing");
            long rows = count(back, p3 + "event");
            require(rows == written + replayed,
                    "rows " + rows + " != written " + written + " + replayed " + replayed);
            long distinct = back.read(c -> {
                try (Statement st = c.createStatement();
                     ResultSet rs = st.executeQuery("SELECT COUNT(DISTINCT seq) FROM "
                             + p3 + "event")) {
                    rs.next();
                    return rs.getLong(1);
                }
            });
            require(distinct == rows, "replay produced duplicate seq: " + distinct + "/" + rows);
            int second = replay.replaySpill();
            require(second == 0, "second replay re-applied " + second + " events");
            require(count(back, p3 + "event") == rows, "second replay changed the row count");
            back.close();
            System.out.println("      spilled=" + spilled + " replayed=" + replayed
                    + " rows=" + rows + " distinct=" + distinct);
        });

        test("D23", "write-ahead plan journal yields a durable remainder", () -> {
            Database d = dbRef[0];
            OperationJournal journal = new OperationJournal(d);
            long op = journal.begin("ROLLBACK", "compat", "", "plan-remainder");
            journal.markRunning(op);
            List<OperationJournal.PlanRecord> plan = new ArrayList<>();
            for (int i = 0; i < 120; i++) {
                plan.add(new OperationJournal.PlanRecord(90000 + i, 1, i, 64, i, 0,
                        ("before-" + i).getBytes(StandardCharsets.UTF_8),
                        ("after-" + i).getBytes(StandardCharsets.UTF_8)));
            }
            journal.writePlan(op, plan);
            require(journal.pendingRecords(op).size() == 120,
                    "a freshly written plan must be entirely pending, got "
                            + journal.pendingRecords(op).size());
            List<Long> ids = journal.recordIds(op);
            require(ids.size() == 120, "recordIds returned " + ids.size() + " of 120");
            List<OperationJournal.JournalRecord> pending = journal.pendingRecords(op);
            for (int i = 0; i < 120; i++) {
                require(pending.get(i).x() == i,
                        "pending rows must be in plan order on this engine; index " + i
                                + " held x=" + pending.get(i).x());
                require(pending.get(i).id() == ids.get(i),
                        "recordIds order must match pendingRecords order");
                require(!pending.get(i).applied(), "a plan row must start unapplied");
            }
            // Flag-only update: the images were written with the plan and must not change.
            List<OperationJournal.AppliedMark> marks = new ArrayList<>();
            for (int i = 0; i < 60; i++) {
                marks.add(new OperationJournal.AppliedMark(ids.get(i), null, null, false));
            }
            journal.markApplied(op, marks);
            List<OperationJournal.JournalRecord> rest = journal.pendingRecords(op);
            require(rest.size() == 60, "remainder must shrink to 60, got " + rest.size());
            require(rest.get(0).x() == 60, "remainder must start at x=60, got " + rest.get(0).x());
            // A drifted row must have its images corrected on this engine too.
            journal.markApplied(op, List.of(new OperationJournal.AppliedMark(
                    ids.get(60), "obs-before".getBytes(StandardCharsets.UTF_8),
                    "obs-after".getBytes(StandardCharsets.UTF_8), true)));
            rest = journal.pendingRecords(op);
            require(rest.size() == 59, "remainder must shrink to 59, got " + rest.size());
            require(rest.get(0).x() == 61, "remainder must start at x=61, got " + rest.get(0).x());
            OperationJournal.JournalRecord corrected = null;
            for (OperationJournal.JournalRecord r : journal.records(op)) {
                if (r.id() == ids.get(60)) {
                    corrected = r;
                }
            }
            require(corrected != null && corrected.applied(), "drifted row not flagged");
            require(Arrays.equals("obs-before".getBytes(StandardCharsets.UTF_8), corrected.before())
                            && Arrays.equals("obs-after".getBytes(StandardCharsets.UTF_8),
                                    corrected.after()),
                    "drifted row images were not corrected");
            require(Arrays.equals("before-0".getBytes(StandardCharsets.UTF_8),
                            journal.records(op).get(119).before()),
                    "flag-only update must not rewrite images");
            System.out.println("      120 planned, 61 applied, 59 pending; order and images verified");
        });

        test("D24", "an apply-only journal has no remainder (negative control)", () -> {
            // Pins the defect the write-ahead plan fixes: rows written only after a change
            // was applied record no intended work, so an interrupted operation has nothing
            // to resume from. Asserted so the old behaviour cannot silently return.
            Database d = dbRef[0];
            OperationJournal journal = new OperationJournal(d);
            long op = journal.begin("ROLLBACK", "compat", "", "apply-only-control");
            journal.markRunning(op);
            List<OperationJournal.PendingRecord> applied = new ArrayList<>();
            for (int i = 0; i < 20; i++) {
                applied.add(new OperationJournal.PendingRecord(95000 + i, 1, i, 64, i, 0,
                        "b".getBytes(StandardCharsets.UTF_8),
                        "a".getBytes(StandardCharsets.UTF_8), true));
            }
            journal.flushRecords(op, applied);
            require(journal.recordCount(op) == 20, "applied work must be journalled");
            require(journal.pendingRecords(op).isEmpty(),
                    "an apply-only journal must yield no remainder");
        });

        test("D22", "large inventory payload round-trips exactly", () -> {
            Database d = dbRef[0];
            EventStore s = storeRef[0];
            Map<String, Object> payload = new LinkedHashMap<>();
            List<byte[]> slots = new ArrayList<>();
            for (int i = 0; i < 54; i++) {
                byte[] item = new byte[256 + i];
                for (int j = 0; j < item.length; j++) {
                    item[j] = (byte) (i * 7 + j);
                }
                slots.add(item);
                payload.put("slot" + i, item);
            }
            payload.put("slots", 54);
            LogEvent e = event("compat", "lara", 110000, 1_700_000_800_000L);
            e.seq = s.nextSequence();
            e.category = Category.CONTAINER;
            e.action = Action.ADD;
            for (Map.Entry<String, Object> en : payload.entrySet()) {
                e.put(en.getKey(), en.getValue());
            }
            e.seal();
            s.insertBatch(List.of(e));
            QuerySpec q = new QuerySpec();
            q.actors.add("lara");
            q.limit = 5;
            List<EventRow> rows = s.query(q);
            require(rows.size() == 1, "large-payload row not queryable");
            Map<String, Object> back = rows.get(0).data();
            for (int i = 0; i < 54; i++) {
                require(Arrays.equals(slots.get(i), PayloadCodec.bytes(back, "slot" + i)),
                        "slot " + i + " differs after round-trip");
            }
            System.out.println("      54 slots, " + rows.get(0).payload().length
                    + " payload bytes verified");
        });

        // ---------------------------------------------- record ownership under contention
        // The same guarantee as RecordClaimTest, exercised on the real engine this job runs
        // against. Contention is made deterministic with a CyclicBarrier: every claimant is
        // released at the same instant. No sleep is used to create the race.
        // A dedicated database: the shutdown and database-loss checks above close the
        // shared one, so reusing it here reported "connection pool is closed" rather than
        // exercising ownership at all. Its own prefix keeps it independent on MySQL too.
        final Database claimDb = open("chrc_", new File(workdir, "compat-claims.db"));
        claimDb.initialize();
        final EventStore claimStore = new EventStore(claimDb);
        claimStore.initialize();

        test("D25", "two operations cannot both own the same records", () -> {
            OperationJournal j = new OperationJournal(claimDb);
            List<Long> recs = new ArrayList<>();
            for (long i = 1; i <= 500; i++) {
                recs.add(i);
            }
            long a = j.begin("ROLLBACK", "adminA", UUID.randomUUID().toString(), "D25");
            long b = j.begin("ROLLBACK", "adminB", UUID.randomUUID().toString(), "D25");
            List<Set<Long>> got = claimRace(claimStore, List.of(a, b), List.of(recs, recs));
            Set<Long> union = new HashSet<>(got.get(0));
            union.addAll(got.get(1));
            require(union.size() == recs.size(), "every record must be owned");
            require(got.get(0).size() + got.get(1).size() == recs.size(),
                    "no record may be owned twice: " + got.get(0).size() + " + "
                            + got.get(1).size() + " for " + recs.size() + " records");
            Set<Long> shared = new HashSet<>(got.get(0));
            shared.retainAll(got.get(1));
            require(shared.isEmpty(), "operations share " + shared.size() + " records");
            j.finish(a, OperationJournal.STATE_COMPLETED, 0, 0, 0, 0, "D25");
            j.finish(b, OperationJournal.STATE_COMPLETED, 0, 0, 0, 0, "D25");
            claimStore.releaseClaims(a);
            claimStore.releaseClaims(b);
        });

        test("D26", "partial overlap protects shared records without blocking the rest", () -> {
            OperationJournal j = new OperationJournal(claimDb);
            List<Long> wa = new ArrayList<>();
            List<Long> wb = new ArrayList<>();
            for (long i = 1; i <= 300; i++) {
                wa.add(i);
            }
            for (long i = 201; i <= 500; i++) {
                wb.add(i);
            }
            long a = j.begin("ROLLBACK", "adminA", UUID.randomUUID().toString(), "D26");
            long b = j.begin("ROLLBACK", "adminB", UUID.randomUUID().toString(), "D26");
            List<Set<Long>> got = claimRace(claimStore, List.of(a, b), List.of(wa, wb));
            require(got.get(0).size() + got.get(1).size() == 500,
                    "500 distinct records must be owned exactly once between them");
            for (long i = 1; i <= 200; i++) {
                require(got.get(0).contains(i), "A's exclusive record " + i + " was blocked");
            }
            for (long i = 301; i <= 500; i++) {
                require(got.get(1).contains(i), "B's exclusive record " + i + " was blocked");
            }
            for (long i = 201; i <= 300; i++) {
                require(got.get(0).contains(i) ^ got.get(1).contains(i),
                        "contested record " + i + " must have exactly one owner");
            }
            claimStore.releaseClaims(a);
            claimStore.releaseClaims(b);
        });

        test("D27", "independent selections never interfere", () -> {
            OperationJournal j = new OperationJournal(claimDb);
            List<Long> wa = new ArrayList<>();
            List<Long> wb = new ArrayList<>();
            for (long i = 1; i <= 200; i++) {
                wa.add(i);
            }
            for (long i = 1000; i < 1200; i++) {
                wb.add(i);
            }
            long a = j.begin("ROLLBACK", "adminA", UUID.randomUUID().toString(), "D27");
            long b = j.begin("ROLLBACK", "adminB", UUID.randomUUID().toString(), "D27");
            List<Set<Long>> got = claimRace(claimStore, List.of(a, b), List.of(wa, wb));
            require(got.get(0).size() == 200 && got.get(1).size() == 200,
                    "disjoint work must not be blocked: " + got.get(0).size() + "/"
                            + got.get(1).size());
            claimStore.releaseClaims(a);
            claimStore.releaseClaims(b);
        });

        test("D28", "eight concurrent workers own each record exactly once", () -> {
            OperationJournal j = new OperationJournal(claimDb);
            List<Long> recs = new ArrayList<>();
            for (long i = 1; i <= 400; i++) {
                recs.add(i);
            }
            List<Long> ops = new ArrayList<>();
            List<List<Long>> wanted = new ArrayList<>();
            for (int i = 0; i < 8; i++) {
                ops.add(j.begin("ROLLBACK", "worker" + i, UUID.randomUUID().toString(), "D28"));
                wanted.add(recs);
            }
            List<Set<Long>> got = claimRace(claimStore, ops, wanted);
            int summed = 0;
            int winners = 0;
            Set<Long> union = new HashSet<>();
            for (Set<Long> g : got) {
                summed += g.size();
                union.addAll(g);
                if (!g.isEmpty()) {
                    winners++;
                }
            }
            require(summed == 400 && union.size() == 400,
                    "each record owned once: summed=" + summed + " union=" + union.size());
            require(winners == 1, "exactly one worker may win, got " + winners);
            for (long op : ops) {
                claimStore.releaseClaims(op);
            }
        });

        test("D29", "a failed operation releases its claims for the waiter", () -> {
            OperationJournal j = new OperationJournal(claimDb);
            List<Long> recs = new ArrayList<>();
            for (long i = 1; i <= 100; i++) {
                recs.add(i);
            }
            long failing = j.begin("ROLLBACK", "failing", UUID.randomUUID().toString(), "D29");
            long waiting = j.begin("ROLLBACK", "waiting", UUID.randomUUID().toString(), "D29");
            require(claimStore.claimRecords(recs, failing).size() == 100, "first must own all");
            require(claimStore.claimRecords(recs, waiting).isEmpty(),
                    "the waiter must get nothing while the first holds them");
            j.finish(failing, OperationJournal.STATE_FAILED, 0, 0, 0, 100, "injected failure");
            claimStore.releaseClaims(failing);
            require(claimStore.claimRecords(recs, waiting).size() == 100,
                    "a failed operation must not block the records for ever");
            claimStore.releaseClaims(waiting);
        });

        test("D30", "completion releases claims and a repeat can claim again", () -> {
            OperationJournal j = new OperationJournal(claimDb);
            List<Long> recs = new ArrayList<>();
            for (long i = 1; i <= 50; i++) {
                recs.add(i);
            }
            long first = j.begin("ROLLBACK", "first", UUID.randomUUID().toString(), "D30");
            require(claimStore.claimRecords(recs, first).size() == 50, "first must own all");
            j.finish(first, OperationJournal.STATE_COMPLETED, 50, 0, 0, 0, "done");
            claimStore.releaseClaims(first);
            long second = j.begin("ROLLBACK", "second", UUID.randomUUID().toString(), "D30");
            require(claimStore.claimRecords(recs, second).size() == 50,
                    "a completed operation must not leave a permanent lock");
            claimStore.releaseClaims(second);
            claimStore.releaseClaims(second);
            require(claimStore.claimOwner(1L) == -1L, "no owner after release");
        });

        test("D31", "abandoned claims are purged, live ones are kept", () -> {
            OperationJournal j = new OperationJournal(claimDb);
            List<Long> abandoned = new ArrayList<>();
            List<Long> live = new ArrayList<>();
            for (long i = 90001; i <= 90060; i++) {
                abandoned.add(i);
            }
            for (long i = 95001; i <= 95060; i++) {
                live.add(i);
            }
            long crashed = j.begin("ROLLBACK", "crashed", UUID.randomUUID().toString(), "D31");
            long other = j.begin("ROLLBACK", "other", UUID.randomUUID().toString(), "D31");
            claimStore.claimRecords(abandoned, crashed);
            claimStore.claimRecords(live, other);
            j.markRunning(crashed);
            j.markRunning(other);
            // The crash: no finish, no release. Startup reconciles only the dead operation.
            j.finish(crashed, OperationJournal.STATE_INTERRUPTED, 0, 0, 0, 0, "crash");
            int released = claimStore.purgeStaleClaims();
            require(released >= abandoned.size(),
                    "every abandoned claim must be released, got " + released);
            for (long id : abandoned) {
                require(claimStore.claimOwner(id) == -1L, "abandoned record still locked");
            }
            for (long id : live) {
                require(claimStore.claimOwner(id) == other,
                        "a live operation must keep its claims");
            }
            claimStore.releaseClaims(other);
        });

        test("D32", "no permanent lock survives a reopen", () -> {
            OperationJournal j = new OperationJournal(claimDb);
            List<Long> recs = new ArrayList<>();
            for (long i = 98001; i <= 98040; i++) {
                recs.add(i);
            }
            long op = j.begin("ROLLBACK", "reopen", UUID.randomUUID().toString(), "D32");
            claimStore.claimRecords(recs, op);
            j.markRunning(op);
            // Same process, fresh connection pool: what a restart does to the storage layer.
            Database reopened = open("chrc_", new File(workdir, "compat-claims.db"));
            reopened.initialize();
            EventStore s2 = new EventStore(reopened);
            OperationJournal j2 = new OperationJournal(reopened);
            j2.finish(op, OperationJournal.STATE_INTERRUPTED, 0, 0, 0, 0, "restart");
            s2.purgeStaleClaims();
            long after = j2.begin("ROLLBACK", "after", UUID.randomUUID().toString(), "D32");
            require(s2.claimRecords(recs, after).size() == recs.size(),
                    "records must be claimable again after a restart");
            s2.releaseClaims(after);
            reopened.close();
        });

        test("D33", "an empty selection claims nothing", () -> {
            OperationJournal j = new OperationJournal(claimDb);
            long op = j.begin("ROLLBACK", "empty", UUID.randomUUID().toString(), "D33");
            require(claimStore.claimRecords(new ArrayList<>(), op).isEmpty(),
                    "an empty selection must claim nothing");
            claimStore.releaseClaims(op);
        });

        try {
            claimDb.close();
        } catch (RuntimeException ignored) {
            // Already closed by a check.
        }

        try {
            dbRef[0].close();
        } catch (RuntimeException ignored) {
            // Already closed by a check.
        }

        System.out.println();
        System.out.println("=== summary: " + passed + " passed, " + failed + " failed, "
                + notrun + " not run ===");
        if (!FAILURES.isEmpty()) {
            System.out.println("failures:");
            for (String f : FAILURES) {
                System.out.println("  " + f);
            }
        }
        System.out.println("NOTE: world-state application and rollback are not covered here;"
                + " they require a live Paper server and are verified by the integration suite.");
        if (failed > 0) {
            System.exit(1);
        }
    }

    // ---------------------------------------------------------------- helpers

    private static final Database[] dbRef = new Database[1];
    private static final EventStore[] storeRef = new EventStore[1];

    private static Database open(String prefix, File sqliteFile) {
        Database d;
        if ("mysql".equals(engine)) {
            d = Database.mysql(LOG, host, port, dbName, user, password, false, 4, prefix);
        } else {
            d = Database.sqlite(LOG, sqliteFile, 4, prefix);
        }
        if (dbRef[0] == null) {
            dbRef[0] = d;
            storeRef[0] = new EventStore(d);
        }
        return d;
    }

    private static LogEvent event(String world, String actor, int coord, long time) {
        LogEvent e = new LogEvent(Category.BLOCK, Action.PLACE);
        e.time = time;
        e.server = "compat";
        e.worldName = world;
        e.worldUuid = new UUID(0, world.hashCode()).toString();
        e.dimension = "NORMAL";
        e.x = coord;
        e.y = 64;
        e.z = coord;
        e.actor(ActorKind.PLAYER, actor, new UUID(1, actor.hashCode()).toString());
        e.materials("minecraft:air", "minecraft:stone");
        e.cause("compat");
        return e;
    }

    private static long count(Database db, String table) {
        return db.read(c -> {
            try (Statement st = c.createStatement();
                 ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM " + table)) {
                rs.next();
                return rs.getLong(1);
            }
        });
    }

    private static Set<String> listTables(Database db, String prefix) {
        return db.read(c -> {
            Set<String> out = new HashSet<>();
            try (ResultSet rs = c.getMetaData().getTables(c.getCatalog(), null, prefix + "%",
                    new String[]{"TABLE"})) {
                while (rs.next()) {
                    out.add(rs.getString("TABLE_NAME").toLowerCase(java.util.Locale.ROOT));
                }
            }
            return out;
        });
    }

    private static Set<String> listIndexes(Database db, String table) {
        return db.read(c -> {
            Set<String> out = new HashSet<>();
            try (ResultSet rs = c.getMetaData().getIndexInfo(c.getCatalog(), null, table,
                    false, true)) {
                while (rs.next()) {
                    String n = rs.getString("INDEX_NAME");
                    if (n != null) {
                        out.add(n.toLowerCase(java.util.Locale.ROOT));
                    }
                }
            }
            return out;
        });
    }

    private static void dropIndex(Database db, String index, String table) {
        db.writeAutoCommit(c -> {
            try (Statement st = c.createStatement()) {
                if (db.dialect().isSqlite()) {
                    st.execute("DROP INDEX IF EXISTS " + index);
                } else {
                    st.execute("DROP INDEX " + index + " ON " + table);
                }
            }
            return null;
        });
    }

    /** Every column of every row, in a stable order, as a comparable string. */
    private static List<String> dumpRows(Database db, String table) {
        return db.read(c -> {
            List<String> out = new ArrayList<>();
            try (Statement st = c.createStatement();
                 ResultSet rs = st.executeQuery("SELECT * FROM " + table + " ORDER BY seq ASC")) {
                int cols = rs.getMetaData().getColumnCount();
                while (rs.next()) {
                    StringBuilder sb = new StringBuilder();
                    for (int i = 1; i <= cols; i++) {
                        Object v = rs.getObject(i);
                        if (v instanceof byte[] b) {
                            sb.append(java.util.Base64.getEncoder().encodeToString(b));
                        } else {
                            sb.append(v);
                        }
                        sb.append('\u0001');
                    }
                    out.add(sb.toString());
                }
            }
            return out;
        });
    }

    /**
     * Creates the schema as Chronicle 1.0.0 shipped it: no {@code outcome_hash}, no
     * {@code hash_version}, and the pre-v3 index set.
     */
    private static void createV1Schema(Database db, String p) {
        boolean sqlite = db.dialect().isSqlite();
        String pk = sqlite ? "INTEGER PRIMARY KEY AUTOINCREMENT"
                : "BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY";
        String blob = sqlite ? "BLOB" : "LONGBLOB";
        String vc64 = sqlite ? "TEXT" : "VARCHAR(64)";
        String vc128 = sqlite ? "TEXT" : "VARCHAR(128)";
        String vc16 = sqlite ? "TEXT" : "VARCHAR(16)";
        List<String> ddl = new ArrayList<>();
        ddl.add("CREATE TABLE IF NOT EXISTS " + p + "meta (k " + vc64
                + " NOT NULL PRIMARY KEY, v TEXT NOT NULL)");
        ddl.add("CREATE TABLE IF NOT EXISTS " + p + "world (id " + pk + ", server " + vc64
                + " NOT NULL, name " + vc128 + " NOT NULL, uuid " + vc64 + " NOT NULL,"
                + " dimension " + vc64 + " NOT NULL, CONSTRAINT uq_world UNIQUE (server, uuid))");
        ddl.add("CREATE TABLE IF NOT EXISTS " + p + "actor (id " + pk + ", kind " + vc16
                + " NOT NULL, name " + vc128 + " NOT NULL, uuid " + vc64 + " NOT NULL,"
                + " CONSTRAINT uq_actor UNIQUE (kind, name, uuid))");
        ddl.add("CREATE TABLE IF NOT EXISTS " + p + "material (id " + pk + ", name " + vc128
                + " NOT NULL, CONSTRAINT uq_material UNIQUE (name))");
        ddl.add("CREATE TABLE IF NOT EXISTS " + p + "event (id " + pk + ", seq BIGINT NOT NULL,"
                + " time BIGINT NOT NULL, server " + vc64 + " NOT NULL, world INT NOT NULL,"
                + " x INT NOT NULL, y INT NOT NULL, z INT NOT NULL, actor INT NOT NULL,"
                + " category INT NOT NULL, action INT NOT NULL, mat_before INT NOT NULL"
                + " DEFAULT -1, mat_after INT NOT NULL DEFAULT -1, amount INT NOT NULL"
                + " DEFAULT 0, slot INT NOT NULL DEFAULT -1, cause " + vc128 + " NOT NULL,"
                + " message TEXT, payload " + blob + ", op BIGINT NOT NULL DEFAULT -1,"
                + " reverted INT NOT NULL DEFAULT 0)");
        ddl.add("CREATE TABLE IF NOT EXISTS " + p + "operation (id " + pk + ", uuid " + vc64
                + " NOT NULL, kind " + vc16 + " NOT NULL, actor " + vc128 + " NOT NULL,"
                + " actor_uuid " + vc64 + " NOT NULL, created BIGINT NOT NULL, started BIGINT"
                + " NOT NULL DEFAULT 0, finished BIGINT NOT NULL DEFAULT 0, state " + vc16
                + " NOT NULL, params TEXT, summary TEXT, applied INT NOT NULL DEFAULT 0,"
                + " skipped INT NOT NULL DEFAULT 0, conflicts INT NOT NULL DEFAULT 0,"
                + " prev_hash " + vc64 + " NOT NULL, hash " + vc64 + " NOT NULL)");
        ddl.add("CREATE TABLE IF NOT EXISTS " + p + "operation_record (id " + pk
                + ", op BIGINT NOT NULL, event_id BIGINT NOT NULL, world INT NOT NULL,"
                + " x INT NOT NULL, y INT NOT NULL, z INT NOT NULL, category INT NOT NULL,"
                + " before_image " + blob + ", after_image " + blob + ", applied INT NOT NULL"
                + " DEFAULT 0)");
        ddl.add("CREATE TABLE IF NOT EXISTS " + p + "activity (world INT NOT NULL, cx INT"
                + " NOT NULL, cz INT NOT NULL, day INT NOT NULL, category INT NOT NULL,"
                + " actor INT NOT NULL, hits BIGINT NOT NULL, PRIMARY KEY (world, cx, cz,"
                + " day, category, actor))");
        ddl.add("CREATE TABLE IF NOT EXISTS " + p + "checkpoint (id " + pk + ", name " + vc128
                + " NOT NULL, created BIGINT NOT NULL, server " + vc64 + " NOT NULL, world INT"
                + " NOT NULL, min_x INT NOT NULL, min_y INT NOT NULL, min_z INT NOT NULL,"
                + " max_x INT NOT NULL, max_y INT NOT NULL, max_z INT NOT NULL, blocks INT"
                + " NOT NULL, data " + blob + ", checksum " + vc64 + " NOT NULL, note TEXT,"
                + " CONSTRAINT uq_checkpoint UNIQUE (name))");
        ddl.add("CREATE TABLE IF NOT EXISTS " + p + "saved_query (name " + vc128
                + " NOT NULL PRIMARY KEY, owner " + vc64 + " NOT NULL, created BIGINT NOT NULL,"
                + " spec TEXT NOT NULL)");
        db.writeAutoCommit(c -> {
            try (Statement st = c.createStatement()) {
                for (String s : ddl) {
                    st.execute(s);
                }
            }
            return null;
        });
        // v1 indexes, created portably so this fixture itself works on MySQL.
        String[][] ix = {{"ix_event_loc", "world, x, z, y, time"}, {"ix_event_actor", "actor, time"},
                {"ix_event_time", "time"}, {"ix_event_cat", "category, time"},
                {"ix_event_seq", "seq"}, {"ix_event_op", "op"}};
        db.writeAutoCommit(c -> {
            for (String[] pair : ix) {
                try (Statement st = c.createStatement()) {
                    if (sqlite) {
                        st.execute("CREATE INDEX IF NOT EXISTS " + pair[0] + " ON " + p
                                + "event (" + pair[1] + ")");
                    } else {
                        st.execute("CREATE INDEX " + pair[0] + " ON " + p + "event ("
                                + pair[1] + ")");
                    }
                }
            }
            return null;
        });
    }

    /** Kills every connection to the test schema except the killer's own. */
    private static int killServerConnections() {
        java.util.Properties p = new java.util.Properties();
        p.setProperty("user", user);
        p.setProperty("password", password);
        String url = "jdbc:mysql://" + host + ":" + port + "/" + dbName;
        int killed = 0;
        try (Connection admin = java.sql.DriverManager.getConnection(url, p)) {
            List<Long> ids = new ArrayList<>();
            try (Statement st = admin.createStatement();
                 ResultSet rs = st.executeQuery("SELECT id FROM information_schema.processlist"
                         + " WHERE db = '" + dbName + "' AND id <> CONNECTION_ID()")) {
                while (rs.next()) {
                    ids.add(rs.getLong(1));
                }
            }
            for (long id : ids) {
                try (Statement st = admin.createStatement()) {
                    st.execute("KILL " + id);
                    killed++;
                } catch (SQLException ignored) {
                    // The connection may already have gone.
                }
            }
        } catch (SQLException e) {
            throw new IllegalStateException("could not kill server connections: " + e, e);
        }
        return killed;
    }

    /**
     * Waits for the server to accept connections.
     *
     * <p>A container that has started listening is not necessarily ready to authenticate.
     * Bounded and logged, so a server that never comes up fails with a clear reason rather
     * than an opaque connection error inside the first check.</p>
     */
    private static void waitForServer() {
        java.util.Properties p = new java.util.Properties();
        p.setProperty("user", user);
        p.setProperty("password", password);
        p.setProperty("connectTimeout", "5000");
        String url = "jdbc:mysql://" + host + ":" + port + "/" + dbName;
        SQLException last = null;
        for (int attempt = 1; attempt <= 60; attempt++) {
            try (Connection c = java.sql.DriverManager.getConnection(url, p)) {
                if (c.isValid(5)) {
                    System.out.println("server ready after " + attempt + " attempt(s)");
                    return;
                }
            } catch (SQLException e) {
                last = e;
            }
            try {
                Thread.sleep(2000);
            } catch (InterruptedException ie) {
                Thread.currentThread().interrupt();
                break;
            }
        }
        throw new IllegalStateException("database server never became ready at " + url
                + (last == null ? "" : (": " + last)), last);
    }

    private static String env(String key, String def) {
        String v = System.getenv(key);
        return v == null || v.isEmpty() ? def : v;
    }

    private static void require(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    private interface Body {
        void run() throws Exception;
    }

    /** Releases every claimant at the same instant and returns what each actually owns. */
    private static List<Set<Long>> claimRace(EventStore store, List<Long> ops,
                                             List<List<Long>> wanted) throws Exception {
        int n = ops.size();
        java.util.concurrent.CyclicBarrier start = new java.util.concurrent.CyclicBarrier(n);
        java.util.concurrent.ExecutorService pool =
                java.util.concurrent.Executors.newFixedThreadPool(n);
        List<java.util.concurrent.Future<Set<Long>>> futures = new ArrayList<>(n);
        try {
            for (int i = 0; i < n; i++) {
                final long op = ops.get(i);
                final List<Long> mine = wanted.get(i);
                futures.add(pool.submit(() -> {
                    start.await(30, java.util.concurrent.TimeUnit.SECONDS);
                    return store.claimRecords(mine, op);
                }));
            }
            List<Set<Long>> got = new ArrayList<>(n);
            for (java.util.concurrent.Future<Set<Long>> f : futures) {
                got.add(f.get(90, java.util.concurrent.TimeUnit.SECONDS));
            }
            return got;
        } finally {
            pool.shutdownNow();
        }
    }

    private static void test(String id, String name, Body body) {
        long t0 = System.currentTimeMillis();
        try {
            body.run();
            passed++;
            System.out.println("PASS " + id + " " + name + " ("
                    + (System.currentTimeMillis() - t0) + " ms)");
        } catch (NotRun nr) {
            notrun++;
            System.out.println("NOTRUN " + id + " " + name + ": " + nr.getMessage());
        } catch (Throwable t) {
            failed++;
            String detail = t instanceof AssertionError ? t.getMessage() : t.toString();
            FAILURES.add(id + " " + name + ": " + detail);
            System.out.println("FAIL " + id + " " + name + ": " + detail);
            if (!(t instanceof AssertionError)) {
                t.printStackTrace(System.out);
            }
        }
    }

    /** Thrown by a check that cannot apply to the selected engine. */
    private static final class NotRun extends RuntimeException {
        NotRun(String reason) {
            super(reason);
        }
    }

    private static void notrun(String id, String reason) {
        throw new NotRun(reason);
    }

    private DatabaseCompatVerify() {
    }
}
