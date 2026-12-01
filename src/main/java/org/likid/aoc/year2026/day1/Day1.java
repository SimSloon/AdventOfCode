package org.likid.aoc.year2026.day1;

import org.likid.aoc.util.AbstractDay;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Day1 extends AbstractDay<Long, Long> {

    Map<Long, Long> idCounts;

    public Day1(List<String> data) {
        super(data);

        idCounts = data.stream()
                .map(Long::parseLong)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
    }

    @Override
    public Long ex1() {
        return productOfTopThreeIds(true);
    }

    @Override
    public Long ex2() {
        return productOfTopThreeIds(false);
    }

    private Long productOfTopThreeIds(boolean mostFrequentFirst) {
        return idCounts.entrySet().stream()
                .sorted(frequencyComparator(mostFrequentFirst))
                .limit(3)
                .mapToLong(Map.Entry::getKey)
                .reduce(1L, Math::multiplyExact);
    }

    private Comparator<Map.Entry<Long, Long>> frequencyComparator(boolean mostFrequentFirst) {
        return Comparator
                .comparing(Map.Entry<Long, Long>::getValue, mostFrequentFirst ? Comparator.reverseOrder() : Comparator.naturalOrder())
                .thenComparing(Map.Entry::getKey);
    }
}
