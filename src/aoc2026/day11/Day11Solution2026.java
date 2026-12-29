package aoc2026.day11;

import structure.BaseDay;

public class Day11Solution2026 extends BaseDay{

    @Override
    protected Day11Y2026 getInputData() {
        return Day11Y2026.readDay11Data();
    }

    @Override
    public void runDaySolution() {
        Day11Y2026 input = getInputData();
        System.out.println("--------------------------PART1--------------------------");
        part1Solution(input);
        System.out.println("--------------------------PART2--------------------------");
        part2Solution(input);
    }

    @Override
    protected void part1Solution(Object input) {
        System.out.println("Solución: " + getLocationId((Day11Y2026) input, 2026));
    }

    private long getLocationId(Day11Y2026 input, long acc) {
        for(AccOperation operation: input.getOperations()) {
            acc = operation.perform(acc);
        }
        return acc;
    }

    @Override
    protected void part2Solution(Object input) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'part2Solution'");
    }
    
}
