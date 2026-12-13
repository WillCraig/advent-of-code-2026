import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/**
 * Advent of Code 2026 - Day08: TODO (standalone, single file)
 *
 * Copy-paste this ONE file to any machine with Java 21.
 * No package, no Gradle, no other files needed.
 *
 * Run the built-in sample:
 *     java Day08Standalone.java
 *
 * Run your real puzzle input (save it as a text file first):
 *     java Day08Standalone.java day08.txt
 *
 * Sample answers you should get: TODO (add them when you start this day)
 *
 * LEARNING MODE: part1 / part2 are NOT solved for you.
 * Your job is to write the syntax yourself, slowly.
 */
public final class Day08Standalone {

    // ----- Example input from the puzzle page (not your real input) -----
    // TODO: paste this day's sample here when you start it.
    private static final String SAMPLE = """
            TODO: paste sample input here
            """;

    // ======================= YOUR WORK =======================

    public static long part1(String input) {
        // TODO: write it here
        return 0;
    }

    public static long part2(String input) {
        // TODO: write it here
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
            // Real input: java Day08Standalone.java day08.txt
            String input = read(Path.of(args[0]));
            System.out.println("Part 1: " + part1(input));
            System.out.println("Part 2: " + part2(input));
        } else {
            // No file given: run the sample placeholder.
            // TODO: replace SAMPLE and this line with the real sample
            // and its expected answers when you start this day.
            System.out.println("Running SAMPLE placeholder (add the real sample + expected answers when you start this day)");
            System.out.println("Part 1: " + part1(SAMPLE));
            System.out.println("Part 2: " + part2(SAMPLE));
        }
    }
}
