package aoc2026.day7;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import structure.BaseDay;
import utils.Position;

public class Day7Solution2026 extends BaseDay{

    @Override
    protected Day7Y2026 getInputData() {
        return Day7Y2026.readDay7Data();
    }

    @Override
    public void runDaySolution() {
        Day7Y2026 input = getInputData();
        System.out.println("--------------------------PART1--------------------------");
        part1Solution(input);
        System.out.println("--------------------------PART2--------------------------");
        part2Solution(input);
    }

    @Override
    protected void part1Solution(Object input) {
        System.out.println("Solución: " + findShovel((Day7Y2026) input));
    }

    private String findShovel(Day7Y2026 input) {
        Map<String, Location> citiesAndLocations = input.getCitiesAndLocations();
        Location shovel = calculatePosition("SHOVEL", citiesAndLocations);
        return shovel.x() + "," + shovel.y();
    }

    private Location calculatePosition(String locationName, Map<String, Location> citiesAndLocations) {
        Location location = citiesAndLocations.get(locationName);
        switch (location.type()) {
            case "BETWEEN":
                Location reference1 = calculatePosition(location.cityA(), citiesAndLocations);
                Location reference2 = calculatePosition(location.cityB(), citiesAndLocations);
                Integer x = (reference1.x() + reference2.x())/2;
                Integer y = (reference1.y() + reference2.y())/2;
                Location newLocation = new Location("AT", x, y, location.cityA(), location.cityB());
                citiesAndLocations.put(locationName, newLocation);
                return newLocation;
            case "FROM":
                Location reference = calculatePosition(location.cityA(), citiesAndLocations);
                Location newLocationAt = new Location("AT", reference.x() + location.x(), reference.y() + location.y(), location.cityA(), location.cityB());
                citiesAndLocations.put(locationName, newLocationAt);
                return newLocationAt;
            default:
                return location;
        }
    }

    @Override
    protected void part2Solution(Object input) {
        System.out.println("Solución: " + findX((Day7Y2026) input));
    }

    private String findX(Day7Y2026 input) {
        Map<String, Position> knownPositions = calculatePositions(input.getFullCitiesAndLocations());
        Position x = knownPositions.getOrDefault("X", new Position(0, 0, "X"));
        return x.getI() + "," + x.getJ();    
    }

    private Map<String, Position> calculatePositions(Map<String,List<Location>> fullCitiesAndLocations) {
        Map<String, Position> knownPositions = new HashMap<>();
        getKnownPositions(fullCitiesAndLocations, knownPositions);
        boolean hasChanges = true;
        while(hasChanges){
            hasChanges = false;
            for(String city: fullCitiesAndLocations.keySet()) {
                for(Location location: fullCitiesAndLocations.get(city)) {
                    hasChanges = calculateFrom(knownPositions, hasChanges, city, location);
                    hasChanges = calculateBetween(knownPositions, hasChanges, city, location);
                }
            }
        }
        return knownPositions;   
    }

    private boolean calculateBetween(Map<String, Position> knownPositions, boolean hasChanges, String city,
            Location location) {
        if(location.type().equals("BETWEEN")) {
            String c = city;
            String a = location.cityA();
            String b = location.cityB();
            Position posC = knownPositions.get(c);
            Position posA = knownPositions.get(a);
            Position posB = knownPositions.get(b);
            if (posA != null && posB != null && posC == null) {
                Position newPosition = new Position((posA.getI() + posB.getI()) / 2, (posA.getJ() + posB.getJ()) / 2, c);
                knownPositions.put(c, newPosition);
                hasChanges = true;
            } else if (posA != null && posC != null && posB == null) {
                Position newPosition = new Position(2 * posC.getI() - posA.getI(), 2 * posC.getJ() - posA.getJ(), b);
                knownPositions.put(b, newPosition);
                hasChanges = true;
            } else if (posB != null && posC != null && posA == null) {
                Position newPosition = new Position(2 * posC.getI() - posB.getI(), 2 * posC.getJ() - posB.getJ(), a);
                knownPositions.put(a, newPosition);
                hasChanges = true;
            }
        }
        return hasChanges;
    }

    private boolean calculateFrom(Map<String, Position> knownPositions, boolean hasChanges, String city,
            Location location) {
        if(location.type().equals("FROM")) {
            String a = city;
            String b = location.cityA();
            Position posA = knownPositions.get(a);
            Position posB = knownPositions.get(b);
            if (posA != null && posB == null) {
                Position newPosition = new Position(posA.getI() - location.x(), posA.getJ() - location.y(), b);
                knownPositions.put(b, newPosition);
                hasChanges = true;
            } else if (posA == null && posB != null) {
                Position newPosition = new Position(posB.getI() + location.x(), posB.getJ() + location.y(), a);
                knownPositions.put(a, newPosition);
                hasChanges = true;
            }
        }
        return hasChanges;
    }

    private void getKnownPositions(Map<String, List<Location>> fullCitiesAndLocations, Map<String, Position> knownPositions) {
        for(String city: fullCitiesAndLocations.keySet()) {
            for(Location location: fullCitiesAndLocations.get(city)) {
                if(location.type().equals("AT")) {
                    knownPositions.put(city, new Position(location.x(), location.y(), city));
                }
            }
        }
    }
    
}
