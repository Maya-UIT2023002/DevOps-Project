public class Division {

    // Existing functions like addition, subtraction, etc.

    // Division function
    public static double divide(double a, double b) {
        if (b == 0) {
            System.out.println("Error: Division by zero!");
            return 0; // or throw an exception if you prefer
        }
        return a / b;
    }

    public static void main(String[] args) {
        // Example usage
        double num1 = 10;
        double num2 = 2;

        double result = divide(num1, num2);
        System.out.println(num1 + " / " + num2 + " = " + result);

        // Example with zero
        double zeroDiv = divide(num1, 0);
        System.out.println(num1 + " / 0 = " + zeroDiv);
    }
}
