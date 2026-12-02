package dev.chronicle.storage;

import java.io.File;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.Function;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Owns connections, schema creation and schema migration.
 *
 * <p>Threading contract: {@link #write} serialises on a dedicated lock and is the only way
 * to mutate history; {@link #read} may run concurrently from any worker. No Bukkit API is
 * ever touched from inside these callbacks.</p>
 */
public final class Database implements AutoCloseable {

    /** Current schema version. Bump and add a migration step for every structural change. */
    public static final int SCHEMA_VERSION = 5;

    private final Logger log;
    private final SqlDialect dialect;
    private final ConnectionPool pool;
    private final ReentrantLock writeLock = new ReentrantLock();
    private final String tablePrefix;
    private volatile boolean closed;
    private volatile String engineProduct = "unknown";
    private volatile String engineVersion = "unknown";

    public Database(Logger log, SqlDialect dialect, String url, Properties props,
                    int poolSize, long borrowTimeoutMs, String tablePrefix) {
        this.log = log;
        this.dialect = dialect;
        this.tablePrefix = tablePrefix;
        this.pool = new ConnectionPool(url, props, poolSize, borrowTimeoutMs);
    }

    public static Database sqlite(Logger log, File file, int poolSize, String prefix) {
        File parent = file.getParentFile();
        if (parent != null && !parent.exists() && !parent.mkdirs()) {
            throw new StorageException("cannot create database directory " + parent);
        }
        Properties p = new Properties();
        // WAL gives concurrent readers alongside the single writer; NORMAL is the durable
        // enough / fast enough point for a logging workload (fsync at checkpoint).
        p.setProperty("journal_mode", "WAL");
        p.setProperty("synchronous", "NORMAL");
        p.setProperty("busy_timeout", Integer.toString(SQLITE_BUSY_TIMEOUT_MS));
        p.setProperty("foreign_keys", "true");
        p.setProperty("transaction_mode", "IMMEDIATE");
        return new Database(log, SqlDialect.SQLITE, "jdbc:sqlite:" + file.getAbsolutePath(),
                p, poolSize, 10000L, prefix);
    }

    public static Database mysql(Logger log, String host, int port, String database,
                                 String user, String password, boolean useSsl,
                                 int poolSize, String prefix) {
        return mysql(log, host, port, database, user, password, useSsl, poolSize, prefix, null);
    }

    /**
     * @param libDir optional directory searched for a JDBC driver jar when the server does
     *               not supply one; normally {@code plugins/Chronicle/lib}
     */
    public static Database mysql(Logger log, String host, int port, String database,
                                 String user, String password, boolean useSsl,
                                 int poolSize, String prefix, File libDir) {
        return mysql(log, host, port, database, user, password, useSsl, poolSize, prefix,
                libDir, DEFAULT_LOCK_WAIT_SECONDS, DEFAULT_CONNECT_TIMEOUT_MS,
                DEFAULT_SOCKET_TIMEOUT_MS);
    }

    /**
     * How long SQLite waits for its write lock before reporting SQLITE_BUSY. MySQL's lock
     * wait is derived from this so the two engines fail a blocked write on the same clock.
     */
    public static final int SQLITE_BUSY_TIMEOUT_MS = 10_000;

    /** SQLite's {@code busy_timeout}, in seconds. MySQL is configured to match it. */
    public static final int DEFAULT_LOCK_WAIT_SECONDS = SQLITE_BUSY_TIMEOUT_MS / 1000;
    public static final int DEFAULT_CONNECT_TIMEOUT_MS = 15_000;
    public static final int DEFAULT_SOCKET_TIMEOUT_MS = 120_000;

    /**
     * Opens a MySQL/MariaDB backend with a bounded wait on every blocking operation.
     *
     * <p>Engine parity matters here. SQLite is opened with {@code busy_timeout=10000}, so a
     * locked database rejects a write after ten seconds and the pipeline can retry, give up
     * loudly and spill. MySQL's own default {@code innodb_lock_wait_timeout} is fifty
     * seconds and its JDBC driver waits on a socket forever, so the identical fault took
     * five times longer to surface -- long enough for the queue to fill and start dropping
     * records that SQLite would have spilled. The lock wait is therefore set per session to
     * the same ten seconds, and connect/socket timeouts bound a server that stops
     * answering altogether. These are waits, not retries: the retry/spill contract is
     * unchanged, it simply engages promptly on every engine.</p>
     *
     * @param lockWaitSeconds   InnoDB lock wait per statement; {@code <= 0} leaves the
     *                          server's own default in place
     * @param connectTimeoutMs  TCP connect timeout; {@code <= 0} disables it
     * @param socketTimeoutMs   read timeout on an established connection; {@code <= 0}
     *                          disables it
     */
    public static Database mysql(Logger log, String host, int port, String database,
                                 String user, String password, boolean useSsl,
                                 int poolSize, String prefix, File libDir,
                                 int lockWaitSeconds, int connectTimeoutMs,
                                 int socketTimeoutMs) {
        Properties p = mysqlProperties(user, password, useSsl, lockWaitSeconds,
                connectTimeoutMs, socketTimeoutMs);
        String url = "jdbc:mysql://" + host + ":" + port + "/" + database;
        try {
            JdbcDrivers.ensure(log, url, libDir);
        } catch (java.sql.SQLException e) {
            throw new StorageException(e.getMessage(), e);
        }
        return new Database(log, SqlDialect.MYSQL, url, p, poolSize, 10000L, prefix);
    }

    /**
     * The JDBC session settings for a MySQL/MariaDB backend, separated from opening one so
     * the waits can be asserted without a driver or a server.
     */
    static Properties mysqlProperties(String user, String password, boolean useSsl,
                                      int lockWaitSeconds, int connectTimeoutMs,
                                      int socketTimeoutMs) {
        Properties p = new Properties();
        p.setProperty("user", user);
        p.setProperty("password", password);
        p.setProperty("useSSL", Boolean.toString(useSsl));
        p.setProperty("allowPublicKeyRetrieval", "true");
        p.setProperty("rewriteBatchedStatements", "true");
        p.setProperty("cachePrepStmts", "true");
        p.setProperty("prepStmtCacheSize", "250");
        p.setProperty("prepStmtCacheSqlLimit", "2048");
        p.setProperty("characterEncoding", "utf8");
        p.setProperty("connectionTimeZone", "UTC");
        if (connectTimeoutMs > 0) {
            p.setProperty("connectTimeout", Integer.toString(connectTimeoutMs));
        }
        if (socketTimeoutMs > 0) {
            p.setProperty("socketTimeout", Integer.toString(socketTimeoutMs));
        }
        if (lockWaitSeconds > 0) {
            // Applied by the driver on every new session, so pooled connections cannot
            // inherit a different value from whoever created them.
            p.setProperty("sessionVariables", "innodb_lock_wait_timeout=" + lockWaitSeconds);
        }
        return p;
    }

    public SqlDialect dialect() {
        return dialect;
    }

    public String table(String name) {
        return tablePrefix + name;
    }

    public boolean isClosed() {
        return closed;
    }

    /** Runs read-only work on a pooled connection. */
    public <T> T read(SqlWork<T> work) {
        Connection c = null;
        try {
            c = pool.borrow();
            return work.apply(c);
        } catch (SQLException e) {
            throw new StorageException("read failed: " + e.getMessage(), e);
        } finally {
            pool.release(c);
        }
    }

    /** Runs mutating work under the global write lock, inside a transaction. */
    public <T> T write(SqlWork<T> work) {
        writeLock.lock();
        // The unlock lives in its own finally, outside all connection cleanup. If a
        // rollback, setAutoCommit or pool release ever threw, an unlock placed after
        // them would be skipped and every subsequent write would deadlock silently.
        try {
            Connection c = null;
            boolean ok = false;
            try {
                c = pool.borrow();
                c.setAutoCommit(false);
                T result = work.apply(c);
                c.commit();
                ok = true;
                return result;
            } catch (SQLException e) {
                throw new StorageException("write failed: " + e.getMessage(), e);
            } finally {
                if (c != null) {
                    if (!ok) {
                        try {
                            c.rollback();
                        } catch (SQLException | RuntimeException e) {
                            log.log(Level.WARNING, "rollback failed", e);
                        }
                    }
                    try {
                        c.setAutoCommit(true);
                    } catch (SQLException | RuntimeException ignored) {
                        // Connection is returned to the pool which re-validates it.
                    }
                    try {
                        pool.release(c);
                    } catch (RuntimeException e) {
                        log.log(Level.WARNING, "connection release failed", e);
                    }
                }
            }
        } finally {
            writeLock.unlock();
        }
    }

    /** Runs mutating work under the write lock without opening a transaction. */
    public <T> T writeAutoCommit(SqlWork<T> work) {
        writeLock.lock();
        try {
            Connection c = null;
            try {
                c = pool.borrow();
                return work.apply(c);
            } catch (SQLException e) {
                throw new StorageException("write failed: " + e.getMessage(), e);
            } finally {
                try {
                    pool.release(c);
                } catch (RuntimeException e) {
                    log.log(Level.WARNING, "connection release failed", e);
                }
            }
        } finally {
            writeLock.unlock();
        }
    }

    @FunctionalInterface
    public interface SqlWork<T> {
        T apply(Connection c) throws SQLException;
    }

    public void initialize() {
        writeAutoCommit(c -> {
            try (Statement st = c.createStatement()) {
                for (String ddl : schemaStatements()) {
                    st.execute(ddl);
                }
            }
            for (IndexSpec ix : indexSpecs()) {
                ensureIndex(c, ix);
            }
            return null;
        });
        recordEngineIdentity();
        migrate();
    }

    /**
     * Records which server actually answered, not which one the config named.
     *
     * <p>{@code storage.type: mysql} deliberately covers both MySQL and MariaDB, so the
     * only honest way to state "tested on MariaDB 11.x" is to capture the product string
     * the driver reports. Written to {@code chr_meta} so a database carries the identity
     * of the engine that created it, and logged once at startup.</p>
     */
    private void recordEngineIdentity() {
        try {
            String[] id = read(c -> {
                java.sql.DatabaseMetaData md = c.getMetaData();
                return new String[]{md.getDatabaseProductName(), md.getDatabaseProductVersion()};
            });
            engineProduct = id[0] == null ? "unknown" : id[0];
            engineVersion = id[1] == null ? "unknown" : id[1];
            writeStringMeta("engine_product", engineProduct);
            writeStringMeta("engine_version", engineVersion);
            log.info("Storage engine: " + engineProduct + " " + engineVersion
                    + " (dialect " + dialect + ")");
        } catch (RuntimeException e) {
            // Identity is diagnostic only. Never refuse to start because a driver would
            // not answer a metadata question; the schema itself already succeeded.
            log.log(Level.WARNING, "could not read storage engine identity", e);
        }
    }

    /** Product name reported by the JDBC driver, e.g. {@code SQLite} or {@code MariaDB}. */
    public String engineProduct() {
        return engineProduct;
    }

    /** Product version reported by the JDBC driver. */
    public String engineVersion() {
        return engineVersion;
    }

    /** One index, with the filter that only some engines can store. */
    record IndexSpec(String name, String table, String columns, String filter) {
    }

    /**
     * Creates an index if it is absent, in a form the connected engine accepts.
     *
     * <p>SQLite keeps {@code IF NOT EXISTS} and the partial filter. MySQL 8 rejects both
     * {@code IF NOT EXISTS} and {@code WHERE}, so there the existence probe goes through
     * JDBC metadata and the filter is dropped. MariaDB would accept {@code IF NOT EXISTS}
     * but shares the dialect, and the metadata probe is correct on it too.</p>
     */
    private void ensureIndex(Connection c, IndexSpec ix) throws SQLException {
        String full = table(ix.table());
        if (!dialect.supportsIndexIfNotExists() && indexExists(c, ix.name(), full)) {
            return;
        }
        try (Statement st = c.createStatement()) {
            st.execute(indexDdl(ix));
        }
    }

    /**
     * The exact CREATE INDEX statement for this dialect.
     *
     * <p>Separated from execution so the portability rule can be asserted without a
     * database: MySQL must never receive {@code IF NOT EXISTS} or a {@code WHERE} filter,
     * and SQLite must keep its partial {@code op} index. Package-private for the unit
     * test that guards exactly that.</p>
     */
    String indexDdl(IndexSpec ix) {
        String full = table(ix.table());
        StringBuilder ddl = new StringBuilder("CREATE INDEX ");
        if (dialect.supportsIndexIfNotExists()) {
            ddl.append("IF NOT EXISTS ");
        }
        ddl.append(ix.name()).append(" ON ").append(full).append(" (").append(ix.columns())
                .append(")");
        if (ix.filter() != null && dialect.supportsPartialIndex()) {
            ddl.append(" WHERE ").append(ix.filter());
        }
        return ddl.toString();
    }

    /** Catalog probe that works on MySQL and MariaDB without dialect-specific SQL. */
    private boolean indexExists(Connection c, String indexName, String fullTable)
            throws SQLException {
        try (ResultSet rs = c.getMetaData().getIndexInfo(c.getCatalog(), null, fullTable,
                false, true)) {
            while (rs.next()) {
                String n = rs.getString("INDEX_NAME");
                if (n != null && n.equalsIgnoreCase(indexName)) {
                    return true;
                }
            }
        }
        return false;
    }

    /** Drops an index if present, in a form the connected engine accepts. */
    private void dropIndex(Connection c, String indexName, String tableName)
            throws SQLException {
        String full = table(tableName);
        try (Statement st = c.createStatement()) {
            if (dialect.supportsIndexIfNotExists()) {
                st.execute("DROP INDEX IF EXISTS " + indexName);
            } else if (indexExists(c, indexName, full)) {
                st.execute("DROP INDEX " + indexName + " ON " + full);
            }
        }
    }

    private void migrate() {
        int current = readIntMeta("schema_version", 0);
        if (current == 0) {
            writeStringMeta("schema_version", Integer.toString(SCHEMA_VERSION));
            writeStringMeta("created_at", Long.toString(System.currentTimeMillis()));
            log.info("Chronicle schema created at version " + SCHEMA_VERSION + " (" + dialect + ")");
            return;
        }
        if (current > SCHEMA_VERSION) {
            throw new StorageException("database schema version " + current
                    + " is newer than this build supports (" + SCHEMA_VERSION
                    + "); refusing to start to avoid data loss");
        }
        if (current < SCHEMA_VERSION) {
            log.info("Migrating Chronicle schema " + current + " -> " + SCHEMA_VERSION);
            if (current < 2) {
                migrateTo2();
            }
            if (current < 3) {
                migrateTo3();
            }
            if (current < 4) {
                migrateTo4();
            }
            if (current < 5) {
                migrateTo5();
            }
            writeStringMeta("schema_version", Integer.toString(SCHEMA_VERSION));
        }
    }

    /**
     * v2 adds {@code operation.outcome_hash}.
     *
     * <p>Before v2 the chained hash covered the applied/skipped/conflict counters, which
     * are rewritten when an operation finishes. If a second operation was created while
     * the first was still running, it linked to the first operation's pre-completion
     * hash, and completing the first broke the link. The chain now covers only immutable
     * fields, and the mutable outcome is sealed separately in {@code outcome_hash}.
     * Existing rows get a NULL outcome hash, which verification treats as "not sealed by
     * this version" rather than as corruption.</p>
     */
    private void migrateTo2() {
        if (hasColumn("operation", "outcome_hash")) {
            return;
        }
        writeAutoCommit(c -> {
            try (Statement st = c.createStatement()) {
                st.execute("ALTER TABLE " + table("operation") + " ADD COLUMN outcome_hash "
                        + (dialect.isSqlite() ? "TEXT" : "VARCHAR(64)"));
                // Existing rows keep the v1 formula so their original tamper evidence is
                // preserved. Re-sealing them under the new formula would launder any
                // modification that had already happened.
                st.execute("ALTER TABLE " + table("operation")
                        + " ADD COLUMN hash_version INT NOT NULL DEFAULT 1");
            }
            return null;
        });
        log.info("Added operation.outcome_hash and hash_version (schema v2); "
                + "pre-existing operations remain verifiable under the v1 hash formula");
    }

    /**
     * v3 adds a coordinate-leading event index.
     *
     * <p>Measured against CoreProtect 24.1 on identical load: a point lookup
     * {@code WHERE x=? AND y=? AND z=? ORDER BY seq DESC LIMIT 20} took ~10 ms because
     * the only spatial index leads with {@code world}, so a query without a world
     * filter fell back to {@code SCAN ... USING INDEX ix_event_seq}. Leading with the
     * coordinates and trailing with {@code seq} lets the planner satisfy both the
     * predicate and the ordering from one index. Measured effect on 38,400 rows:
     * 9.967 ms -&gt; 0.008 ms.</p>
     *
     * <p>The same measurement showed a regression on
     * {@code WHERE time &gt; ? AND x BETWEEN ? AND ?} (4.996 ms -&gt; 14.851 ms), because the
     * planner switched to the new index and then had to visit every row to read
     * {@code time}. The covering {@code (x, time)} index answers that count from the
     * index alone: 13.012 ms -&gt; 1.839 ms on the same data.</p>
     */
    private void migrateTo3() {
        writeAutoCommit(c -> {
            ensureIndex(c, new IndexSpec("ix_event_xyz", "event", "x, z, y, seq", null));
            ensureIndex(c, new IndexSpec("ix_event_x_time", "event", "x, time", null));
            return null;
        });
        log.info("Added coordinate-leading and covering (x, time) event indexes "
                + "(schema v3)");
    }

    /**
     * v4 prunes the operation index and adds an actor/seq index.
     *
     * <p><b>No table, column or row changes.</b> Only indexes are touched, so every
     * existing record stays byte-identical and queryable, and a downgrade to 1.0.1 reads
     * the same rows (it simply sees an extra index and a partial one it can still use for
     * {@code op = -1} scans).</p>
     *
     * <p>Evidence, measured on a copy of a real 462,974-row database
     * ({@code benchmarks/cycle2/index-study.json}), against a VACUUM-only control so
     * compaction is not misattributed to the index change:</p>
     * <ul>
     *   <li>{@code ix_event_op} held 4,620,288 bytes while zero rows had {@code op >= 0}.
     *       A partial index removes them.</li>
     *   <li>{@code WHERE actor=? ORDER BY seq DESC LIMIT 200} took 612 ms because
     *       {@code (actor, time)} cannot supply the ordering, forcing a sort of every
     *       matching row. Adding {@code (actor, seq)} made it 0.486 ms.</li>
     *   <li>File size 112,259,072 -&gt; 106,246,144 bytes.</li>
     * </ul>
     *
     * <p>Rejected alternatives, with the measurements that rejected them: replacing
     * {@code (actor, time)} outright made a narrow old window go 0.010 ms -&gt; 129 ms and
     * an actor count 0.004 ms -&gt; 56 ms; dropping the world index made a time-filtered
     * x-range 1.9x slower; adding {@code (world, seq)} made an old world window
     * 50 ms -&gt; 130 ms; dropping {@code ix_event_seq} made {@code ORDER BY seq}
     * 0.5 ms -&gt; 610 ms.</p>
     *
     * <p><b>Resumability.</b> Every step is idempotent and the whole swap runs in one
     * transaction, so an interrupted migration either completed or left the old index
     * intact. The schema version is written only after this returns, so a crash at any
     * point causes the migration to be attempted again on the next start. The partial
     * index is detected from its stored SQL rather than from the version marker, so a
     * database that was interrupted mid-swap is still repaired correctly.</p>
     */
    /**
     * v5 adds record ownership for recovery operations.
     *
     * <p>Both steps are additive and idempotent, so an interrupted migration is safe to
     * re-run. No existing row or column is rewritten: history is untouched, which is what
     * the upgrade regression asserts byte-for-byte.</p>
     */
    private void migrateTo5() {
        writeAutoCommit(c -> {
            try (Statement st = c.createStatement()) {
                st.execute("CREATE TABLE IF NOT EXISTS " + table("claim")
                        + " (event_id BIGINT NOT NULL PRIMARY KEY, op BIGINT NOT NULL,"
                        + " claimed BIGINT NOT NULL)");
            }
            ensureIndex(c, new IndexSpec("ix_claim_op", "claim", "op", null));
            return null;
        });
        if (!hasColumn("operation", "unavailable")) {
            writeAutoCommit(c -> {
                try (Statement st = c.createStatement()) {
                    st.execute("ALTER TABLE " + table("operation")
                            + " ADD COLUMN unavailable INT NOT NULL DEFAULT 0");
                }
                return null;
            });
        }
        log.info("Schema v5: record claims added (chr_claim) and operation.unavailable; "
                + "no history rows or columns were changed");
    }

    private void migrateTo4() {
        // Step 1: additive, safe to run twice, and useful even if step 2 is interrupted.
        writeAutoCommit(c -> {
            ensureIndex(c, new IndexSpec("ix_event_actor_seq", "event", "actor, seq", null));
            return null;
        });
        // Step 2: swap the full op index for a partial one, atomically -- SQLite only.
        // MySQL and MariaDB cannot store a filtered index, so on those engines the full
        // (op) index is the final state and there is nothing to swap. Previously this
        // branch ran everywhere: opIndexIsPartial() answered false on every non-SQLite
        // start, so each startup issued MySQL-invalid DDL and failed.
        if (dialect.supportsPartialIndex()) {
            if (!opIndexIsPartial()) {
                write(c -> {
                    dropIndex(c, "ix_event_op", "event");
                    try (Statement st = c.createStatement()) {
                        st.execute("CREATE INDEX ix_event_op ON " + table("event")
                                + " (op) WHERE op >= 0");
                    }
                    return null;
                });
            }
            log.info("Schema v4: ix_event_op is now partial (op >= 0) and ix_event_actor_seq "
                    + "was added; no rows or columns were changed");
        } else {
            writeAutoCommit(c -> {
                ensureIndex(c, new IndexSpec("ix_event_op", "event", "op", null));
                return null;
            });
            log.info("Schema v4: ix_event_actor_seq was added and ix_event_op kept as a "
                    + "full index (" + dialect + " has no partial indexes); "
                    + "no rows or columns were changed");
        }
    }

    /**
     * True when {@code ix_event_op} already carries the {@code op >= 0} filter.
     *
     * <p>Read from the stored DDL so an interrupted swap is detected even if the schema
     * version marker was never advanced. On dialects without {@code sqlite_master} the
     * answer is conservatively false, which only causes an idempotent re-create.</p>
     */
    private boolean opIndexIsPartial() {
        if (!dialect.isSqlite()) {
            return false;
        }
        return read(c -> {
            try (Statement st = c.createStatement();
                 ResultSet rs = st.executeQuery("SELECT sql FROM sqlite_master "
                         + "WHERE type='index' AND name='ix_event_op'")) {
                if (rs.next()) {
                    String sql = rs.getString(1);
                    return sql != null && sql.toLowerCase(java.util.Locale.ROOT).contains("where");
                }
                return false;
            }
        });
    }

    /** True when the named table already has the named column. */
    public boolean hasColumn(String tableName, String column) {
        String full = table(tableName);
        return read(c -> {
            try {
                if (dialect.isSqlite()) {
                    try (Statement st = c.createStatement();
                         ResultSet rs = st.executeQuery("PRAGMA table_info(" + full + ")")) {
                        while (rs.next()) {
                            if (column.equalsIgnoreCase(rs.getString(2))) {
                                return true;
                            }
                        }
                        return false;
                    }
                }
                try (ResultSet rs = c.getMetaData().getColumns(c.getCatalog(), null, full,
                        column)) {
                    return rs.next();
                }
            } catch (SQLException e) {
                return false;
            }
        });
    }

    public int readIntMeta(String key, int def) {
        String v = readMeta(key);
        if (v == null) {
            return def;
        }
        try {
            return Integer.parseInt(v.trim());
        } catch (NumberFormatException e) {
            return def;
        }
    }

    public String readMeta(String key) {
        return read(c -> {
            try (PreparedStatement ps = c.prepareStatement(
                    "SELECT v FROM " + table("meta") + " WHERE k = ?")) {
                ps.setString(1, key);
                try (ResultSet rs = ps.executeQuery()) {
                    return rs.next() ? rs.getString(1) : null;
                }
            }
        });
    }

    public void writeStringMeta(String key, String value) {
        writeAutoCommit(c -> {
            try (PreparedStatement ps = c.prepareStatement(
                    "DELETE FROM " + table("meta") + " WHERE k = ?")) {
                ps.setString(1, key);
                ps.executeUpdate();
            }
            try (PreparedStatement ps = c.prepareStatement(
                    "INSERT INTO " + table("meta") + "(k, v) VALUES(?, ?)")) {
                ps.setString(1, key);
                ps.setString(2, value);
                ps.executeUpdate();
            }
            return null;
        });
    }

    private List<String> schemaStatements() {
        List<String> s = new ArrayList<>();
        String pk = dialect.pk();
        String blob = dialect.blob();
        String vc64 = dialect.varchar(64);
        String vc128 = dialect.varchar(128);
        String vc16 = dialect.varchar(16);
        String txt = dialect.text();

        s.add("CREATE TABLE IF NOT EXISTS " + table("meta")
                + " (k " + vc64 + " NOT NULL PRIMARY KEY, v " + txt + " NOT NULL)");

        s.add("CREATE TABLE IF NOT EXISTS " + table("world")
                + " (id " + pk + ", server " + vc64 + " NOT NULL, name " + vc128
                + " NOT NULL, uuid " + vc64 + " NOT NULL, dimension " + vc64
                + " NOT NULL, CONSTRAINT uq_world UNIQUE (server, uuid))");

        s.add("CREATE TABLE IF NOT EXISTS " + table("actor")
                + " (id " + pk + ", kind " + vc16 + " NOT NULL, name " + vc128
                + " NOT NULL, uuid " + vc64 + " NOT NULL,"
                + " CONSTRAINT uq_actor UNIQUE (kind, name, uuid))");

        s.add("CREATE TABLE IF NOT EXISTS " + table("material")
                + " (id " + pk + ", name " + vc128 + " NOT NULL,"
                + " CONSTRAINT uq_material UNIQUE (name))");

        s.add("CREATE TABLE IF NOT EXISTS " + table("event")
                + " (id " + pk + ", seq BIGINT NOT NULL, time BIGINT NOT NULL,"
                + " server " + vc64 + " NOT NULL, world INT NOT NULL,"
                + " x INT NOT NULL, y INT NOT NULL, z INT NOT NULL,"
                + " actor INT NOT NULL, category INT NOT NULL, action INT NOT NULL,"
                + " mat_before INT NOT NULL DEFAULT -1, mat_after INT NOT NULL DEFAULT -1,"
                + " amount INT NOT NULL DEFAULT 0, slot INT NOT NULL DEFAULT -1,"
                + " cause " + vc128 + " NOT NULL, message " + txt + ","
                + " payload " + blob + ","
                + " op BIGINT NOT NULL DEFAULT -1, reverted INT NOT NULL DEFAULT 0)");

        // Indexes are declared separately (indexSpecs) because MySQL accepts neither
        // "IF NOT EXISTS" nor a partial filter on CREATE INDEX.

        s.add("CREATE TABLE IF NOT EXISTS " + table("operation")
                + " (id " + pk + ", uuid " + vc64 + " NOT NULL, kind " + vc16
                + " NOT NULL, actor " + vc128 + " NOT NULL, actor_uuid " + vc64
                + " NOT NULL, created BIGINT NOT NULL, started BIGINT NOT NULL DEFAULT 0,"
                + " finished BIGINT NOT NULL DEFAULT 0, state " + vc16
                + " NOT NULL, params " + txt + ", summary " + txt + ","
                + " applied INT NOT NULL DEFAULT 0, skipped INT NOT NULL DEFAULT 0,"
                + " conflicts INT NOT NULL DEFAULT 0, prev_hash " + vc64
                + " NOT NULL, hash " + vc64 + " NOT NULL, outcome_hash " + vc64 + ","
                + " hash_version INT NOT NULL DEFAULT 2,"
                + " unavailable INT NOT NULL DEFAULT 0)");

        s.add("CREATE TABLE IF NOT EXISTS " + table("operation_record")
                + " (id " + pk + ", op BIGINT NOT NULL, event_id BIGINT NOT NULL,"
                + " world INT NOT NULL, x INT NOT NULL, y INT NOT NULL, z INT NOT NULL,"
                + " category INT NOT NULL, before_image " + blob + ", after_image " + blob
                + ", applied INT NOT NULL DEFAULT 0)");

        s.add("CREATE TABLE IF NOT EXISTS " + table("activity")
                + " (world INT NOT NULL, cx INT NOT NULL, cz INT NOT NULL, day INT NOT NULL,"
                + " category INT NOT NULL, actor INT NOT NULL, hits BIGINT NOT NULL,"
                + " PRIMARY KEY (world, cx, cz, day, category, actor))");

        s.add("CREATE TABLE IF NOT EXISTS " + table("checkpoint")
                + " (id " + pk + ", name " + vc128 + " NOT NULL, created BIGINT NOT NULL,"
                + " server " + vc64 + " NOT NULL, world INT NOT NULL,"
                + " min_x INT NOT NULL, min_y INT NOT NULL, min_z INT NOT NULL,"
                + " max_x INT NOT NULL, max_y INT NOT NULL, max_z INT NOT NULL,"
                + " blocks INT NOT NULL, data " + blob + ", checksum " + vc64
                + " NOT NULL, note " + txt + ", CONSTRAINT uq_checkpoint UNIQUE (name))");

        s.add("CREATE TABLE IF NOT EXISTS " + table("saved_query")
                + " (name " + vc128 + " NOT NULL PRIMARY KEY, owner " + vc64
                + " NOT NULL, created BIGINT NOT NULL, spec " + txt + " NOT NULL)");

        // Record ownership. The primary key IS the mutual exclusion: two operations
        // cannot both insert the same event_id, on any engine, without either of them
        // having to take a lock explicitly. See EventStore.claimRecords.
        s.add("CREATE TABLE IF NOT EXISTS " + table("claim")
                + " (event_id BIGINT NOT NULL PRIMARY KEY, op BIGINT NOT NULL,"
                + " claimed BIGINT NOT NULL)");

        return s;
    }

    /**
     * Every index Chronicle needs, engine-independently.
     *
     * <p>The comments record the measurements that chose each shape; they were taken on
     * SQLite and are the reason the set is what it is. On MySQL/MariaDB the same column
     * lists are created without filters, so the plans are available but the space saving
     * from the partial {@code op} index is not.</p>
     */
    List<IndexSpec> indexSpecs() {
        List<IndexSpec> s = new ArrayList<>();
        s.add(new IndexSpec("ix_event_loc", "event", "world, x, z, y, time", null));
        s.add(new IndexSpec("ix_event_actor", "event", "actor, time", null));
        // Trailing seq serves "newest first for this actor" without a sort. Kept
        // alongside (actor, time), not instead of it: replacing the time index made a
        // narrow old time window 7,800x slower because the planner had to walk past
        // every newer row. Measured: 612 ms -> 0.486 ms, old window unchanged at 0.010 ms.
        s.add(new IndexSpec("ix_event_actor_seq", "event", "actor, seq", null));
        // Release and stale-claim purge are both "everything owned by this operation".
        s.add(new IndexSpec("ix_claim_op", "claim", "op", null));
        s.add(new IndexSpec("ix_event_time", "event", "time", null));
        s.add(new IndexSpec("ix_event_cat", "event", "category, time", null));
        s.add(new IndexSpec("ix_event_seq", "event", "seq", null));
        // Partial on SQLite: only rows attached to a recovery operation. Every event
        // never rolled back carries op = -1, so a full index stores one entry per event
        // to answer a query matching none. Measured on a real 462,974-row database:
        // 4,620,288 bytes for zero usable entries. Queries state "op >= 0" so the planner
        // can prove the predicate implies the filter; EventStore does exactly that.
        // MySQL/MariaDB store it unfiltered -- same plans, no space saving.
        s.add(new IndexSpec("ix_event_op", "event", "op", "op >= 0"));
        // Coordinate-leading: serves lookups that do not constrain the world, and
        // carries seq so "newest first at this block" needs no separate sort.
        s.add(new IndexSpec("ix_event_xyz", "event", "x, z, y, seq", null));
        // Covering for "how much happened in this x-range recently".
        s.add(new IndexSpec("ix_event_x_time", "event", "x, time", null));
        s.add(new IndexSpec("ix_operation_created", "operation", "created", null));
        s.add(new IndexSpec("ix_oprec_op", "operation_record", "op", null));
        return s;
    }

    /** SQLite integrity_check / MySQL table check. Returns human readable findings. */
    public List<String> integrityCheck() {
        List<String> out = new ArrayList<>();
        if (dialect.isSqlite()) {
            read(c -> {
                try (Statement st = c.createStatement();
                     ResultSet rs = st.executeQuery("PRAGMA integrity_check")) {
                    while (rs.next()) {
                        out.add(rs.getString(1));
                    }
                }
                return null;
            });
        } else {
            for (String t : new String[]{"event", "operation", "operation_record", "actor",
                    "world", "material", "activity", "checkpoint"}) {
                read(c -> {
                    try (Statement st = c.createStatement();
                         ResultSet rs = st.executeQuery("CHECK TABLE " + table(t))) {
                        while (rs.next()) {
                            out.add(t + ": " + rs.getString("Msg_type") + " " + rs.getString("Msg_text"));
                        }
                    }
                    return null;
                });
            }
        }
        return out;
    }

    public long tableCount(String name) {
        return read(c -> {
            try (Statement st = c.createStatement();
                 ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM " + table(name))) {
                return rs.next() ? rs.getLong(1) : 0L;
            }
        });
    }

    public int poolSize() {
        return pool.size();
    }

    @Override
    public void close() {
        closed = true;
        pool.close();
        // Release a driver class loader opened for plugins/Chronicle/lib. Without this a
        // reload would leak the loader and keep the jar file handle open.
        JdbcDrivers.closeLibLoader();
    }
}
