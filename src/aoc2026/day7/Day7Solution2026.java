package aoc2026.day7;

import java.util.Map;

import structure.BaseDay;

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
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'part2Solution'");
    }
    
}
