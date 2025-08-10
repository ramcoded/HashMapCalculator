import java.util.HashMap;

public class Calculator {
    private int num1;
    private int num2;
    private int operation;

    public Calculator() {
        this.num1 = num1;
        this.num2 = num2;
        this.operation = operation;
    }

    public int getNum1() {
        return num1;
    }

    public int getNum2() {
        return num2;
    }

    public int getOperation() {
        return operation;
    }

    public String calculate(int num1, int num2, int operation) {
        int sum = num1 + num2;
        int subtraction = num1 - num2;
        int multiplication = num1 * num2;
        int divide = num1 / num2;
        int remainder = num1 % num2;

        HashMap<Integer, String> calculateMap = new HashMap<>();
        calculateMap.put(1, "Addition");
        calculateMap.put(2, "Subtraction");
        calculateMap.put(3, "Multiplication");
        calculateMap.put(4, "Division");
        calculateMap.put(5, "Remainder");

        switch(calculateMap.get(operation)) {
            case "Addition":
                return "Sum: " + sum;
            case "Subtraction":
                return "Subtraction: " + subtraction;
            case "Multiplication":
                return "Multiplication: " + multiplication;
            case "Division":
                return "Division: " + divide;
            case "Remainder":
                return "Remainder: " + remainder;
            default:
                return "Invalid Operation";
        }
    }

}
