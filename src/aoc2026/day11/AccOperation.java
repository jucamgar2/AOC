package aoc2026.day11;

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
}
