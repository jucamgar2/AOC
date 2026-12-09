package aoc2026.day5;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Day5Y2026 {
    
    private final List<MicrowaveOperation> buttonOptions;

    public List<MicrowaveOperation> getButtonOptions() {
        return this.buttonOptions;
    }

    public Day5Y2026(List<MicrowaveOperation> buttonOptions) {
        this.buttonOptions = buttonOptions;
    }

    public static Day5Y2026 readDay5Data() {
        List<MicrowaveOperation> buttonOptions = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader("inputs/2026/TestDay5.txt"))) {
            br.lines().forEach(line->{
                String[] operations = line.split(" ");
                for(String operation : operations) {
                     MicrowaveOperation microwaveOperation = MicrowaveOperation.getOperation(operation);
                    buttonOptions.add(microwaveOperation);
                }
            });
        }catch(IOException e){
            e.printStackTrace();
        }
        return new Day5Y2026(buttonOptions);
    }
}
