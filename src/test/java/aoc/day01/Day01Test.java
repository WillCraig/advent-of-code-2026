package aoc.day01;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Day01Test {
    // Paste the example from the puzzle page here (don't commit your real input).
    private static final String SAMPLE = """
            replace me
            """;

    @Test
    void partMethodsAreCallable() {
        Day01.part1("");
        Day01.part2("");
    }

    @Test
    @Disabled("Paste SAMPLE and the expected answer from the puzzle text")
    void part1Sample() {
        assertEquals(0L /* TODO */, Day01.part1(SAMPLE));
    }

    @Test
    @Disabled("Unlocks after part 1; paste the expected answer from the puzzle text")
    void part2Sample() {
        assertEquals(0L /* TODO */, Day01.part2(SAMPLE));
    }
}
