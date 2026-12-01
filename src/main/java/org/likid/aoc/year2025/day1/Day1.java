package org.likid.aoc.year2025.day1;

import org.apache.commons.lang3.tuple.Pair;
import org.likid.aoc.util.AbstractDay;

import java.util.List;

public class Day1 extends AbstractDay<Long, Long> {

    private Dial dial;

    public Day1(List<String> data) {
        super(data);
        List<Pair<Direction, Long>> instructions = data.stream()
                .map(l -> Pair.of(Direction.valueOf(l.substring(0, 1)), Long.valueOf(l.substring(1))))
                .toList();

        dial = instructions.stream().reduce(new Dial(), (dial, instruction) -> {
            dial.next2(instruction.getLeft(), instruction.getRight());
            return dial;
        }, (d1, d2) -> d1);
    }


    @Override
    public Long ex1() {
        return dial.zerosCount;
    }

    @Override
    public Long ex2() {
        return dial.zerosCountPart2;
    }

    private enum Direction {
        L,
        R
    }

    private class Dial {
        private long position;
        private long zerosCount;
        private long zerosCountPart2;

        public Dial() {
            this.position = 50;
        }

        public void next(Direction direction, long value) {
            long before = position;
            switch (direction) {
                case L -> position = (position - value + 100) % 100;
                case R -> position = (position + value) % 100;
            }
            if (position == 0) {
                zerosCount++;
                zerosCountPart2++;
            }
            if ((position - before < 0 || position + before > 99) && direction == Direction.R) {
                zerosCountPart2++;
            } else if ((position - before < 0 || position + before > 99) && direction == Direction.L) {
                zerosCountPart2++;
            }
        }

        public void next2(Direction direction, long value) {
            long before = position;
            long after;
            long timesPassed = 0;

            if (direction == Direction.R) {
                long sum = before + value;
                after = sum % 100;
                // nombre de fois qu'on passe par 0 en se déplaçant vers la droite
                timesPassed = sum / 100;
            } else { // L
                long diff = before - value;
                after = ((diff % 100) + 100) % 100;
                // nombre de fois qu'on passe par 0 en se déplaçant vers la gauche
                long r = (before == 0) ? 100 : before; // premier pas positif où on atteint 0
                if (value >= r) {
                    timesPassed = ((value - r) / 100) + 1;
                }
            }

            // final position = 0 ?
            if (after == 0) {
                zerosCount++;
            }
            // ajouter le nombre de passages (inclut la position finale si elle est 0)
            zerosCountPart2 += timesPassed;

            position = after;
        }
    }
}
