package aoc2026.day5;

public record MicrowaveOperation(String type, Integer value1, Integer value2) {
    
    public static MicrowaveOperation getOperation(String operation){
        operation =  operation.replace("[", "").replace("]", "");
        if(operation.equals("oct")) {
            return new MicrowaveOperation("oct", null, null);
        }else if(operation.equals("bksp")) {
            return new MicrowaveOperation("bksp", null, null);
        }else if(operation.contains("-")) {
            operation = operation.replace(">", "");
            String[] values = operation.split("-");
            return new MicrowaveOperation("-", Integer.parseInt(values[0]), Integer.parseInt(values[1]));
        }else if(operation.contains("/")) {
            operation = operation.replace("/", "");
            return new MicrowaveOperation("/", Integer.parseInt(operation), null);
        }else if(operation.contains("*")) {
            operation = operation.replace("*", "");
            return new MicrowaveOperation("*", Integer.parseInt(operation), null);
        }else{
            return new MicrowaveOperation("put", Integer.parseInt(operation), null);
        }
    }

    public Integer perform(Integer num) {
        switch (type) {
            case "oct":
                return performOct(num);
            case "bksp":
                return performBksp(num);
            case "-":
                return performRepalce(num);
            case "/":
                return performDivision(num);
            case "*":
                return performMultiply(num);
            case "put":
                return performPut(num);
            default:
                return 0;
        }
    }

    private Integer performOct(Integer num) {
        return Integer.parseInt(Integer.toOctalString(num));
    }

    private Integer performBksp(Integer num) {
        String numString = num.toString();
        if(num<10) {
            return 0;
        } else {
            numString = numString.substring(0, numString.length() - 1);
            return Integer.parseInt(numString);
        }
    }

    private Integer performRepalce(Integer num) {
        String numString = num.toString();
        if(numString.contains(value1.toString())) {
            numString = numString.replace(value1.toString(), value2.toString());
            return Integer.parseInt(numString);
        }else{
            return num;
        }
    }

    private Integer performDivision(Integer num) {
        if(num!=0){
            return Math.floorDiv(num, value1);
        }else{
            return 0;
        }
    }

    private Integer performPut(Integer num) {
        return Integer.parseInt(num.toString() + value1);
    }

    private Integer performMultiply(Integer num) {
        return num * value1;
    }

}
