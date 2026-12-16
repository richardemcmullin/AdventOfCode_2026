package day03;

import aoc.AdventOfCodeSolver;

public class Day03 extends AdventOfCodeSolver {

    char[][] mapOfTrees;
    int rows, cols;

    public static void main(String[] args) {
        new Day03().run();
    }

    @Override
    protected void parseInput() {

        rows = inputLines.size();
        cols = inputLines.getFirst().length();

        mapOfTrees = new char[rows][cols];

        int row = 0;
        for (String inputLine : inputLines) {
            mapOfTrees[row] = inputLine.toCharArray();
            row++;
        }
    }

    @Override
    public Object solvePart1() {

        int squareCount = 0;

        // Look for squares starting at each possible top-left corner
        for (int row = 0; row < rows - 1; row++) {
            for (int col = 0; col < cols - 1; col++) {

                if (mapOfTrees[row][col] != '#') {
                    continue;
                }

                // Look for squares of all possible sizes
                int maxSize = Math.min(rows - row - 1, cols - col - 1);

                for (int size = 1; size <= maxSize; size++) {

                    if (mapOfTrees[row][col + size] == '#'
                            && mapOfTrees[row + size][col] == '#'
                            && mapOfTrees[row + size][col + size] == '#') {

                        squareCount++;

                    }

                }
            }
        }

        return String.valueOf(squareCount);
    }


    @Override
    public Object solvePart2() {
        int squareCount = 0;

        // Look for squares starting at each possible top-left corner
        for (int row = 0; row < rows - 1; row++) {
            for (int col = 0; col < cols - 1; col++) {

                if (mapOfTrees[row][col] != '#') {
                    continue;
                }

                // Look for squares of all possible sizes
                int maxSize = rows - row - 1;

                for (int size = 1; size <= maxSize; size++) {

                    // Look for all diagonal rotations (clockwise)
                    int maxRotation = size - 1;
                    for (int rotation = 0; rotation <= maxRotation; rotation++) {

                        if (col - rotation < 0) {
                            continue;
                        }
                        if (col + size - rotation >= cols) {
                            continue;
                        }

                        if (mapOfTrees[row + rotation][col + size - rotation] == '#'
                                && mapOfTrees[row + size - rotation][col - rotation] == '#'
                                && mapOfTrees[row + size][col + size - rotation * 2] == '#') {

                            squareCount++;

                        }
                    }
                }
            }
        }

        return String.valueOf(squareCount);
    }
}
