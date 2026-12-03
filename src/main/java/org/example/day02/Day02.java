package org.example.day02;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class Day02 {
    private Day02() {}
    public static void main(String[] args) throws IOException {
        run(Path.of("src/main/resources/day02/input.txt"));
    }
    public static void run(Path inputPath) throws IOException {
        String program = Files.readString(inputPath).strip();

        System.out.printf(
                "Day 02 | Part 1: %d%n",
                WaypointNavigator.calculateDistance(program)
        );

        System.out.printf(
                "Day 02 | Part 2: %d%n",
                WaypointNavigator.calculateGreedyDistance(program)
        );
    }
}
