package dev.chronicle.model;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.HexFormat;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Format-compatibility tests for the v2 payload encoding introduced in 1.1.0.
 *
 * <p>The hex fixtures below are <b>real payloads captured from a Chronicle 1.0.1
 * production database</b> (95,278 events), not synthetic constructions. They pin the
 * v1 reader against bytes that older builds actually wrote, so a future change to the
 * codec cannot silently break historical rows.</p>
 */
class PayloadFormatCompatTest {

    /** A WorldEdit block edit: 131 bytes in v1. */
    private static final String V1_WORLDEDIT =
            "010004000862644265666f726501000d6d696e6563726166743a6169720007626441667465"
            + "720100166d696e6563726166743a7075727075725f626c6f636b0006736f7572636501"
            + "0009776f726c6465646974000773657373696f6e01002433623939393264652d323739"
            + "362d343035312d383864302d333863343366626463386663";

    /** A CoreProtect import marker: string + long. */
    private static final String V1_CP_IMPORT =
            "01000200087372635461626c6501000a636f5f73657373696f6e0006737263526f7702"
            + "0000000000000001";

    /** A container event: gzip byte[] + string. */
    private static final String V1_CONTAINER =
            "01000200046974656d030000004c1f8b08000000000000ffe362606066e076492c490c4b"
            + "2d2acecccf6360e02fe46060ca4c61e0cfcdcc4b4d2e4a4c2bb14a2c28c8496566604dce"
            + "2fcd2b616060606400000db5c7cc380000000006686f6c6465720100056368657374";

    private static byte[] hex(String s) {
        return HexFormat.of().parseHex(s);
    }

    // ------------------------------------------------------------------ v1 reads

    @Test
    @DisplayName("a real 1.0.1 WorldEdit payload still decodes to its exact values")
    void readsRealV1WorldEditPayload() {
        byte[] raw = hex(V1_WORLDEDIT);
        assertEquals(131, raw.length, "fixture must be the captured 131-byte payload");
        Map<String, Object> m = PayloadCodec.decode(raw);
        assertEquals(List.of("bdBefore", "bdAfter", "source", "session"),
                new ArrayList<>(m.keySet()), "key order must be preserved");
        assertEquals("minecraft:air", m.get("bdBefore"));
        assertEquals("minecraft:purpur_block", m.get("bdAfter"));
        assertEquals("worldedit", m.get("source"));
        assertEquals("3b9992de-2796-4051-88d0-38c43fbdc8fc", m.get("session"));
    }

    @Test
    @DisplayName("a real 1.0.1 CoreProtect import payload still decodes, long included")
    void readsRealV1ImportPayload() {
        Map<String, Object> m = PayloadCodec.decode(hex(V1_CP_IMPORT));
        assertEquals("co_session", m.get("srcTable"));
        assertEquals(1L, ((Number) m.get("srcRow")).longValue());
    }

    @Test
    @DisplayName("a real 1.0.1 container payload still decodes with its byte[] intact")
    void readsRealV1ContainerPayload() {
        Map<String, Object> m = PayloadCodec.decode(hex(V1_CONTAINER));
        byte[] item = (byte[]) m.get("item");
        assertNotNull(item);
        assertEquals(76, item.length);
        assertEquals(0x1f, item[0] & 0xFF, "gzip magic preserved");
        assertEquals(0x8b, item[1] & 0xFF);
        assertEquals("chest", m.get("holder"));
    }

    @Test
    @DisplayName("re-encoding a decoded v1 payload preserves every value (v1 -> v2 upgrade)")
    void reEncodingV1PreservesValues() {
        for (String fixture : List.of(V1_WORLDEDIT, V1_CP_IMPORT, V1_CONTAINER)) {
            Map<String, Object> original = PayloadCodec.decode(hex(fixture));
            byte[] upgraded = PayloadCodec.encode(original);
            assertEquals(2, upgraded[0], "re-encoded payload must be v2");
            Map<String, Object> roundTripped = PayloadCodec.decode(upgraded);
            assertEquals(new ArrayList<>(original.keySet()),
                    new ArrayList<>(roundTripped.keySet()), "key order preserved");
            for (String k : original.keySet()) {
                Object a = original.get(k);
                Object b = roundTripped.get(k);
                if (a instanceof byte[] ab) {
                    assertArrayEquals(ab, (byte[]) b, "bytes for " + k);
                } else if (a instanceof Number an) {
                    assertEquals(an.longValue(), ((Number) b).longValue(), "number for " + k);
                } else {
                    assertEquals(a, b, "value for " + k);
                }
            }
        }
    }

    @Test
    @DisplayName("v2 encoding of the real WorldEdit payload is materially smaller")
    void v2IsSmallerThanV1() {
        Map<String, Object> m = PayloadCodec.decode(hex(V1_WORLDEDIT));
        int v1 = hex(V1_WORLDEDIT).length;
        int v2 = PayloadCodec.encode(m).length;
        assertTrue(v2 < v1, "v2 (" + v2 + ") must be smaller than v1 (" + v1 + ")");
        // Keys are 1 byte, the namespace is elided, the UUID is 16 raw bytes.
        assertTrue(v2 <= 75, "expected <=75 bytes, got " + v2);
    }

    // ------------------------------------------------------------------ v2 semantics

    @Test
    @DisplayName("namespaced strings round-trip byte-identically through the elided form")
    void namespaceElisionIsLossless() {
        Map<String, Object> in = new LinkedHashMap<>();
        in.put("bdAfter", "minecraft:oak_door[facing=north,half=lower,hinge=left,open=true]");
        in.put("bdBefore", "minecraft:air");
        in.put("text", "minecraft: is not a prefix here");
        in.put("note", "minecraft:");
        Map<String, Object> out = PayloadCodec.decode(PayloadCodec.encode(in));
        assertEquals(in, out);
    }

    @Test
    @DisplayName("canonical UUID text becomes 16 bytes and comes back as the same text")
    void uuidCompactionIsLossless() {
        Random rng = new Random(20261129L);
        Map<String, Object> in = new LinkedHashMap<>();
        for (int i = 0; i < 200; i++) {
            in.put("session", UUID.randomUUID().toString());
            in.put("name", new UUID(rng.nextLong(), rng.nextLong()).toString());
            Map<String, Object> out = PayloadCodec.decode(PayloadCodec.encode(in));
            assertEquals(in, out);
        }
        // A single UUID entry: 1 key + 1 tag + 16 bytes + version + count = 20.
        byte[] one = PayloadCodec.encode(Map.of("session", "3b9992de-2796-4051-88d0-38c43fbdc8fc"));
        assertEquals(20, one.length, "UUID entry should be 20 bytes, was " + one.length);
    }

    @Test
    @DisplayName("36-char strings that only look like UUIDs stay strings")
    void uuidLookalikesAreNotCompacted() {
        // Every fixture must be exactly 36 characters, or the test would prove nothing
        // about the length guard. The codec compacts only when the dashes sit at
        // 8/13/18/23 AND UUID.fromString(x).toString().equals(x).
        List<String> tricky = List.of(
                // Right shape, invalid hex.
                "zzzzzzzz-zzzz-zzzz-zzzz-zzzzzzzzzzzz",
                // 36 chars, but the first dash is at index 9, so it is not canonical.
                "3b9992de2-796-4051-88d0-38c43fbdc8fc",
                // A genuine all-zero UUID: compacted, and must still come back verbatim.
                "00000000-0000-0000-0000-000000000000");
        for (String s : tricky) {
            assertEquals(36, s.length());
            Map<String, Object> out = PayloadCodec.decode(
                    PayloadCodec.encode(Map.of("session", s)));
            assertEquals(s, out.get("session"), "must survive verbatim: " + s);
        }
    }

    @Test
    @DisplayName("an upper-case UUID string is preserved exactly, not normalised")
    void uuidCaseIsPreserved() {
        String upper = "3B9992DE-2796-4051-88D0-38C43FBDC8FC";
        Map<String, Object> out = PayloadCodec.decode(
                PayloadCodec.encode(Map.of("session", upper)));
        assertEquals(upper, out.get("session"),
                "UUID.fromString would lower-case it; the codec must not");
    }

    @Test
    @DisplayName("longs round-trip across the full 64-bit range including negatives")
    void longRangeRoundTrips() {
        long[] values = {0, 1, -1, 63, 64, 127, 128, -128, 16383, 16384,
                Integer.MAX_VALUE, Integer.MIN_VALUE, Long.MAX_VALUE, Long.MIN_VALUE,
                1_764_000_000_000L, -1_764_000_000_000L};
        for (long v : values) {
            Map<String, Object> out = PayloadCodec.decode(
                    PayloadCodec.encode(Map.of("count", v)));
            assertEquals(v, ((Number) out.get("count")).longValue(), "value " + v);
        }
        Random rng = new Random(7L);
        for (int i = 0; i < 5000; i++) {
            long v = rng.nextLong();
            Map<String, Object> out = PayloadCodec.decode(
                    PayloadCodec.encode(Map.of("count", v)));
            assertEquals(v, ((Number) out.get("count")).longValue());
        }
    }

    @Test
    @DisplayName("unknown keys still round-trip through the explicit-key escape")
    void unknownKeysRoundTrip() {
        Map<String, Object> in = new LinkedHashMap<>();
        in.put("bdAfter", "minecraft:stone");
        in.put("aThirdPartyPluginKey", "value");
        in.put("", "empty key");
        in.put("日本語キー", "値");
        assertEquals(in, PayloadCodec.decode(PayloadCodec.encode(in)));
    }

    @Test
    @DisplayName("a large payload grows the scratch buffer and still round-trips")
    void largePayloadRoundTrips() {
        byte[] blob = new byte[200_000];
        new Random(11L).nextBytes(blob);
        Map<String, Object> in = new LinkedHashMap<>();
        in.put("item", blob);
        in.put("text", "x".repeat(50_000));
        Map<String, Object> out = PayloadCodec.decode(PayloadCodec.encode(in));
        assertArrayEquals(blob, (byte[]) out.get("item"));
        assertEquals("x".repeat(50_000), out.get("text"));
        // The oversized scratch must not be retained; the next small encode still works.
        assertEquals(Map.of("source", "worldedit"),
                PayloadCodec.decode(PayloadCodec.encode(Map.of("source", "worldedit"))));
    }

    @Test
    @DisplayName("encoding is safe from multiple threads with independent scratch buffers")
    void concurrentEncodingIsIsolated() throws Exception {
        int threads = 8;
        int perThread = 3000;
        java.util.concurrent.ExecutorService pool =
                java.util.concurrent.Executors.newFixedThreadPool(threads);
        List<java.util.concurrent.Future<?>> futures = new ArrayList<>();
        java.util.concurrent.atomic.AtomicInteger failures =
                new java.util.concurrent.atomic.AtomicInteger();
        for (int t = 0; t < threads; t++) {
            final int id = t;
            futures.add(pool.submit(() -> {
                for (int i = 0; i < perThread; i++) {
                    Map<String, Object> in = new LinkedHashMap<>();
                    in.put("srcRow", (long) (id * 1_000_000L + i));
                    in.put("session", UUID.randomUUID().toString());
                    in.put("bdAfter", "minecraft:material_" + id + "_" + i);
                    in.put("item", new byte[] {(byte) id, (byte) i});
                    Map<String, Object> out = PayloadCodec.decode(PayloadCodec.encode(in));
                    if (!in.get("bdAfter").equals(out.get("bdAfter"))
                            || ((Number) out.get("srcRow")).longValue() != id * 1_000_000L + i
                            || !in.get("session").equals(out.get("session"))) {
                        failures.incrementAndGet();
                    }
                }
            }));
        }
        for (var f : futures) {
            f.get(120, java.util.concurrent.TimeUnit.SECONDS);
        }
        pool.shutdown();
        assertEquals(0, failures.get(), "thread-local scratch must not leak between threads");
    }

    @Test
    @DisplayName("v2 rejects an unknown version rather than guessing")
    void rejectsUnknownVersion() {
        byte[] raw = PayloadCodec.encode(Map.of("source", "worldedit"));
        raw[0] = 99;
        assertThrows(IllegalArgumentException.class, () -> PayloadCodec.decode(raw));
        raw[0] = 0;
        assertThrows(IllegalArgumentException.class, () -> PayloadCodec.decode(raw));
    }

    @Test
    @DisplayName("v2 rejects truncation at every byte position instead of returning partial data")
    void rejectsTruncationEverywhere() {
        Map<String, Object> in = new LinkedHashMap<>();
        in.put("bdAfter", "minecraft:oak_stairs[facing=east,half=bottom]");
        in.put("session", UUID.randomUUID().toString());
        in.put("item", new byte[] {1, 2, 3, 4, 5});
        in.put("srcRow", 123456789L);
        byte[] full = PayloadCodec.encode(in);
        for (int cut = 1; cut < full.length; cut++) {
            byte[] truncated = java.util.Arrays.copyOf(full, cut);
            assertThrows(RuntimeException.class, () -> PayloadCodec.decode(truncated),
                    "truncation at " + cut + " must fail loudly");
        }
        assertEquals(in.get("bdAfter"), PayloadCodec.decode(full).get("bdAfter"));
    }

    @Test
    @DisplayName("v2 rejects an out-of-range key index and an unknown tag")
    void rejectsBadKeyIndexAndTag() {
        // version=2, count=1, keyIndex=200 (unknown)
        byte[] badKey = new byte[] {2, 1, (byte) 200, 1, 1, 'x'};
        assertThrows(RuntimeException.class, () -> PayloadCodec.decode(badKey));
        // version=2, count=1, keyIndex=5 (source), tag=77 (unknown)
        byte[] badTag = new byte[] {2, 1, 5, 77};
        assertThrows(RuntimeException.class, () -> PayloadCodec.decode(badTag));
    }

    @Test
    @DisplayName("unsupported value types still fail loudly rather than being dropped")
    void unsupportedTypeFails() {
        Map<String, Object> in = new LinkedHashMap<>();
        in.put("text", new Object());
        assertThrows(IllegalArgumentException.class, () -> PayloadCodec.encode(in));
    }

    @Test
    @DisplayName("null and empty payloads encode to null on both versions")
    void nullAndEmpty() {
        assertNull(PayloadCodec.encode(null));
        assertNull(PayloadCodec.encode(Map.of()));
        assertTrue(PayloadCodec.decode(null).isEmpty());
        assertTrue(PayloadCodec.decode(new byte[0]).isEmpty());
    }

    @Test
    @DisplayName("the persisted key dictionary has not been reordered or shortened")
    void keyDictionaryIsAppendOnly() {
        // These indices are written to disk by 1.1.0. Changing any of them would
        // silently reinterpret existing rows.
        String[] pinned = {"bdBefore", "bdAfter", "tileBefore", "tileAfter", "source",
                "session", "srcTable", "srcRow", "cpMeta", "cpItem", "cpBlockData",
                "item", "itemBefore", "itemAfter", "text", "lines", "entity",
                "entityType", "reason", "command", "holder", "slot", "amount",
                "world", "note", "target", "cause", "op", "count", "name", "uuid"};
        assertEquals(pinned.length + 1, PayloadCodec.KNOWN_KEYS.length);
        assertNull(PayloadCodec.KNOWN_KEYS[0], "index 0 is the explicit-key escape");
        for (int i = 0; i < pinned.length; i++) {
            assertEquals(pinned[i], PayloadCodec.KNOWN_KEYS[i + 1], "index " + (i + 1));
        }
    }
}
