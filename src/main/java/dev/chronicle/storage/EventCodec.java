package dev.chronicle.storage;

import dev.chronicle.model.Action;
import dev.chronicle.model.ActorKind;
import dev.chronicle.model.Category;
import dev.chronicle.model.LogEvent;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/**
 * Flat binary encoding of a {@link LogEvent}, used for the durable overflow spill file.
 * Kept independent of the SQL layer so a spill can be replayed even if the schema changed.
 */
public final class EventCodec {

    private static final int VERSION = 1;

    private EventCodec() {
    }

    public static void write(DataOutputStream out, LogEvent e) throws IOException {
        out.writeInt(VERSION);
        out.writeLong(e.seq);
        out.writeLong(e.time);
        out.writeUTF(nz(e.server));
        out.writeUTF(nz(e.worldName));
        out.writeUTF(nz(e.worldUuid));
        out.writeUTF(nz(e.dimension));
        out.writeInt(e.x);
        out.writeInt(e.y);
        out.writeInt(e.z);
        out.writeUTF(nz(e.actorName));
        out.writeUTF(nz(e.actorUuid));
        out.writeUTF(e.actorKind.key);
        out.writeInt(e.category.id);
        out.writeInt(e.action.id);
        out.writeUTF(nz(e.matBefore));
        out.writeUTF(nz(e.matAfter));
        out.writeInt(e.amount);
        out.writeInt(e.slot);
        out.writeUTF(nz(e.cause));
        writeNullable(out, e.message);
        writeBytes(out, e.payload);
        out.writeLong(e.operationId);
        out.writeBoolean(e.reverted);
    }

    public static LogEvent read(DataInputStream in) throws IOException {
        int v = in.readInt();
        if (v != VERSION) {
            throw new IOException("unsupported spill record version " + v);
        }
        LogEvent e = new LogEvent();
        e.seq = in.readLong();
        e.time = in.readLong();
        e.server = in.readUTF();
        e.worldName = in.readUTF();
        e.worldUuid = in.readUTF();
        e.dimension = in.readUTF();
        e.x = in.readInt();
        e.y = in.readInt();
        e.z = in.readInt();
        e.actorName = in.readUTF();
        e.actorUuid = in.readUTF();
        e.actorKind = ActorKind.parse(in.readUTF());
        e.category = Category.byId(in.readInt());
        e.action = Action.byId(in.readInt());
        e.matBefore = in.readUTF();
        e.matAfter = in.readUTF();
        e.amount = in.readInt();
        e.slot = in.readInt();
        e.cause = in.readUTF();
        e.message = readNullable(in);
        e.payload = readBytes(in);
        e.operationId = in.readLong();
        e.reverted = in.readBoolean();
        return e;
    }

    private static String nz(String s) {
        return s == null ? "" : s;
    }

    private static void writeNullable(DataOutputStream out, String s) throws IOException {
        out.writeBoolean(s != null);
        if (s != null) {
            out.writeUTF(s);
        }
    }

    private static String readNullable(DataInputStream in) throws IOException {
        return in.readBoolean() ? in.readUTF() : null;
    }

    private static void writeBytes(DataOutputStream out, byte[] b) throws IOException {
        if (b == null) {
            out.writeInt(-1);
        } else {
            out.writeInt(b.length);
            out.write(b);
        }
    }

    private static byte[] readBytes(DataInputStream in) throws IOException {
        int n = in.readInt();
        if (n < 0) {
            return null;
        }
        byte[] b = new byte[n];
        in.readFully(b);
        return b;
    }
}
