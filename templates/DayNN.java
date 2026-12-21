package aoc.dayNN;

import aoc.Input;

/**
 * DayNN solution.
 *
 * <p>Both parts take the puzzle input as text rather than reading it themselves, so the sample
 * from the puzzle page can be passed in tests and the real input only enters through
 * {@link #main(String[])}.
 */
public final class DayNN {
    private DayNN() {}

    /**
     * Solves part 1.
     *
     * @param input the puzzle input, exactly as it appears on the puzzle page
     * @return the puzzle answer
     */
    public static long part1(String input) {
        return 0;
    }

    /**
     * Solves part 2.
     *
     * @param input the puzzle input, exactly as it appears on the puzzle page
     * @return the puzzle answer
     */
    public static long part2(String input) {
        return 0;
    }

    /**
     * Runs both parts against the real input for this day, {@code inputs/dayNN.txt}.
     *
     * @param args unused
     * @throws java.io.UncheckedIOException if the input file is missing
     */
    public static void main(String[] args) {
        String input = Input.read(__DAY__);
        System.out.println("Part 1: " + part1(input));
        System.out.println("Part 2: " + part2(input));
    }
}
