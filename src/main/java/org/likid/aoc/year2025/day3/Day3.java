package org.likid.aoc.year2025.day3;

import org.likid.aoc.util.AbstractDay;

import java.util.Comparator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.IntStream;

public class Day3 extends AbstractDay<Long, Long> {


    public Day3(List<String> data) {
        super(data);
    }

    @Override
    public Long ex1() {
        return data.stream()
                .mapToLong(s -> IntStream.range(0, s.length() - 1)
                        .map(i -> IntStream.range(i + 1, s.length())
                                .map(j -> (s.charAt(i) - '0') * 10 + (s.charAt(j) - '0'))
                                .max().orElse(Integer.MIN_VALUE))
                        .max().orElse(0))
                .sum();
    }

    @Override
    public Long ex2() {
        final int k = 12;
        return data.stream()
                .mapToLong(s -> {
                    AtomicInteger pos = new AtomicInteger(0);
                    return IntStream.range(0, k)
                            .mapToLong(i -> {
                                int remaining = k - i;
                                int windowEnd = s.length() - remaining;
                                int bestIdx = IntStream.range(pos.get(), windowEnd + 1)
                                        .boxed()
                                        .max(Comparator.comparingInt(s::charAt))
                                        .orElse(pos.get());
                                int bestDigit = s.charAt(bestIdx) - '0';
                                pos.set(bestIdx + 1);
                                return bestDigit;
                            })
                            .reduce(0L, (acc, d) -> acc * 10 + d);})
                .sum();
    }
}
