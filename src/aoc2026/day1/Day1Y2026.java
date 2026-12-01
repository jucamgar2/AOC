package aoc2026.day1;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Day1Y2026 {

    private List<Integer> containersIds;

    public List<Integer> getContainersIds() {
        return  this.containersIds;
    }

    public Day1Y2026(List<Integer> containersIds) {
        this.containersIds = containersIds;
    }

    public static Day1Y2026 readDay1Data() {
        List<Integer> containersIds = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader("inputs/2026/Day1Data.txt"))) {
            br.lines().forEach(line->{
                containersIds.add(Integer.valueOf(line));
            });
        }catch(IOException e){
            e.printStackTrace();
        }
        return new Day1Y2026(containersIds);
    }
}
