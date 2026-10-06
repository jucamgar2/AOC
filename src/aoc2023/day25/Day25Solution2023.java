package aoc2023.day25;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.IntStream;

import javax.print.attribute.HashAttributeSet;

import structure.BaseDay;
import utils.Edge;
import utils.Graph;
import utils.Node;
import utils.NodePair;

public class Day25Solution2023 extends BaseDay{

    @Override
    protected Day25Y2023 getInputData() {
        return Day25Y2023.readDay25Data();   
    }

    @Override
    public void runDaySolution() {
        Day25Y2023 input = getInputData();
        System.out.println("--------------------------PART1--------------------------");
        part1Solution(input);
        System.out.println("--------------------------PART2--------------------------");
        part2Solution(input);
    }

    @Override
    protected void part1Solution(Object input) {
        System.out.println("Solución: " + getSizeOfGroups((Day25Y2023) input));
    }

    private Integer getSizeOfGroups(Day25Y2023 input) {
        Graph connections = input.getConnections();
        Map<Edge, Integer> edgeCount = new HashMap<>();
        int nodeSize = connections.getNodeLabels().size()-1;
        for(int i = 0; i<1000; i++){
            int index1 = (int) Math.round(Math.random()*nodeSize);
            int index2 = (int) Math.round(Math.random()*nodeSize);
            Node from = connections.getNode(connections.getNodeLabels().get(index1));
            Node to = connections.getNode(connections.getNodeLabels().get(index2));
            NodePair pair = new NodePair(from, to);
            List<Edge> path = connections.findShortestPath(pair);
            for (Edge edge : path) {
                edgeCount.merge(edge, 1, Integer::sum);
            }
        }
        List<Edge> topEdges = edgeCount.entrySet().stream()
                    .sorted(Map.Entry.<Edge, Integer>comparingByValue().reversed())
                    .limit(10)
                    .map(Map.Entry::getKey)
                    .toList();
        for(int i = 0; i < topEdges.size() - 2; i++) {
            for(int j = i + 1; j<topEdges.size() - 1; j ++) {
                for(int k = j +1; k<topEdges.size(); k++) {
                    connections = getInputData().getConnections();
                    Edge edge1 = topEdges.get(i);
                    Edge edge2 = topEdges.get(j);
                    Edge edge3 = topEdges.get(k);
                    edge1.getFrom().removeEdge(edge1);
                    edge1.getTo().removeEdge(edge1);
                    edge2.getFrom().removeEdge(edge2);
                    edge2.getTo().removeEdge(edge2);
                    edge3.getFrom().removeEdge(edge3);
                    edge3.getTo().removeEdge(edge3);
                    int connecteds = connections.getConnectedNodes(edge1.getTo()).size();
                    if(connecteds != connections.getNodeLabels().size()){
                        return connecteds * (connections.getNodeLabels().size() - connecteds);
                    }
                }
            }
        }
        return 0;
    }

    @Override
    protected void part2Solution(Object input) {
        System.out.println("RETO CONSEGUIDO");
    }
    
}
