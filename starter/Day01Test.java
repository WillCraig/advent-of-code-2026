import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Day01Test {
    // Paste the example from the puzzle page here (placeholder only; never commit puzzle text).
    private static final String EXAMPLE = """
            example line 1
            example line 2
            """;

    @Test
    void partMethodsAreCallable() {
        Day01.part1("");
        Day01.part2("");
    }

    @Test
    @Disabled("Paste EXAMPLE and the expected answer from the puzzle text")
    void part1Example() {
        assertEquals(0L /* TODO */, Day01.part1(EXAMPLE));
    }

    @Test
    @Disabled("Unlocks after part 1; paste the expected answer from the puzzle text")
    void part2Example() {
        assertEquals(0L /* TODO */, Day01.part2(EXAMPLE));
    }
}
