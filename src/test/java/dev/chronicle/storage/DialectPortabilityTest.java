package dev.chronicle.storage;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Properties;
import java.util.Set;
import java.util.logging.Logger;
import org.junit.jupiter.api.Test;

/**
 * Guards the DDL portability defect that made MySQL unusable.
 *
 * <p>Chronicle emitted {@code CREATE INDEX IF NOT EXISTS} and a partial
 * {@code CREATE INDEX ... WHERE op >= 0} unconditionally. MariaDB accepts the first form,
 * MySQL 8 rejects it, and neither accepts the second. Because one {@code mysql} setting
 * serves both servers, the only safe rule is: never send either construct to a server
 * dialect. These assertions run without a database, so the rule cannot regress silently
 * between runs of the real-engine compatibility workflow.</p>
 *
 * <p>The negative control matters: asserting only that SQLite keeps its filter would pass
 * against the original broken code. The MySQL assertions are what fail on it.</p>
 */
class DialectPortabilityTest {

    private static Database db(SqlDialect dialect) {
        // The constructor only builds a pool; no connection is opened, so this needs no
        // server and no driver.
        return new Database(Logger.getLogger("DialectPortabilityTest"), dialect,
                "jdbc:" + (dialect.isSqlite() ? "sqlite:mem" : "mysql://localhost/none"),
                new Properties(), 2, 1000L, "chr_");
    }

    @Test
    void mysqlNeverReceivesIfNotExistsOrAFilter() {
        Database d = db(SqlDialect.MYSQL);
        List<Database.IndexSpec> specs = d.indexSpecs();
        assertFalse(specs.isEmpty(), "index specifications must not be empty");
        for (Database.IndexSpec ix : specs) {
            String ddl = d.indexDdl(ix).toUpperCase(Locale.ROOT);
            assertFalse(ddl.contains("IF NOT EXISTS"),
                    "MySQL rejects CREATE INDEX IF NOT EXISTS: " + ddl);
            assertFalse(ddl.contains(" WHERE "),
                    "MySQL and MariaDB reject a partial index filter: " + ddl);
            assertTrue(ddl.startsWith("CREATE INDEX "), "unexpected DDL shape: " + ddl);
        }
    }

    @Test
    void sqliteKeepsThePartialOperationIndex() {
        Database d = db(SqlDialect.SQLITE);
        String opIndex = null;
        for (Database.IndexSpec ix : d.indexSpecs()) {
            if (ix.name().equals("ix_event_op")) {
                opIndex = d.indexDdl(ix);
            }
        }
        assertTrue(opIndex != null, "ix_event_op must still be declared");
        assertTrue(opIndex.contains("IF NOT EXISTS"),
                "SQLite should keep the idempotent form: " + opIndex);
        assertTrue(opIndex.contains("WHERE op >= 0"),
                "the measured space saving comes from the partial filter: " + opIndex);
    }

    @Test
    void bothDialectsDeclareTheSameIndexSet() {
        Set<String> sqlite = new HashSet<>();
        for (Database.IndexSpec ix : db(SqlDialect.SQLITE).indexSpecs()) {
            sqlite.add(ix.name() + "|" + ix.table() + "|" + ix.columns());
        }
        Set<String> mysql = new HashSet<>();
        for (Database.IndexSpec ix : db(SqlDialect.MYSQL).indexSpecs()) {
            mysql.add(ix.name() + "|" + ix.table() + "|" + ix.columns());
        }
        assertEquals(sqlite, mysql,
                "the same indexes must exist on every engine; only the syntax may differ");
        // 12 since schema v5 added ix_claim_op, which backs claim release and the
        // startup purge of abandoned claims.
        assertEquals(12, sqlite.size(), "index set changed; update the compatibility evidence");
    }

    @Test
    void dialectCapabilitiesMatchTheEngines() {
        assertTrue(SqlDialect.SQLITE.supportsPartialIndex());
        assertTrue(SqlDialect.SQLITE.supportsIndexIfNotExists());
        assertFalse(SqlDialect.MYSQL.supportsPartialIndex());
        assertFalse(SqlDialect.MYSQL.supportsIndexIfNotExists(),
                "MariaDB accepts IF NOT EXISTS but MySQL does not, and one setting serves both");
    }
}
