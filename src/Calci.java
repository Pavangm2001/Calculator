import java.util.Scanner;

public class Calci {

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.println("===Calculator ===");

        System.out.print("Enter first number: ");
        double num1 = s.nextDouble();

        System.out.print("Enter operator (+, -, *, /): ");
        char operator = s.next().charAt(0);

        System.out.print("Enter second number: ");
        double num2 = s.nextDouble();

        double result;

        switch (operator) {
            case '+':
                result = num1 + num2;
                System.out.println("Result: " + result);
                break;

            case '-':
                result = num1 - num2;
                System.out.println("Result: " + result);
                break;

            case '*':
                result = num1 * num2;
                System.out.println("Result: " + result);
                break;

            case '/':
                if (num2 != 0) {
                    result = num1 / num2;
                    System.out.println("Result: " + result);
                } else {
                    try {
                        result = num1 / num2;
                        System.out.println("Exception handled and Result is:" + result);
                    } catch (ArithmeticException e) {
                        e.printStackTrace();
                    }
                }
                break;

            default:
                System.out.println("Invalid operator!");
                break;
        }

    }
}
