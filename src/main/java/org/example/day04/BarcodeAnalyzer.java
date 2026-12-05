package org.example.day04;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
public final class BarcodeAnalyzer {

    private static final String COLORS = "roygbv";
    private static final char UNKNOWN = '?';
    private static final char UNASSIGNED = '\0';
    private BarcodeAnalyzer() {}
    public static long totalMinimumInstructions(
            List<String> barcodes
    ) {
        Objects.requireNonNull(
                barcodes, "barcodes must not be null"
        );
        long total = 0L;
        for (String barcode : barcodes) {
            total = Math.addExact(
                    total,
                    minimumInstructions(barcode)
            );
        }
        return total;
    }
    public static int minimumInstructions(String barcode) {
        validateBarcode(barcode);
        int length = barcode.length();
        char[] pattern = new char[length];
        for (int period = 1; period < length; period++) {
            Arrays.fill(pattern, 0, period, UNASSIGNED);
            if (isCompatible(barcode, period, pattern)) {
                return period;
            }
        }
        return length;
    }
    private static boolean isCompatible(
            String barcode,
            int period,
            char[] pattern
    ) {
        for (int index = 0; index < barcode.length(); index++) {
            char color = barcode.charAt(index);
            if (color == UNKNOWN) {
                continue;
            }
            int slot = index % period;
            if (pattern[slot] != UNASSIGNED
                    && pattern[slot] != color) {
                return false;
            }
            pattern[slot] = color;
        }
        return true;
    }

    public static int minimumInstructionsForDocument(
            List<String> lines
    ) {
        Objects.requireNonNull(
                lines, "lines must not be null"
        );

        StringBuilder barcode = new StringBuilder();

        for (String line : lines) {
            barcode.append(
                    Objects.requireNonNull(
                            line, "line must not be null"
                    )
            );
        }

        return minimumInstructions(barcode.toString());
    }

    private static void validateBarcode(String barcode) {
        Objects.requireNonNull(
                barcode, "barcode must not be null"
        );
        if (barcode.isEmpty()) {
            throw new IllegalArgumentException(
                    "Barcode must not be empty."
            );
        }
        for (int index = 0; index < barcode.length(); index++) {
            char color = barcode.charAt(index);

            if (color != UNKNOWN && COLORS.indexOf(color) < 0) {
                throw new IllegalArgumentException(
                        "Invalid color '" + color
                                + "' at index " + index
                );
            }
        }
    }
}
