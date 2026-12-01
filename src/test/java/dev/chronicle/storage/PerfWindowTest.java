package dev.chronicle.storage;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import dev.chronicle.model.Action;
import dev.chronicle.model.ActorKind;
import dev.chronicle.model.Category;
import dev.chronicle.model.LogEvent;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.logging.Logger;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

/**
 * A measurement window must describe one set of events, not a reset numerator over a
 * lifetime denominator.
 *
 * <p>This pins the defect that invalidated the first cycle-2 allocation and producer
 * figures: {@code perf reset} cleared {@code enqueueNanos} and the allocation baselines
 * but left {@code submitted}/{@code written} accumulating. Repetition 2 then divided a
 * single-window numerator by two windows' events and understated the cost by exactly 2x,
 * repetition 3 by 3x. The trend looked like a plausible JIT warm-up curve, which is why
 * it survived review.</p>
 *
 * <p>The pipeline is exercised directly, with no server: submit a known number of events,
 * reset, submit more, and assert the window count tracks the reset while the lifetime
 * counter does not.</p>
 */
class PerfWindowTest {

    private static LogEvent event(int i) {
        return new LogEvent(Category.BLOCK, Action.PLACE)
                .at("world", i, 64, 0)
                .actor(ActorKind.PLAYER, "tester", "00000000-0000-0000-0000-000000000001")
                .materials("minecraft:air", "minecraft:stone")
                .cause("place")
                // A real payload so seal() performs the encoding work being timed,
                // rather than returning immediately on an empty map.
                .put("bdAfter", "minecraft:oak_stairs[facing=east,half=bottom,shape=straight]")
                .put("signText", "a line of text worth encoding");
    }

    private static LoggingPipeline pipeline(Path dir) {
        File spill = dir.resolve("spill.log").toFile();
        // No writer is started: submit() only seals and enqueues, which is exactly the
        // producer-side path under test, so the queue simply fills.
        return new LoggingPipeline(Logger.getLogger("PerfWindowTest"), null, spill,
                4096, 500, 50L, LoggingPipeline.SaturationPolicy.SPILL, 100L);
    }

    @Test
    @DisplayName("reset clears the producer-timing denominator, not just the numerator")
    void resetClearsBothSidesOfTheMean(@TempDir Path dir) {
        LoggingPipeline p = pipeline(dir);

        for (int i = 0; i < 100; i++) {
            p.submit(event(i));
        }
        assertEquals(100L, p.enqueueSampleCount(), "first window must count its own events");
        assertEquals(100L, p.submittedCount());

        p.resetLatencyMetrics();

        assertEquals(0L, p.enqueueSampleCount(),
                "reset must zero the timing denominator alongside enqueueNanos");
        assertEquals(0.0, p.enqueueMicros(),
                "an empty window has no mean, and must not divide by the lifetime count");
        assertEquals(100L, p.submittedCount(),
                "reset is diagnostic only: the lifetime durability counter must survive");

        for (int i = 0; i < 50; i++) {
            p.submit(event(i));
        }
        assertEquals(50L, p.enqueueSampleCount(),
                "the second window must be counted on its own, not added to the first");
        assertEquals(150L, p.submittedCount(), "lifetime counter keeps accumulating");
    }

    @Test
    @DisplayName("the reported mean is bounded by the window, not diluted by history")
    void meanIsNotDilutedByEarlierWindows(@TempDir Path dir) {
        LoggingPipeline p = pipeline(dir);

        // A large first window. If the mean were divided by the lifetime count, the
        // second window's mean would shrink by roughly this ratio even though the work
        // per event is unchanged.
        for (int i = 0; i < 2000; i++) {
            p.submit(event(i));
        }
        p.resetLatencyMetrics();

        for (int i = 0; i < 20; i++) {
            p.submit(event(i));
        }
        double mean = p.enqueueMicros();
        assertEquals(20L, p.enqueueSampleCount());
        assertTrue(mean >= 0.0, "mean must be non-negative");
        assertTrue(Double.isFinite(mean), "mean must be finite");

        // seal() of a tiny payload is far below a millisecond. A mean diluted by the
        // 2000 earlier events would be ~100x smaller still, so this upper bound is
        // generous; the strong assertion is the sample count above.
        assertTrue(mean < 1000.0, "producer mean must stay in a plausible range: " + mean);
    }

    @Test
    @DisplayName("an untouched pipeline reports a zero mean rather than dividing by zero")
    void emptyPipelineIsSafe(@TempDir Path dir) {
        LoggingPipeline p = pipeline(dir);
        assertEquals(0L, p.enqueueSampleCount());
        assertEquals(0.0, p.enqueueMicros());
        p.resetLatencyMetrics();
        assertEquals(0.0, p.enqueueMicros());
    }

    @Test
    @DisplayName("spill file location does not affect window accounting")
    void windowIsIndependentOfStorage(@TempDir Path dir) throws Exception {
        Path nested = Files.createDirectories(dir.resolve("deep/nested"));
        LoggingPipeline p = pipeline(nested);
        for (int i = 0; i < 10; i++) {
            p.submit(event(i));
        }
        assertEquals(10L, p.enqueueSampleCount());
        assertTrue(p.enqueueMicros() >= 0.0);
    }
}
