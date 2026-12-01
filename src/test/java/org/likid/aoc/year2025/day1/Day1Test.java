package org.likid.aoc.year2025.day1;

import org.likid.aoc.util.DayTest;

class Day1Test implements DayTest<Day1, Long, Long> {

    @Override
    public Long ex1ExampleExpectedResult() {
        return 3L;
    }

    @Override
    public Long ex1InputExpectedResult() {
        return 1043L;
    }

    @Override
    public Long ex2ExampleExpectedResult() {
        return 6L;
    }

    @Override
    public Long ex2InputExpectedResult() {
        return 5963L;
    }

    @Override
    public Class<Day1> getDayClass() {
        return Day1.class;
    }
}
