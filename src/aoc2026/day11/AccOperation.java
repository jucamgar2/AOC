package aoc2026.day11;

import java.util.ArrayList;
import java.util.List;

record AccOperation(String operation, Long value, String conditionType, Long conditionValue) {
    
    long perform(long acc) {
        if(this.conditionType() == null || isConditionReached(acc)) {
            return performOperation(acc);
        }
        return acc;
    }

    private long performOperation(long acc) {
        if(this.operation().equals("+")) {
            return this.value() + acc;
        } else {
            return this.value() - acc;
        }
    }

    private boolean isConditionReached(long acc) {
        if (this.conditionType().equals(">")) {
            return acc > this.conditionValue();
        }else{
            return acc < this.conditionValue();
        }
    }

    List<AccRange> getPreviousRanges(List<AccRange> ranges) {
        List<AccRange> result = new ArrayList<>();
        List<AccRange> executed = new ArrayList<>();
        for (AccRange range : ranges) {
            if (operation.equals("+")) {
                executed.add(new AccRange(range.min() - value, range.max() - value));
            } else {
                executed.add(new AccRange(value - range.max(), value - range.min()));
            }
        }
        if (conditionType == null) {
            result.addAll(executed);
        } else if (conditionType.equals("<")) {
            if (conditionValue != Long.MIN_VALUE) {
                result.addAll(clipUpper(executed, conditionValue - 1));
            }
        } else {
            if (conditionValue != Long.MAX_VALUE) {
                result.addAll(clipLower(executed, conditionValue + 1));
            }
        }
        if (conditionType != null) {
            if (conditionType.equals("<")) {
                result.addAll(clipLower(ranges, conditionValue));
            } else {
                result.addAll(clipUpper(ranges, conditionValue));
            }
        }
        return result;
    }

    private List<AccRange> clipUpper(List<AccRange> ranges, long upper) {
        List<AccRange> result = new ArrayList<>();
        for (AccRange range : ranges) {
            if (range.min() <= upper) {
                result.add(new AccRange(range.min(),Math.min(range.max(), upper)));
            }
        }
        return result;
    }

    private List<AccRange> clipLower(List<AccRange> ranges, long lower) {
        List<AccRange> result = new ArrayList<>();
        for (AccRange range : ranges) {
            if (range.max() >= lower) {
                result.add(new AccRange(Math.max(range.min(), lower),range.max()));
            }
        }
        return result;
    }
}
