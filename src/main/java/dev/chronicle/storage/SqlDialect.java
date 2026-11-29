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
