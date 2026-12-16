package day01;

import aoc.AdventOfCodeSolver;

import java.util.*;

public class Day01 extends AdventOfCodeSolver {

    Map<Integer, Integer> idFrequencyMap = new HashMap<>();
    List<Integer> frequencyList;

    public static void main(String[] args) {
        new Day01().run();
    }

    @Override
    protected void parseInput() {
        // Put the input into a map of id frequency
        for (String s : inputLines) {

            int id = Integer.valueOf(s);

            int frequency = 0;
            if (idFrequencyMap.containsKey(id)) {
                frequency = idFrequencyMap.get(id);
            }
            frequency++;
            idFrequencyMap.put(id, frequency);
        }

        // look for the 3 highest frequencies.
        // They will be unique, otherwise the problem is not solvable.
        frequencyList = new ArrayList<>(idFrequencyMap.values());

        Collections.sort(frequencyList);

    }

    @Override
    public Object solvePart1() {

        List<Integer> idList = new ArrayList<>();

        // Look for the 3 most frequent ids
        for (int i = frequencyList.size() - 1; i >= frequencyList.size() - 3; i--) {

            int frequency = frequencyList.get(i);

            for (Map.Entry<Integer, Integer> e : idFrequencyMap.entrySet()) {
                if (e.getValue() == frequency) {
                    if (!idList.contains(e.getKey())) {
                        idList.add(e.getKey());
                    }
                }
            }
        }

        // Multiply the ids together.
        int total = 1;
        for (int id : idList) {
            total *= id;
        }

        return String.valueOf(total);
    }


    @Override
    public Object solvePart2() {

        List<Integer> idList = new ArrayList<>();

        // Look for the 3 least frequent ids.
        for (int i = 0; i < 3; i++) {

            int frequency = frequencyList.get(i);

            for (Map.Entry<Integer, Integer> e : idFrequencyMap.entrySet()) {
                if (e.getValue() == frequency) {
                    if (!idList.contains(e.getKey())) {
                        idList.add(e.getKey());
                    }
                }
            }
        }

        // Multiply the ids together.
        int total = 1;
        for (int id : idList) {
            total *= id;
        }

        return String.valueOf(total);
    }
}
