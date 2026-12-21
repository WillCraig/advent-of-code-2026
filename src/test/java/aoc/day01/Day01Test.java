package aoc.day01;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Tests for {@link Day01}. Paste the sample from the puzzle page into {@link #SAMPLE} and the
 * expected answers into the disabled tests, then remove their {@code @Disabled} annotations.
 */
class Day01Test {
    // Paste the example from the puzzle page here (don't commit your real input).
    private static final String SAMPLE = """
            replace me
            """;

    /** Guards against a part method that does not compile or throws on empty input. */
    @Test
    void partMethodsAreCallable() {
        Day01.part1("");
        Day01.part2("");
    }

    /** Checks part 1 against the sample answer from the puzzle text. */
    @Test
    @Disabled("Paste SAMPLE and the expected answer from the puzzle text")
    void part1Sample() {
        assertEquals(0L /* TODO */, Day01.part1(SAMPLE));
    }

    /** Checks part 2 against the sample answer from the puzzle text. */
    @Test
    @Disabled("Unlocks after part 1; paste the expected answer from the puzzle text")
    void part2Sample() {
        assertEquals(0L /* TODO */, Day01.part2(SAMPLE));
    }
}
