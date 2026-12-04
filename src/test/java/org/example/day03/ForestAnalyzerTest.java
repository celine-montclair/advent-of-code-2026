
package org.example.day03;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ForestAnalyzerTest {

    // Part One: Axis-aligned squares

    @Test
    void shouldCountSingleSquare() {
        var map = List.of(
                "#..#",
                "....",
                "....",
                "#..#"
        );

        assertEquals(1L, ForestAnalyzer.countSquares(map));
    }

    @Test
    void shouldNotCountRectangleAsSquare() {
        var map = List.of(
                "#..#",
                "....",
                "#..#"
        );

        assertEquals(0L, ForestAnalyzer.countSquares(map));
    }

    @Test
    void shouldNotCountIncompleteSquare() {
        var map = List.of(
                "##",
                "#."
        );

        assertEquals(0L, ForestAnalyzer.countSquares(map));
    }

    @Test
    void shouldCountOverlappingSquares() {
        var map = List.of(
                "###",
                "###",
                "###"
        );

        assertEquals(5L, ForestAnalyzer.countSquares(map));
    }

    @Test
    void shouldCountSquaresOfDifferentSizes() {
        var map = List.of(
                "####",
                "####",
                "####",
                "####"
        );

        assertEquals(14L, ForestAnalyzer.countSquares(map));
    }

    @Test
    void shouldSupportRectangularGrid() {
        var map = List.of(
                "####",
                "####"
        );

        assertEquals(3L, ForestAnalyzer.countSquares(map));
    }

    @Test
    void shouldReturnZeroForEmptyMap() {
        assertEquals(
                0L,
                ForestAnalyzer.countSquares(List.of())
        );
    }

    @Test
    void shouldReturnZeroWithoutTrees() {
        assertEquals(
                0L,
                ForestAnalyzer.countSquares(
                        List.of("..", "..")
                )
        );
    }

    @Test
    void shouldReturnZeroForSingleRow() {
        assertEquals(
                0L,
                ForestAnalyzer.countSquares(List.of("####"))
        );
    }

    @Test
    void shouldRejectInconsistentRowWidths() {
        assertThrows(
                IllegalArgumentException.class,
                () -> ForestAnalyzer.countSquares(
                        List.of("##", "#")
                )
        );
    }

    @Test
    void shouldRejectInvalidCharacters() {
        assertThrows(
                IllegalArgumentException.class,
                () -> ForestAnalyzer.countSquares(
                        List.of("#x")
                )
        );
    }

    @Test
    void shouldRejectZeroWidthGrid() {
        assertThrows(
                IllegalArgumentException.class,
                () -> ForestAnalyzer.countSquares(
                        List.of("")
                )
        );
    }

    // Part Two: Squares at arbitrary rotations

    @Test
    void shouldCountAxisAlignedSquare() {
        var map = List.of(
                "#.#",
                "...",
                "#.#"
        );

        assertEquals(1L, ForestAnalyzer.countAllSquares(map));
    }

    @Test
    void shouldCountRotatedDiamond() {
        var map = List.of(
                ".#.",
                "#.#",
                ".#."
        );

        assertEquals(1L, ForestAnalyzer.countAllSquares(map));
        assertEquals(0L, ForestAnalyzer.countSquares(map));
    }

    @Test
    void shouldCountNonDiagonalRotation() {
        var map = List.of(
                ".#..",
                "...#",
                "#...",
                "..#."
        );

        assertEquals(1L, ForestAnalyzer.countAllSquares(map));
    }

    @Test
    void shouldCountAlignedAndRotatedSquares() {
        var map = List.of(
                "####",
                "####",
                "####",
                "####"
        );

        assertEquals(20L, ForestAnalyzer.countAllSquares(map));
        assertEquals(14L, ForestAnalyzer.countSquares(map));
    }

    @Test
    void shouldCountAllSquaresInRectangularGrid() {
        var map = List.of(
                "####",
                "####",
                "####"
        );

        assertEquals(10L, ForestAnalyzer.countAllSquares(map));
    }

    @Test
    void shouldNotCountNonSquareRectangle() {
        var map = List.of(
                "#.#",
                "#.#"
        );

        assertEquals(0L, ForestAnalyzer.countAllSquares(map));
    }

    @Test
    void shouldReturnZeroForEmptyRotatedGrid() {
        assertEquals(
                0L,
                ForestAnalyzer.countAllSquares(List.of())
        );
    }

    @Test
    void shouldRejectInconsistentRotatedGrid() {
        assertThrows(
                IllegalArgumentException.class,
                () -> ForestAnalyzer.countAllSquares(
                        List.of("##", "#")
                )
        );
    }

    @Test
    void shouldRejectInvalidRotatedGridCharacters() {
        assertThrows(
                IllegalArgumentException.class,
                () -> ForestAnalyzer.countAllSquares(
                        List.of("#x")
                )
        );
    }

    @Test
    void shouldRejectNullRotatedGrid() {
        assertThrows(
                NullPointerException.class,
                () -> ForestAnalyzer.countAllSquares(null)
        );
    }
}
