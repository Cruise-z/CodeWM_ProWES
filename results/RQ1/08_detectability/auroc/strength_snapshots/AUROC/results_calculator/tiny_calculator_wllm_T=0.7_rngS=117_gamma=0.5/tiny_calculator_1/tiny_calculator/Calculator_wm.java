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
        String expression = "12.5 + 3.75";
        BigDecimal result = calculator.calculate(expression);
        System.out.println("Result of '" + expression + "' is: " + result);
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
            "12.5 + 3.75",
            "50 - 25.5",
            "7.5 * 4",
            "100 / 3"
        };

        // Expected results
        BigDecimal[] expectedResults = {
            new BigDecimal("30"),
            new BigDecimal("15"),
            new BigDecimal("30"),
            new BigDecimal("50"),
            new BigDecimal("16.25"),
            new BigDecimal("24.5"),
            new BigDecimal("30"),
            new BigDecimal("33.33").setScale(2, RoundingMode.HALF_UP)
        };

        // Run tests
        for (int i = 0; i < testExpressions.length; i++) {
            BigDecimal result = calculate(testExpressions[i]);
            assert result.compareTo(expectedResults[i]) == 0 : "Test failed for expression: " + testExpressions[i];
            System.out.println("Test passed for expression: " + testExpressions[i] + " = " + result);
        }
    }

    /**
     * Method to calculate the result of an arithmetic expression.
     *
     * @param expression The arithmetic expression to evaluate.
     * @return The result of the arithmetic expression.
     * @throws IllegalArgumentException if the expression is invalid or unsupported.
     */
    public BigDecimal calculate(String expression) {
        if (expression == null || expression.isEmpty()) {
            throw new IllegalArgumentException("Expression cannot be null or empty.");
        }

        // Trim whitespace
        expression = expression.trim();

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

        // If no valid operator is found, throw an exception
        throw new IllegalArgumentException("Invalid or unsupported expression: " + expression);
    }

    /**
     * Helper method to perform arithmetic operation based on the given pattern.
     *
     * @param expression The arithmetic expression to evaluate.
     * @param pattern The regex pattern to identify the operator.
     * @param operation The arithmetic operation to perform.
     * @return The result of the arithmetic operation.
     */
    private BigDecimal performOperation(String expression, Pattern pattern, java.util.function.BiFunction<BigDecimal, BigDecimal, BigDecimal> operation) {
        String[] operands = pattern.split(expression);
        if (operands.length != 2) {
            throw new IllegalArgumentException("Invalid expression format: " + expression);
        }

        BigDecimal operand1 = parseBigDecimal(operands[0].trim());
        BigDecimal operand2 = parseBigDecimal(operands[1].trim());

        return operation.apply(operand1, operand2);
    }

    /**
     * Helper method to parse a string into a BigDecimal.
     *
     * @param value The string representation of the number.
     * @return The parsed BigDecimal.
     * @throws NumberFormatException if the string is not a valid representation of a BigDecimal.
     */
    private BigDecimal parseBigDecimal(String value) {
        try {
            return new BigDecimal(value);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid number format: " + value, e);
        }
    }
}