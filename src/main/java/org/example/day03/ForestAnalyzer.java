package org.example.day03;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
public final class ForestAnalyzer {

    private static final char TREE = '#';
    private static final char GROUND = '.';
    private ForestAnalyzer() {}

    public static long countSquares(List<String> map) {
        Objects.requireNonNull(map, "map must not be null");

        if (map.isEmpty()) {
            return 0L;
        }
        String[] rows = map.toArray(String[]::new);
        int width = validateGrid(rows);
        int[] treeColumns = new int[width];
        long squares = 0L;
        for (int row = 0; row < rows.length - 1; row++) {
            int treeCount = 0;
            for (int col = 0; col < width; col++) {
                if (rows[row].charAt(col) == TREE) {
                    treeColumns[treeCount++] = col;
                }
            }
            for (int left = 0; left < treeCount; left++) {
                int leftCol = treeColumns[left];
                for (int right = left + 1; right < treeCount; right++) {
                    int rightCol = treeColumns[right];
                    int side = rightCol - leftCol;
                    if (side >= rows.length - row) {
                        break;
                    }
                    String bottom = rows[row + side];
                    if (bottom.charAt(leftCol) == TREE
                            && bottom.charAt(rightCol) == TREE) {
                        squares++;
                    }
                }
            }
        }
        return squares;
    }
    public static long countAllSquares(List<String> map) {
        Objects.requireNonNull(map, "map must not be null");
        if (map.isEmpty()) {
            return 0L;
        }
        String[] rows = map.toArray(String[]::new);
        int width = validateGrid(rows);
        List<Point> trees = new ArrayList<>();
        for (int row = 0; row < rows.length; row++) {
            for (int col = 0; col < width; col++) {
                if (rows[row].charAt(col) == TREE) {
                    trees.add(new Point(row, col));
                }
            }
        }
        long squares = 0L;
        for (int i = 0; i < trees.size(); i++) {
            Point a = trees.get(i);
            for (int j = i + 1; j < trees.size(); j++) {
                Point b = trees.get(j);
                int dr = b.row() - a.row();
                int dc = b.col() - a.col();
                if (dc <= 0) {
                    continue;
                }
                if (hasTree(
                        rows, width,
                        a.row() + (long) dc,
                        a.col() - dr
                ) && hasTree(
                        rows, width,
                        b.row() + (long) dc,
                        b.col() - dr
                )) {
                    squares++;
                }
            }
        }
        return squares;
    }
    private static boolean hasTree(
            String[] rows,
            int width,
            long row,
            int col
    ) {
        return row >= 0
                && row < rows.length
                && col >= 0
                && col < width
                && rows[(int) row].charAt(col) == TREE;
    }
    private record Point(int row, int col) {}
    private static int validateGrid(String[] rows) {
        int width = Objects.requireNonNull(
                rows[0], "row must not be null"
        ).length();
        if (width == 0) {
            throw new IllegalArgumentException(
                    "Grid must have at least one column."
            );
        }
        for (int row = 0; row < rows.length; row++) {
            String line = Objects.requireNonNull(
                    rows[row], "row must not be null"
            );
            if (line.length() != width) {
                throw new IllegalArgumentException(
                        "Inconsistent width at row " + row
                );
            }
            for (int col = 0; col < width; col++) {
                char cell = line.charAt(col);
                if (cell != TREE && cell != GROUND) {
                    throw new IllegalArgumentException(
                            "Invalid cell at row " + row
                                    + ", column " + col
                    );
                }
            }
        }
        return width;
    }
}
