package aoc2026.day8;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class Day8Y2026 {

    private Integer passwordStart;

    private Integer passwordLength;

    private String seed;

    public Integer getPasswordStart() {
        return this.passwordStart;
    }

    public void setPasswordStart(Integer passwordStart) {
        this.passwordStart = passwordStart;
    }

    public Integer getPaswordLength() {
        return this.passwordLength;
    }

    public void setPasswordLength(Integer passwordLength) {
        this.passwordLength = passwordLength;
    }

    public String getSeed() {
        return this.seed;
    }

    public void setSeed(String seed) {
        this.seed = seed;
    }

    public Day8Y2026(Integer passwordStart, Integer passwordLength, String seed){
        this.passwordLength = passwordLength;
        this.passwordStart = passwordStart;
        this.seed = seed;
    }

    public static Day8Y2026 readDay8Data() {
        Day8Y2026 input = new Day8Y2026(0, 0, "");
        try (BufferedReader br = new BufferedReader(new FileReader("inputs/2026/Day8Data.txt"))) {
            br.lines().forEach(line->{
                if(line.contains("Password start: ")) {
                    line = line.replace("Password start: ", "");
                    input.setPasswordStart(Integer.parseInt(line));
                }else if(line.contains("Password length: ")) {
                    line = line.replace("Password length: ", "");
                    input.setPasswordLength(Integer.parseInt(line));
                }else {
                    line = line.replace("Seed: ", "");
                    input.setSeed(line);
                }   
            });
        }catch(IOException e){
            e.printStackTrace();
        }
        return input;
    }
    
}
