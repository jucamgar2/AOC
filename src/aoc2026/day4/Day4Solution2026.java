package aoc2026.day4;

import structure.BaseDay;

public class Day4Solution2026 extends BaseDay{

    @Override
    protected Day4Y2026 getInputData() {
        return Day4Y2026.readDay4Data();
    }

    @Override
    public void runDaySolution() {
        Day4Y2026 input = getInputData();
        System.out.println("--------------------------PART1--------------------------");
        part1Solution(input);
        System.out.println("--------------------------PART2--------------------------");
        part2Solution(input);
    }

    @Override
    protected void part1Solution(Object input) {
        System.out.println("Solución: " + getNumberOfInstructions((Day4Y2026) input));
    }

    private Integer getNumberOfInstructions(Day4Y2026 input) {
        return input.getBarcodes().stream()
                        .mapToInt(this::getMinimumInstructions)
                        .sum();
    }

    private Integer getMinimumInstructions(String barcode) {
        for (int length = 1; length <= barcode.length(); length++) {
            if (isValidLength(barcode, length)) {
                return length;
            }
        }
        return barcode.length();
    }

    private boolean isValidLength(String barcode, int length) {
        char[] instructions = new char[length];
        for(int i = 0; i < barcode.length(); i++) {
            char color = barcode.charAt(i);
            if(color == '?') {
                continue;
            }
            int instructionIndex = i % length;
            if (instructions[instructionIndex] == '\0') {
                instructions[instructionIndex] = color;
            } else if (instructions[instructionIndex] != color) {
                return false;
            }
        }
        return true;
    }

    @Override
    protected void part2Solution(Object input) {
        System.out.println("Solución: " + getInstructionsForBigBarcode((Day4Y2026) input));
    }

    private Integer getInstructionsForBigBarcode(Day4Y2026 input) {
        String barcode = input.getFullBarcode();
        for(int length = 1; length < barcode.length(); length++) {
            if(isValidLength(barcode, length)) {
                return  length;
            }
        }
        return 0;
    }
    
}
