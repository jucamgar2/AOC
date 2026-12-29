package aoc2026.day11;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class AccRangeUtils {
    
    public static List<AccRange> normalize(List<AccRange> ranges) {
        if (ranges.isEmpty()) {
            return new ArrayList<>();
        }
        ranges.sort(Comparator.comparingLong(AccRange::min));
        List<AccRange> result = new ArrayList<>();
        AccRange current = ranges.get(0);
        for (int i = 1; i < ranges.size(); i++) {
            AccRange next = ranges.get(i);
            boolean overlaps = next.min() <= current.max();
            boolean adjacent = current.max() != Long.MAX_VALUE && next.min() == current.max() + 1;
            if (overlaps || adjacent) {
                current = new AccRange(current.min(), Math.max(current.max(), next.max()));
            } else {
                result.add(current);
                current = next;
            }
        }
        result.add(current);
        return result;
    }
    
}
