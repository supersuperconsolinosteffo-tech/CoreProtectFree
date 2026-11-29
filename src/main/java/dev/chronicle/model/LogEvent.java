package dev.chronicle.model;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Internal mutable representation of one recorded change.
 *
 * <p>Instances are created on the server thread by capture listeners, handed to the bounded
 * logging queue, and then owned exclusively by the writer thread. Name fields are resolved
 * to surrogate ids by the storage layer; the names are retained so an event can be
 * re-rendered without extra joins.</p>
 */
public final class LogEvent {

    public long id = -1L;
    public long seq;
    public long time;

    public String server = "";
    public String worldName = "";
    public String worldUuid = "";
    public String dimension = "";
    public int worldId = -1;

    public int x;
    public int y;
    public int z;

    public String actorName = "";
    public String actorUuid = "";
    public ActorKind actorKind = ActorKind.ENVIRONMENT;
    public int actorId = -1;

    public Category category = Category.CUSTOM;
    public Action action = Action.CUSTOM;

    public String matBefore = "";
    public String matAfter = "";
    public int matBeforeId = -1;
    public int matAfterId = -1;

    public int amount;
    public int slot = -1;
    public String cause = "";
    /** Searchable text for chat / command / sign / username records; null for others. */
    public String message;

    public byte[] payload;
    public long operationId = -1L;
    public boolean reverted;

    private Map<String, Object> payloadMap;

    public LogEvent() {
    }

    public LogEvent(Category category, Action action) {
        this.category = category;
        this.action = action;
    }

    public LogEvent at(String world, int x, int y, int z) {
        this.worldName = world;
        this.x = x;
        this.y = y;
        this.z = z;
        return this;
    }

    public LogEvent actor(ActorKind kind, String name, String uuid) {
        this.actorKind = kind;
        this.actorName = name == null ? "" : name;
        this.actorUuid = uuid == null ? "" : uuid;
        return this;
    }

    public LogEvent materials(String before, String after) {
        this.matBefore = before == null ? "" : before;
        this.matAfter = after == null ? "" : after;
        return this;
    }

    public LogEvent cause(String c) {
        this.cause = c == null ? "" : c;
        return this;
    }

    /** Lazily materialised payload map; capture code uses this to attach category detail. */
    public Map<String, Object> payload() {
        if (payloadMap == null) {
            payloadMap = new LinkedHashMap<>();
        }
        return payloadMap;
    }

    public LogEvent put(String key, Object value) {
        payload().put(key, value);
        return this;
    }

    /** Serialises the accumulated payload map. Called once, by the producer. */
    public LogEvent seal() {
        if (payloadMap != null && !payloadMap.isEmpty()) {
            this.payload = PayloadCodec.encode(payloadMap);
        }
        return this;
    }

    public Map<String, Object> readPayload() {
        return PayloadCodec.decode(payload);
    }

    public boolean hasLocation() {
        return worldName != null && !worldName.isEmpty();
    }

    @Override
    public String toString() {
        return "LogEvent{" + category + "/" + action + " " + worldName + " " + x + "," + y + "," + z
                + " actor=" + actorName + " " + matBefore + "->" + matAfter + " seq=" + seq + "}";
    }
}
