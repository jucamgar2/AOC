package aoc2026.day1;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import structure.BaseDay;

public class Day1Solution2026 extends BaseDay{

    @Override
    protected Day1Y2026 getInputData() {
        return Day1Y2026.readDay1Data();
    }
    
    @Override
    public void runDaySolution() {
        Day1Y2026 input = getInputData();
        System.out.println("--------------------------PART1--------------------------");
        part1Solution(input);
        System.out.println("--------------------------PART2--------------------------");
        part2Solution(input);
    }

    @Override
    protected void part1Solution(Object input) {
        System.out.println("Solución: " + multiplyMostCommonIds((Day1Y2026) input));   
    }

    private Integer multiplyMostCommonIds(Day1Y2026 input) {
        Map<Integer, Long> countById = input.getContainersIds().stream()
                                        .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        return countById.entrySet().stream()
                            .sorted(Map.Entry.<Integer, Long>comparingByValue().reversed())
                            .limit(3)
                            .map(Map.Entry::getKey)
                            .reduce(1, Math::multiplyExact);
    }

    @Override
    protected void part2Solution(Object input) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'part2Solution'");
    }
    
}
