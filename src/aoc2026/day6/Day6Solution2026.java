package aoc2026.day6;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javax.print.DocFlavor.READER;

import structure.BaseDay;
import utils.Graph;
import utils.Node;
import utils.Position;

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
        System.out.println("Solucion: " + getNodeCoord((Day6Y2026) input));
    }

    private Position getNodeCoord(Day6Y2026 input) {
        return findCoordinates("2026", new ArrayList<>(input.getGraph().getNodes()), input.getGraph());
    }

    private List<Node> findCorners(List<Node> nodes) {
        return nodes.stream()
                .filter(node -> new HashSet<>(node.getNeighbours()).size() == 2)
                .toList();
    }

    public List<Node> findReferenceCorners(List<Node> nodes, Graph graph) {
        List<Node> corners = findCorners(nodes);
        Node a = corners.get(0);
        Map<Node, Integer> distances = graph.calculateDistances(a);
        Node opposite = corners.stream()
            .filter(corner -> !corner.equals(a))
            .max((n1, n2) -> Integer.compare(distances.get(n1),distances.get(n2)))
            .orElseThrow(() -> new IllegalStateException("Could not find opposite corner"));
        List<Node> references = new ArrayList<>();
        references.add(a);
        for (Node corner : corners) {
            if (!corner.equals(a) && !corner.equals(opposite)) {
                references.add(corner);
            }
        }
        return references;
    }

    
    public Map<Node, Position> calculateRelativePositions(List<Node> nodes, Graph graph) {
        int side = (int) Math.round(Math.sqrt(nodes.size()));
        List<Node> corners = findReferenceCorners(nodes, graph);
        Node a = corners.get(0);
        Node b = corners.get(1);
        Node c = corners.get(2);
        Map<Node, Integer> distancesA = graph.calculateDistances(a);
        Map<Node, Integer> distancesB = graph.calculateDistances(b);
        Map<Node, Integer> distancesC = graph.calculateDistances(c);
        Map<Node, Position> positions = new HashMap<>();
        for (Node node : nodes) {
            int dA = distancesA.get(node);
            int dB = distancesB.get(node);
            int dC = distancesC.get(node);
            int row = (dA - dB + side - 1) / 2;
            int col = (dA - dC + side - 1) / 2;
            positions.put(node, new Position(row, col, node.getValue()));
        }
        return positions;
    }

    public Position findCoordinates(String targetId, List<Node> nodes, Graph graph) {
        Map<Node, Position> relativePositions = calculateRelativePositions(nodes, graph);
        Node node1 = graph.getNode("1");
        Node node2 = graph.getNode("2");
        Node node3 = graph.getNode("3");
        Position p1 = relativePositions.get(node1);
        Position p2 = relativePositions.get(node2);
        Position p3 = relativePositions.get(node3);
        
        Position real1 = new Position(47, 30, "1");
        Position real2 = new Position(29, 59, "2");
        Position real3 = new Position(56, 35, "3");
        for (int swap = 0; swap < 2; swap++) {
            for (int signX : new int[]{-1, 1}) {
                for (int signY : new int[]{-1, 1}) {
                    int localX1 = swap == 0 ? p1.getI() : p1.getJ();
                    int localY1 = swap == 0 ? p1.getJ() : p1.getI();
                    int offsetX = real1.getI() - signX * localX1;
                    int offsetY = real1.getJ() - signY * localY1;
                    Position transformed2 = transform(p2, swap, signX, signY, offsetX, offsetY);
                    Position transformed3 = transform(p3, swap, signX, signY, offsetX, offsetY);
                    if (samePosition(transformed2, real2) && samePosition(transformed3, real3)) {
                        Node target = graph.getNode(targetId);
                        return transform(relativePositions.get(target), swap, signX, signY, offsetX, offsetY);
                    }
                }
            }
        }
            throw new IllegalStateException(
            "Could not determine grid orientation"
        );
    }

    private Position transform(Position position, int swap, int signX, int signY, int offsetX, int offsetY) {
        int x = swap == 0 ? position.getI() : position.getJ();
        int y = swap == 0 ? position.getJ() : position.getI();
        return new Position(offsetX + signX * x, offsetY + signY * y, position.getValue());
    }

    private boolean samePosition(Position p1, Position p2) {
        return p1.getI().equals(p2.getI()) && p1.getJ().equals(p2.getJ());
    }
    
}
