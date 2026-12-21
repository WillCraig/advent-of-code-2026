package aoc;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/**
 * Reads and decodes Advent of Code puzzle input.
 *
 * <p>Every helper comes in three overloads, so you can pass whichever of the three is
 * convenient at the call site:
 *
 * <ul>
 *   <li>an {@code int} day number, resolved to {@code inputs/dayNN.txt} (zero-padded),</li>
 *   <li>a {@link Path}, for a fixture or a non-standard file,</li>
 *   <li>a {@link String} that is already the input text, which is what tests usually use.</li>
 * </ul>
 *
 * <p>For example, in a {@code main}:
 *
 * <pre>{@code
 * char[][] grid = Input.grid(3);           // inputs/day03.txt
 * List<String> lines = Input.lines(text);  // in a test
 * }</pre>
 *
 * <p>Convenience decoders ({@link #lines}, {@link #ints}, {@link #grid}) are line oriented and
 * ignore blank lines, including the trailing newline that most editors and {@code ./fetch} leave
 * on the last line. Inputs that are not line oriented (a single line of comma-separated values,
 * for instance) should be read with {@link #read} and parsed by hand.
 *
 * <p>Reads happen eagerly on every call; nothing is cached. This class is a namespace for static
 * helpers and cannot be instantiated.
 */
public final class Input {
    private Input() {}

    /**
     * Returns the conventional input file for a day, {@code inputs/dayNN.txt}, relative to the
     * current working directory.
     *
     * <p>The number is zero-padded to two digits, so {@code pathFor(1)} is
     * {@code inputs/day01.txt} and {@code pathFor(12)} is {@code inputs/day12.txt}.
     *
     * @param day the puzzle day, normally 1 through 12
     * @return a relative path to the day's input file; the file is not checked for existence
     */
    public static Path pathFor(int day) {
        return Path.of("inputs", "day%02d.txt".formatted(day));
    }

    /**
     * Reads the whole input file for a day as text, preserving line endings and any trailing
     * newline.
     *
     * <p>Equivalent to {@code read(pathFor(day))}.
     *
     * @param day the puzzle day, normally 1 through 12
     * @return the file contents
     * @throws UncheckedIOException if the file is missing or cannot be read
     * @see #pathFor(int)
     */
    public static String read(int day) {
        return read(pathFor(day));
    }

    /**
     * Reads an entire file as text, preserving line endings and any trailing newline.
     *
     * <p>The whole file is loaded into memory, which is fine at Advent of Code sizes. A missing
     * file is reported with its absolute path and a hint about {@code ./fetch}.
     *
     * @param path the file to read
     * @return the file contents
     * @throws UncheckedIOException if the file is missing or cannot be read
     */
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

    /**
     * Returns the lines of a day's input file, with no line separators.
     *
     * <p>Equivalent to {@code lines(read(day))}.
     *
     * @param day the puzzle day, normally 1 through 12
     * @return the lines of the file, in order
     * @throws UncheckedIOException if the file is missing or cannot be read
     */
    public static List<String> lines(int day) {
        return lines(read(day));
    }

    /**
     * Returns the lines of a file, with no line separators.
     *
     * <p>Equivalent to {@code lines(read(path))}.
     *
     * @param path the file to read
     * @return the lines of the file, in order
     * @throws UncheckedIOException if the file is missing or cannot be read
     */
    public static List<String> lines(Path path) {
        return lines(read(path));
    }

    /**
     * Splits text into lines, with no line separators.
     *
     * <p>A single trailing newline is dropped, so {@code "a\nb\n"} yields {@code ["a", "b"]} and
     * not {@code ["a", "b", ""]}. Empty lines in the middle are kept, because they can be
     * meaningful in some puzzles; use {@link #ints} or {@link #grid} when blank lines should be
     * skipped instead.
     *
     * @param input the input text
     * @return the lines of the text, in order
     */
    public static List<String> lines(String input) {
        return input.lines().toList();
    }

    /**
     * Parses a day's input as one integer per line.
     *
     * <p>Equivalent to {@code ints(read(day))}.
     *
     * @param day the puzzle day, normally 1 through 12
     * @return the numbers in file order
     * @throws UncheckedIOException if the file is missing or cannot be read
     * @throws NumberFormatException if a non-blank line is not a decimal integer
     */
    public static List<Integer> ints(int day) {
        return ints(read(day));
    }

    /**
     * Parses a file as one integer per line.
     *
     * <p>Equivalent to {@code ints(read(path))}.
     *
     * @param path the file to read
     * @return the numbers in file order
     * @throws UncheckedIOException if the file is missing or cannot be read
     * @throws NumberFormatException if a non-blank line is not a decimal integer
     */
    public static List<Integer> ints(Path path) {
        return ints(read(path));
    }

    /**
     * Parses text as one integer per line, skipping blank lines.
     *
     * <p>Parsing uses {@link Integer#parseInt(String)}, so leading and trailing whitespace on a
     * line is tolerated but lines holding more than one number are not. Blank lines are ignored,
     * which makes a trailing newline harmless.
     *
     * @param input the input text
     * @return the numbers in text order
     * @throws NumberFormatException if a non-blank line is not a decimal integer
     */
    public static List<Integer> ints(String input) {
        return lines(input).stream()
                .filter(line -> !line.isBlank())
                .map(Integer::parseInt)
                .toList();
    }

    /**
     * Reads a day's input as a rectangular character grid, one row per line.
     *
     * <p>Equivalent to {@code grid(read(day))}.
     *
     * @param day the puzzle day, normally 1 through 12
     * @return the grid rows, each row an array of characters
     * @throws UncheckedIOException if the file is missing or cannot be read
     */
    public static char[][] grid(int day) {
        return grid(read(day));
    }

    /**
     * Reads a file as a rectangular character grid, one row per line.
     *
     * <p>Equivalent to {@code grid(read(path))}.
     *
     * @param path the file to read
     * @return the grid rows, each row an array of characters
     * @throws UncheckedIOException if the file is missing or cannot be read
     */
    public static char[][] grid(Path path) {
        return grid(read(path));
    }

    /**
     * Splits text into a character grid, one row per line.
     *
     * <p>Each row becomes a {@code char[]}, so {@code grid[1][3]} is the fourth character of the
     * second row and {@code grid.length} is the number of rows. Blank lines are skipped, and no
     * padding is applied: this method does not verify that all rows have the same length. Rows
     * keep any spaces they contain, so trim the text first if trailing whitespace should not
     * become cells.
     *
     * @param input the input text
     * @return the grid rows, each row an array of characters
     */
    public static char[][] grid(String input) {
        return lines(input).stream()
                .filter(line -> !line.isBlank())
                .map(String::toCharArray)
                .toArray(char[][]::new);
    }
}
