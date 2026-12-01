package org.likid.aoc.year2026.day1;

import org.likid.aoc.util.DayTest;

public class Day1Test implements DayTest<Day1, Long, Long> {

    @Override
    public Long ex1ExampleExpectedResult() {
        return 186276L;
    }

    @Override
    public Long ex1InputExpectedResult() {
        return 281965740L;
    }

    @Override
    public Long ex2ExampleExpectedResult() {
        return 193050L;
    }

    @Override
    public Long ex2InputExpectedResult() {
        return 143638748L;
    }

    @Override
    public Class<Day1> getDayClass() {
        return Day1.class;
    }
}
