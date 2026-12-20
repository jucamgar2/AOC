package aoc2026.day8;

import structure.BaseDay;

public class Day8Solution2026 extends BaseDay{

    private static final long PART_2_OFFSET = 100_000_000_000_000L;

    @Override
    protected Day8Y2026 getInputData() {
        return Day8Y2026.readDay8Data();
    }

    @Override
    public void runDaySolution() {
        Day8Y2026 input = getInputData();
        System.out.println("--------------------------PART1--------------------------");
        part1Solution(input);
        System.out.println("--------------------------PART2--------------------------");
        part2Solution(input);
    }

    @Override
    protected void part1Solution(Object input) {
        System.out.println("Solución: " + getPassword((Day8Y2026)input));
    }

    private String getPassword(Day8Y2026 input) {
        Integer passwordStart = input.getPasswordStart();
        Integer passwordLength = input.getPaswordLength();
        String seed = input.getSeed();
        StringBuilder generatedPassword = new StringBuilder(seed);
        int steps = 0;
        while(generatedPassword.length() < passwordLength + passwordStart) {
            StringBuilder toAdd = new StringBuilder(generatedPassword.substring(steps, steps + steps +1));
            generatedPassword.append(toAdd.reverse()); 
            steps ++;
        }
        return generatedPassword.substring(passwordStart - 1, passwordStart + passwordLength - 1);
    }

    @Override
    protected void part2Solution(Object input) {
        System.out.println("Solución: " + getNewPassword((Day8Y2026) input));
    }

    private String getNewPassword(Day8Y2026 input) {
        String seed = input.getSeed();
        long passwordStart = input.getPasswordStart() + PART_2_OFFSET - 1;
        long targetLength = passwordStart + input.getPaswordLength();
        long step = 0;
        long currentLength = seed.length();
        while (currentLength < targetLength) {
            step++;
            currentLength += step;
        }
        StringBuilder password = new StringBuilder();
        for (long i = passwordStart; i < targetLength; i++) {
            password.append(getChar(seed, i, step));
        }
        return password.toString();
    }

    private char getChar(String seed, long index, long step) {
        while (step > 0) {
            if (index < seed.length()) {
                return seed.charAt((int) index);
            }
            long previousLength = seed.length() + (step - 1) * step / 2;
            if (index < previousLength) {
                step = findStep(seed.length(), index, step - 1);
                continue;
            }
            index = 2 * step - 2 - (index - previousLength);
            step--;
        }
        return seed.charAt((int) index);
    }

    private long findStep(long seedLength, long index, long maxStep) {
        long low = 1;
        long high = maxStep;
        long result = 0;
        while (low <= high) {
            long mid = low + (high - low) / 2;
            long previousLength = seedLength + (mid - 1) * mid / 2;
            if (previousLength <= index) {
                result = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return result;
    }

}
