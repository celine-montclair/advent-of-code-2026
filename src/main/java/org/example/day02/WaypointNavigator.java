package org.example.day02;
import java.util.Objects;
public final class WaypointNavigator {

    private static final String COLOR_CYCLE = "roygbv";
    private static final int CYCLE_LENGTH = COLOR_CYCLE.length();
    private WaypointNavigator() {}
    public static long calculateDistance(String program) {
        Objects.requireNonNull(program, "program must not be null");
        int currentColor = 0;
        long totalDistance = 0L;
        for (int index = 0; index < program.length(); index++) {
            int targetColor = colorIndex(
                    program.charAt(index), index
            );
            totalDistance += forwardDistance(
                    currentColor, targetColor
            );
            currentColor = targetColor;
        }

        return totalDistance;
    }
    public static long calculateGreedyDistance(String program) {
        Objects.requireNonNull(program, "program must not be null");

        int[] frequencies = new int[CYCLE_LENGTH];
        for (int index = 0; index < program.length(); index++) {
            int color = colorIndex(
                    program.charAt(index), index
            );
            frequencies[color]++;
        }
        int currentColor = 0;
        long totalDistance = 0L;
        for (int offset = 0; offset < CYCLE_LENGTH; offset++) {
            int targetColor = Math.floorMod(
                    -offset, CYCLE_LENGTH
            );
            int count = frequencies[targetColor];
            if (count == 0) {
                continue;
            }
            totalDistance += forwardDistance(
                    currentColor, targetColor
            );
            totalDistance += (count - 1L) * CYCLE_LENGTH;
            currentColor = targetColor;
        }

        return totalDistance;
    }
    private static int forwardDistance(
            int currentColor,
            int targetColor
    ) {
        return Math.floorMod(
                targetColor - currentColor - 1,
                CYCLE_LENGTH
        ) + 1;
    }
    private static int colorIndex(char instruction, int index) {
        int color = COLOR_CYCLE.indexOf(instruction);

        if (color < 0) {
            throw new IllegalArgumentException(
                    "Invalid waypoint '" + instruction
                            + "' at index " + index
            );
        }
        return color;
    }
}
