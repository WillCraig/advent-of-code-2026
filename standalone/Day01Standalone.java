import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/**
 * Advent of Code 2026 - Day 1: Dusty Shed (standalone, single file)
 *
 * Copy-paste this ONE file to any machine with Java 21.
 * No package, no Gradle, no other files needed.
 *
 * Run the built-in sample:
 *     java Day01Standalone.java
 *
 * Run your real puzzle input (save it as a text file first):
 *     java Day01Standalone.java day01.txt
 *
 * Sample answers you should get: Part 1 = 186276, Part 2 = 193050
 *
 * LEARNING MODE: part1 / part2 are NOT solved for you.
 * The comments tell you the steps (which you already worked out):
 * count with a HashMap, sort by count, take 3, multiply the IDs.
 * Your job is to write the syntax yourself, slowly.
 */
public final class Day01Standalone {

    // ----- Example input from the puzzle page (not your real input) -----
    private static final String SAMPLE = """
            57
            57
            55
            57
            76
            78
            57
            45
            43
            78
            43
            76
            43
            78
            57
            45
            57
            76
            43
            43
            76
            """;

    // ======================= YOUR WORK =======================

    public static long part1(String input) {
        // Steps:
        // 1. List<Integer> ids = ints(input);
        // 2. Count each ID into a Map<Integer, Integer>.
        //    Try from memory: counts.getOrDefault(id, 0) + 1
        // 3. Sort the map's entries by value, biggest first.
        //    Hint: counts.entrySet(), Map.Entry.comparingByValue(...)
        // 4. Take the first 3 entries, multiply their KEYS (the IDs) together.
        // TODO: write it here
        return 0;
    }

    public static long part2(String input) {
        // Same counting as part1, but take the 3 LEAST common IDs
        // and multiply those IDs together.
        // TODO: write it here (can you flip part1 instead of re-asking?)
        return 0;
    }

    // ==================== FILE READER (from your Input.java, inlined) ====================

    public static String read(Path path) {
        try {
            return Files.readString(path);
        } catch (IOException e) {
            throw new UncheckedIOException(
                    "Missing puzzle input at " + path.toAbsolutePath()
                            + ". Save your input to that file and try again.",
                    e);
        }
    }

    public static List<String> lines(String input) {
        return input.lines().toList();
    }

    public static List<Integer> ints(String input) {
        return lines(input).stream()
                .filter(line -> !line.isBlank())
                .map(line -> Integer.parseInt(line.trim()))
                .toList();
    }

    public static char[][] grid(String input) {
        return lines(input).stream()
                .filter(line -> !line.isBlank())
                .map(String::toCharArray)
                .toArray(char[][]::new);
    }

    // ============================ MAIN ============================

    public static void main(String[] args) {
        if (args.length > 0) {
            // Real input: java Day01Standalone.java day01.txt
            String input = read(Path.of(args[0]));
            System.out.println("Part 1: " + part1(input));
            System.out.println("Part 2: " + part2(input));
        } else {
            // No file given: run the sample so you can check your work.
            System.out.println("Running SAMPLE (expected Part 1 = 186276, Part 2 = 193050)");
            System.out.println("Part 1: " + part1(SAMPLE));
            System.out.println("Part 2: " + part2(SAMPLE));
        }
    }
}
