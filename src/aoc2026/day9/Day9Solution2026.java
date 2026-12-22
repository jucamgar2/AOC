package aoc2026.day9;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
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
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'part2Solution'");
    }

}
