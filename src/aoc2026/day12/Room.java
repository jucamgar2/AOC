package aoc2026.day12;

import java.util.ArrayList;
import java.util.List;

public class Room {

    private String name;
    private char[][] recursiveMap;
    private char[][] mundaneMap;

    public Room(String name, char[][] recursiveMap, char[][] mundaneMap) {
        this.name = name;
        this.recursiveMap = recursiveMap;
        this.mundaneMap = mundaneMap;
    }

    public String getName() {
        return name;
    }

    public char[][] getRecursiveMap() {
        return recursiveMap;
    }

    public char[][] getMundaneMap() {
        return mundaneMap;
    }

    public List<Door> getDoors() {
        List<Door> doors = new ArrayList<>();
        char[][] map = mundaneMap;
        int rows = map.length;
        int cols = map[0].length;
        for (int col = 0; col < cols; col++) {
            if (map[0][col] == '.') {
                doors.add(new Door(Direction.NORTH, 0, col));
            }
        }
        for (int col = 0; col < cols; col++) {
            if (map[rows - 1][col] == '.') {
                doors.add(new Door(Direction.SOUTH, rows - 1, col));
            }
        }
        for (int row = 0; row < rows; row++) {
            if (map[row][0] == '.') {
                doors.add(new Door(Direction.WEST, row, 0));
            }
        }
        for (int row = 0; row < rows; row++) {
            if (map[row][cols - 1] == '.') {
                doors.add(new Door(Direction.EAST, row, cols - 1));
            }
        }
        return doors;
    }
    
}
