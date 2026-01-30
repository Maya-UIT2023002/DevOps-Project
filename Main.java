import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Add addObj = new Add();
        Sub subObj = new Sub();
        Mul mulObj = new Mul();
        Div divObj = new Div();

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        System.out.println("\n1. Add");
        System.out.println("2. Subtract");
        System.out.println("3. Multiply");
        System.out.println("4. Divide");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.println("Result = " + addObj.add(a, b));
                break;

            case 2:
                System.out.println("Result = " + subObj.sub(a, b));
                break;

            case 3:
                System.out.println("Result = " + mulObj.mul(a, b));
                break;

            case 4:
                System.out.println("Result = " + divObj.div(a, b));
                break;

            default:
                System.out.println("Invalid choice");
        }

        sc.close();
    }
}
