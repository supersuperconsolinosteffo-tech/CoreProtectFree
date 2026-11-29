package dev.chronicle.recovery;

import dev.chronicle.query.EventRow;

/**
 * One unit of work in a recovery plan, together with the reason it may not be applied.
 */
public final class PlannedChange {

    public enum Disposition {
        /** Will be applied. */
        APPLY,
        /** Superseded by a newer unrelated change; skipped by policy. */
        CONFLICT_SKIP,
        /** Target world is not loaded on this server. */
        WORLD_MISSING,
        /** Record kind cannot be reversed safely. */
        UNSUPPORTED,
        /** Already reversed by an earlier operation. */
        ALREADY_REVERTED
    }

    public final EventRow event;
    public Disposition disposition = Disposition.APPLY;
    public String detail = "";
    public long conflictingEventId = -1L;

    public PlannedChange(EventRow event) {
        this.event = event;
    }

    public boolean applicable() {
        return disposition == Disposition.APPLY;
    }
}
