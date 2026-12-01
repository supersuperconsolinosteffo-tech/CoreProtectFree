package dev.chronicle.storage;

/**
 * SQL differences between the supported engines. Keeping them in one place avoids dialect
 * branching leaking into query construction.
 */
public enum SqlDialect {
    SQLITE,
    MYSQL;

    public boolean isSqlite() {
        return this == SQLITE;
    }

    /**
     * True when the engine supports partial (filtered) indexes.
     *
     * <p>Only SQLite does. MySQL 8 and MariaDB both reject {@code CREATE INDEX ... WHERE},
     * so the {@code op} index is created unfiltered there. That costs space but keeps the
     * same query plans available; {@code EventStore}'s redundant {@code op >= 0} guard is
     * harmless on a full index.</p>
     */
    public boolean supportsPartialIndex() {
        return this == SQLITE;
    }

    /**
     * True when the engine accepts {@code CREATE INDEX IF NOT EXISTS} / {@code DROP INDEX
     * IF EXISTS}.
     *
     * <p>MariaDB does (10.1.4+), MySQL 8 does <b>not</b> — it raises a syntax error. Since
     * one dialect setting serves both servers, Chronicle never emits the {@code IF
     * [NOT] EXISTS} form on a server dialect and probes the catalog instead.</p>
     */
    public boolean supportsIndexIfNotExists() {
        return this == SQLITE;
    }

    /** Auto incrementing 64 bit primary key declaration. */
    public String pk() {
        return this == SQLITE
                ? "INTEGER PRIMARY KEY AUTOINCREMENT"
                : "BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY";
    }

    public String blob() {
        return this == SQLITE ? "BLOB" : "LONGBLOB";
    }

    public String text() {
        return this == SQLITE ? "TEXT" : "TEXT";
    }

    public String varchar(int n) {
        return this == SQLITE ? "TEXT" : "VARCHAR(" + n + ")";
    }

    /** Insert that tolerates a duplicate unique key without aborting the transaction. */
    public String insertIgnore() {
        return this == SQLITE ? "INSERT OR IGNORE INTO" : "INSERT IGNORE INTO";
    }

    public String nowMillis() {
        return this == SQLITE ? "(strftime('%s','now') * 1000)" : "(UNIX_TIMESTAMP(NOW(3)) * 1000)";
    }

    /** Engine specific statement that returns a lightweight connectivity probe. */
    public String probe() {
        return "SELECT 1";
    }
}
