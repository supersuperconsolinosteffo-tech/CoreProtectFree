package dev.chronicle.recovery;

import dev.chronicle.model.Category;

/**
 * Decides whether a later event at the same coordinates actually supersedes an earlier one.
 *
 * <p>Coordinates alone are not identity. A position holds a block, and it also holds whatever
 * entities happen to be standing there, and it is where a player's session is recorded when
 * they log in. Treating every reversible event at a position as a superseding change made
 * unrelated happenings block a rollback: a mob suffocating inside a newly placed wall, or a
 * slime splitting on it, was reported as a conflict against the wall itself.</p>
 *
 * <p>That is not a hypothetical. A 27,648-block rollback on a real server left three positions
 * unapplied because the test client suffocated at those coordinates; the journal recorded
 * {@code category=ENTITY, cause=suffocation, actor=#suffocation} newer than the block placement,
 * and the planner skipped the block. The block was never in dispute.</p>
 *
 * <p>The rule is deliberately narrow, and it only ever removes false positives:</p>
 *
 * <ul>
 *   <li>A <b>block</b> or <b>sign</b> is superseded only by another block or sign change. Sign
 *       text lives on the block, so the two are one physical thing.</li>
 *   <li>A <b>container transaction</b> is superseded by another container transaction, or by a
 *       block/sign change — replacing or removing the container really does invalidate an
 *       earlier item movement.</li>
 *   <li>An <b>inventory</b> change is superseded only by another inventory change.</li>
 *   <li>An <b>entity</b> event is superseded only by another entity event.</li>
 * </ul>
 *
 * <p>A later block change at the same position still conflicts exactly as before, which is the
 * case conflict detection exists for. Nothing here relaxes that.</p>
 */
public final class ConflictDomain {

    private ConflictDomain() {
    }

    private static boolean isBlockLike(Category c) {
        return c == Category.BLOCK || c == Category.SIGN;
    }

    /**
     * True when {@code later} at the same coordinates invalidates {@code target}.
     *
     * @param target the change being rolled back or restored
     * @param later  a newer event at the same world and coordinates
     */
    public static boolean supersedes(Category target, Category later) {
        if (target == null || later == null) {
            return false;
        }
        if (isBlockLike(target)) {
            return isBlockLike(later);
        }
        if (target == Category.CONTAINER) {
            return later == Category.CONTAINER || isBlockLike(later);
        }
        return target == later;
    }
}
