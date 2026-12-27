package aoc2026.day10;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import utils.Position;
import utils.PositionBoard;

public class Day10Y2026 {
    
    private List<PositionBoard> areas;

    public List<PositionBoard> getAreas() {
        return this.areas;
    }

    public Day10Y2026(List<PositionBoard> areas) {
        this.areas = areas;
    }

    public static Day10Y2026 readDay10Data() {
        List<PositionBoard> areas = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader("inputs/2026/TestDay10.txt"))) {
            List<String> lines = br.lines().toList();
            List<Position> positions = new ArrayList<>();
            int index = 0;
            for(int i = 0;i<lines.size();i++){
                if(lines.get(i).isEmpty() || lines.get(i).isBlank()) {
                    areas.add(new PositionBoard(positions));
                    positions = new ArrayList<>();
                    index = 0;
                    continue;
                }
                char[] line = lines.get(i).toCharArray();
                for(int j = 0;j<line.length;j++){
                    positions.add(new Position(index, j, String.valueOf(line[j])));
                }
                index++;
            }
            areas.add(new PositionBoard(positions));
        }catch (IOException e) {
            e.printStackTrace();
        }
        return new Day10Y2026(areas);
    }
}
