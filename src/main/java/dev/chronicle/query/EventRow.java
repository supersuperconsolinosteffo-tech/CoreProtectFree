package dev.chronicle.query;

import dev.chronicle.model.Action;
import dev.chronicle.model.ActorKind;
import dev.chronicle.model.Category;
import dev.chronicle.model.PayloadCodec;
import java.util.Map;

/**
 * Immutable read model for one historical record, with surrogate ids already resolved to
 * names so rendering never needs another database round trip.
 */
public record EventRow(
        long id,
        long seq,
        long time,
        String server,
        String worldName,
        int worldId,
        int x,
        int y,
        int z,
        String actorName,
        String actorUuid,
        ActorKind actorKind,
        int actorId,
        Category category,
        Action action,
        String matBefore,
        String matAfter,
        int amount,
        int slot,
        String cause,
        byte[] payload,
        long operationId,
        boolean reverted) {

    public Map<String, Object> data() {
        return PayloadCodec.decode(payload);
    }

    public String locationKey() {
        return worldId + ":" + x + ":" + y + ":" + z;
    }

    /** Ordering key used by the recovery engine: time first, sequence as the tie break. */
    public long orderKey() {
        return seq;
    }
}
