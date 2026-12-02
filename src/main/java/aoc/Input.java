package aoc;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public final class Input {
    private Input() {}

    public static Path pathFor(int day) {
        return Path.of("inputs", "day%02d.txt".formatted(day));
    }

    public static String read(int day) {
        return read(pathFor(day));
    }

    public static String read(Path path) {
        try {
            return Files.readString(path);
        } catch (IOException e) {
            throw new UncheckedIOException(
                    "Missing puzzle input at " + path.toAbsolutePath()
                            + ". Save it there, or run ./fetch <day>.",
                    e);
        }
    }

    public static List<String> lines(int day) {
        return lines(read(day));
    }

    public static List<String> lines(Path path) {
        return lines(read(path));
    }

    public static List<String> lines(String input) {
        return input.lines().toList();
    }

    public static List<Integer> ints(int day) {
        return ints(read(day));
    }

    public static List<Integer> ints(Path path) {
        return ints(read(path));
    }

    public static List<Integer> ints(String input) {
        return lines(input).stream()
                .filter(line -> !line.isBlank())
                .map(Integer::parseInt)
                .toList();
    }

    public static char[][] grid(int day) {
        return grid(read(day));
    }

    public static char[][] grid(Path path) {
        return grid(read(path));
    }

    public static char[][] grid(String input) {
        return lines(input).stream()
                .filter(line -> !line.isBlank())
                .map(String::toCharArray)
                .toArray(char[][]::new);
    }
}
