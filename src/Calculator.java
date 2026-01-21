// Business logic class
public class Calculator {

    public double calculate(int num1, int num2, char operator) {

        switch (operator) {
            case '+':
                return num1 + num2;

            case '-':
                return num1 - num2;

            case '*':
                return num1 * num2;

            case '/':
                if (num2 == 0) {
                    throw new ArithmeticException("Division by zero is not allowed");
                }
                return (double) num1 / num2;

            default:
                throw new IllegalArgumentException("Invalid operator");
        }
    }
}
