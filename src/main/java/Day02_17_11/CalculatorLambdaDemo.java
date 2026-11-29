
package Day02_17_11;

public class CalculatorLambdaDemo {

    @FunctionalInterface
    interface Operation {
        int calculate(int a, int b);
    }

    public static void main(String[] args) {

        Operation addition = (a, b) -> a + b;
        Operation multiplication = (a, b) -> a * b;
        Operation subtraction = (a, b) -> a - b;    
        Operation division = (a, b) -> a / b;

        System.out.println("Addition: " + addition.calculate(20, 5));
        System.out.println("Multiplication: " + multiplication.calculate(20, 5));
        System.out.println("Subtraction: " + subtraction.calculate(20, 5));
        System.out.println("Division: " + division.calculate(20, 5));
    }
}
