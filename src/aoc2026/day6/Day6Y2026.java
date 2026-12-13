package aoc2026.day6;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

import utils.Graph;

public class Day6Y2026 {
    
    private final Graph graph;

    public Graph getGraph() {
        return this.graph;
    }

    public Day6Y2026(Graph graph){
        this.graph = graph;
    }

    public static Day6Y2026 readDay6Data() {
        Graph graph = new Graph();
        try (BufferedReader br = new BufferedReader(new FileReader("inputs/2026/Day6Data.txt"))) {
            br.lines().forEach(line->{
                String[] nodes = line.split("-");
                String from = nodes[0].trim();
                String[] tos = nodes[1].split(",");
                for(String to: tos) {
                    graph.addNode(from);
                    graph.addNode(to);
                    graph.addEdge(from, to, "-");
                    graph.addEdge(to, from, "-");
                }
            });
        }catch(IOException e){
            e.printStackTrace();
        }
        return new Day6Y2026(graph);
    }
}
