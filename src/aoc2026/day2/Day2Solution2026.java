package aoc2026.day2;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import structure.BaseDay;

public class Day2Solution2026 extends BaseDay{

    private Map<String, Integer> distancesFromWaypoints;

    @Override
    protected Day2Y2026 getInputData() {
        return  Day2Y2026.readDay2Data();
    }

    @Override
    public void runDaySolution() {
        Day2Y2026 input = getInputData();
        distancesFromWaypoints = getDistancesFromWaypoints();
        System.out.println("--------------------------PART1--------------------------");
        part1Solution(input);
        System.out.println("--------------------------PART2--------------------------");
        part2Solution(input);
    }

    @Override
    protected void part1Solution(Object input) {
        System.out.println("Solución: " + getDistanceToTravel((Day2Y2026) input));
    }

    private Long getDistanceToTravel(Day2Y2026 input) {
        Long distance = 0l;
        String instructions = input.getInstructions();
        char c1 = 'r';
        for(int i = 0; i < instructions.length(); i++) {
            char c2 = instructions.charAt(i);
            String key = c1 + "," + c2;
            distance += distancesFromWaypoints.get(key);
            c1 = c2;
        }
        return distance;
    }

    private Map<String, Integer> getDistancesFromWaypoints() {
        Map<String, Integer> distances = new HashMap<>();
        char[] chars = Day2Y2026.WAIPOINTS.toCharArray();
        for(int i = 0; i < chars.length; i++) {
            for(int j = 0; j < chars.length; j++) {
                char c = chars[i];
                char c2 = chars[j];
                String key = c + "," + c2;
                if(i == j) {
                    distances.put(key, 6);
                }else{
                    if (i < j){
                        distances.put(key, Math.abs(i-j));
                    }else {
                        distances.put(key, 6 - Math.abs(i-j));
                    }
                }
            }
        }
        return distances;
    }

    @Override
    protected void part2Solution(Object input) {
        System.out.println("Solucion: " + getMaxTravel((Day2Y2026) input));
    }

    private Long getMaxTravel(Day2Y2026 input) {
        Long maxDistance = 0l;
        Map<Character, Long> countOfColorInInstructions = getCountOfCharacters(input.getInstructions());
        char c1 = 'r';
        while(!countOfColorInInstructions.isEmpty()) {
            char c2 = getCharWithMaxDistance(countOfColorInInstructions, c1);
            if(c1 == c2) {
                maxDistance += distancesFromWaypoints.get(c1 + "," + c2) * countOfColorInInstructions.get(c1);
                countOfColorInInstructions.remove(c1);
            }else {
                maxDistance += distancesFromWaypoints.get(c1 + "," + c2);
                countOfColorInInstructions.put(c2, countOfColorInInstructions.get(c2) -1);
            }
            
            c1 = c2;
        }
        return maxDistance;
    }

    private Map<Character, Long> getCountOfCharacters(String instructions) {
        return instructions.chars()
                        .mapToObj(c -> (char) c)
                        .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
    }
    
    private char getCharWithMaxDistance(Map<Character,Long> countOfColorInInstructions, char c1) {
        int maxDistance = 0;
        char furthestChar = c1;
        for(Character c2 : countOfColorInInstructions.keySet()) {
            int distance = distancesFromWaypoints.get(c1 + "," + c2);
            if(distance > maxDistance) {
                furthestChar = c2;
                maxDistance = distance;
            }
        }
        return furthestChar;
    }
    
}
