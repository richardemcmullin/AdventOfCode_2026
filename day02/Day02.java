package day02;

import aoc.AdventOfCodeSolver;

import java.util.HashMap;
import java.util.Map;

public class Day02 extends AdventOfCodeSolver {

    char[] wayPoints = "roygbv".toCharArray();
    char[] instructions;

    public static void main(String[] args) {
        new Day02().run();
    }

    @Override
    protected void parseInput() {

        instructions = inputLines.get(0).toCharArray();
    }

    @Override
    public Object solvePart1() {

        int distance = 0;
        int position = 0;

        for (char c : instructions) {

            position = (position + 1) % wayPoints.length;
            distance++;

            while (wayPoints[position] != c) {
                position = (position + 1) % wayPoints.length;
                distance++;
            }
        }

        return String.valueOf(distance);
    }


    @Override
    public Object solvePart2() {

        // Get a frequency map of each character
        Map<Character, Integer> instructionFrequencyMap = new HashMap<>();

        for (char instruction : instructions) {

            int frequency = 0;
            if (instructionFrequencyMap.containsKey(instruction)) {
                frequency = instructionFrequencyMap.get(instruction);
            }
            frequency++;
            instructionFrequencyMap.put(instruction, frequency);
        }

        int position = 0;
        int distance = 0;

        while (!instructionFrequencyMap.isEmpty()) {

            // Determine if this colour is in the map
            if (instructionFrequencyMap.containsKey(wayPoints[position])) {
                int frequency = instructionFrequencyMap.remove(wayPoints[position]);
                distance += frequency * wayPoints.length;

                if (instructionFrequencyMap.isEmpty()) {
                    break;
                }
            }

            // determine the next available colour in the map, and the distance to that colour
            distance += wayPoints.length;
            while (true) {
                position--;
                if (position < 0) {
                    position += wayPoints.length;
                }
                distance--;

                if (instructionFrequencyMap.containsKey(wayPoints[position])) {
                    int frequency = instructionFrequencyMap.remove(wayPoints[position]);
                    frequency--;
                    if (frequency > 0) {
                        instructionFrequencyMap.put(wayPoints[position], frequency);
                    }
                    break;
                }
            }
        }
        return String.valueOf(distance);
    }
}
