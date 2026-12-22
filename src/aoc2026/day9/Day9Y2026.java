package aoc2026.day9;

import utils.PositionBoard;

public class Day9Y2026 {
    
    private final PositionBoard mainBoard;

    public PositionBoard getmainBoard() {
        return this.mainBoard;
    }

    public Day9Y2026(PositionBoard mainBoard) {
        this.mainBoard = mainBoard;
    }

    public static Day9Y2026 readDay9Data() {
        return new Day9Y2026(PositionBoard.readPositionBoard("inputs/2026/Day9Data.txt"));
    }
}
