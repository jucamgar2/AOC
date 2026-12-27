package aoc2026.day10;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;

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

    private Long getStepCostSameInstruction(Day10Y2026 input) {
        long result = 1;
        for(PositionBoard pb: input.getAreas()) {
            int minimum = solveBroadcast(pb);
            result *= minimum;
        }
        return result;
    }

    private int solveBroadcast(PositionBoard area) {
        int height = area.getMaxI() + 1;
        int width = area.getMaxJ() + 1;
        int size = height * width;
        char[] board = new char[size];
        List<Integer> robots = new ArrayList<>();
        List<Integer> shelters = new ArrayList<>();
        for (Position position : area.getPositions()) {
            int id = position.getI() * width + position.getJ();
            char value = position.getValue().charAt(0);
            board[id] = value;
            if (value == '@') {
                robots.add(id);
            } else if (value == 'S') {
                shelters.add(id);
            }
        }
        int[] initialPositions = robots.stream()
                .mapToInt(Integer::intValue)
                .toArray();
        State initialState = new State(initialPositions);
        int[] distances = distancesToShelter(board, width, height, shelters);
        for (int position : initialState.positions) {
            if (distances[position] == -1) {
                throw new IllegalStateException("No hay ningún refugio alcanzable desde un robot");
            }
        }

        PriorityQueue<Node> queue = new PriorityQueue<>(Comparator.comparingInt((Node n) -> n.score).thenComparingInt(n -> n.instructions)
        );
        Map<State, Integer> bestG = new HashMap<>();
        int initialHeuristic = estimate(initialState, distances);
        queue.add(new Node(initialState, 0, initialHeuristic));
        bestG.put(initialState, 0);
        while (!queue.isEmpty()) {
            Node current = queue.poll();
            State currentState = current.state;
            int instructions = current.instructions;
            if (instructions > bestG.getOrDefault(currentState, Integer.MAX_VALUE)) {
                continue;
            }
            if (allRobotsInShelters(currentState, board)) {
                return instructions;
            }
            for (int direction = 0; direction < 4; direction++) {
                State nextState = applyInstruction(currentState, direction, board, width, height);
                int nextInstructions = instructions + 1;
                if (nextInstructions >= bestG.getOrDefault(nextState, Integer.MAX_VALUE)) {
                    continue;
                }
                bestG.put(nextState, nextInstructions);
                int heuristic = estimate(nextState, distances);
                queue.add(new Node(nextState, nextInstructions, nextInstructions + heuristic));
            }
        }
        throw new IllegalStateException("No existe una secuencia que coloque todos los robots en refugios");
    }

    private int[] distancesToShelter(char[] board, int width, int height, List<Integer> shelters) {
        int[] distances = new int[board.length];
        Arrays.fill(distances, -1);
        Queue<Integer> queue = new ArrayDeque<>();
        for (int shelter : shelters) {
            distances[shelter] = 0;
            queue.add(shelter);
        }
        while (!queue.isEmpty()) {
            int current = queue.poll();
            int i = current / width;
            int j = current % width;
            for (int[] direction : DIRECTIONS) {
                int nextI = i + direction[0];
                int nextJ = j + direction[1];
                if (nextI < 0 || nextI >= height || nextJ < 0 || nextJ >= width) {
                    continue;
                }
                int next = nextI * width + nextJ;
                if (board[next] == '#' || board[next] == '\0' || distances[next] != -1) {
                    continue;
                }
                distances[next] = distances[current] + 1;
                queue.add(next);
            }
        }
        return distances;
    }

    private int estimate(State state, int[] distances) {
        int maxDistance = 0;
        for (int position : state.positions) {
            maxDistance = Math.max(maxDistance, distances[position]);
        }
        return maxDistance;
    }

    private State applyInstruction(State state, int direction, char[] board, int width, int height) {
        int di = DIRECTIONS[direction][0];
        int dj = DIRECTIONS[direction][1];
        int[] newPositions = new int[state.positions.length];
        for (int i = 0; i < state.positions.length; i++) {
            int current = state.positions[i];
            int row = current / width;
            int col = current % width;
            int nextRow = row + di;
            int nextCol = col + dj;
            if (nextRow < 0 || nextRow >= height || nextCol < 0 || nextCol >= width) {
                newPositions[i] = current;
                continue;
            }
            int next = nextRow * width + nextCol;
            if (board[next] == '#') {
                newPositions[i] = current;
            } else {
                newPositions[i] = next;
            }
        }
        return new State(newPositions);
    }

    private boolean allRobotsInShelters(State state, char[] board) {
        for (int position : state.positions) {
            if (board[position] != 'S') {
                return false;
            }
        }
        return true;
    }
   
}
