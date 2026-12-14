import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Objects;

public final class Day01 {
    private static final int DAY = 1;
    private static final Path INPUT_PATH = Path.of("input", "day%02d.txt".formatted(DAY));

    // Paste the example from the puzzle page here (placeholder only; never commit puzzle text).
    private static final String EXAMPLE = """
            example line 1
            example line 2
            """;

    // Expected answers for EXAMPLE. Set to null to skip a check until you have an answer.
    // Switch Long and the part1/part2 return types to String if a puzzle returns text.
    private static final Long EXPECTED_PART1 = null;
    private static final Long EXPECTED_PART2 = null;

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

    private static <T> boolean check(String label, T expected, T actual) {
        if (expected == null) {
            String constant = "EXPECTED_" + label.replace(" ", "").toUpperCase();
            System.out.println("Example " + label + ": SKIP (set " + constant + " to check)");
            return true;
        }
        if (Objects.equals(expected, actual)) {
            System.out.println("Example " + label + ": PASS (" + actual + ")");
            return true;
        }
        System.out.println("Example " + label + ": FAIL (expected " + expected + ", got " + actual + ")");
        return false;
    }

    public static void main(String[] args) {
        boolean part1Ok = check("Part 1", EXPECTED_PART1, part1(EXAMPLE));
        boolean part2Ok = check("Part 2", EXPECTED_PART2, part2(EXAMPLE));
        if (!part1Ok || !part2Ok) {
            System.out.println("Fix failing example check(s) before running on real input.");
            System.exit(1);
        }

        Path path = args.length > 0 ? Path.of(args[0]) : INPUT_PATH;
        if (!Files.isRegularFile(path)) {
            System.err.println("Missing puzzle input: " + path.toAbsolutePath().normalize());
            System.err.println("Save your puzzle input to " + INPUT_PATH
                    + " (relative to the project root), or pass a file path as an argument.");
            System.exit(1);
        }

        String input;
        try {
            input = Files.readString(path);
        } catch (IOException e) {
            System.err.println("Could not read puzzle input at " + path.toAbsolutePath().normalize()
                    + ": " + e.getMessage());
            System.exit(1);
            return;
        }

        List<String> lines = lines(input);
        System.out.println("Loaded " + lines.size() + " lines from " + path);
        System.out.println("Part 1: " + part1(input));
        System.out.println("Part 2: " + part2(input));
    }
}
