package aoc2026.day12;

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
}
