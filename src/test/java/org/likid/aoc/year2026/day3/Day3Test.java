package org.likid.aoc.year2026.day3;

import org.likid.aoc.util.DayTest;

public class Day3Test implements DayTest<Day3, Long, Long> {

    @Override
    public Long ex1ExampleExpectedResult() {
        return 30L;
    }

    @Override
    public Long ex1InputExpectedResult() {
        return 405L;
    }

    @Override
    public Long ex2ExampleExpectedResult() {
        return 50L;
    }

    @Override
    public Long ex2InputExpectedResult() {
        return 2433L;
    }

    @Override
    public Class<Day3> getDayClass() {
        return Day3.class;
    }
}
