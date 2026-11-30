package dev.chronicle.model;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Map;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Round-trip and failure-mode tests for the binary event payload format. */
class PayloadCodecTest {

    @Test
    @DisplayName("every supported value type survives a round trip")
    void roundTrip() {
        Map<String, Object> in = new LinkedHashMap<>();
        in.put("text", "héllo ☃");
        in.put("count", 42L);
        in.put("flag", Boolean.TRUE);
        in.put("blob", new byte[] {0, 1, 2, (byte) 0xFF});
        in.put("nothing", null);

        Map<String, Object> out = PayloadCodec.decode(PayloadCodec.encode(in));
        assertEquals("héllo ☃", out.get("text"));
        assertEquals(42L, ((Number) out.get("count")).longValue());
        assertEquals(Boolean.TRUE, out.get("flag"));
        assertArrayEquals(new byte[] {0, 1, 2, (byte) 0xFF}, (byte[]) out.get("blob"));
        assertTrue(out.containsKey("nothing"));
        assertNull(out.get("nothing"));
    }

    @Test
    @DisplayName("insertion order is preserved so payloads stay diffable")
    void orderPreserved() {
        Map<String, Object> in = new LinkedHashMap<>();
        in.put("z", 1L);
        in.put("a", 2L);
        in.put("m", 3L);
        assertEquals(java.util.List.of("z", "a", "m"),
                java.util.List.copyOf(PayloadCodec.decode(PayloadCodec.encode(in)).keySet()));
    }

    @Test
    @DisplayName("empty and null payloads encode to null, and decode back to empty")
    void emptyPayloads() {
        assertNull(PayloadCodec.encode(null));
        assertNull(PayloadCodec.encode(Map.of()));
        assertTrue(PayloadCodec.decode(null).isEmpty());
        assertTrue(PayloadCodec.decode(new byte[0]).isEmpty());
    }

    @Test
    @DisplayName("an unsupported value type is rejected, never silently dropped")
    void unsupportedTypeThrows() {
        Map<String, Object> in = new LinkedHashMap<>();
        in.put("bad", new Object());
        assertThrows(IllegalArgumentException.class, () -> PayloadCodec.encode(in));
    }

    @Test
    @DisplayName("a foreign format version is refused rather than misread")
    void wrongVersionRefused() {
        byte[] raw = PayloadCodec.encode(Map.of("k", "v"));
        raw[0] = (byte) (PayloadCodec.FORMAT_VERSION + 1);
        assertThrows(RuntimeException.class, () -> PayloadCodec.decode(raw));
    }

    @Test
    @DisplayName("truncated input does not return partial, plausible-looking data")
    void truncatedInputRefused() {
        byte[] raw = PayloadCodec.encode(Map.of("k", "a longer string value"));
        byte[] cut = java.util.Arrays.copyOf(raw, raw.length - 5);
        assertThrows(RuntimeException.class, () -> PayloadCodec.decode(cut));
    }

    @Test
    @DisplayName("typed accessors fall back instead of throwing on absent keys")
    void accessors() {
        Map<String, Object> m = PayloadCodec.decode(
                PayloadCodec.encode(Map.of("s", "x", "n", 7L, "b", Boolean.FALSE)));
        assertEquals("x", PayloadCodec.str(m, "s"));
        assertEquals(7L, PayloadCodec.num(m, "n", -1));
        assertEquals(-1L, PayloadCodec.num(m, "missing", -1));
        assertFalse(PayloadCodec.bool(m, "b", true));
        assertTrue(PayloadCodec.bool(m, "missing", true));
        assertNull(PayloadCodec.bytes(m, "missing"));
    }

    @Test
    @DisplayName("large blobs round trip without truncation")
    void largeBlob() {
        byte[] blob = new byte[70_000];
        for (int i = 0; i < blob.length; i++) {
            blob[i] = (byte) (i % 251);
        }
        Map<String, Object> out = PayloadCodec.decode(
                PayloadCodec.encode(Map.of("item", blob)));
        assertArrayEquals(blob, (byte[]) out.get("item"));
    }

    @Test
    @DisplayName("unicode keys and values are encoded as UTF-8, not mangled")
    void unicode() {
        String key = "chiave_è";
        String value = "rollback completato ✓";
        Map<String, Object> out = PayloadCodec.decode(
                PayloadCodec.encode(Map.of(key, value)));
        assertEquals(value, out.get(key));
        assertEquals(value, new String(value.getBytes(StandardCharsets.UTF_8),
                StandardCharsets.UTF_8));
    }
}
