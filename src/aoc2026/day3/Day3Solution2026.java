package aoc2026.day3;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import structure.BaseDay;
import utils.Position;
import utils.PositionBoard;

public class Day3Solution2026 extends BaseDay{

    @Override
    protected Day3Y2026 getInputData() {
        return Day3Y2026.readDay3Data();
    }

    @Override
    public void runDaySolution() {
        Day3Y2026 input = getInputData();
        System.out.println("--------------------------PART1--------------------------");
        part1Solution(input);
        System.out.println("--------------------------PART2--------------------------");
        part2Solution(input);
    }

    @Override
    protected void part1Solution(Object input) {
        System.out.println("Solución: " + getNumOfSquaresInMap((Day3Y2026) input));
    }

    private Integer getNumOfSquaresInMap(Day3Y2026 input) {
        PositionBoard map = input.getMap();
        int maxI = map.getMaxI();
        int numOfSquares = 0;
        for(int i = 0; i < maxI; i++) {
            List<Position> treesInLine = new ArrayList<>(map.getPositionsInLine(i).stream()
                                .filter(x->x.getValue().equals(Day3Y2026.TREE))
                                .sorted(Comparator.comparing(Position::getJ))
                                .toList());
            if(treesInLine.size() < 2) {
                continue;
            }
            numOfSquares += getNumOfSquaresForLine(map, treesInLine, i);
        }
        return  numOfSquares;
    }

    private Integer getNumOfSquaresForLine(PositionBoard map, List<Position> treesInLine, int i) {
        int squares = 0;
        while (!treesInLine.isEmpty()) {
            Position p = treesInLine.get(0);
            treesInLine.remove(0);
            for (Position p2 : treesInLine) {
                int diffJ = p2.getJ() - p.getJ();
                Position p3 = map.getPosition(i + diffJ, p.getJ());
                if (!isATree(p3)) {
                    continue;
                }
                Position p4 = map.getPosition(i + diffJ, p2.getJ());
                if (isATree(p4)) {
                    squares++;
                }
            }
        }
        return squares;
    }

    private boolean isATree(Position p) {
        return p != null && p.getValue().equals(Day3Y2026.TREE);
    }

    @Override
    protected void part2Solution(Object input) {
        System.out.println("Solución: " + getFullNumOfSquares((Day3Y2026) input));
    }

    private Integer getFullNumOfSquares(Day3Y2026 input) {
        Integer numOfSquares = 0;
        List<Position> trees = input.getMap().getPositions().stream()
                                .filter(x->x.getValue()
                                .equals(Day3Y2026.TREE))
                                .toList();
        Integer numOfTrees = trees.size();
        for(int i = 0; i < numOfTrees; i++) {
            Position tree1 = trees.get(i);
            for(int j = i + 1; j < numOfTrees; j++) {
                Position tree2 = trees.get(j);
                int dx = tree2.getI() - tree1.getI();
                int dy = tree2.getJ() - tree1.getJ();
                int row3 = tree1.getI() + tree2.getI() - dy;
                int col3 = tree1.getJ() + tree2.getJ() + dx;
                int row4 = tree1.getI() + tree2.getI() + dy;
                int col4 = tree1.getJ() + tree2.getJ() - dx;
                if (row3 % 2 != 0 || col3 % 2 != 0 ||
                    row4 % 2 != 0 || col4 % 2 != 0) {
                    continue;
                }
                row3 /= 2;
                col3 /= 2;
                row4 /= 2;
                col4 /= 2;
                Position p3 = input.getMap().getPosition(row3, col3);
                Position p4 = input.getMap().getPosition(row4, col4);
                if (p3 != null && p4 != null && p3.getValue().equals(Day3Y2026.TREE) &&
                    p4.getValue().equals(Day3Y2026.TREE)) {
                    numOfSquares++;
                }
            }
        }
        return numOfSquares/2;
    }
        
}
