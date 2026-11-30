package dev.chronicle.model;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;

/**
 * Compact, versioned binary encoding for the category specific part of an event.
 *
 * <p>A deliberately small tag set keeps encoding free of reflection and Java
 * serialization. Unknown tags cause a decode failure rather than silent data loss.</p>
 *
 * <h2>Format versions</h2>
 * <ul>
 *   <li><b>v1</b> (Chronicle &le; 1.0.1): every key is a length-prefixed UTF string,
 *       every string value likewise, longs are 8 raw bytes. Readable forever.</li>
 *   <li><b>v2</b> (Chronicle 1.1.0+): known keys are a single byte, lengths and integers
 *       are varints, the {@code minecraft:} namespace is elided, and canonical UUID
 *       strings are stored as 16 raw bytes. Same information, materially fewer bytes.</li>
 * </ul>
 *
 * <p>v2 is <b>self-describing and additive</b>: the version byte is the first byte of
 * every payload, so old and new rows coexist in one column with no schema change and no
 * migration. A 1.0.1 database opens unchanged; its v1 payloads keep decoding through the
 * v1 path. Nothing is rewritten in place.</p>
 *
 * <p><b>{@link #KNOWN_KEYS} is a persisted contract.</b> Entries may be appended but
 * never reordered or removed, because the index is written to disk.</p>
 */
public final class PayloadCodec {

    /** Version written by this build. */
    public static final byte FORMAT_VERSION = 2;
    /** Oldest version this build can read. */
    public static final byte MIN_READ_VERSION = 1;

    private static final byte TAG_NULL = 0;
    private static final byte TAG_STRING = 1;
    private static final byte TAG_LONG = 2;
    private static final byte TAG_BYTES = 3;
    private static final byte TAG_BOOL = 4;
    // v2 additions
    private static final byte TAG_NS_STRING = 5;
    private static final byte TAG_UUID = 6;

    private static final String NS = "minecraft:";

    /**
     * Keys with a one-byte encoding. Index 0 means "an explicit key string follows".
     * Append only; never reorder.
     */
    static final String[] KNOWN_KEYS = {
        null,               // 0: escape
        "bdBefore",         // 1
        "bdAfter",          // 2
        "tileBefore",       // 3
        "tileAfter",        // 4
        "source",           // 5
        "session",          // 6
        "srcTable",         // 7
        "srcRow",           // 8
        "cpMeta",           // 9
        "cpItem",           // 10
        "cpBlockData",      // 11
        "item",             // 12
        "itemBefore",       // 13
        "itemAfter",        // 14
        "text",             // 15
        "lines",            // 16
        "entity",           // 17
        "entityType",       // 18
        "reason",           // 19
        "command",          // 20
        "holder",           // 21
        "slot",             // 22
        "amount",           // 23
        "world",            // 24
        "note",             // 25
        "target",           // 26
        "cause",            // 27
        "op",               // 28
        "count",            // 29
        "name",             // 30
        "uuid",             // 31
    };

    private static final Map<String, Integer> KEY_INDEX = new LinkedHashMap<>();

    static {
        for (int i = 1; i < KNOWN_KEYS.length; i++) {
            KEY_INDEX.put(KNOWN_KEYS[i], i);
        }
    }

    /**
     * Reusable scratch buffer per thread. Encoding runs on the server thread (capture)
     * and on the writer/spill threads; each gets its own buffer, so there is no
     * contention and no lock.
     *
     * <p>The v1 encoder used {@code ByteArrayOutputStream(64)}: a 131-byte payload grew
     * 64&rarr;128&rarr;256 and was copied again by {@code toByteArray()}. JFR measured
     * {@code PayloadCodec.encode} as the single largest Chronicle allocation site
     * (19.1%). With a scratch buffer the only allocation is the exact-size result.</p>
     */
    private static final ThreadLocal<byte[]> SCRATCH = ThreadLocal.withInitial(() -> new byte[256]);
    /** Do not retain an oversized scratch buffer after a rare large payload. */
    private static final int MAX_RETAINED_SCRATCH = 64 * 1024;

    private PayloadCodec() {
    }

    public static byte[] encode(Map<String, Object> values) {
        if (values == null || values.isEmpty()) {
            return null;
        }
        byte[] buf = SCRATCH.get();
        Writer w = new Writer(buf);
        try {
            w.u8(FORMAT_VERSION);
            w.varint(values.size());
            for (Map.Entry<String, Object> e : values.entrySet()) {
                String key = e.getKey();
                Integer ki = KEY_INDEX.get(key);
                if (ki != null) {
                    w.varint(ki);
                } else {
                    w.varint(0);
                    w.str(key);
                }
                Object v = e.getValue();
                if (v == null) {
                    w.u8(TAG_NULL);
                } else if (v instanceof String s) {
                    writeString(w, s);
                } else if (v instanceof Number n) {
                    w.u8(TAG_LONG);
                    w.varlong(n.longValue());
                } else if (v instanceof byte[] b) {
                    w.u8(TAG_BYTES);
                    w.varint(b.length);
                    w.raw(b);
                } else if (v instanceof Boolean b) {
                    w.u8(TAG_BOOL);
                    w.u8(b ? 1 : 0);
                } else {
                    // Never silently drop data the caller believed it stored.
                    throw new IllegalArgumentException("Unsupported payload value type: "
                            + v.getClass().getName() + " for key " + key);
                }
                buf = w.buffer();
            }
            return Arrays.copyOf(w.buffer(), w.position());
        } finally {
            byte[] current = w.buffer();
            if (current.length <= MAX_RETAINED_SCRATCH) {
                SCRATCH.set(current);
            } else {
                SCRATCH.remove();
            }
        }
    }

    private static void writeString(Writer w, String s) {
        // Canonical UUID text -> 16 raw bytes. Only when the text is exactly what
        // UUID.toString() would produce, so the round trip is byte-identical.
        if (s.length() == 36 && s.charAt(8) == '-' && s.charAt(13) == '-'
                && s.charAt(18) == '-' && s.charAt(23) == '-') {
            try {
                UUID u = UUID.fromString(s);
                if (u.toString().equals(s)) {
                    w.u8(TAG_UUID);
                    w.u64(u.getMostSignificantBits());
                    w.u64(u.getLeastSignificantBits());
                    return;
                }
            } catch (IllegalArgumentException ignored) {
                // Not a UUID after all; fall through to the string encodings.
            }
        }
        if (s.startsWith(NS)) {
            w.u8(TAG_NS_STRING);
            w.str(s.substring(NS.length()));
            return;
        }
        w.u8(TAG_STRING);
        w.str(s);
    }

    public static Map<String, Object> decode(byte[] raw) {
        Map<String, Object> result = new LinkedHashMap<>();
        if (raw == null || raw.length == 0) {
            return result;
        }
        byte version = raw[0];
        if (version == 1) {
            return decodeV1(raw);
        }
        if (version != FORMAT_VERSION) {
            throw new IllegalArgumentException("corrupt payload: unsupported payload "
                    + "format version " + version);
        }
        Reader r = new Reader(raw);
        try {
            r.u8(); // version, already checked
            int count = (int) r.varint();
            if (count < 0 || count > raw.length) {
                throw new IOException("invalid payload entry count " + count);
            }
            for (int i = 0; i < count; i++) {
                int ki = (int) r.varint();
                String key;
                if (ki == 0) {
                    key = r.str();
                } else if (ki > 0 && ki < KNOWN_KEYS.length) {
                    key = KNOWN_KEYS[ki];
                } else {
                    throw new IOException("unknown payload key index " + ki);
                }
                int tag = r.u8();
                switch (tag) {
                    case TAG_NULL -> result.put(key, null);
                    case TAG_STRING -> result.put(key, r.str());
                    case TAG_NS_STRING -> result.put(key, NS + r.str());
                    case TAG_UUID -> result.put(key,
                            new UUID(r.u64(), r.u64()).toString());
                    case TAG_LONG -> result.put(key, r.varlong());
                    case TAG_BYTES -> {
                        int len = (int) r.varint();
                        if (len < 0 || len > raw.length) {
                            throw new IOException("invalid payload byte length " + len);
                        }
                        result.put(key, r.raw(len));
                    }
                    case TAG_BOOL -> result.put(key, r.u8() != 0);
                    default -> throw new IOException("unknown payload tag " + tag);
                }
            }
        } catch (IOException e) {
            throw new IllegalArgumentException("corrupt payload: " + e.getMessage(), e);
        }
        return result;
    }

    /** The original 1.0.x reader, retained verbatim so historical rows stay readable. */
    private static Map<String, Object> decodeV1(byte[] raw) {
        Map<String, Object> result = new LinkedHashMap<>();
        try (DataInputStream in = new DataInputStream(new ByteArrayInputStream(raw))) {
            byte version = in.readByte();
            if (version != 1) {
                throw new IOException("unsupported payload format version " + version);
            }
            int count = in.readUnsignedShort();
            for (int i = 0; i < count; i++) {
                String key = in.readUTF();
                byte tag = in.readByte();
                switch (tag) {
                    case TAG_NULL -> result.put(key, null);
                    case TAG_STRING -> result.put(key, in.readUTF());
                    case TAG_LONG -> result.put(key, in.readLong());
                    case TAG_BYTES -> {
                        int len = in.readInt();
                        if (len < 0 || len > raw.length) {
                            throw new IOException("invalid payload byte length " + len);
                        }
                        byte[] b = new byte[len];
                        in.readFully(b);
                        result.put(key, b);
                    }
                    case TAG_BOOL -> result.put(key, in.readBoolean());
                    default -> throw new IOException("unknown payload tag " + tag);
                }
            }
        } catch (IOException e) {
            throw new IllegalArgumentException("corrupt payload: " + e.getMessage(), e);
        }
        return result;
    }

    // ------------------------------------------------------------------ primitives

    /** Growable byte sink. Doubles only when a payload genuinely exceeds the scratch. */
    private static final class Writer {
        private byte[] b;
        private int p;

        Writer(byte[] initial) {
            this.b = initial;
        }

        byte[] buffer() {
            return b;
        }

        int position() {
            return p;
        }

        private void need(int n) {
            if (p + n > b.length) {
                int cap = Math.max(b.length * 2, p + n);
                b = Arrays.copyOf(b, cap);
            }
        }

        void u8(int v) {
            need(1);
            b[p++] = (byte) v;
        }

        void u64(long v) {
            need(8);
            for (int i = 7; i >= 0; i--) {
                b[p + i] = (byte) (v & 0xFF);
                v >>>= 8;
            }
            p += 8;
        }

        void raw(byte[] src) {
            need(src.length);
            System.arraycopy(src, 0, b, p, src.length);
            p += src.length;
        }

        void varint(long v) {
            need(10);
            while ((v & ~0x7FL) != 0) {
                b[p++] = (byte) ((v & 0x7F) | 0x80);
                v >>>= 7;
            }
            b[p++] = (byte) v;
        }

        /** Zig-zag so small negative numbers stay short. */
        void varlong(long v) {
            varint((v << 1) ^ (v >> 63));
        }

        void str(String s) {
            byte[] utf = s.getBytes(StandardCharsets.UTF_8);
            varint(utf.length);
            raw(utf);
        }
    }

    private static final class Reader {
        private final byte[] b;
        private int p;

        Reader(byte[] b) {
            this.b = b;
        }

        int u8() throws IOException {
            if (p >= b.length) {
                throw new IOException("truncated payload");
            }
            return b[p++] & 0xFF;
        }

        long u64() throws IOException {
            if (p + 8 > b.length) {
                throw new IOException("truncated payload uuid");
            }
            long v = 0;
            for (int i = 0; i < 8; i++) {
                v = (v << 8) | (b[p++] & 0xFFL);
            }
            return v;
        }

        byte[] raw(int n) throws IOException {
            if (n < 0 || p + n > b.length) {
                throw new IOException("truncated payload bytes");
            }
            byte[] out = Arrays.copyOfRange(b, p, p + n);
            p += n;
            return out;
        }

        long varint() throws IOException {
            long v = 0;
            int shift = 0;
            while (true) {
                int c = u8();
                v |= (long) (c & 0x7F) << shift;
                if ((c & 0x80) == 0) {
                    return v;
                }
                shift += 7;
                if (shift > 63) {
                    throw new IOException("varint overflow");
                }
            }
        }

        long varlong() throws IOException {
            long v = varint();
            return (v >>> 1) ^ -(v & 1);
        }

        String str() throws IOException {
            int n = (int) varint();
            return new String(raw(n), StandardCharsets.UTF_8);
        }
    }

    // ------------------------------------------------------------------ accessors

    public static String str(Map<String, Object> m, String key) {
        Object v = m.get(key);
        return v instanceof String s ? s : null;
    }

    public static long num(Map<String, Object> m, String key, long def) {
        Object v = m.get(key);
        return v instanceof Number n ? n.longValue() : def;
    }

    public static byte[] bytes(Map<String, Object> m, String key) {
        Object v = m.get(key);
        return v instanceof byte[] b ? b : null;
    }

    public static boolean bool(Map<String, Object> m, String key, boolean def) {
        Object v = m.get(key);
        return v instanceof Boolean b ? b : def;
    }
}
