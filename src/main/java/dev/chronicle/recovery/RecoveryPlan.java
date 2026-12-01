package dev.chronicle.recovery;

import dev.chronicle.model.Category;
import dev.chronicle.query.QuerySpec;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

/**
 * The result of planning a recovery: what would change, what would be skipped and why.
 * A plan is also the dry-run preview payload, so what an administrator previews is exactly
 * what the engine would execute.
 */
public final class RecoveryPlan {

    public enum Kind {
        ROLLBACK,
        RESTORE,
        UNDO,
        /** Re-apply the un-applied remainder of an interrupted operation. */
        RESUME
    }

    public final Kind kind;
    public final QuerySpec spec;
    public final ConflictPolicy policy;
    public final List<PlannedChange> changes = new ArrayList<>();
    public final Map<Category, Integer> byCategory = new EnumMap<>(Category.class);
    public boolean truncated;
    public long totalMatched;

    public RecoveryPlan(Kind kind, QuerySpec spec, ConflictPolicy policy) {
        this.kind = kind;
        this.spec = spec;
        this.policy = policy;
    }

    public void add(PlannedChange change) {
        changes.add(change);
        byCategory.merge(change.event.category(), 1, Integer::sum);
    }

    public int applicableCount() {
        int n = 0;
        for (PlannedChange c : changes) {
            if (c.applicable()) {
                n++;
            }
        }
        return n;
    }

    public int conflictCount() {
        int n = 0;
        for (PlannedChange c : changes) {
            if (c.disposition == PlannedChange.Disposition.CONFLICT_SKIP) {
                n++;
            }
        }
        return n;
    }

    public int skippedCount() {
        return changes.size() - applicableCount();
    }

    public String summary() {
        StringBuilder sb = new StringBuilder();
        sb.append(kind.name().toLowerCase(java.util.Locale.ROOT))
                .append(": ").append(applicableCount()).append(" to apply");
        if (conflictCount() > 0) {
            sb.append(", ").append(conflictCount()).append(" conflicts (").append(policy).append(')');
        }
        if (skippedCount() - conflictCount() > 0) {
            sb.append(", ").append(skippedCount() - conflictCount()).append(" other skips");
        }
        if (truncated) {
            sb.append(" [truncated at limit]");
        }
        return sb.toString();
    }
}
