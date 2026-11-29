package dev.chronicle.recovery;

import java.util.Locale;

/**
 * What to do when a record being reversed has been superseded by a later, unrelated change.
 *
 * <p>This is the guarantee that makes "roll back C without destroying A's later work"
 * explicit and testable rather than accidental.</p>
 */
public enum ConflictPolicy {
    /** Leave the newer change untouched and skip the conflicting record. Default. */
    SKIP,
    /** Stop the whole operation at the first conflict, keeping everything already applied. */
    ABORT,
    /** Apply regardless. Explicitly destructive; requires an administrative override. */
    OVERWRITE;

    public static ConflictPolicy parse(String s, ConflictPolicy fallback) {
        if (s == null) {
            return fallback;
        }
        try {
            return valueOf(s.trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException e) {
            return fallback;
        }
    }
}
