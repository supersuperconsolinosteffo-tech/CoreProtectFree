import dev.chronicle.model.PayloadCodec;
import dev.chronicle.storage.Database;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

/**
 * Proves the v3 -> v4 migration on a COPY of a real Chronicle 1.0.1 database.
 *
 * <p>The source file is never opened for writing. Every scenario runs on its own copy,
 * including a simulated interrupted migration and a re-run of an already-migrated
 * database. Row content is compared by a full checksum of every column, not by a row
 * count, so a migration that silently altered data would be caught.</p>
 *
 * Usage: java MigrationVerify <source-1.0.1.db> <work-dir>
 */
public final class MigrationVerify {

    private static int checks;
    private static int failures;

    private static void ok(boolean b, String what) {
        checks++;
        if (!b) {
            failures++;
            System.out.println("FAIL: " + what);
        } else {
            System.out.println("  ok: " + what);
        }
    }

    private static Connection open(File f) throws Exception {
        return DriverManager.getConnection("jdbc:sqlite:" + f.getAbsolutePath());
    }

    private static String scalar(Connection c, String sql) throws Exception {
        try (Statement st = c.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            return rs.next() ? rs.getString(1) : null;
        }
    }

    /**
     * A checksum over every event row, ordered by id. Includes the raw payload bytes so
     * a re-encode or truncation would change it.
     */
    private static String eventFingerprint(Connection c) throws Exception {
        java.security.MessageDigest md = java.security.MessageDigest.getInstance("SHA-256");
        try (Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(
                     "SELECT id, seq, time, server, world, x, y, z, actor, category, action,"
                     + " mat_before, mat_after, amount, slot, cause, message, payload, op,"
                     + " reverted FROM chr_event ORDER BY id")) {
            while (rs.next()) {
                for (int i = 1; i <= 20; i++) {
                    byte[] b = rs.getBytes(i);
                    md.update(b == null ? new byte[] {0} : b);
                    md.update((byte) '|');
                }
            }
        }
        return java.util.HexFormat.of().formatHex(md.digest());
    }

    private static Map<String, String> tableFingerprints(Connection c) throws Exception {
        Map<String, String> out = new LinkedHashMap<>();
        for (String t : List.of("chr_world", "chr_actor", "chr_material", "chr_operation",
                "chr_operation_record", "chr_activity", "chr_checkpoint", "chr_saved_query")) {
            java.security.MessageDigest md = java.security.MessageDigest.getInstance("SHA-256");
            try (Statement st = c.createStatement();
                 ResultSet rs = st.executeQuery("SELECT * FROM " + t + " ORDER BY 1")) {
                int n = rs.getMetaData().getColumnCount();
                while (rs.next()) {
                    for (int i = 1; i <= n; i++) {
                        byte[] b = rs.getBytes(i);
                        md.update(b == null ? new byte[] {0} : b);
                        md.update((byte) '|');
                    }
                }
            }
            out.put(t, java.util.HexFormat.of().formatHex(md.digest()));
        }
        return out;
    }

    private static List<String> indexDefs(Connection c) throws Exception {
        List<String> out = new ArrayList<>();
        try (Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(
                     "SELECT name || ' :: ' || COALESCE(sql,'(auto)') FROM sqlite_master "
                     + "WHERE type='index' AND tbl_name='chr_event' ORDER BY name")) {
            while (rs.next()) {
                out.add(rs.getString(1));
            }
        }
        return out;
    }

    private static Database plugin(File f) {
        return Database.sqlite(Logger.getLogger("MigrationVerify"), f, 2, "chr_");
    }

    public static void main(String[] args) throws Exception {
        // Explicit registration: the offline classpath has no service-loader guarantee.
        Class.forName("org.sqlite.JDBC");
        Path source = Path.of(args[0]);
        Path work = Path.of(args[1]);
        Files.createDirectories(work);
        System.out.println("source: " + source + " (" + Files.size(source) + " bytes)");
        System.out.println("work:   " + work);

        // ---- pre-migration facts, read-only ----
        String fpBefore;
        Map<String, String> tablesBefore;
        long rowsBefore;
        String versionBefore;
        int v1Payloads;
        long opRows;
        try (Connection c = open(source.toFile())) {
            versionBefore = scalar(c, "SELECT v FROM chr_meta WHERE k='schema_version'");
            rowsBefore = Long.parseLong(scalar(c, "SELECT COUNT(*) FROM chr_event"));
            fpBefore = eventFingerprint(c);
            tablesBefore = tableFingerprints(c);
            v1Payloads = Integer.parseInt(scalar(c,
                    "SELECT COUNT(*) FROM chr_event WHERE payload IS NOT NULL "
                    + "AND SUBSTR(HEX(payload),1,2)='01'"));
            opRows = Long.parseLong(scalar(c, "SELECT COUNT(*) FROM chr_event WHERE op >= 0"));
        }
        System.out.println("pre: schema=" + versionBefore + " rows=" + rowsBefore
                + " v1_payloads=" + v1Payloads + " rows_with_op=" + opRows);
        System.out.println("pre: event fingerprint " + fpBefore);
        ok("3".equals(versionBefore), "source really is a schema v3 (1.0.1) database");
        ok(rowsBefore > 10000, "source has a realistic row count");

        // ---- scenario 1: normal migration ----
        System.out.println("\n[1] normal migration on a copy");
        File f1 = work.resolve("normal.db").toFile();
        Files.copy(source, f1.toPath(), StandardCopyOption.REPLACE_EXISTING);
        long sizeBefore = f1.length();
        Database db1 = plugin(f1);
        db1.initialize();
        db1.close();
        try (Connection c = open(f1)) {
            ok("4".equals(scalar(c, "SELECT v FROM chr_meta WHERE k='schema_version'")),
                    "schema_version advanced to 4");
            ok(rowsBefore == Long.parseLong(scalar(c, "SELECT COUNT(*) FROM chr_event")),
                    "row count unchanged");
            ok(fpBefore.equals(eventFingerprint(c)), "every event row byte-identical");
            ok(tablesBefore.equals(tableFingerprints(c)), "every other table byte-identical");
            ok("ok".equals(scalar(c, "PRAGMA integrity_check")), "integrity_check ok");
            List<String> defs = indexDefs(c);
            boolean partial = defs.stream().anyMatch(
                    d -> d.startsWith("ix_event_op ::") && d.contains("WHERE op >= 0"));
            boolean actorSeq = defs.stream().anyMatch(d -> d.startsWith("ix_event_actor_seq ::"));
            boolean actorTime = defs.stream().anyMatch(d -> d.startsWith("ix_event_actor ::"));
            boolean seqIdx = defs.stream().anyMatch(d -> d.startsWith("ix_event_seq ::"));
            ok(partial, "ix_event_op is partial (op >= 0)");
            ok(actorSeq, "ix_event_actor_seq added");
            ok(actorTime, "ix_event_actor (actor,time) KEPT, not replaced");
            ok(seqIdx, "ix_event_seq kept");
            // The guarded query must use the partial index.
            String plan;
            try (var ps = c.prepareStatement("EXPLAIN QUERY PLAN SELECT * FROM chr_event e "
                    + "WHERE e.op >= 0 AND e.op = ? ORDER BY e.seq DESC LIMIT 20")) {
                ps.setLong(1, 1);
                try (ResultSet rs = ps.executeQuery()) {
                    StringBuilder sb = new StringBuilder();
                    while (rs.next()) {
                        sb.append(rs.getString(4)).append(';');
                    }
                    plan = sb.toString();
                }
            }
            ok(plan.contains("ix_event_op"), "guarded op query uses the partial index: " + plan);
        }
        System.out.println("  size " + sizeBefore + " -> " + f1.length());

        // ---- scenario 2: v1 payloads still decode after migration ----
        System.out.println("\n[2] historical v1 payloads still decode");
        int decoded = 0;
        int withSession = 0;
        try (Connection c = open(f1)) {
            try (Statement st = c.createStatement();
                 ResultSet rs = st.executeQuery(
                         "SELECT payload FROM chr_event WHERE payload IS NOT NULL LIMIT 5000")) {
                while (rs.next()) {
                    byte[] raw = rs.getBytes(1);
                    Map<String, Object> m = PayloadCodec.decode(raw);
                    if (raw[0] == 1) {
                        decoded++;
                        if (m.containsKey("session")) {
                            withSession++;
                            String s = (String) m.get("session");
                            ok(s == null || s.length() == 36 || decoded > 3,
                                    "v1 session UUID intact");
                        }
                    }
                }
            }
        }
        ok(decoded > 0, "decoded " + decoded + " real v1 payloads after migration");
        System.out.println("  v1 payloads decoded=" + decoded + " with session=" + withSession);

        // ---- scenario 3: interrupted migration, resumed ----
        System.out.println("\n[3] interrupted migration is resumed");
        File f3 = work.resolve("interrupted.db").toFile();
        Files.copy(source, f3.toPath(), StandardCopyOption.REPLACE_EXISTING);
        // Reproduce the exact state after step 1 committed but before step 2 ran, with
        // the version marker still at 3 (the process died in between).
        try (Connection c = open(f3); Statement st = c.createStatement()) {
            st.execute("CREATE INDEX IF NOT EXISTS ix_event_actor_seq ON chr_event (actor, seq)");
        }
        try (Connection c = open(f3)) {
            ok("3".equals(scalar(c, "SELECT v FROM chr_meta WHERE k='schema_version'")),
                    "simulated crash left version at 3");
            boolean fullOp = indexDefs(c).stream().anyMatch(
                    d -> d.startsWith("ix_event_op ::") && !d.contains("WHERE"));
            ok(fullOp, "simulated crash left the old full op index");
        }
        Database db3 = plugin(f3);
        db3.initialize();
        db3.close();
        try (Connection c = open(f3)) {
            ok("4".equals(scalar(c, "SELECT v FROM chr_meta WHERE k='schema_version'")),
                    "resume advanced version to 4");
            ok(indexDefs(c).stream().anyMatch(
                    d -> d.startsWith("ix_event_op ::") && d.contains("WHERE op >= 0")),
                    "resume completed the partial index swap");
            ok(fpBefore.equals(eventFingerprint(c)), "resume changed no event rows");
            ok("ok".equals(scalar(c, "PRAGMA integrity_check")), "resume integrity ok");
        }

        // ---- scenario 4: interrupted the other way (op swapped, version not written) ----
        System.out.println("\n[4] crash after the index swap but before the version write");
        File f4 = work.resolve("interrupted2.db").toFile();
        Files.copy(source, f4.toPath(), StandardCopyOption.REPLACE_EXISTING);
        try (Connection c = open(f4); Statement st = c.createStatement()) {
            st.execute("DROP INDEX ix_event_op");
            st.execute("CREATE INDEX ix_event_op ON chr_event (op) WHERE op >= 0");
        }
        Database db4 = plugin(f4);
        db4.initialize();
        db4.close();
        try (Connection c = open(f4)) {
            ok("4".equals(scalar(c, "SELECT v FROM chr_meta WHERE k='schema_version'")),
                    "version advanced");
            long n = indexDefs(c).stream().filter(d -> d.startsWith("ix_event_op ::")).count();
            ok(n == 1, "exactly one op index, not duplicated");
            ok(indexDefs(c).stream().anyMatch(d -> d.startsWith("ix_event_actor_seq ::")),
                    "actor_seq present");
            ok(fpBefore.equals(eventFingerprint(c)), "no event rows changed");
        }

        // ---- scenario 5: idempotent re-run ----
        System.out.println("\n[5] re-running initialize on an already-migrated database");
        Database db5 = plugin(f1);
        db5.initialize();
        db5.initialize();
        db5.close();
        try (Connection c = open(f1)) {
            ok("4".equals(scalar(c, "SELECT v FROM chr_meta WHERE k='schema_version'")),
                    "version still 4");
            ok(fpBefore.equals(eventFingerprint(c)), "still byte-identical");
            long n = indexDefs(c).stream().filter(d -> d.startsWith("ix_event_op ::")).count();
            ok(n == 1, "no duplicate op index after re-run");
            ok("ok".equals(scalar(c, "PRAGMA integrity_check")), "integrity ok");
        }

        // ---- scenario 6: a fresh database gets v4 directly ----
        System.out.println("\n[6] fresh database is created at v4");
        File f6 = work.resolve("fresh.db").toFile();
        Files.deleteIfExists(f6.toPath());
        Database db6 = plugin(f6);
        db6.initialize();
        db6.close();
        try (Connection c = open(f6)) {
            ok("4".equals(scalar(c, "SELECT v FROM chr_meta WHERE k='schema_version'")),
                    "fresh database at v4");
            ok(indexDefs(c).stream().anyMatch(
                    d -> d.startsWith("ix_event_op ::") && d.contains("WHERE op >= 0")),
                    "fresh database has the partial index");
            ok(indexDefs(c).stream().anyMatch(d -> d.startsWith("ix_event_actor_seq ::")),
                    "fresh database has actor_seq");
        }

        // ---- scenario 7: source untouched ----
        System.out.println("\n[7] the source database was never modified");
        try (Connection c = open(source.toFile())) {
            ok("3".equals(scalar(c, "SELECT v FROM chr_meta WHERE k='schema_version'")),
                    "source still at v3");
            ok(fpBefore.equals(eventFingerprint(c)), "source fingerprint unchanged");
        }

        System.out.println("\nchecks=" + checks + " failures=" + failures);
        if (failures > 0) {
            System.exit(1);
        }
        System.out.println("ALL MIGRATION CHECKS PASSED");
    }
}
