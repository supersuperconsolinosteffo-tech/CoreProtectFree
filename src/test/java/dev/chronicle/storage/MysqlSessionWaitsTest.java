package dev.chronicle.storage;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Properties;
import org.junit.jupiter.api.Test;

/**
 * Guards the engine-parity defect that made a locked MySQL behave differently from a
 * locked SQLite.
 *
 * <p>SQLite is opened with {@code busy_timeout=10000}: a blocked write is rejected after
 * ten seconds, so the pipeline retries three times, logs the failure and spills within
 * roughly half a minute. MySQL was opened with no lock wait of its own, inheriting the
 * server's {@code innodb_lock_wait_timeout} of fifty seconds, and with no socket timeout at
 * all. The same fault therefore took five times longer to surface -- and a server that
 * stopped answering left the writer blocked forever. Both are the "database unavailable"
 * case the spill path exists for, so the waits have to match across engines.</p>
 *
 * <p>These assertions need no driver and no server: they check the session settings the
 * driver is handed. The real-engine consequence is asserted separately by the fault
 * injection tests in the world-lifecycle suite, which block writes on a live server.</p>
 */
class MysqlSessionWaitsTest {

    private static Properties defaults() {
        return Database.mysqlProperties("u", "p", false,
                Database.DEFAULT_LOCK_WAIT_SECONDS,
                Database.DEFAULT_CONNECT_TIMEOUT_MS,
                Database.DEFAULT_SOCKET_TIMEOUT_MS);
    }

    @Test
    void lockWaitMatchesSqliteBusyTimeout() {
        // The invariant is the *parity*, not a literal: changing one side alone must fail.
        assertEquals(Database.SQLITE_BUSY_TIMEOUT_MS,
                Database.DEFAULT_LOCK_WAIT_SECONDS * 1000,
                "MySQL's lock wait must equal SQLite's busy_timeout, so a blocked write "
                        + "fails on the same clock on every engine");
        assertEquals("innodb_lock_wait_timeout=" + Database.DEFAULT_LOCK_WAIT_SECONDS,
                defaults().getProperty("sessionVariables"),
                "the lock wait must be set per session, not left to the server default");
    }

    @Test
    void aSilentServerCannotBlockTheWriterForever() {
        Properties p = defaults();
        assertTrue(Integer.parseInt(p.getProperty("socketTimeout")) > 0,
                "a read timeout is required: without one a server that stops answering "
                        + "leaves the writer blocked indefinitely");
        assertTrue(Integer.parseInt(p.getProperty("connectTimeout")) > 0,
                "a connect timeout is required for an unreachable host");
    }

    @Test
    void zeroRestoresTheServersOwnBehaviour() {
        // The escape hatch has to actually remove the setting rather than send 0, which
        // MySQL reads as "no timeout" for locks but as an invalid value elsewhere.
        Properties p = Database.mysqlProperties("u", "p", false, 0, 0, 0);
        assertFalse(p.containsKey("sessionVariables"),
                "lock-wait-seconds: 0 must leave the server's own setting alone");
        assertFalse(p.containsKey("connectTimeout"));
        assertFalse(p.containsKey("socketTimeout"));
    }

    @Test
    void anExplicitWaitIsPassedThroughUnchanged() {
        Properties p = Database.mysqlProperties("u", "p", false, 3, 2500, 45000);
        assertEquals("innodb_lock_wait_timeout=3", p.getProperty("sessionVariables"));
        assertEquals("2500", p.getProperty("connectTimeout"));
        assertEquals("45000", p.getProperty("socketTimeout"));
    }

    @Test
    void batchingAndEncodingSettingsArePreserved() {
        // These were tuned for the write path; a change to the waits must not drop them.
        Properties p = defaults();
        assertEquals("true", p.getProperty("rewriteBatchedStatements"));
        assertEquals("true", p.getProperty("cachePrepStmts"));
        assertEquals("utf8", p.getProperty("characterEncoding"));
        assertEquals("UTC", p.getProperty("connectionTimeZone"));
        assertEquals("u", p.getProperty("user"));
        assertEquals("p", p.getProperty("password"));
        assertEquals("false", p.getProperty("useSSL"));
    }
}
