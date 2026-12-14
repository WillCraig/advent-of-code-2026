import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public final class Day01 {
    private static final int DAY = 1;
    private static final Path INPUT_PATH = Path.of("input", "day%02d.txt".formatted(DAY));

    // Example input from Day 1 (one ID per line).
    private static final String EXAMPLE = """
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

    private static final long EXPECTED_PART1 = 186276L;
    private static final long EXPECTED_PART2 = -1L; // fill in once Part 2 unlocks

    public static long part1(String input) {
        List<String> lines = lines(input);
        return 0;
    }

    public static long part2(String input) {
        List<String> lines = lines(input);
        return 0;
    }

    public static List<String> lines(String input) {
        return input.lines().toList();
    }

    public static void main(String[] args) {
        // Quick check against the example data above (prints true once your solution matches).
        System.out.println("Part 1 works with example data: " + (part1(EXAMPLE) == EXPECTED_PART1));
        if (EXPECTED_PART2 != -1L) {
            System.out.println("Part 2 works with example data: " + (part2(EXAMPLE) == EXPECTED_PART2));
        }

        Path path = args.length > 0 ? Path.of(args[0]) : INPUT_PATH;
        if (!Files.isRegularFile(path)) {
            System.err.println("Missing puzzle input: " + path.toAbsolutePath().normalize());
            System.err.println("Save your puzzle input to " + INPUT_PATH
                    + " (relative to the project root), or pass a file path as an argument.");
            return;
        }

        String input;
        try {
            input = Files.readString(path);
        } catch (IOException e) {
            System.err.println("Could not read puzzle input at " + path.toAbsolutePath().normalize()
                    + ": " + e.getMessage());
            return;
        }

        System.out.println("Part 1: " + part1(input));
        System.out.println("Part 2: " + part2(input));
    }
}
