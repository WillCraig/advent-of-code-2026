package aoc;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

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

    /** Lines are parsed as decimal integers in order, and negative values are allowed. */
    @Test
    void intsParsesOneNumberPerLine() {
        assertEquals(List.of(1, 2, -3), Input.ints("1\n2\n-3\n"));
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
