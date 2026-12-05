package org.example.day04;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class Day04 {
    private Day04() {}
    public static void main(String[] args) throws IOException {
        run(Path.of("src/main/resources/day04/input.txt"));
    }
    public static void run(Path inputPath) throws IOException {
        var lines = Files.readAllLines(inputPath);
        long partOne =
                BarcodeAnalyzer.totalMinimumInstructions(lines);
        int partTwo =
                BarcodeAnalyzer.minimumInstructionsForDocument(lines);

        System.out.printf("Day 04 | Part 1: %d%n", partOne);
        System.out.printf("Day 04 | Part 2: %d%n", partTwo);
    }
}
