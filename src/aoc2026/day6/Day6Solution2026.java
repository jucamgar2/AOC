package aoc2026.day6;

import java.util.Collection;
import java.util.Map;

import structure.BaseDay;
import utils.Graph;
import utils.Node;

public class Day6Solution2026 extends BaseDay{

    @Override
    protected Day6Y2026 getInputData() {
        return Day6Y2026.readDay6Data();
    }
    
    @Override
    public void runDaySolution() {
        Day6Y2026 input = getInputData();
        System.out.println("--------------------------PART1--------------------------");
        part1Solution(input);
        System.out.println("--------------------------PART2--------------------------");
        part2Solution(input);
    }

    @Override
    protected void part1Solution(Object input) {
        System.out.println("Solución: " + getCentralNode((Day6Y2026) input));
    }

    private String getCentralNode(Day6Y2026 input) {
        Node center = null;
        int minEccentricity = Integer.MAX_VALUE;
        Graph graph = input.getGraph();
        Collection<Node> nodes = graph.getNodes();
        for(Node node: nodes) {
            Map<Node, Integer> distances = graph.calculateDistances(node);
            int eccentricity = distances.values().stream()
                .mapToInt(Integer::intValue)
                .max()
                .orElse(0);
            if(eccentricity<minEccentricity) {
                minEccentricity = eccentricity;
                center = node;
            }
        }
        return center.getValue();
    }

    @Override
    protected void part2Solution(Object input) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'part2Solution'");
    }
    
}
