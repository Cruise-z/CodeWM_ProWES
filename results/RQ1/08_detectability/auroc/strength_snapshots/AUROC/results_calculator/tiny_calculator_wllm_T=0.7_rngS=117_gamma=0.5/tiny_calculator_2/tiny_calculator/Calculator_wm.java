package com.example;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.regex.Pattern;

public class Calculator {

    // Define supported operators and their corresponding patterns
    private static final Pattern ADDITION_PATTERN = Pattern.compile("\\+");
    private static final Pattern SUBTRACTION_PATTERN = Pattern.compile("-");
    private static final Pattern MULTIPLICATION_PATTERN = Pattern.compile("\\*");
    private static final Pattern DIVISION_PATTERN = Pattern.compile("/");

    /**
     * Main method to execute the calculator application.
     *
     * @param args Command line arguments (not used).
     */
    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        calculator.selfTest();
        
        // Example usage
        String expression = "3.5 + 2.1";
        BigDecimal result = calculator.calculate(expression);
        System.out.println("Result of expression '" + expression + "' is: " + result);
    }

    /**
     * Method to perform self-tests on the calculator.
     */
    public void selfTest() {
        // Test cases
        String[] testExpressions = {
            "10 + 20",
            "30 - 15",
            "5 * 6",
            "100 / 2",
            "3.5 + 2.1",
            "7.8 - 3.4",
            "2.5 * 4",
            "10.0 / 2.5"
        };

        // Expected results
        BigDecimal[] expectedResults = {
            new BigDecimal("30"),
            new BigDecimal("15"),
            new BigDecimal("30"),
            new BigDecimal("50"),
            new BigDecimal("5.6").setScale(1, RoundingMode.HALF_UP),
            new BigDecimal("4.4").setScale(1, RoundingMode.HALF_UP),
            new BigDecimal("10"),
            new BigDecimal("4")
        };

        // Perform tests
        for (int i = 0; i < testExpressions.length; i++) {
            BigDecimal result = calculate(testExpressions[i]);
            assert result.compareTo(expectedResults[i]) == 0 : "Test failed for expression: " + testExpressions[i];
        }
        System.out.println("All tests passed.");
    }

    /**
     * Method to evaluate an arithmetic expression.
     *
     * @param expression The arithmetic expression to evaluate.
     * @return The result of the expression as a BigDecimal.
     * @throws IllegalArgumentException if the expression is invalid.
     */
    public BigDecimal calculate(String expression) {
        if (expression == null || expression.trim().isEmpty()) {
            throw new IllegalArgumentException("Expression cannot be null or empty.");
        }

        // Trim spaces
        expression = expression.replaceAll("\\s+", "");

        // Check for addition
        if (ADDITION_PATTERN.matcher(expression).find()) {
            return performOperation(expression, ADDITION_PATTERN, BigDecimal::add);
        }

        // Check for subtraction
        if (SUBTRACTION_PATTERN.matcher(expression).find()) {
            return performOperation(expression, SUBTRACTION_PATTERN, BigDecimal::subtract);
        }

        // Check for multiplication
        if (MULTIPLICATION_PATTERN.matcher(expression).find()) {
            return performOperation(expression, MULTIPLICATION_PATTERN, BigDecimal::multiply);
        }

        // Check for division
        if (DIVISION_PATTERN.matcher(expression).find()) {
            return performOperation(expression, DIVISION_PATTERN, (a, b) -> a.divide(b, 10, RoundingMode.HALF_UP));
        }

        // If no operator is found, assume it's a single number
        try {
            return new BigDecimal(expression);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid expression: " + expression, e);
        }
    }

    /**
     * Helper method to perform arithmetic operations.
     *
     * @param expression The arithmetic expression.
     * @param pattern The regex pattern for the operator.
     * @param operation The operation to perform.
     * @return The result of the operation.
     * @throws IllegalArgumentException if the expression is invalid.
     */
    private BigDecimal performOperation(String expression, Pattern pattern, java.util.function.BiFunction<BigDecimal, BigDecimal, BigDecimal> operation) {
        String[] operands = pattern.split(expression, 2);
        if (operands.length != 2) {
            throw new IllegalArgumentException("Invalid expression: " + expression);
        }
        BigDecimal leftOperand = new BigDecimal(operands[0]);
        BigDecimal rightOperand = new BigDecimal(operands[1]);
        return operation.apply(leftOperand, rightOperand);
    }
}