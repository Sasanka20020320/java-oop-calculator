import java.util.InputMismatchException;
import java.util.Scanner;

// Handles user input and program flow
public class CalculatorApp {

    private static Scanner scanner = new Scanner(System.in);
    private static Calculator calculator = new Calculator();

    public static void main(String[] args) {

        char choice = 'y';

        while (choice == 'y' || choice == 'Y') {

            try {
                int num1 = getNumber("Enter your first number: ");
                char operator = getOperator();
                int num2 = getNumber("Enter your second number: ");

                double result = calculator.calculate(num1, num2, operator);
                System.out.println("Result: " + result);
            }
            catch (ArithmeticException | IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }

            System.out.print("Do you want to continue? (y/n): ");
            choice = scanner.next().charAt(0);
        }

        scanner.close();
        System.out.println("Calculator exited.");
    }

    // Read integer safely
    private static int getNumber(String message) {
        while (true) {
            try {
                System.out.print(message);
                return scanner.nextInt();
            }
            catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a number.");
                scanner.next();
            }
        }
    }

    // Read and validate operator
    private static char getOperator() {
        while (true) {
            System.out.print("Enter the operator (+, -, *, /): ");
            char operator = scanner.next().charAt(0);

            if (operator == '+' || operator == '-' || operator == '*' || operator == '/') {
                return operator;
            }

            System.out.println("Invalid operator!");
        }
    }
}
