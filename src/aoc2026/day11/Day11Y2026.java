package aoc2026.day11;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Day11Y2026 {
    
    private List<AccOperation> operations;

    public List<AccOperation> getOperations() {
        return  this.operations;
    }

    public Day11Y2026(List<AccOperation> operations) {
        this.operations = operations;
    }

    public static Day11Y2026 readDay11Data() {
        List<AccOperation> operations = new ArrayList<>();
         try (BufferedReader br = new BufferedReader(new FileReader("inputs/2026/TestDay11.txt"))) {
            br.lines().forEach(line->{
                line = line.replace("acc = ", "");
                String conditionType = null;
                Integer conditionValue = null;
                String operationType = null;
                Integer operationValue = null;
                if(line.contains(" if ")) {
                    String condition = line.split(" if ")[1];
                    if(condition.contains(">")){
                        conditionType = ">";
                        conditionValue = Integer.parseInt(line.split(" > ")[1].trim());
                    }else{
                        conditionType = "<";
                        conditionValue = Integer.parseInt(line.split(" < ")[1].trim());
                    }
                    line = line.split(" if ")[0];
                }
                if(line.contains("+")){
                    operationType = "+";
                    operationValue = Integer.parseInt(line.split(" \\+ ")[1]);
                }else{
                    operationType = "-";
                    operationValue = Integer.parseInt(line.split(" - ")[0]);
                }
                AccOperation operation = new AccOperation(operationType, operationValue, conditionType, conditionValue);
                operations.add(operation);
            });
        }catch(IOException e){
            e.printStackTrace();
        }
        return new Day11Y2026(operations);
    }
}
