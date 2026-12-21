package aoc;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Tests for {@link Input}, pinning down the splitting and parsing behaviour that the solvers rely
 * on. Each test uses the {@link String} overload so no input file is needed.
 */
class InputTest {
    /** A trailing newline is dropped rather than producing a final empty line. */
    @Test
    void linesSplitsAndDropsATrailingNewline() {
        assertEquals(List.of("a", "b"), Input.lines("a\nb\n"));
    }

    /** Interior blank lines are kept, since some puzzles treat them as meaningful. */
    @Test
    void linesKeepsBlankLinesInTheMiddle() {
        assertEquals(List.of("a", "", "b"), Input.lines("a\n\nb"));
    }

    /** Lines are parsed as decimal integers in order, and negative values are allowed. */
    @Test
    void intsParsesOneNumberPerLine() {
        assertEquals(List.of(1, 2, -3), Input.ints("1\n2\n-3\n"));
    }

    /** Blank lines are skipped by {@code ints}, so a trailing newline is harmless. */
    @Test
    void intsSkipsBlankLines() {
        assertEquals(List.of(1, 2), Input.ints("1\n\n2\n\n"));
    }

    /** A line that is not a single integer fails loudly instead of being silently dropped. */
    @Test
    void intsRejectsACrowdedLine() {
        assertThrows(NumberFormatException.class, () -> Input.ints("1 2\n"));
    }

    /** Each line becomes one row of the grid, one character per cell. */
    @Test
    void gridReadsCharacters() {
        char[][] grid = Input.grid("ab\ncd\n");
        assertEquals(2, grid.length);
        assertArrayEquals(new char[] {'a', 'b'}, grid[0]);
        assertArrayEquals(new char[] {'c', 'd'}, grid[1]);
    }

    /** {@code pathFor} zero-pads the day number and points into the ignored {@code inputs} folder. */
    @Test
    void pathForPadsTheDayNumber() {
        assertEquals("inputs/day01.txt", Input.pathFor(1).toString());
        assertEquals("inputs/day12.txt", Input.pathFor(12).toString());
    }
}
