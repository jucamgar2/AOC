package aoc2026.day10;

import java.util.Arrays;

class State {
    
    final int[] positions;

    State(int[] positions) {
        this.positions = positions.clone();
        Arrays.sort(this.positions);
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) return true;
        if (!(obj instanceof State)) return false;

        State other = (State) obj;

        return Arrays.equals(positions, other.positions);
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(positions);
    }
}
