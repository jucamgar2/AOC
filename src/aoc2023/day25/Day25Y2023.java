package aoc2023.day25;

import java.io.BufferedReader;
import java.io.FileReader;

import utils.Graph;

public class Day25Y2023 {
    
    private Graph connections;

    public Graph getConnections() {
        return  this.connections;
    }

    public Day25Y2023(Graph connections) {
        this.connections = connections;
    }

    public static Day25Y2023 readDay25Data() {
        Graph connections = new Graph();
        try (BufferedReader br = new BufferedReader(new FileReader("inputs/2023/Day25Data.txt"))) {
            br.lines().forEach(line->{
                String [] connection = line.split(":");
                String from = connection[0].trim();
                String [] to = connection[1].trim().split(" ");
                connections.addNode(from);
                for(String node: to){
                    connections.addNode(node);
                    connections.addEdge(from, node, "");
                    connections.addEdge(node, from, "");
                }
            });
        }catch(Exception e){
            e.printStackTrace();
        }
        return new Day25Y2023(connections);
    } 
}
