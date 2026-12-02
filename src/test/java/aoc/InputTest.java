package aoc;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

class InputTest {
    @Test
    void linesSplitsAndDropsATrailingNewline() {
        assertEquals(List.of("a", "b"), Input.lines("a\nb\n"));
    }

    @Test
    void intsParsesOneNumberPerLine() {
        assertEquals(List.of(1, 2, -3), Input.ints("1\n2\n-3\n"));
    }

    @Test
    void gridReadsCharacters() {
        char[][] grid = Input.grid("ab\ncd\n");
        assertEquals(2, grid.length);
        assertArrayEquals(new char[] {'a', 'b'}, grid[0]);
        assertArrayEquals(new char[] {'c', 'd'}, grid[1]);
    }

    @Test
    void pathForPadsTheDayNumber() {
        assertEquals("inputs/day01.txt", Input.pathFor(1).toString());
        assertEquals("inputs/day12.txt", Input.pathFor(12).toString());
    }
}
