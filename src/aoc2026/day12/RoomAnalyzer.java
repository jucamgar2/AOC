package aoc2026.day12;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;

public class RoomAnalyzer {
    private static final int[][] DIRECTIONS = {{-1, 0}, {1, 0}, {0, 1}, {0, -1}};

    private static final int[] DR = {-1, 1, 0, 0};
    private static final int[] DC = {0, 0, 1, -1};

    private static final Direction[] OPPOSITE = {Direction.SOUTH, Direction.NORTH, Direction.WEST, Direction.EAST};

    private static final int NUM_DIRECTIONS = 4;
    private static final int NUM_EXPANSIONS = 9;

    public static long[][] calculateDistances(Room room) {
        List<Door> doors = room.getDoors();
        long[][] distances = new long[NUM_DIRECTIONS][NUM_DIRECTIONS];
        for (long[] row : distances) {
            Arrays.fill(row, -1);
        }
        for (Door start : doors) {
            int startIndex = start.getDirection().ordinal();
            int[][] bfsDistances = bfs(room.getMundaneMap(), start);
            for (Door destination : doors) {
                int destinationIndex = destination.getDirection().ordinal();
                int distance = bfsDistances[destination.getRow()][destination.getCol()];
                distances[startIndex][destinationIndex] = distance;
            }
        }
        return distances;
    }

    private static int[][] bfs(char[][] map, Door start) {
        int rows = map.length;
        int cols = map[0].length;
        int[][] distances = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            Arrays.fill(distances[i], -1);
        }
        Queue<Position> queue = new ArrayDeque<>();
        Position initial = new Position(start.getRow(), start.getCol());
        queue.offer(initial);
        distances[initial.getRow()][initial.getCol()] = 0;
        while (!queue.isEmpty()) {
            Position current = queue.poll();
            for (int[] direction : DIRECTIONS) {
                int newRow = current.getRow() + direction[0];
                int newCol = current.getCol() + direction[1];
                if (newRow < 0 || newRow >= rows || newCol < 0 || newCol >= cols) {
                    continue;
                }
                if (map[newRow][newCol] == '#') {
                    continue;
                }
                if (distances[newRow][newCol] != -1) {
                    continue;
                }
                distances[newRow][newCol] = distances[current.getRow()][current.getCol()] + 1;
                queue.offer(new Position(newRow, newCol));
            }
        }
        return distances;
    }


    public static long[][] calculateRecursiveDistances(Room room, Map<String, long[][]> lowerCosts) {
        char[][] recursiveMap = room.getRecursiveMap();
        int size = recursiveMap.length;
        int middle = size / 2;
        long[][] result = new long[NUM_DIRECTIONS][NUM_DIRECTIONS];
        for (long[] row : result) {
            Arrays.fill(row, -1);
        }
        for (Direction startDirection : Direction.values()) {
            Door startDoor = getExternalDoor(startDirection, size, middle);
            long[][][] distances = new long[size][size][NUM_DIRECTIONS];
            for (int row = 0; row < size; row++) {
                for (int col = 0; col < size; col++) {
                    Arrays.fill(distances[row][col], -1);
                }
            }
            PriorityQueue<SearchNode> queue =new PriorityQueue<>(Comparator.comparingLong(SearchNode::getDistance));
            SearchNode initial = new SearchNode(startDoor.getRow(), startDoor.getCol(), startDirection,0);
            queue.offer(initial);
            distances[initial.getRow()][initial.getCol()][initial.getDirection().ordinal()] = 0;
            while (!queue.isEmpty()) {
                SearchNode current = queue.poll();
                int row = current.getRow();
                int col = current.getCol();
                Direction entryDirection = current.getDirection();
                long currentDistance = current.getDistance();
                if (currentDistance != distances
                    [row][col][entryDirection.ordinal()]) {
                    continue;
                }
                String roomName = String.valueOf(
                    recursiveMap[row][col]
                );
                long[][] roomCosts = lowerCosts.get(roomName);
                for (Direction exitDirection : Direction.values()) {
                    if (exitDirection == entryDirection) {
                        continue;
                    }
                    long crossingCost = roomCosts[entryDirection.ordinal()][exitDirection.ordinal()];
                    if (crossingCost < 0) {
                        continue;
                    }
                    long newDistance = currentDistance + crossingCost;
                    int exitIndex = exitDirection.ordinal();
                    if (distances[row][col][exitIndex] == -1 || newDistance < distances[row][col][exitIndex]) {
                        distances[row][col][exitIndex] = newDistance;
                        queue.offer(new SearchNode(row, col, exitDirection, newDistance));
                    }
                    int newRow = row + DR[exitIndex];
                    int newCol = col + DC[exitIndex];
                    if (newRow < 0 || newRow >= size || newCol < 0 || newCol >= size) {
                        continue;
                    }
                    Direction oppositeDirection = OPPOSITE[exitIndex];
                    long neighborDistance = newDistance + 1;
                    int oppositeIndex = oppositeDirection.ordinal();
                    if (distances[newRow][newCol][oppositeIndex] == -1 || neighborDistance < distances[newRow][newCol][oppositeIndex]) {
                        distances[newRow][newCol][oppositeIndex] = neighborDistance;
                        queue.offer(new SearchNode(newRow, newCol, oppositeDirection, neighborDistance));
                    }
                }
            }
            for (Direction endDirection : Direction.values()) {
                if (startDirection == endDirection) {
                    continue;
                }
                Door endDoor = getExternalDoor(endDirection, size, middle);
                long distance = distances[endDoor.getRow()][endDoor.getCol()][endDirection.ordinal()];
                result[startDirection.ordinal()][endDirection.ordinal()] = distance;
            }
        }
        return result;
    }

    private static Door getExternalDoor(Direction direction, int size, int middle) {
        switch (direction) {
            case NORTH:
                return new Door(direction, 0, middle);
            case SOUTH:
                return new Door(direction, size - 1, middle);
            case EAST:
                return new Door(direction, middle, size - 1);
            case WEST:
                return new Door(direction, middle, 0);
            default:
                throw new IllegalArgumentException("Dirección desconocida");
        }
    }

    public static long calculateMinimumPath(Map<String, Room> rooms) {
        Map<String, long[][]> costs = new HashMap<>();
        for (Room room : rooms.values()) {
            costs.put(room.getName(), calculateDistances(room));
        }
        for (int level = 1; level <= NUM_EXPANSIONS; level++) {
            Map<String, long[][]> newCosts = new HashMap<>();
            for (Room room : rooms.values()) {
                newCosts.put(room.getName(), calculateRecursiveDistances(room, costs));
            }
            costs = newCosts;
        }
        return costs.get("T")[Direction.WEST.ordinal()][Direction.EAST.ordinal()];
    }

    private static class SearchNode {
        private int row;
        private int col;
        private Direction direction;
        private long distance;

        public SearchNode(int row, int col, Direction direction, long distance) {
            this.row = row;
            this.col = col;
            this.direction = direction;
            this.distance = distance;
        }

        public int getRow() {
            return row;
        }

        public int getCol() {
            return col;
        }

        public Direction getDirection() {
            return direction;
        }

        public long getDistance() {
            return distance;
        }
    }
}
