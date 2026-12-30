package aoc2026.day12;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.List;
import java.util.Queue;

public class RoomAnalyzer {
    private static final int[][] DIRECTIONS = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

    public static int[][] calculateDistances(Room room) {
        List<Door> doors = room.getDoors();
        int[][] distances = new int[4][4];
        for (int i = 0; i < doors.size(); i++) {
            int[][] bfsDistances = bfs(room.getMundaneMap(), doors.get(i));
            for (int j = 0; j < doors.size(); j++) {
                Door destination = doors.get(j);
                distances[i][j] = bfsDistances[destination.getRow()][destination.getCol()];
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
}
