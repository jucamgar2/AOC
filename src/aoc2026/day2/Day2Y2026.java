package aoc2026.day2;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Day2Y2026 {
    
    protected static String WAIPOINTS = "roygbv";

    private String instructions;

    public String getInstructions() {
        return  this.instructions;
    }

    public Day2Y2026(String instructions) {
        this.instructions = instructions;
    }

    public static Day2Y2026 readDay2Data() {
        StringBuilder instructions = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new FileReader("inputs/2026/TestDay2.txt"))) {
            br.lines().forEach(line->{
                instructions.append(line);
            });
        }catch(IOException e){
            e.printStackTrace();
        }
        return  new Day2Y2026(instructions.toString());
    }

}
