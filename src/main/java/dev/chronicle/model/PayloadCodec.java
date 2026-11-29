package dev.chronicle.model;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Compact, versioned binary encoding for the category specific part of an event.
 *
 * <p>A deliberately small tag set (string / long / bytes / bool) keeps encoding allocation
 * free of reflection and Java serialization, and keeps the on-disk format stable across
 * plugin versions. Unknown tags cause a decode failure rather than silent data loss.</p>
 */
public final class PayloadCodec {

    public static final byte FORMAT_VERSION = 1;

    private static final byte TAG_NULL = 0;
    private static final byte TAG_STRING = 1;
    private static final byte TAG_LONG = 2;
    private static final byte TAG_BYTES = 3;
    private static final byte TAG_BOOL = 4;

    private PayloadCodec() {
    }

    public static byte[] encode(Map<String, Object> values) {
        if (values == null || values.isEmpty()) {
            return null;
        }
        ByteArrayOutputStream bos = new ByteArrayOutputStream(64);
        try (DataOutputStream out = new DataOutputStream(bos)) {
            out.writeByte(FORMAT_VERSION);
            out.writeShort(values.size());
            for (Map.Entry<String, Object> e : values.entrySet()) {
                out.writeUTF(e.getKey());
                Object v = e.getValue();
                if (v == null) {
                    out.writeByte(TAG_NULL);
                } else if (v instanceof String s) {
                    out.writeByte(TAG_STRING);
                    out.writeUTF(s);
                } else if (v instanceof Number n) {
                    out.writeByte(TAG_LONG);
                    out.writeLong(n.longValue());
                } else if (v instanceof byte[] b) {
                    out.writeByte(TAG_BYTES);
                    out.writeInt(b.length);
                    out.write(b);
                } else if (v instanceof Boolean b) {
                    out.writeByte(TAG_BOOL);
                    out.writeBoolean(b);
                } else {
                    // Never silently drop data the caller believed it stored.
                    throw new IllegalArgumentException("Unsupported payload value type: "
                            + v.getClass().getName() + " for key " + e.getKey());
                }
            }
        } catch (IOException e) {
            throw new IllegalStateException("payload encode failed", e);
        }
        return bos.toByteArray();
    }

    public static Map<String, Object> decode(byte[] raw) {
        Map<String, Object> result = new LinkedHashMap<>();
        if (raw == null || raw.length == 0) {
            return result;
        }
        try (DataInputStream in = new DataInputStream(new ByteArrayInputStream(raw))) {
            byte version = in.readByte();
            if (version != FORMAT_VERSION) {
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
