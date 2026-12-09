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

}
