package aoc2026.day10;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

import structure.BaseDay;
import utils.Position;
import utils.PositionBoard;

public class Day10Solution2026 extends BaseDay{

    private static final String ROBOT = "@";
    private static final String SHELTER = "S";
    private static final String WALL = "#";

    private static final int[][] DIRECTIONS = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

    @Override
    protected Day10Y2026 getInputData() {
        return Day10Y2026.readDay10Data();
    }
    
    @Override
    public void runDaySolution() {
        Day10Y2026 input = getInputData();
        System.out.println("--------------------------PART1--------------------------");
        part1Solution(input);
        System.out.println("--------------------------PART2--------------------------");
        part2Solution(input);
    }

    @Override
    protected void part1Solution(Object input) {
        System.out.println("Solución: " + getStepsCost((Day10Y2026) input));
    }

    private long getStepsCost(Day10Y2026 input) {
        long result = 1;
        for(PositionBoard pb: input.getAreas()) {
            int minimum = getAreaCost(pb);
            result *= minimum;
        }
        return result;
    }

    private int getAreaCost(PositionBoard pb) {
        List<Position> robots = pb.getPositions().stream().filter(pos-> pos.getValue().equals(ROBOT)).toList();
        List<Position> shelters = pb.getPositions().stream().filter(pos-> pos.getValue().equals(SHELTER)).toList();
        int[][] distances = calculateDistances(pb, robots, shelters);
        boolean[] usedShelters = new boolean[shelters.size()];
        int[] bestSolution = {Integer.MAX_VALUE};
        backtracking(0, 0, distances, usedShelters, bestSolution);
        return bestSolution[0];
    }

    private int[][] calculateDistances(PositionBoard pb, List<Position> robots, List<Position> shelters) {
        int[][] distances = new int[robots.size()][shelters.size()];
        for(int i = 0; i < robots.size(); i++) {
            Map<Position, Integer> visited = bfs(pb, robots.get(i));
            for(int j = 0; j < shelters.size(); j++) {
                distances[i][j] = visited.getOrDefault(shelters.get(j), Integer.MAX_VALUE);
            }
        }
        return distances;
    }

    private Map<Position, Integer> bfs(PositionBoard pb, Position start) {
        Map<Position, Integer> distances = new HashMap<>();
        Queue<Position> queue = new LinkedList<>();
        distances.put(start, 0);
        queue.add(start);
        while(!queue.isEmpty()) {
            Position current = queue.poll();
            for(Position neighbor : pb.getFourNeighbors(current)) {
                if (WALL.equals(neighbor.getValue())) {
                    continue;
                }
                if (distances.containsKey(neighbor)) {
                    continue;
                }
                distances.put(neighbor, distances.get(current) + 1);
                queue.add(neighbor);
            }
        }
        return distances;
    }

    private void backtracking(int robot, int currentCost, int[][] distances, boolean[] usedShelters, int[] bestSolution) {
        if(currentCost >= bestSolution[0]) {
            return;
        }
        if(robot == distances.length) {
            bestSolution[0] = currentCost;
            return;
        }
        for(int shelter = 0; shelter < usedShelters.length; shelter++) {
            if(usedShelters[shelter]) {
                continue;
            }
            int distance = distances[robot][shelter];
            if(distance == Integer.MAX_VALUE) {
                continue;
            }
            usedShelters[shelter] = true;
            backtracking(robot + 1, currentCost + distance, distances, usedShelters, bestSolution);
            usedShelters[shelter] = false;
        }
    }

    @Override
    protected void part2Solution(Object input) {
        System.out.println("Solución: " + getStepCostSameInstruction((Day10Y2026) input));
    }

    
    
}
