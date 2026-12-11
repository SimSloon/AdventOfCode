package org.likid.aoc.year2026.day2;

import java.util.List;

import org.likid.aoc.util.AbstractDay;

public class Day2 extends AbstractDay<Long, Long>{

    private static final String WAYPOINT_PATTERN = "roygbv";
    private static final int[][] DISTANCES = {
        {6, 1, 2, 3, 4, 5},
        {5, 6, 1, 2, 3, 4},
        {4, 5, 6, 1, 2, 3},
        {3, 4, 5, 6, 1, 2},
        {2, 3, 4, 5, 6, 1},
        {1, 2, 3, 4, 5, 6}
    };
    private final String program;

    public Day2(List<String> data) {
        super(data);
        this.program = data.getFirst();
    }

    @Override
    public Long ex1() {
        long totalDistance = 0L;
        int position = 0;

        for (char instruction : program.toCharArray()) {
            int instructionIndex = WAYPOINT_PATTERN.indexOf(instruction);
            int distance = DISTANCES[position][instructionIndex];
            totalDistance += distance;
            position = getIndex(position, distance);
        }

        return totalDistance;
    }

    private static int getIndex(int position, int distance) {
        return (position + distance) % WAYPOINT_PATTERN.length();
    }

    @Override
    public Long ex2() {
        int[] remaining = new int[WAYPOINT_PATTERN.length()];
        for (char instruction : program.toCharArray()) {
            remaining[WAYPOINT_PATTERN.indexOf(instruction)]++;
        }

        int position = 0;
        long totalDistance = 0L;

        for (int instructionCount = program.length(); instructionCount > 0; instructionCount--) {
            char instruction = 0;
            int greatestDistance = -1;

            for (int i = 0; i < WAYPOINT_PATTERN.length(); i++) {
                if (remaining[i] == 0) {
                    continue;
                }

                char candidate = WAYPOINT_PATTERN.charAt(i);
                int distance = DISTANCES[position][i];
                if (distance > greatestDistance) {
                    greatestDistance = distance;
                    instruction = candidate;
                }
            }

            remaining[WAYPOINT_PATTERN.indexOf(instruction)]--;
            totalDistance += greatestDistance;
            position = getIndex(position, greatestDistance);
        }

        return totalDistance;
    }
}
