package aoc2026.day8;

import structure.BaseDay;

public class Day8Solution2026 extends BaseDay{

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
        System.out.println(generatedPassword.toString());
        return generatedPassword.substring(passwordStart - 1, passwordStart + passwordLength - 1);
    }

    @Override
    protected void part2Solution(Object input) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'part2Solution'");
    }

}
