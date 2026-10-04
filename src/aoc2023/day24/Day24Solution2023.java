package aoc2023.day24;

import java.util.List;
import java.util.stream.IntStream;

import structure.BaseDay;

public class Day24Solution2023 extends BaseDay{

    private static Long MAX = 400000000000000l;
    private static Long MIN = 200000000000000l;
    private static final double EPSILON = 1e-7;

    @Override
    protected Day24Y2023 getInputData() {
        return Day24Y2023.readDay24Data();   
    }

    @Override
    public void runDaySolution() {
        Day24Y2023 input = getInputData();
        System.out.println("--------------------------PART1--------------------------");
        part1Solution(input);
        System.out.println("--------------------------PART2--------------------------");
        part2Solution(input);
    }

    @Override
    protected void part1Solution(Object input) {
        System.out.println("Solución: " + getNumOfIntersections((Day24Y2023) input));
    }

    private long getNumOfIntersections(Day24Y2023 input) {
        List<FlyingRock> flyingRocks = input.getFlyingRocks();
        return  IntStream.range(0, flyingRocks.size())
            .mapToLong(i->IntStream.range(i+1, flyingRocks.size())
                                    .filter(j-> intersects(flyingRocks.get(i), flyingRocks.get(j)))
                                    .count())
            .sum();
    }

    private Boolean intersects(FlyingRock flyingRock, FlyingRock flyingRock2) {
        double denominator = flyingRock.vx() * flyingRock2.vy() - flyingRock.vy() * flyingRock2.vx();
        if(denominator == 0){
            return false;
        }
        double dx = flyingRock2.x() - flyingRock.x();
        double dy = flyingRock2.y() - flyingRock.y();
        double t = (dx * flyingRock2.vy() - dy * flyingRock2.vx()) / denominator;
        double s = (dx * flyingRock.vy() - dy * flyingRock.vx()) / denominator;
        if(t < 0 || s < 0){
            return false;
        }
        double x = flyingRock.x() + flyingRock.vx() * t;
        double y = flyingRock.y() + flyingRock.vy() * t;
        return x >= MIN && x <= MAX && y >= MIN && y <= MAX;
    }

    @Override
    protected void part2Solution(Object input) {
        System.out.println("Solución: " + getInintialPositionTrayectory((Day24Y2023) input));
    }

    private long getInintialPositionTrayectory(Day24Y2023 input) {
        List<FlyingRock> rocks = input.getFlyingRocks();
        FlyingRock a = rocks.get(0);
        FlyingRock b = rocks.get(1);
        FlyingRock c = rocks.get(2);
        double[][] matrix = new double[6][7];
        int row = 0;
        row = addEquations(matrix, row, a, b);
        addEquations(matrix, row, a, c);
        double[] solution = gaussianElimination(matrix);
        double rx = solution[0];
        double ry = solution[1];
        double rz = solution[2];
        return Math.round(rx + ry + rz);
    }

    private int addEquations(double[][] matrix, int row, FlyingRock rock1, FlyingRock rock2) {
        double dx = rock2.vx() - rock1.vx();
        double dy = rock2.vy() - rock1.vy();
        double dz = rock2.vz() - rock1.vz();
        double px = rock2.x() - rock1.x();
        double py = rock2.y() - rock1.y();
        double pz = rock2.z() - rock1.z();
        double c1 = rock1.y() * rock1.vz() - rock1.z() * rock1.vy() - rock2.y() * rock2.vz() + rock2.z() * rock2.vy();
        double c2 = rock1.z() * rock1.vx() - rock1.x() * rock1.vz() - rock2.z() * rock2.vx() + rock2.x() * rock2.vz();
        double c3 = rock1.x() * rock1.vy() - rock1.y() * rock1.vx() - rock2.x() * rock2.vy() + rock2.y() * rock2.vx();
        matrix[row][0] = 0;
        matrix[row][1] = dz;
        matrix[row][2] = -dy;
        matrix[row][3] = 0;
        matrix[row][4] = -pz;
        matrix[row][5] = py;
        matrix[row][6] = -c1;
        row++;
        matrix[row][0] = -dz;
        matrix[row][1] = 0;
        matrix[row][2] = dx;
        matrix[row][3] = pz;
        matrix[row][4] = 0;
        matrix[row][5] = -px;
        matrix[row][6] = -c2;
        row++;
        matrix[row][0] = dy;
        matrix[row][1] = -dx;
        matrix[row][2] = 0;
        matrix[row][3] = -py;
        matrix[row][4] = px;
        matrix[row][5] = 0;
        matrix[row][6] = -c3;
        return row + 1;
    }

    private double[] gaussianElimination(double[][] matrix) {
        int n = 6;
        for (int column = 0; column < n; column++) {
            int pivotRow = column;
            for (int row = column + 1; row < n; row++) {
                if (Math.abs(matrix[row][column])
                        > Math.abs(matrix[pivotRow][column])) {
                    pivotRow = row;
                }
            }
            double[] temp = matrix[column];
            matrix[column] = matrix[pivotRow];
            matrix[pivotRow] = temp;
            double pivot = matrix[column][column];
            if (Math.abs(pivot) < EPSILON) {
                throw new IllegalStateException(
                        "El sistema no tiene una solución única."
                );
            }
            for (int j = column; j <= n; j++) {
                matrix[column][j] /= pivot;
            }
            for (int row = 0; row < n; row++) {

                if (row == column) {
                    continue;
                }
                double factor = matrix[row][column];
                if (Math.abs(factor) < EPSILON) {
                    continue;
                }
                for (int j = column; j <= n; j++) {
                    matrix[row][j]
                            -= factor * matrix[column][j];
                }
            }
        }
        double[] solution = new double[n];
        for (int i = 0; i < n; i++) {
            solution[i] = matrix[i][n];
        }
        return solution;
    }
    
}
