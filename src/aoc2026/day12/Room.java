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
        int size = mundaneMap.length;
        int middle = size / 2;
        doors.add(new Door(Direction.NORTH, 0, middle));
        doors.add(new Door(Direction.SOUTH, size - 1, middle));
        doors.add(new Door(Direction.EAST, middle, size - 1));
        doors.add(new Door(Direction.WEST, middle, 0));
        return doors;
    }
    
}
