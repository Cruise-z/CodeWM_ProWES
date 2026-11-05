import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.List;

public class Calculator {

    /**
     * Calculates the result of the given arithmetic expression.
     *
     * @param expression A string representing the arithmetic expression.
     * @return A BigDecimal representing the result of the expression.
     * @throws IllegalArgumentException if the expression is invalid.
     */
    public BigDecimal calculate(String expression) {
        // Trim whitespace and split by operators
        String[] tokens = expression.split("(?=[+\\-*/])|(?<=[+\\-*/])");
        List<String> tokenList = Arrays.asList(tokens);

        // Check for empty or invalid input
        if (tokenList.isEmpty() || tokenList.size() % 2 == 0) {
            throw new IllegalArgumentException("Invalid expression: " + expression);
        }

        // Initialize result with the first operand
        BigDecimal result = parseNumber(tokenList.get(0));

        // Iterate through the list and apply operators
        for (int i = 1; i < tokenList.size(); i += 2) {
            String operator = tokenList.get(i);
            BigDecimal nextOperand = parseNumber(tokenList.get(i + 1));

            switch (operator) {
                case "+":
                    result = result.add(nextOperand);
                    break;
                case "-":
                    result = result.subtract(nextOperand);
                    break;
                case "*":
                    result = result.multiply(nextOperand);
                    break;
                case "/":
                    result = result.divide(nextOperand, 10, RoundingMode.HALF_UP);
                    break;
                default:
                    throw new IllegalArgumentException("Invalid operator: " + operator);
            }
        }

        return result;
    }

    /**
     * Parses a string into a BigDecimal number.
     *
     * @param numberStr A string representing a number.
     * @return A BigDecimal representation of the number.
     * @throws NumberFormatException if the string cannot be parsed as a number.
     */
    private BigDecimal parseNumber(String numberStr) {
        try {
            return new BigDecimal(numberStr.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid number: " + numberStr, e);
        }
    }

    /**
     * Main method to run the calculator application.
     *
     * @param args Command line arguments.
     */
    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        calculator.selfTest();

        // Example usage
        String expression = "3.5 + 4.2 * 2 - 1.1 / 0.5";
        System.out.println("Expression: " + expression);
        System.out.println("Result: " + calculator.calculate(expression));
    }

    /**
     * Runs self-tests to validate the calculator's functionality.
     */
    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
                "3 + 4",
                "10 - 2",
                "5 * 6",
                "8 / 2",
                "3.5 + 4.2 * 2 - 1.1 / 0.5",
                "100 - 50 * 2 + 25 / 5"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
                new BigDecimal("7"),
                new BigDecimal("8"),
                new BigDecimal("30"),
                new BigDecimal("4"),
                new BigDecimal("11.8"),
                new BigDecimal("50")
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            BigDecimal result = calculate(testExpressions.get(i));
            BigDecimal expectedResult = expectedResults.get(i);
            if (!result.equals(expectedResult)) {
                throw new AssertionError("Test failed for expression: " + testExpressions.get(i) +
                        ". Expected: " + expectedResult + ", but got: " + result);
            }
            System.out.println("Test passed for expression: " + testExpressions.get(i) + ". Result: " + result);
        }
    }
}