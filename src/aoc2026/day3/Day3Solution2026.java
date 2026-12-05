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
            while(!treesInLine.isEmpty()) {
                Position p = treesInLine.get(0);
                treesInLine.remove(0);
                for(Position p2: treesInLine) {
                    int diffJ = p2.getJ() - p.getJ();
                    Position p3 = map.getPosition(i+diffJ, p.getJ());
                    if(p3 == null || !p3.getValue().equals(Day3Y2026.TREE)) {
                        continue;
                    }
                    Position p4 = map.getPosition(i + diffJ, p2.getJ());
                    if(p4 != null && p4.getValue().equals(Day3Y2026.TREE)) {
                        numOfSquares ++;
                    }
                }

            }
        }
        return  numOfSquares;
    }

    @Override
    protected void part2Solution(Object input) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'part2Solution'");
    }
        
}
