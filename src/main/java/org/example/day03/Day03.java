package org.example.day03;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
public final class Day03 {
    private Day03() {}
    public static void main(String[] args) throws IOException {
        run(Path.of("src/main/resources/day03/input.txt"));
    }
    public static void run(Path inputPath) throws IOException {
        var map = Files.readAllLines(inputPath);
        System.out.printf(
                "Day 03 | Part 1: %d%n",
                ForestAnalyzer.countSquares(map)
        );
        System.out.printf(
                "Day 03 | Part 2: %d%n",
                ForestAnalyzer.countAllSquares(map)
        );
    }
}
