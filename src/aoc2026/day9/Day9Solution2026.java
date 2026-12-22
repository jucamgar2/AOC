package aoc2026.day9;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

import structure.BaseDay;
import utils.Position;
import utils.PositionBoard;

public class Day9Solution2026 extends BaseDay{

    @Override
    protected Day9Y2026 getInputData() {
        return Day9Y2026.readDay9Data();
    }
    
    @Override
    public void runDaySolution() {
        Day9Y2026 input = getInputData();
        System.out.println("--------------------------PART1--------------------------");
        part1Solution(input);
        System.out.println("--------------------------PART2--------------------------");
        part2Solution(input);
    }

    @Override
    protected void part1Solution(Object input) {
        System.out.println("Solución: " + calculateSeconds((Day9Y2026) input));
    }

    private Long calculateSeconds(Day9Y2026 input) {
        Map<String, Integer> costMap = new HashMap<>();
        costMap.put("|", 2);
        costMap.put("-", 3);
        costMap.put("F",5);
        costMap.put("7", 7);
        costMap.put("L", 11);
        costMap.put("J", 13);
        PositionBoard pb = input.getmainBoard();
        buildConexions(pb);
        return calculateCost(pb, costMap);
    }

    private void buildConexions(PositionBoard pb) {
        boolean changes = true;
        Set<String> options = Set.of("|", "-", "F", "L", "J", "7");
        while(changes) {
            changes = false;
            for(Position p: pb.getPositions()) {
                List<String> possibles = new ArrayList<>();
                if(!p.getValue().equals(".")) {
                    continue;
                }
                fillPossibles(pb, options, p, possibles);
                if(possibles.size() == 1) {
                    p.setValue(possibles.get(0));
                    changes = true;
                }
            }
        }
    }

    private void fillPossibles(PositionBoard pb, Set<String> options, Position p, List<String> possibles) {
        for(String option: options) {
            if(isPossible(option, p, pb)) {
                possibles.add(option);
            }
        }
    }

    private boolean isPossible(String option, Position p, PositionBoard pb) {
        return isCompatibleWithNeighbor(option, p, pb, -1, 0) && 
            isCompatibleWithNeighbor(option, p, pb,  1, 0) && 
            isCompatibleWithNeighbor(option, p, pb,  0,-1) && 
            isCompatibleWithNeighbor(option, p, pb,  0, 1);
    }

    private boolean isCompatibleWithNeighbor(String option, Position p, PositionBoard pb, int di, int dj) {
        Position neighbor = pb.getPosition(p.getI() + di, p.getJ() + dj);
        boolean connects = connects(option, di, dj);
        if (neighbor == null) {
            return !connects;
        }
        if (neighbor.getValue().equals("#")) {
            return !connects;
        }
        if (neighbor.getValue().equals(".")) {
            return true;
        }
        boolean neighborConnects = connects(neighbor.getValue(), -di, -dj);
        return connects == neighborConnects;
    }

    private boolean connects(String piece, int di, int dj) {
        switch (piece) {
            case "|":
                return di != 0;
            case "-":
                return dj != 0;
            case "F":
                return (di == 1 && dj == 0) || (di == 0 && dj == 1);
            case "7":
                return (di == 1 && dj == 0) || (di == 0 && dj == -1);
            case "L":
                return (di == -1 && dj == 0) || (di == 0 && dj == 1);
            case "J":
                return (di == -1 && dj == 0) || (di == 0 && dj == -1);
            default:
                return false;
        }
    }

    private Long calculateCost(PositionBoard pb, Map<String,Integer> costMap) {
        return pb.getPositions().stream()
                    .filter(position-> !position.getValue().equals(".") && !position.getValue().equals("#"))
                    .mapToLong(position->getCost(position, costMap))
                    .sum();
    }

    private Long getCost(Position position, Map<String,Integer> costMap) {
        return (long) costMap.get(position.getValue()) * (1 + position.getI() + (position.getJ() * 1000));
    }

    @Override
    protected void part2Solution(Object input) {
        System.out.println("Solución: " + getCostForLoop((Day9Y2026) input));
    }

    private Long getCostForLoop(Day9Y2026 input) {
        PositionBoard pb = input.getmainBoard();

    // Obtener todas las posiciones que deben formar parte del circuito.
    List<Position> positions = pb.getPositions().stream()
            .filter(p -> !p.getValue().equals("#"))
            .toList();

    int size = positions.size();

    // Crear un identificador para cada posición.
    Map<Long, Integer> positionIds = new HashMap<>();

    for (int i = 0; i < size; i++) {
        positionIds.put(getKey(
                positions.get(i).getI(),
                positions.get(i).getJ()
        ), i);
    }

    // Construir el grafo de adyacencias.
    List<List<Integer>> graph = new ArrayList<>();

    for (int i = 0; i < size; i++) {
        graph.add(new ArrayList<>());
    }

    int[][] directions = {
        {-1, 0},
        {1, 0},
        {0, -1},
        {0, 1}
    };

    for (int i = 0; i < size; i++) {

        Position p = positions.get(i);

        for (int[] direction : directions) {

            int ni = p.getI() + direction[0];
            int nj = p.getJ() + direction[1];

            Integer neighborId = positionIds.get(getKey(ni, nj));

            if (neighborId != null) {
                graph.get(i).add(neighborId);
            }
        }
    }

    // Elegir como inicio una posición con menos vecinos.
    int start = 0;

    for (int i = 1; i < size; i++) {
        if (graph.get(i).size() < graph.get(start).size()) {
            start = i;
        }
    }

    boolean[] visited = new boolean[size];

    List<Integer> path = new ArrayList<>();

    path.add(start);
    visited[start] = true;

    boolean found = findCircuit(
            start, start, graph, visited, path, size
    );

    if (!found) {
        throw new IllegalStateException(
                "No se ha encontrado un circuito que incluya todas las posiciones"
        );
    }

    // Reconstruir las piezas a partir del circuito encontrado.
    for (int i = 0; i < size; i++) {

        int currentId = path.get(i);

        int previousId = path.get((i - 1 + size) % size);
        int nextId = path.get((i + 1) % size);

        Position current = positions.get(currentId);
        Position previous = positions.get(previousId);
        Position next = positions.get(nextId);

        int previousDi = previous.getI() - current.getI();
        int previousDj = previous.getJ() - current.getJ();

        int nextDi = next.getI() - current.getI();
        int nextDj = next.getJ() - current.getJ();

        String piece = getPiece(
                previousDi, previousDj,
                nextDi, nextDj
        );

        current.setValue(piece);
    }

    Map<String, Integer> costMap = new HashMap<>();
    costMap.put("|", 2);
    costMap.put("-", 3);
    costMap.put("F", 5);
    costMap.put("7", 7);
    costMap.put("L", 11);
    costMap.put("J", 13);

    System.out.println("Tablero reconstruido:");
    System.out.println(pb);

    return calculateCost(pb, costMap);
    }


private boolean findCircuit(
        int current,
        int start,
        List<List<Integer>> graph,
        boolean[] visited,
        List<Integer> path,
        int totalPositions) {

    // Hemos visitado todas las posiciones.
    if (path.size() == totalPositions) {

        // La última posición debe conectar con la inicial.
        return graph.get(current).contains(start);
    }

    // Obtener vecinos todavía no visitados.
    List<Integer> candidates = graph.get(current).stream()
            .filter(next -> !visited[next])
            .sorted(Comparator.comparingInt(
                    next -> graph.get(next).size()
            ))
            .toList();

    for (int next : candidates) {

        visited[next] = true;
        path.add(next);

        // Comprobar si todavía es posible completar el circuito.
        if (isPromising(next, start, graph, visited)) {

            if (findCircuit(
                    next, start, graph, visited,
                    path, totalPositions)) {

                return true;
            }
        }

        // Backtracking: deshacer la decisión.
        path.remove(path.size() - 1);
        visited[next] = false;
    }

    return false;
}


private boolean isPromising(
        int current,
        int start,
        List<List<Integer>> graph,
        boolean[] visited) {

    // Cada posición pendiente necesita al menos
    // dos vecinos disponibles para poder formar el circuito.
    for (int i = 0; i < visited.length; i++) {

        if (visited[i]) {
            continue;
        }

        int availableNeighbors = 0;

        for (int neighbor : graph.get(i)) {

            if (!visited[neighbor]
                    || neighbor == current
                    || neighbor == start) {

                availableNeighbors++;
            }
        }

        if (availableNeighbors < 2) {
            return false;
        }
    }

    // Comprobar que todas las posiciones pendientes
    // siguen siendo alcanzables desde la posición actual.
    return allRemainingReachable(current, graph, visited);
}


private boolean allRemainingReachable(
        int current,
        List<List<Integer>> graph,
        boolean[] visited) {

    boolean[] reachable = new boolean[visited.length];

    Queue<Integer> queue = new ArrayDeque<>();

    queue.add(current);
    reachable[current] = true;

    while (!queue.isEmpty()) {

        int position = queue.poll();

        for (int neighbor : graph.get(position)) {

            if (reachable[neighbor]) {
                continue;
            }

            // No atravesar posiciones ya visitadas.
            if (visited[neighbor]) {
                continue;
            }

            reachable[neighbor] = true;
            queue.add(neighbor);
        }
    }

    for (int i = 0; i < visited.length; i++) {

        if (!visited[i] && !reachable[i]) {
            return false;
        }
    }

    return true;
}


private String getPiece(
        int di1, int dj1,
        int di2, int dj2) {

    Set<String> directions = Set.of(
            di1 + "," + dj1,
            di2 + "," + dj2
    );

    if (directions.equals(Set.of("1,0", "0,1"))) {
        return "F";
    }

    if (directions.equals(Set.of("1,0", "0,-1"))) {
        return "7";
    }

    if (directions.equals(Set.of("-1,0", "0,1"))) {
        return "L";
    }

    if (directions.equals(Set.of("-1,0", "0,-1"))) {
        return "J";
    }

    if (directions.equals(Set.of("-1,0", "1,0"))) {
        return "|";
    }

    if (directions.equals(Set.of("0,-1", "0,1"))) {
        return "-";
    }

    throw new IllegalStateException(
            "Combinación de direcciones inválida"
    );
}

private long getKey(int i, int j) {
    return ((long) i << 32) | (j & 0xffffffffL);
}


}
