package aoc2026.day7;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class Day7Y2026 {
    
    private final Map<String, Location> citiesAndLocations;

    public Map<String, Location> getCitiesAndLocations() {
        return this.citiesAndLocations;
    }

    public Day7Y2026(Map<String, Location> citiesAndLocations) {
        this.citiesAndLocations = citiesAndLocations;
    }

    public static Day7Y2026 readDay7Data(){
        Map<String, Location> citiesAndLocations = new HashMap<>();
        try (BufferedReader br = new BufferedReader(new FileReader("inputs/2026/TestDay7.txt"))) {
            br.lines().forEach(line->{
                String[] cityAndLocation = line.split(" is ");
                Location location = readLocation(cityAndLocation[1]);
                citiesAndLocations.put(cityAndLocation[0], location);
            });
        }catch(IOException e){
            e.printStackTrace();
        }
        return new Day7Y2026(citiesAndLocations);
    }

    private static Location readLocation(String coords) {
        if(coords.contains("between")) {
            return readBeetween(coords);
        }else if(coords.contains("from")) {
            return readFrom(coords);
        }else {
            return readAt(coords);
        }
    }

    private static Location readAt(String coords) {
        String[] coord = coords.replace("at ", "").split(",");
        return new Location("AT",Integer.parseInt(coord[0]), Integer.parseInt(coord[1]), null, null);
    }

    private static Location readFrom(String coords) {
        String[] refs = coords.split(" from ");
        String[] coord = refs[0].split(",");
        return new Location("FROM", Integer.parseInt(coord[0]), Integer.parseInt(coord[1]), refs[1], null);
    }

    private static Location readBeetween(String coords) {
        String[] cities = coords.replace("between ", "").split(" and ");
        return new Location("BETWEEN", null, null, cities[0], cities[1]);
    }
}
