import java.util.Scanner;

public class Division {

    // logic method (NO main logic here)
    public double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Division by zero is not allowed");
        }
        return a / b;
    }

    // minimal main (only input + call)
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        double num1 = sc.nextDouble();

        System.out.print("Enter second number: ");
        double num2 = sc.nextDouble();

        Division d = new Division();
        double result = d.divide(num1, num2);

        System.out.println("Result: " + result);
        sc.close();
    }
}
