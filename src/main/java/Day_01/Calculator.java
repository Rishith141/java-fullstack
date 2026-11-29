package Day_01;

public class Calculator {

    static int add(int a, int b) {
        return a + b;
    }

    static int subtract(int a, int b) {
        return a - b;
    }

    static int multiply(int a, int b) {
        return a * b;
    }

    static double divide(double a, double b) {
        if (b == 0) {
            System.out.println("Cannot divide by zero");
            return 0;
        }
        return a / b;
    }

    public static void main(String[] args) {

        System.out.println("Addition: " + add(25, 15));

        System.out.println("Subtraction: " + subtract(25, 15));

        System.out.println("Multiplication: " + multiply(25, 15));

        System.out.println("Division: " + divide(25, 5));

    }

    public static class OtpGenerator {

        public static void main(String[] args) {

            int otp = 100000 + (int)(Math.random() * 900000);

            System.out.println("Generated OTP: " + otp);
        }
    }
}
