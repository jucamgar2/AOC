package aoc2026.day5;

import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Set;

import structure.BaseDay;

public class Day5Solution2026 extends BaseDay{

    @Override
    protected Day5Y2026 getInputData() {
        return Day5Y2026.readDay5Data();
    }

    @Override
    public void runDaySolution() {
        Day5Y2026 input = getInputData();
        System.out.println("--------------------------PART1--------------------------");
        part1Solution(input);
        System.out.println("--------------------------PART2--------------------------");
        part2Solution(input);
    }

    @Override
    protected void part1Solution(Object input) {
        System.out.println("Solución: " + getSumOfNumReachables((Day5Y2026) input));
    }

    private Long getSumOfNumReachables(Day5Y2026 input) {
        return getNumReachables(input.getButtonOptions()).stream()
                        .mapToLong(Long::longValue)
                        .sum();
    }

    private Set<Long> getNumReachables(List<MicrowaveOperation> buttonOptions) {
        Set<Long> numReachables = new HashSet<>();
        for(int i = 0; i < buttonOptions.size(); i++) {
            Integer num = 0;
            MicrowaveOperation operation1 = buttonOptions.get(i);
            num = operation1.perform(num);
            numReachables.add(num.longValue());
            for(int j = 0; j < buttonOptions.size(); j++) {
                MicrowaveOperation operation2 = buttonOptions.get(j);
                Integer oldNum = num.intValue();
                num = operation2.perform(num);
                numReachables.add(num.longValue());
                for(int k = 0; k < buttonOptions.size(); k++) {
                    Integer oldNum2 = num.intValue();
                    MicrowaveOperation operation3 = buttonOptions.get(k);
                    num = operation3.perform(num);
                    numReachables.add(num.longValue());
                    num = oldNum2;
                }
                num = oldNum;
            }
        }
        return numReachables;
    }

    @Override
    protected void part2Solution(Object input) {
        System.out.println("Solución: " + getSumOfReachables((Day5Y2026) input));
    }

    private Long getSumOfReachables(Day5Y2026 input) {
        return getReachables(input.getButtonOptions()).stream()
                        .mapToLong(Long::longValue)
                        .sum();   
    }

    private Collection<Long> getReachables(List<MicrowaveOperation> buttonOptions) {
        Set<Long> visited = new HashSet<>();
        Queue<Long> pending = new LinkedList<>();
        pending.add(0l);
        while(!pending.isEmpty()) {
            long current = pending.poll();
            if(!visited.add(current)) {
                continue;
            }
            for(MicrowaveOperation button : buttonOptions) {
                long next = button.perform((int) current);
                if(next <= 9999 && !visited.contains(next)) {
                    pending.add(next);
                }
            }
        }
        return visited;
    }
    
}
