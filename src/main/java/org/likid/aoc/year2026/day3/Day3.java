package org.likid.aoc.year2026.day3;

import java.util.List;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import org.likid.aoc.util.AbstractDay;

public class Day3 extends AbstractDay<Long, Long>{

    private final Forest forest;

    public Day3(List<String> data) {
        super(data);
        forest = new Forest(data);
    }

    @Override
    public Long ex1() {
        return forest.countAlignedSquares();
    }

    @Override
    public Long ex2() {
        return forest.countRotatedSquares();
    }

    private static class Forest {
        private final List<Point> trees = new ArrayList<>();
        private final Set<Point> treePositions = new HashSet<>();
        private final int height;
        private final List<String> map;

        private Forest(List<String> map) {
            this.map = map;
            height = map.size();

            for (int row = 0; row < height; row++) {
                String mapRow = map.get(row);
                for (int column = 0; column < mapRow.length(); column++) {
                    if (mapRow.charAt(column) == '#') {
                        Point tree = new Point(row, column);
                        trees.add(tree);
                        treePositions.add(tree);
                    }
                }
            }
        }

        private long countAlignedSquares() {
            long count = 0L;

            for (Point topLeft : trees) {
                int width = map.get(topLeft.row()).length();
                int maxSide = Math.min(height - topLeft.row(), width - topLeft.column()) - 1;

                for (int side = 1; side <= maxSide; side++) {
                    if (isTree(topLeft.down(side))
                            && isTree(topLeft.right(side))
                            && isTree(topLeft.down(side).right(side))) {
                        count++;
                    }
                }
            }

            return count;
        }

        private long countRotatedSquares() {
            Set<Square> squares = new HashSet<>();

            for (int firstIndex = 0; firstIndex < trees.size(); firstIndex++) {
                Point first = trees.get(firstIndex);

                for (int secondIndex = firstIndex + 1; secondIndex < trees.size(); secondIndex++) {
                    Point second = trees.get(secondIndex);
                    Vector side = first.vectorTo(second);

                    for (int direction : new int[]{-1, 1}) {
                        Point third = first.rotate(side, direction);
                        Point fourth = second.rotate(side, direction);

                        if (isTree(third) && isTree(fourth)) {
                            squares.add(Square.of(first, second, third, fourth));
                        }
                    }
                }
            }

            return squares.size();
        }

        private boolean isTree(Point point) {
            return treePositions.contains(point);
        }
    }

    private record Point(int row, int column) {
        private Vector vectorTo(Point other) {
            return new Vector(other.row - row, other.column - column);
        }

        private Point rotate(Vector side, int direction) {
            return new Point(
                row - direction * side.column(),
                column + direction * side.row()
            );
        }

        private Point down(int distance) {
            return new Point(row + distance, column);
        }

        private Point right(int distance) {
            return new Point(row, column + distance);
        }
    }

    private record Vector(int row, int column) {}

    private record Square(Set<Point> corners) {
        private static Square of(Point first, Point second, Point third, Point fourth) {
            return new Square(Set.of(first, second, third, fourth));
        }
    }
}
