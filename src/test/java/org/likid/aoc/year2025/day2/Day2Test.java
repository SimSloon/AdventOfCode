package org.likid.aoc.year2025.day2;

import org.likid.aoc.util.DayTest;

class Day2Test implements DayTest<Day2, Long, Long> {

    @Override
    public Long ex1ExampleExpectedResult() {
        return 1227775554L;
    }

    @Override
    public Long ex1InputExpectedResult() {
        return 18700015741L;
    }

    @Override
    public Long ex2ExampleExpectedResult() {
        return 4174379265L;
    }

    @Override
    public Long ex2InputExpectedResult() {
        return 20077272987L;
    }

    @Override
    public Class<Day2> getDayClass() {
        return Day2.class;
    }
}
