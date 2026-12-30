package aoc2026.day12;

public class Door {
    
    private Direction direction;
    private int row;
    private int col;

    public Door(Direction direction, int row, int col) {
        this.direction = direction;
        this.row = row;
        this.col = col;
    }

    public Direction getDirection() {
        return direction;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }
}
