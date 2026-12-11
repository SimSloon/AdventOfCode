package org.likid.aoc.year2026.day2;

import org.likid.aoc.util.DayTest;

public class Day2Test implements DayTest<Day2, Long, Long> {

    @Override
    public Long ex1ExampleExpectedResult() {
        return 16L;
    }

    @Override
    public Long ex1InputExpectedResult() {
        return 3958L;
    }

    @Override
    public Long ex2ExampleExpectedResult() {
        return 25L;
    }

    @Override
    public Long ex2InputExpectedResult() {
        return 6511L;
    }

    @Override
    public Class<Day2> getDayClass() {
        return Day2.class;
    }
}
