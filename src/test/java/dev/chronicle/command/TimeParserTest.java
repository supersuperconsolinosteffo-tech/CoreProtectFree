package dev.chronicle.command;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/** Unit tests for relative/absolute time parsing. No server required. */
class TimeParserTest {

    private static final long NOW = 1_800_000_000_000L;
    private static final long SEC = 1000L;
    private static final long MIN = 60 * SEC;
    private static final long HOUR = 60 * MIN;
    private static final long DAY = 24 * HOUR;
    private static final long WEEK = 7 * DAY;

    @Test
    @DisplayName("single units resolve to the expected millisecond duration")
    void singleUnits() {
        assertEquals(30 * SEC, TimeParser.parseDuration("30s"));
        assertEquals(5 * MIN, TimeParser.parseDuration("5m"));
        assertEquals(2 * HOUR, TimeParser.parseDuration("2h"));
        assertEquals(3 * DAY, TimeParser.parseDuration("3d"));
        assertEquals(2 * WEEK, TimeParser.parseDuration("2w"));
        assertEquals(30 * DAY, TimeParser.parseDuration("1mo"));
    }

    @Test
    @DisplayName("compound expressions sum their parts")
    void compound() {
        assertEquals(DAY + 2 * HOUR + 30 * MIN, TimeParser.parseDuration("1d2h30m"));
        assertEquals(HOUR + MIN + SEC, TimeParser.parseDuration("1h1m1s"));
    }

    @Test
    @DisplayName("whitespace, case and thousands separators are tolerated")
    void normalisation() {
        assertEquals(2 * HOUR, TimeParser.parseDuration("  2H  ".replace(" ", "")));
        assertEquals(2 * HOUR, TimeParser.parseDuration("2H"));
        assertEquals(1000 * SEC, TimeParser.parseDuration("1,000s"));
    }

    @Test
    @DisplayName("garbage is rejected rather than silently treated as zero")
    void rejectsGarbage() {
        assertEquals(-1, TimeParser.parseDuration("banana"));
        assertEquals(-1, TimeParser.parseDuration(""));
        assertEquals(-1, TimeParser.parseDuration(null));
        assertEquals(-1, TimeParser.parseDuration("5x"));
        // A valid part followed by junk must not parse as just the valid part.
        assertEquals(-1, TimeParser.parseDuration("5hjunk"));
        assertEquals(-1, TimeParser.parseDuration("h5"));
    }

    @Test
    @DisplayName("a bare window ends at now")
    void windowEndsNow() {
        TimeParser.Window w = TimeParser.parse("2h", NOW);
        assertEquals(NOW, w.to());
        assertEquals(NOW - 2 * HOUR, w.from());
        assertEquals(2 * HOUR, w.durationMs());
    }

    @Test
    @DisplayName("a ranged window is ordered regardless of which side is larger")
    void rangedWindow() {
        TimeParser.Window a = TimeParser.parse("1h-3h", NOW);
        assertEquals(NOW - 3 * HOUR, a.from());
        assertEquals(NOW - HOUR, a.to());
        TimeParser.Window b = TimeParser.parse("3h-1h", NOW);
        assertEquals(a.from(), b.from());
        assertEquals(a.to(), b.to());
    }

    @Test
    @DisplayName("an empty expression means all history up to now")
    void emptyIsUnbounded() {
        TimeParser.Window w = TimeParser.parse("", NOW);
        assertEquals(0L, w.from());
        assertEquals(NOW, w.to());
    }

    @Test
    @DisplayName("invalid expressions throw instead of producing a silent window")
    void invalidThrows() {
        assertThrows(IllegalArgumentException.class, () -> TimeParser.parse("nope", NOW));
        assertThrows(IllegalArgumentException.class, () -> TimeParser.parse("1h-nope", NOW));
    }

    @Test
    @DisplayName("duration formatting stays readable at boundaries")
    void formatting() {
        assertEquals("500ms", TimeParser.formatDuration(500));
        assertTrue(TimeParser.formatDuration(SEC).contains("s"));
        assertTrue(TimeParser.formatDuration(DAY).contains("d"));
    }
}
