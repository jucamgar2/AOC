package aoc2026.day10;

class Node {
    final State state;
    final int instructions;
    final int score;

    Node(State state, int instructions, int score) {
        this.state = state;
        this.instructions = instructions;
        this.score = score;
    }
}
