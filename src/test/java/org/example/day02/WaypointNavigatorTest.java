package org.example.day02;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class WaypointNavigatorTest {
    @ParameterizedTest(name = "Program {0} travels {1} units")
    @CsvSource({
            "r, 6",
            "b, 4",
            "or, 6",
            "yy, 8",
            "oob, 10",
            "vgo, 13"
    })
    void shouldCalculateDistance(
            String program,
            long expectedDistance
    ) {
        assertEquals(
                expectedDistance,
                WaypointNavigator.calculateDistance(program)
        );
    }
    @Test
    void shouldReturnZeroForEmptyProgram() {
        assertEquals(
                0L,
                WaypointNavigator.calculateDistance("")
        );
    }
    @Test
    void shouldRejectInvalidWaypoint() {
        assertThrows(
                IllegalArgumentException.class,
                () -> WaypointNavigator.calculateDistance("ox")
        );
    }
    @Test
    void shouldRejectNullProgram() {
        assertThrows(
                NullPointerException.class,
                () -> WaypointNavigator.calculateDistance(null)
        );
    }
    @ParameterizedTest(name = "Greedy program {0} travels {1} units")
    @CsvSource({
            "brrb, 22",
            "gyog, 19",
            "yobyr, 25",
            "rrrr, 24",
            "vvv, 17",
            "o, 1"
    })
    void shouldCalculateGreedyDistance(
            String program,
            long expectedDistance
    ) {
        assertEquals(
                expectedDistance,
                WaypointNavigator.calculateGreedyDistance(program)
        );
    }
    @Test
    void shouldReturnZeroForEmptyGreedyProgram() {
        assertEquals(
                0L,
                WaypointNavigator.calculateGreedyDistance("")
        );
    }
    @Test
    void shouldRejectInvalidGreedyWaypoint() {
        assertThrows(
                IllegalArgumentException.class,
                () -> WaypointNavigator.calculateGreedyDistance("rx")
        );
    }
    @Test
    void shouldRejectNullGreedyProgram() {
        assertThrows(
                NullPointerException.class,
                () -> WaypointNavigator.calculateGreedyDistance(null)
        );
    }
}
