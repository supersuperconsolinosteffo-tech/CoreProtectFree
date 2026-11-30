package dev.chronicle.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.chronicle.query.QuerySpec;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * The numeric ids of Category and Action are written to every stored row.
 * Renumbering them would silently reinterpret existing history, so these values
 * are pinned by test rather than by comment.
 */
class PersistedIdTest {

    @Test
    @DisplayName("Category ids are frozen")
    void categoryIds() {
        assertEquals(0, Category.BLOCK.id);
        assertEquals(1, Category.CONTAINER.id);
        assertEquals(2, Category.INVENTORY.id);
        assertEquals(3, Category.ITEM.id);
        assertEquals(4, Category.ENTITY.id);
        assertEquals(5, Category.CHAT.id);
        assertEquals(6, Category.COMMAND.id);
        assertEquals(7, Category.SIGN.id);
        assertEquals(8, Category.SESSION.id);
        assertEquals(9, Category.USERNAME.id);
        assertEquals(10, Category.INTERACTION.id);
        assertEquals(11, Category.CUSTOM.id);
        assertEquals(12, Category.values().length, "adding a category must update this test");
    }

    @Test
    @DisplayName("Action ids are frozen")
    void actionIds() {
        assertEquals(0, Action.PLACE.id);
        assertEquals(1, Action.BREAK.id);
        assertEquals(2, Action.CHANGE.id);
        assertEquals(3, Action.ADD.id);
        assertEquals(4, Action.REMOVE.id);
        assertEquals(5, Action.SPAWN.id);
        assertEquals(6, Action.KILL.id);
        assertEquals(7, Action.TRANSFORM.id);
        assertEquals(8, Action.INTERACT.id);
        assertEquals(9, Action.MESSAGE.id);
        assertEquals(10, Action.EDIT.id);
        assertEquals(11, Action.LOGIN.id);
        assertEquals(12, Action.LOGOUT.id);
        assertEquals(13, Action.RENAME.id);
        assertEquals(14, Action.CUSTOM.id);
        assertEquals(15, Action.values().length, "adding an action must update this test");
    }

    @Test
    @DisplayName("id lookup round-trips for every constant")
    void idRoundTrip() {
        for (Category c : Category.values()) {
            assertEquals(c, Category.byId(c.id));
        }
        for (Action a : Action.values()) {
            assertEquals(a, Action.byId(a.id));
        }
    }

    @Test
    @DisplayName("a bounding box is inclusive and world-scoped")
    void boxSemantics() {
        QuerySpec.Box box = new QuerySpec.Box("world", 0, -60, 0, 10, -50, 10);
        assertTrue(box.contains("world", 0, -60, 0), "min corner is inclusive");
        assertTrue(box.contains("world", 10, -50, 10), "max corner is inclusive");
        assertTrue(box.contains("world", 5, -55, 5));
        assertFalse(box.contains("world", 11, -55, 5));
        assertFalse(box.contains("world", 5, -61, 5));
        // Coordinates alone must never match across worlds.
        assertFalse(box.contains("world_nether", 5, -55, 5),
                "a box must not leak across worlds");
        assertEquals(11L * 11 * 11, box.volume());
    }
}
