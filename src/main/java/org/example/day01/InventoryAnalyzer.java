package org.example.day01;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public final class InventoryAnalyzer {
    private static final int REQUIRED_IDS = 3;
    private InventoryAnalyzer() {}
    public record Result(
            long mostFrequentProduct,
            long leastFrequentProduct
    ) {}
    public static Result analyze(List<Integer> ids) {
        var ranking = rankByFrequency(ids);
        return new Result(
                multiplySelection(
                        ranking,
                        ranking.size() - REQUIRED_IDS
                ),
                multiplySelection(ranking, 0)
        );
    }
    public static long multiplyMostFrequentIds(
            List<Integer> ids
    ) {
        var ranking = rankByFrequency(ids);
        return multiplySelection(
                ranking,
                ranking.size() - REQUIRED_IDS
        );
    }
    public static long multiplyLeastFrequentIds(
            List<Integer> ids
    ) {
        return multiplySelection(rankByFrequency(ids), 0);
    }
    private static List<Map.Entry<Integer, Integer>>
    rankByFrequency(List<Integer> ids) {
        Objects.requireNonNull(ids, "ids must not be null");
        Map<Integer, Integer> frequencies = new HashMap<>();
        for (Integer id : ids) {
            Objects.requireNonNull(id, "id must not be null");
            frequencies.merge(id, 1, Integer::sum);
        }
        if (frequencies.size() < REQUIRED_IDS) {
            throw new IllegalArgumentException(
                    "At least three distinct IDs are required."
            );
        }
        var ranking = new ArrayList<>(frequencies.entrySet());

        ranking.sort(
                Map.Entry.<Integer, Integer>comparingByValue()
                        .thenComparing(Map.Entry.comparingByKey())
        );

        return ranking;
    }
    private static long multiplySelection(
            List<Map.Entry<Integer, Integer>> ranking,
            int start
    ) {
        int end = start + REQUIRED_IDS;
        boolean lowerBoundaryTie = start > 0
                && ranking.get(start - 1).getValue()
                .equals(ranking.get(start).getValue());
        boolean upperBoundaryTie = end < ranking.size()
                && ranking.get(end - 1).getValue()
                .equals(ranking.get(end).getValue());
        if (lowerBoundaryTie || upperBoundaryTie) {
            throw new IllegalArgumentException(
                    "Ambiguous selection: tie at selection boundary."
            );
        }
        long product = 1L;
        for (int index = start; index < end; index++) {
            product = Math.multiplyExact(
                    product,
                    ranking.get(index).getKey()
            );
        }
        return product;
    }
}
