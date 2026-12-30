package aoc2026.day12;

import structure.BaseDay;

public class Day12Solution2026 extends BaseDay{

    @Override
    protected Day12Y2026 getInputData() {
        return Day12Y2026.readDay12Data();
    }

    @Override
    public void runDaySolution() {
        Day12Y2026 input = getInputData();
        System.out.println("--------------------------PART1--------------------------");
        part1Solution(input);
        System.out.println("--------------------------PART2--------------------------");
        part2Solution(input);
    }

    @Override
    protected void part1Solution(Object input) {
        System.out.println("Solución: " + getFewestSteps((Day12Y2026) input));
    }

    private long getFewestSteps(Day12Y2026 input) {
        return RoomAnalyzer.calculateMinimumPath(input.getRooms());
    }

    @Override
    protected void part2Solution(Object input) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'part2Solution'");
    }

}
