
package org.example.day04;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class BarcodeDocumentTest {

    @Test
    void shouldDetectPatternAcrossLines() {
        var lines = List.of("rg", "br", "gb");

        assertEquals(
                3,
                BarcodeAnalyzer.minimumInstructionsForDocument(lines)
        );
    }

    @Test
    void shouldTreatDocumentAsSingleBarcode() {
        var lines = List.of("rr", "gg");

        assertEquals(
                4,
                BarcodeAnalyzer.minimumInstructionsForDocument(lines)
        );

        assertEquals(
                2L,
                BarcodeAnalyzer.totalMinimumInstructions(lines)
        );
    }

    @Test
    void shouldResolveUnknownColorsAcrossLines() {
        var lines = List.of("r?", "?g");

        assertEquals(
                2,
                BarcodeAnalyzer.minimumInstructionsForDocument(lines)
        );
    }

    @Test
    void shouldDetectConflictsAcrossLines() {
        var lines = List.of("r?", "g");

        assertEquals(
                3,
                BarcodeAnalyzer.minimumInstructionsForDocument(lines)
        );
    }

    @Test
    void shouldSupportIncompletePatternRepetition() {
        var lines = List.of("rg", "r");

        assertEquals(
                2,
                BarcodeAnalyzer.minimumInstructionsForDocument(lines)
        );
    }

    @Test
    void shouldIgnoreEmptyLines() {
        var lines = List.of("", "g?", "", "g");

        assertEquals(
                1,
                BarcodeAnalyzer.minimumInstructionsForDocument(lines)
        );
    }

    @Test
    void shouldSupportFullyUnknownDocument() {
        var lines = List.of("??", "?");

        assertEquals(
                1,
                BarcodeAnalyzer.minimumInstructionsForDocument(lines)
        );
    }

    @Test
    void shouldSupportSingleLineDocument() {
        assertEquals(
                3,
                BarcodeAnalyzer.minimumInstructionsForDocument(
                        List.of("r?g")
                )
        );
    }

    @Test
    void shouldRejectEmptyDocument() {
        assertThrows(
                IllegalArgumentException.class,
                () -> BarcodeAnalyzer
                        .minimumInstructionsForDocument(List.of())
        );
    }

    @Test
    void shouldRejectDocumentContainingOnlyEmptyLines() {
        assertThrows(
                IllegalArgumentException.class,
                () -> BarcodeAnalyzer
                        .minimumInstructionsForDocument(
                                List.of("", "")
                        )
        );
    }

    @Test
    void shouldRejectInvalidColorAcrossLines() {
        assertThrows(
                IllegalArgumentException.class,
                () -> BarcodeAnalyzer
                        .minimumInstructionsForDocument(
                                List.of("rg", "?x")
                        )
        );
    }

    @Test
    void shouldRejectNullDocument() {
        assertThrows(
                NullPointerException.class,
                () -> BarcodeAnalyzer
                        .minimumInstructionsForDocument(null)
        );
    }

    @Test
    void shouldRejectNullLine() {
        assertThrows(
                NullPointerException.class,
                () -> BarcodeAnalyzer
                        .minimumInstructionsForDocument(
                                Arrays.asList("rg", null)
                        )
        );
    }
}
