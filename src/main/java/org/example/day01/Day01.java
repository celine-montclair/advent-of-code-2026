package org.example.day01;

import org.example.shared.InputReader;
import java.io.IOException;
import java.nio.file.Path;

public final class Day01 {
    private Day01() {}
    public static void run(Path inputPath) throws IOException {
        var ids = InputReader.readIntegers(inputPath);
        var result = InventoryAnalyzer.analyze(ids);
        System.out.printf(
                "Day 01 | Part 1: %d%n",
                result.mostFrequentProduct()
        );
        System.out.printf(
                "Day 01 | Part 2: %d%n",
                result.leastFrequentProduct()
        );
    }
}
