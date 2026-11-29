package dev.chronicle.integrity;

import dev.chronicle.model.PayloadCodec;
import dev.chronicle.recovery.OperationJournal;
import dev.chronicle.storage.Database;
import dev.chronicle.storage.EventStore;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * Historical integrity verification and forensic auditing.
 *
 * <p>Checks are deliberately separated into <em>corruption detection</em> (engine level
 * integrity, orphaned foreign keys, undecodable payloads, non-monotonic sequences) and
 * <em>tamper evidence</em> (the operation hash chain). The latter detects modification but
 * cannot prevent it: an attacker controlling both the database and the process can rebuild
 * the chain. The report states this explicitly.</p>
 */
public final class IntegrityService {

    /** One finding. {@code ok} findings are informational, not problems. */
    public record Finding(String check, boolean ok, String detail) {
    }

    public record Report(List<Finding> findings, long checkedRows, long durationMs) {
        public boolean healthy() {
            return findings.stream().allMatch(Finding::ok);
        }
    }

    private final Database db;
    private final OperationJournal journal;
    private final EventStore store;

    public IntegrityService(Database db, OperationJournal journal, EventStore store) {
        this.db = db;
        this.journal = journal;
        this.store = store;
    }

    public CompletableFuture<Report> verify(boolean deep, int sampleSize) {
        return CompletableFuture.supplyAsync(() -> verifySync(deep, sampleSize));
    }

    public Report verifySync(boolean deep, int sampleSize) {
        long start = System.currentTimeMillis();
        List<Finding> findings = new ArrayList<>();

        try {
            List<String> engine = db.integrityCheck();
            boolean ok = engine.size() == 1 && "ok".equalsIgnoreCase(engine.get(0));
            if (!db.dialect().isSqlite()) {
                ok = engine.stream().noneMatch(s -> s.toLowerCase(java.util.Locale.ROOT)
                        .contains("error"));
            }
            findings.add(new Finding("engine-integrity", ok, String.join("; ", engine)));
        } catch (Throwable t) {
            findings.add(new Finding("engine-integrity", false, t.toString()));
        }

        findings.add(checkOrphans("world"));
        findings.add(checkOrphans("actor"));

        String chain = journal.verifyChain();
        findings.add(new Finding("operation-hash-chain", chain == null,
                chain == null ? "chain intact across " + journal.count() + " operations"
                        : chain));

        long rows = 0;
        if (deep) {
            PayloadResult payload = checkPayloads(sampleSize);
            rows = payload.checked;
            findings.add(new Finding("payload-decoding", payload.bad == 0,
                    payload.checked + " records sampled, " + payload.bad + " undecodable"));
            findings.add(checkSequence());
        }

        findings.add(new Finding("tamper-scope", true,
                "hash chain provides tamper evidence, not tamper proofing; an attacker with "
                        + "database and process control can recompute it"));
        return new Report(findings, rows, System.currentTimeMillis() - start);
    }

    private Finding checkOrphans(String referenced) {
        String column = referenced.equals("world") ? "world" : "actor";
        String sql = "SELECT COUNT(*) FROM " + db.table("event") + " e LEFT JOIN "
                + db.table(referenced) + " r ON r.id = e." + column + " WHERE r.id IS NULL";
        try {
            long n = db.read(c -> {
                try (Statement st = c.createStatement(); ResultSet rs = st.executeQuery(sql)) {
                    return rs.next() ? rs.getLong(1) : 0L;
                }
            });
            return new Finding("orphan-" + referenced, n == 0, n + " records reference a missing "
                    + referenced + " row");
        } catch (Throwable t) {
            return new Finding("orphan-" + referenced, false, t.toString());
        }
    }

    private record PayloadResult(long checked, long bad) {
    }

    private PayloadResult checkPayloads(int limit) {
        long checked = 0;
        long bad = 0;
        String sql = "SELECT id, payload FROM " + db.table("event")
                + " WHERE payload IS NOT NULL ORDER BY id DESC LIMIT ?";
        try {
            List<byte[]> payloads = db.read(c -> {
                try (PreparedStatement ps = c.prepareStatement(sql)) {
                    ps.setInt(1, limit);
                    try (ResultSet rs = ps.executeQuery()) {
                        List<byte[]> out = new ArrayList<>();
                        while (rs.next()) {
                            out.add(rs.getBytes(2));
                        }
                        return out;
                    }
                }
            });
            for (byte[] payload : payloads) {
                checked++;
                try {
                    PayloadCodec.decode(payload);
                } catch (Throwable t) {
                    bad++;
                }
            }
        } catch (Throwable t) {
            bad++;
        }
        return new PayloadResult(checked, bad);
    }

    private Finding checkSequence() {
        try {
            long duplicates = db.read(c -> {
                try (Statement st = c.createStatement();
                     ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM (SELECT seq FROM "
                             + db.table("event") + " GROUP BY seq HAVING COUNT(*) > 1) d")) {
                    return rs.next() ? rs.getLong(1) : 0L;
                }
            });
            return new Finding("sequence-uniqueness", duplicates == 0,
                    duplicates + " duplicated sequence numbers");
        } catch (Throwable t) {
            return new Finding("sequence-uniqueness", false, t.toString());
        }
    }
}
