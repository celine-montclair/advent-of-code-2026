
package org.example.day04;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class BarcodeAnalyzerTest {

    @ParameterizedTest(
            name = "Barcode {0} requires {1} instructions"
    )
    @CsvSource({
            "r, 1",
            "????, 1",
            "vvvv, 1",
            "ryryr, 2",
            "g?g?g, 1",
            "r?b, 3",
            "roygbv, 6",
            "r??g, 2",
            "?o?o?, 1",
            "r?g?r, 3"
    })
    void shouldFindMinimumInstructions(
            String barcode,
            int expected
    ) {
        assertEquals(
                expected,
                BarcodeAnalyzer.minimumInstructions(barcode)
        );
    }

    @Test
    void shouldCalculateTotalMinimumInstructions() {
        var barcodes = List.of(
                "ryryr",
                "r?b",
                "????"
        );

        assertEquals(
                6L,
                BarcodeAnalyzer.totalMinimumInstructions(barcodes)
        );
    }

    @Test
    void shouldReturnZeroForEmptyBarcodeList() {
        assertEquals(
                0L,
                BarcodeAnalyzer.totalMinimumInstructions(List.of())
        );
    }

    @Test
    void shouldRejectInvalidColor() {
        assertThrows(
                IllegalArgumentException.class,
                () -> BarcodeAnalyzer.minimumInstructions("rgx")
        );
    }

    @Test
    void shouldRejectEmptyBarcode() {
        assertThrows(
                IllegalArgumentException.class,
                () -> BarcodeAnalyzer.minimumInstructions("")
        );
    }

    @Test
    void shouldRejectNullBarcode() {
        assertThrows(
                NullPointerException.class,
                () -> BarcodeAnalyzer.minimumInstructions(null)
        );
    }

    @Test
    void shouldRejectNullBarcodeList() {
        assertThrows(
                NullPointerException.class,
                () -> BarcodeAnalyzer.totalMinimumInstructions(null)
        );
    }
}
