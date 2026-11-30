import dev.chronicle.model.PayloadCodec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HexFormat;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Standalone verifier for the payload codec, runnable on a JRE with no JUnit present.
 *
 * <p>The JUnit suite in src/test covers the same properties for CI; this runner exists so
 * the codec can be proven correct in the offline sandbox before anything is deployed.
 * Exit code is non-zero on any failure.</p>
 */
public final class CodecVerify {

    private static int checks;
    private static int failures;

    private static void check(boolean ok, String what) {
        checks++;
        if (!ok) {
            failures++;
            System.out.println("FAIL: " + what);
        }
    }

    private static void eq(Object a, Object b, String what) {
        boolean ok;
        if (a instanceof byte[] ab && b instanceof byte[] bb) {
            ok = Arrays.equals(ab, bb);
        } else {
            ok = a == null ? b == null : a.equals(b);
        }
        checks++;
        if (!ok) {
            failures++;
            System.out.println("FAIL: " + what + "  expected=" + a + " actual=" + b);
        }
    }

    private static void throwsOn(Runnable r, String what) {
        checks++;
        try {
            r.run();
            failures++;
            System.out.println("FAIL: " + what + " (no exception thrown)");
        } catch (RuntimeException expected) {
            // good
        }
    }

    private static byte[] hex(String s) {
        return HexFormat.of().parseHex(s);
    }

    // Real payloads captured from a Chronicle 1.0.1 database (95,278 events).
    private static final String V1_WORLDEDIT =
            "010004000862644265666f726501000d6d696e6563726166743a6169720007626441667465"
            + "720100166d696e6563726166743a7075727075725f626c6f636b0006736f7572636501"
            + "0009776f726c6465646974000773657373696f6e01002433623939393264652d323739"
            + "362d343035312d383864302d333863343366626463386663";
    private static final String V1_CP_IMPORT =
            "01000200087372635461626c6501000a636f5f73657373696f6e0006737263526f7702"
            + "0000000000000001";
    private static final String V1_CONTAINER =
            "01000200046974656d030000004c1f8b08000000000000ffe362606066e076492c490c4b"
            + "2d2acecccf6360e02fe46060ca4c61e0cfcdcc4b4d2e4a4c2bb14a2c28c8496566604dce"
            + "2fcd2b616060606400000db5c7cc380000000006686f6c6465720100056368657374";

    public static void main(String[] args) throws Exception {
        realV1();
        reEncodeV1();
        namespaceAndUuid();
        longRange();
        unknownKeysAndUnicode();
        largeAndThreaded();
        corruption();
        sizes();
        System.out.println();
        System.out.println("checks=" + checks + " failures=" + failures);
        if (failures > 0) {
            System.exit(1);
        }
        System.out.println("ALL PAYLOAD CODEC CHECKS PASSED");
    }

    private static void realV1() {
        byte[] raw = hex(V1_WORLDEDIT);
        eq(131, raw.length, "v1 worldedit fixture length");
        Map<String, Object> m = PayloadCodec.decode(raw);
        eq(List.of("bdBefore", "bdAfter", "source", "session"),
                new ArrayList<>(m.keySet()), "v1 key order");
        eq("minecraft:air", m.get("bdBefore"), "v1 bdBefore");
        eq("minecraft:purpur_block", m.get("bdAfter"), "v1 bdAfter");
        eq("worldedit", m.get("source"), "v1 source");
        eq("3b9992de-2796-4051-88d0-38c43fbdc8fc", m.get("session"), "v1 session");

        Map<String, Object> imp = PayloadCodec.decode(hex(V1_CP_IMPORT));
        eq("co_session", imp.get("srcTable"), "v1 srcTable");
        eq(1L, ((Number) imp.get("srcRow")).longValue(), "v1 srcRow");

        Map<String, Object> con = PayloadCodec.decode(hex(V1_CONTAINER));
        byte[] item = (byte[]) con.get("item");
        check(item != null && item.length == 76, "v1 container item length");
        check((item[0] & 0xFF) == 0x1f && (item[1] & 0xFF) == 0x8b, "v1 gzip magic");
        eq("chest", con.get("holder"), "v1 holder");
        System.out.println("real 1.0.1 payloads: decoded correctly");
    }

    private static void reEncodeV1() {
        for (String f : List.of(V1_WORLDEDIT, V1_CP_IMPORT, V1_CONTAINER)) {
            Map<String, Object> orig = PayloadCodec.decode(hex(f));
            byte[] up = PayloadCodec.encode(orig);
            eq((byte) 2, up[0], "re-encoded version");
            Map<String, Object> back = PayloadCodec.decode(up);
            eq(new ArrayList<>(orig.keySet()), new ArrayList<>(back.keySet()), "key order");
            for (String k : orig.keySet()) {
                Object a = orig.get(k);
                Object b = back.get(k);
                if (a instanceof Number an) {
                    eq(an.longValue(), ((Number) b).longValue(), "v1->v2 " + k);
                } else {
                    eq(a, b, "v1->v2 " + k);
                }
            }
        }
        System.out.println("v1 -> v2 re-encode: lossless");
    }

    private static void namespaceAndUuid() {
        Map<String, Object> in = new LinkedHashMap<>();
        in.put("bdAfter", "minecraft:oak_door[facing=north,half=lower,hinge=left,open=true]");
        in.put("bdBefore", "minecraft:air");
        in.put("text", "minecraft: is not a prefix here");
        in.put("note", "minecraft:");
        eq(in, PayloadCodec.decode(PayloadCodec.encode(in)), "namespace round trip");

        Random rng = new Random(20261129L);
        for (int i = 0; i < 2000; i++) {
            Map<String, Object> u = new LinkedHashMap<>();
            u.put("session", UUID.randomUUID().toString());
            u.put("name", new UUID(rng.nextLong(), rng.nextLong()).toString());
            eq(u, PayloadCodec.decode(PayloadCodec.encode(u)), "uuid round trip " + i);
        }
        byte[] one = PayloadCodec.encode(
                Map.of("session", "3b9992de-2796-4051-88d0-38c43fbdc8fc"));
        eq(20, one.length, "single uuid entry size");

        for (String s : List.of("zzzzzzzz-zzzz-zzzz-zzzz-zzzzzzzzzzzz",
                "3b9992de2796-4051-88d0-38c43fbdc8fc-xx",
                "00000000-0000-0000-0000-000000000000")) {
            eq(s, PayloadCodec.decode(PayloadCodec.encode(Map.of("session", s))).get("session"),
                    "uuid lookalike " + s);
        }
        String upper = "3B9992DE-2796-4051-88D0-38C43FBDC8FC";
        eq(upper, PayloadCodec.decode(PayloadCodec.encode(Map.of("session", upper))).get("session"),
                "uuid case preserved");
        System.out.println("namespace elision + uuid compaction: lossless");
    }

    private static void longRange() {
        long[] vals = {0, 1, -1, 63, 64, 127, 128, -128, 16383, 16384,
                Integer.MAX_VALUE, Integer.MIN_VALUE, Long.MAX_VALUE, Long.MIN_VALUE,
                1_764_000_000_000L, -1_764_000_000_000L};
        for (long v : vals) {
            eq(v, ((Number) PayloadCodec.decode(
                    PayloadCodec.encode(Map.of("count", v))).get("count")).longValue(),
                    "long " + v);
        }
        Random rng = new Random(7L);
        for (int i = 0; i < 20000; i++) {
            long v = rng.nextLong();
            eq(v, ((Number) PayloadCodec.decode(
                    PayloadCodec.encode(Map.of("count", v))).get("count")).longValue(),
                    "random long");
        }
        System.out.println("varlong across full 64-bit range: lossless");
    }

    private static void unknownKeysAndUnicode() {
        Map<String, Object> in = new LinkedHashMap<>();
        in.put("bdAfter", "minecraft:stone");
        in.put("aThirdPartyPluginKey", "value");
        in.put("", "empty key");
        in.put("日本語キー", "値");
        eq(in, PayloadCodec.decode(PayloadCodec.encode(in)), "unknown keys + unicode");
        System.out.println("unknown keys + unicode: lossless");
    }

    private static void largeAndThreaded() throws Exception {
        byte[] blob = new byte[200_000];
        new Random(11L).nextBytes(blob);
        Map<String, Object> in = new LinkedHashMap<>();
        in.put("item", blob);
        in.put("text", "x".repeat(50_000));
        Map<String, Object> out = PayloadCodec.decode(PayloadCodec.encode(in));
        eq(blob, out.get("item"), "large blob");
        eq("x".repeat(50_000), out.get("text"), "large string");
        eq(Map.of("source", "worldedit"),
                PayloadCodec.decode(PayloadCodec.encode(Map.of("source", "worldedit"))),
                "small encode after oversized scratch");

        int threads = 8;
        int per = 5000;
        ExecutorService pool = Executors.newFixedThreadPool(threads);
        AtomicInteger bad = new AtomicInteger();
        List<Future<?>> fs = new ArrayList<>();
        for (int t = 0; t < threads; t++) {
            final int id = t;
            fs.add(pool.submit(() -> {
                for (int i = 0; i < per; i++) {
                    Map<String, Object> m = new LinkedHashMap<>();
                    m.put("srcRow", (long) (id * 1_000_000L + i));
                    m.put("session", UUID.randomUUID().toString());
                    m.put("bdAfter", "minecraft:material_" + id + "_" + i);
                    m.put("item", new byte[] {(byte) id, (byte) i});
                    Map<String, Object> o = PayloadCodec.decode(PayloadCodec.encode(m));
                    if (!m.get("bdAfter").equals(o.get("bdAfter"))
                            || ((Number) o.get("srcRow")).longValue() != id * 1_000_000L + i
                            || !m.get("session").equals(o.get("session"))
                            || !Arrays.equals((byte[]) m.get("item"), (byte[]) o.get("item"))) {
                        bad.incrementAndGet();
                    }
                }
            }));
        }
        for (Future<?> f : fs) {
            f.get(180, TimeUnit.SECONDS);
        }
        pool.shutdown();
        eq(0, bad.get(), "concurrent encode isolation (" + (threads * per) + " payloads)");
        System.out.println("large payloads + " + (threads * per) + " concurrent encodes: correct");
    }

    private static void corruption() {
        byte[] raw = PayloadCodec.encode(Map.of("source", "worldedit"));
        byte[] v99 = raw.clone();
        v99[0] = 99;
        throwsOn(() -> PayloadCodec.decode(v99), "version 99 rejected");
        byte[] v0 = raw.clone();
        v0[0] = 0;
        throwsOn(() -> PayloadCodec.decode(v0), "version 0 rejected");

        Map<String, Object> in = new LinkedHashMap<>();
        in.put("bdAfter", "minecraft:oak_stairs[facing=east,half=bottom]");
        in.put("session", UUID.randomUUID().toString());
        in.put("item", new byte[] {1, 2, 3, 4, 5});
        in.put("srcRow", 123456789L);
        byte[] full = PayloadCodec.encode(in);
        for (int cut = 1; cut < full.length; cut++) {
            final byte[] trunc = Arrays.copyOf(full, cut);
            throwsOn(() -> PayloadCodec.decode(trunc), "truncation at " + cut);
        }
        eq(in.get("bdAfter"), PayloadCodec.decode(full).get("bdAfter"), "full still decodes");

        throwsOn(() -> PayloadCodec.decode(new byte[] {2, 1, (byte) 200, 1, 1, 'x'}),
                "unknown key index rejected");
        throwsOn(() -> PayloadCodec.decode(new byte[] {2, 1, 5, 77}), "unknown tag rejected");
        Map<String, Object> badType = new LinkedHashMap<>();
        badType.put("text", new Object());
        throwsOn(() -> PayloadCodec.encode(badType), "unsupported type rejected");
        eq(null, PayloadCodec.encode(null), "null encodes to null");
        eq(null, PayloadCodec.encode(Map.of()), "empty encodes to null");
        check(PayloadCodec.decode(null).isEmpty(), "null decodes to empty");
        check(PayloadCodec.decode(new byte[0]).isEmpty(), "empty decodes to empty");
        System.out.println("corruption, truncation and bad types: rejected loudly");
    }

    private static void sizes() {
        Map<String, Object> we = PayloadCodec.decode(hex(V1_WORLDEDIT));
        int v1 = hex(V1_WORLDEDIT).length;
        int v2 = PayloadCodec.encode(we).length;
        System.out.println();
        System.out.println("WorldEdit payload (all four entries): v1=" + v1 + " B  v2=" + v2 + " B");
        check(v2 < v1, "v2 smaller than v1");
        check(v2 <= 75, "v2 <= 75 bytes");

        // What the recorder now stores for a default-state WorldEdit edit: the two
        // default block-data strings are omitted entirely.
        Map<String, Object> slim = new LinkedHashMap<>();
        slim.put("source", "worldedit");
        slim.put("session", "3b9992de-2796-4051-88d0-38c43fbdc8fc");
        int v2slim = PayloadCodec.encode(slim).length;
        System.out.println("Same edit, default states omitted:    v2=" + v2slim + " B"
                + "  (" + String.format("%.1f", 100.0 * v2slim / v1) + "% of v1)");

        // A non-default state must still be carried in full.
        Map<String, Object> stateful = new LinkedHashMap<>(slim);
        stateful.put("bdAfter", "minecraft:oak_door[facing=north,half=upper,hinge=right,open=true]");
        int v2state = PayloadCodec.encode(stateful).length;
        Map<String, Object> back = PayloadCodec.decode(PayloadCodec.encode(stateful));
        eq(stateful.get("bdAfter"), back.get("bdAfter"), "non-default state preserved");
        System.out.println("Same edit, non-default door state:    v2=" + v2state + " B (state kept)");
    }
}
