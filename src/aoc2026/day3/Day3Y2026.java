package aoc2026.day3;

import utils.PositionBoard;

public class Day3Y2026 {

    private PositionBoard map;

    public PositionBoard getMap() {
        return  this.map;
    }

    public Day3Y2026(PositionBoard map) {
        this.map = map;
    }

    public static Day3Y2026 readDay3Data() {
        return new Day3Y2026(PositionBoard.readPositionBoard("inputs/2026/TestDay3.txt"));
    }
    
}
