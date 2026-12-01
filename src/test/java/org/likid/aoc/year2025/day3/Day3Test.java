package org.likid.aoc.year2025.day3;

import org.likid.aoc.util.DayTest;

class Day3Test implements DayTest<Day3, Long, Long> {

    @Override
    public Long ex1ExampleExpectedResult() {
        return 357L;
    }

    @Override
    public Long ex1InputExpectedResult() {
        return 17100L;
    }

    @Override
    public Long ex2ExampleExpectedResult() {
        return 3121910778619L;
    }

    @Override
    public Long ex2InputExpectedResult() {
        return 170418192256861L;
    }

    @Override
    public Class<Day3> getDayClass() {
        return Day3.class;
    }
}
