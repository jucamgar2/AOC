package aoc2026.day4;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Day4Y2026 {

    private final List<String> barcodes;

    public List<String> getBarcodes() {
        return this.barcodes;
    }

    public Day4Y2026(List<String> barcodes) {
        this.barcodes = barcodes;
    }

    public String getFullBarcode() {
        return String.join("", barcodes);
    }

    public static  Day4Y2026 readDay4Data() {
        List<String> barcodes = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader("inputs/2026/TestDay4.txt"))) {
            br.lines().forEach(line->{
                barcodes.add(line);
            });
        }catch(IOException e){
            e.printStackTrace();
        }
        return new Day4Y2026(barcodes);
    }
    
}
