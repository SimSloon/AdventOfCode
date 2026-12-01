package org.likid.aoc.util;

import java.util.List;
import org.likid.aoc.util.AbstractDay;

public class DayTemplate extends AbstractDay<Long, Long>{

    public DayTemplate(List<String> data) {
        super(data);
    }

    @Override
    public Long ex1() {
        return 0L;
    }

    @Override
    public Long ex2() {
        return 0L;
    }
}
