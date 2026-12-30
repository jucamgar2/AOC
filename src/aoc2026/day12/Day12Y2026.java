package aoc2026.day12;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Day12Y2026 {

    private Map<String, Room> rooms;

    public Map<String, Room> getRooms() {
        return this.rooms;
    }

    public Day12Y2026(Map<String, Room> rooms){
        this.rooms = rooms;
    }

    public static Day12Y2026 readDay12Data(){
        Map<String, Room> rooms = new HashMap<>();
        try (BufferedReader br = new BufferedReader(new FileReader("inputs/2026/TestDay12.txt"))) {
            List<String> lines = br.lines().toList();
            int[] index = {0};
            while (index[0] < lines.size()) {
                while (index[0] < lines.size() && lines.get(index[0]).isBlank()) {
                    index[0]++;
                }
                if (index[0] >= lines.size()) {
                    break;
                }
                String name = lines.get(index[0]).split("\"")[1];
                index[0]++;
                while (index[0] < lines.size() && lines.get(index[0]).isBlank()) {
                    index[0]++;
                }
                char[][] recursiveMap = readMap(lines, index);
                while (index[0] < lines.size() && lines.get(index[0]).isBlank()) {
                    index[0]++;
                }
                char[][] mundaneMap = readMap(lines, index);
                rooms.put(name, new Room(name, recursiveMap, mundaneMap));
            }
        }catch(IOException e){
            e.printStackTrace();
        }
        return new Day12Y2026(rooms);
    }

    private static char[][] readMap(List<String> lines, int[] index) {
        List<char[]> map = new ArrayList<>();
        while (index[0] < lines.size()
                && !lines.get(index[0]).isBlank()) {
            map.add(lines.get(index[0]).toCharArray());
            index[0]++;
        }
        return map.toArray(new char[0][]);
    }

}