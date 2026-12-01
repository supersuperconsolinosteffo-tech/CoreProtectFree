package dev.chronicle.recovery;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.chronicle.model.Category;
import org.junit.jupiter.api.Test;

/**
 * Conflict detection must compare like with like.
 *
 * <p>Reproduced on a real server: a 27,648-block rollback left three positions unapplied
 * because the test client suffocated at those coordinates. The newer events were
 * {@code category=ENTITY, cause=suffocation} and {@code cause=split}, which the planner treated
 * as superseding the block placement. The block was never in dispute, and the operation
 * reported fewer applied blocks than the edit contained.</p>
 *
 * <p>The negative controls matter as much as the fix: a later block change at the same position
 * must still conflict, or the guard would have been removed rather than corrected.</p>
 */
class ConflictDomainTest {

    @Test
    void anEntityHappeningAtABlockDoesNotSupersedeIt() {
        assertFalse(ConflictDomain.supersedes(Category.BLOCK, Category.ENTITY),
                "a mob suffocating inside a wall is not a change to the wall");
        assertFalse(ConflictDomain.supersedes(Category.SIGN, Category.ENTITY),
                "an entity standing on a sign does not supersede its text");
        assertFalse(ConflictDomain.supersedes(Category.BLOCK, Category.SESSION),
                "a player logging in at a position does not supersede the block there");
        assertFalse(ConflictDomain.supersedes(Category.BLOCK, Category.INVENTORY));
        assertFalse(ConflictDomain.supersedes(Category.BLOCK, Category.CHAT));
    }

    @Test
    void aLaterBlockChangeStillConflicts() {
        assertTrue(ConflictDomain.supersedes(Category.BLOCK, Category.BLOCK),
                "the case conflict detection exists for must be preserved");
        assertTrue(ConflictDomain.supersedes(Category.BLOCK, Category.SIGN));
        assertTrue(ConflictDomain.supersedes(Category.SIGN, Category.BLOCK));
        assertTrue(ConflictDomain.supersedes(Category.SIGN, Category.SIGN));
    }

    @Test
    void replacingAContainerInvalidatesItsEarlierTransactions() {
        assertTrue(ConflictDomain.supersedes(Category.CONTAINER, Category.CONTAINER));
        assertTrue(ConflictDomain.supersedes(Category.CONTAINER, Category.BLOCK),
                "removing the chest really does invalidate an earlier deposit");
        assertFalse(ConflictDomain.supersedes(Category.BLOCK, Category.CONTAINER),
                "but an item moving inside a chest does not supersede the chest itself");
        assertFalse(ConflictDomain.supersedes(Category.CONTAINER, Category.ENTITY));
    }

    @Test
    void inventoryAndEntityOnlyConflictWithinTheirOwnDomain() {
        assertTrue(ConflictDomain.supersedes(Category.INVENTORY, Category.INVENTORY));
        assertTrue(ConflictDomain.supersedes(Category.ENTITY, Category.ENTITY));
        assertFalse(ConflictDomain.supersedes(Category.INVENTORY, Category.BLOCK));
        assertFalse(ConflictDomain.supersedes(Category.ENTITY, Category.BLOCK));
        assertFalse(ConflictDomain.supersedes(Category.INVENTORY, Category.CONTAINER));
    }

    @Test
    void anUnknownCategoryNeverSupersedes() {
        assertFalse(ConflictDomain.supersedes(null, Category.BLOCK));
        assertFalse(ConflictDomain.supersedes(Category.BLOCK, null));
    }
}
