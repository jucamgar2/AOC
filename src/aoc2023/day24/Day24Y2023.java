package aoc2023.day24;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class Day24Y2023 {

    private List<FlyingRock> flyingRocks;

    public List<FlyingRock> getFlyingRocks(){
        return this.flyingRocks;
    }

    public Day24Y2023(List<FlyingRock> flyingRocks){
        this.flyingRocks = flyingRocks;
    }

    public static Day24Y2023 readDay24Data(){
        List<FlyingRock> flyingRocks = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader("inputs/2023/Day24Data.txt"))) {
            br.lines().forEach(line->{
                String[] position = line.split("@")[0].trim().split(", ");
                Long x = Long.parseLong(position[0].trim());
                Long y = Long.parseLong(position[1].trim());
                Long z = Long.parseLong(position[2].trim());
                String[] speeds = line.split("@")[1].trim().split(", ");
                Long vx = Long.parseLong(speeds[0].trim());
                Long vy = Long.parseLong(speeds[1].trim());
                Long vz = Long.parseLong(speeds[2].trim());
                flyingRocks.add(new FlyingRock(x, y, z, vx, vy, vz));
            });
        }catch(Exception e){
            e.printStackTrace();
        }
        return new Day24Y2023(flyingRocks);
    }
    
}
