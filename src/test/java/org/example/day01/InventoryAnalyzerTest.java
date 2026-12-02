package org.example.day01;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class InventoryAnalyzerTest {
    private static final List<Integer> SAMPLE_IDS = List.of(
            1,
            2, 2,
            3, 3, 3,
            4, 4, 4, 4,
            5, 5, 5, 5, 5,
            6, 6, 6, 6, 6, 6
    );
    @Test
    void shouldMultiplyThreeMostFrequentIds() {
        var ids = List.of(
                9, 9, 9,
                4, 4,
                7, 7, 7, 7,
                99
        );
        long result =
                InventoryAnalyzer.multiplyMostFrequentIds(ids);

        assertEquals(252L, result);
    }
    @Test
    void shouldAllowTiesWithinSelectedIds() {
        var ids = List.of(2, 2, 3, 3, 4, 4, 5);

        assertEquals(
                24L,
                InventoryAnalyzer.multiplyMostFrequentIds(ids)
        );
    }
    @Test
    void shouldRejectInsufficientDistinctIds() {
        assertThrows(
                IllegalArgumentException.class,
                () -> InventoryAnalyzer.multiplyMostFrequentIds(
                        List.of(1, 1, 2)
                )
        );
    }
    @Test
    void shouldRejectAmbiguousThirdPlace() {
        assertThrows(
                IllegalArgumentException.class,
                () -> InventoryAnalyzer.multiplyMostFrequentIds(
                        List.of(1, 1, 2, 2, 3, 4)
                )
        );
    }
    @Test
    void shouldMultiplyThreeLeastFrequentIds() {
        assertEquals(
                6L,
                InventoryAnalyzer.multiplyLeastFrequentIds(
                        SAMPLE_IDS
                )
        );
    }
    @Test
    void shouldRejectAmbiguousLeastFrequentSelection() {
        assertThrows(
                IllegalArgumentException.class,
                () -> InventoryAnalyzer.multiplyLeastFrequentIds(
                        List.of(1, 2, 3, 3, 4, 4)
                )
        );
    }
    @Test
    void shouldCalculateBothParts() {
        var result = InventoryAnalyzer.analyze(SAMPLE_IDS);
        assertEquals(
                120L,
                result.mostFrequentProduct()
        );
        assertEquals(
                6L,
                result.leastFrequentProduct()
        );
    }
}
