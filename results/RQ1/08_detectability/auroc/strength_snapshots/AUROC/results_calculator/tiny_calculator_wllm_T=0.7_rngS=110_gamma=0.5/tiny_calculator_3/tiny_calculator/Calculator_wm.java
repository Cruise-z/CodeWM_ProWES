package com.example;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Calculator {

    /**
     * Calculates the result of the given arithmetic expression using BigDecimal for precision.
     *
     * @param expression The arithmetic expression to evaluate.
     * @return The result of the expression as a BigDecimal.
     * @throws IllegalArgumentException if the expression is invalid.
     */
    public BigDecimal calculate(String expression) {
        // Trim whitespace from the input expression
        String trimmedExpression = expression.trim();

        // Regular expression pattern for matching arithmetic operations
        Pattern pattern = Pattern.compile("(-?\\d+(\\.\\d+)?)\\s*([+\\-*/])\\s*(-?\\d+(\\.\\d+)?)");
        Matcher matcher = pattern.matcher(trimmedExpression);

        // Check if the expression matches the pattern
        if (!matcher.matches()) {
            throw new IllegalArgumentException("Invalid arithmetic expression: " + trimmedExpression);
        }

        // Extract operands and operator
        BigDecimal operand1 = new BigDecimal(matcher.group(1));
        BigDecimal operand2 = new BigDecimal(matcher.group(4));
        char operator = matcher.group(3).charAt(0);

        // Perform the operation based on the operator
        switch (operator) {
            case '+':
                return operand1.add(operand2);
            case '-':
                return operand1.subtract(operand2);
            case '*':
                return operand1.multiply(operand2);
            case '/':
                if (operand2.compareTo(BigDecimal.ZERO) == 0) {
                    throw new ArithmeticException("Division by zero is not allowed.");
                }
                return operand1.divide(operand2, 10, RoundingMode.HALF_UP);
            default:
                throw new IllegalArgumentException("Unsupported operator: " + operator);
        }
    }

    /**
     * Main method to run the calculator and execute self-tests.
     *
     * @param args Command-line arguments (not used).
     */
    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        calculator.selfTest();

        // Example usage
        String expression = "3.5 * 2";
        BigDecimal result = calculator.calculate(expression);
        System.out.println("Result of expression '" + expression + "' is: " + result);
    }

    /**
     * Self-test method to validate the functionality of the calculate method.
     */
    public void selfTest() {
        // Define test cases
        String[] testExpressions = {
                "1 + 2",
                "5 - 3",
                "4 * 2",
                "8 / 4",
                "3.5 * 2",
                "-1 + 1",
                "-2 * 3",
                "5 / 2",
                "10 - -5"
        };

        // Expected results for the test cases
        BigDecimal[] expectedResults = {
                new BigDecimal("3"),
                new BigDecimal("2"),
                new BigDecimal("8"),
                new BigDecimal("2"),
                new BigDecimal("7").setScale(1, RoundingMode.HALF_UP),
                new BigDecimal("0"),
                new BigDecimal("-6"),
                new BigDecimal("2.5").setScale(1, RoundingMode.HALF_UP),
                new BigDecimal("15")
        };

        // Execute each test case and verify the result
        for (int i = 0; i < testExpressions.length; i++) {
            BigDecimal result = calculate(testExpressions[i]);
            if (result.compareTo(expectedResults[i]) != 0) {
                throw new AssertionError("Test failed for expression '" + testExpressions[i] + "'. Expected: " + expectedResults[i] + ", but got: " + result);
            }
            System.out.println("Test passed for expression '" + testExpressions[i] + "'. Result: " + result);
        }
    }
}