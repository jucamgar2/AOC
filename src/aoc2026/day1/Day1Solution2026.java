package aoc2026.day1;

import java.util.Comparator;
import java.util.List;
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
        Map<Integer, Long> countById = countContainersById(input.getContainersIds());
        System.out.println("--------------------------PART1--------------------------");
        part1Solution(countById);
        System.out.println("--------------------------PART2--------------------------");
        part2Solution(countById);
    }

    @SuppressWarnings("unchecked")
    @Override
    protected void part1Solution(Object input) {
        System.out.println("Solución: " + multiplyMostCommonIds((Map<Integer, Long>) input, true));   
    }

    private Map<Integer, Long> countContainersById(List<Integer> containersIds) {
        return containersIds.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
    }


    private Integer multiplyMostCommonIds(Map<Integer, Long> countById, boolean isPart1) {
        Comparator<Map.Entry<Integer, Long>>  comparator= Map.Entry.<Integer, Long>comparingByValue();
        if (isPart1) {
            comparator = comparator.reversed();
        }
        return countById.entrySet().stream()
                            .sorted(comparator)
                            .limit(3)
                            .map(Map.Entry::getKey)
                            .reduce(1, Math::multiplyExact);
    }

    @SuppressWarnings("unchecked")
    @Override
    protected void part2Solution(Object input) {
        System.out.println("Solución: " + multiplyMostCommonIds((Map<Integer, Long>) input, false));  
    }
    
}
