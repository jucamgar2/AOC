package aoc2026.day5;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Day5Y2026 {
    
    private final List<String> buttonOptions;

    public List<String> getButtonOptions() {
        return this.buttonOptions;
    }

    public Day5Y2026(List<String> buttonOptions) {
        this.buttonOptions = buttonOptions;
    }

    public static Day5Y2026 readDay5Data() {
        List<String> buttonOptions = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader("inputs/2026/TestDay5.txt"))) {
            br.lines().forEach(buttonOptions::add);
        }catch(IOException e){
            e.printStackTrace();
        }
        return new Day5Y2026(buttonOptions);
    }
}
