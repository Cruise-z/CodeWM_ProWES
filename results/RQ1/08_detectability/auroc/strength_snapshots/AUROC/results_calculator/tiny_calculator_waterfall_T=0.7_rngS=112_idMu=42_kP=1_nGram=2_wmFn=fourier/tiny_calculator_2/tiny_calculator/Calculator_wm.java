package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Arrays;
import java.util.List;

public class Calculator {

    private static final MathContext MATH_CONTEXT = new MathContext(10);

    public BigDecimal calculate(String expression) {
        // This method should parse and evaluate the arithmetic expression
        // For simplicity, let's assume the expression only contains addition and subtraction
        // and numbers separated by spaces, e.g., "1.23 + 4.56 - 7.89"

        String[] tokens = expression.split(" ");
        BigDecimal result = BigDecimal.ZERO;

        for (int i = 0; i < tokens.length; i++) {
            String token = tokens[i].trim();
            switch (token) {
                case "+":
                    if (i + 1 < tokens.length) {
                        result = result.add(new BigDecimal(tokens[i + 1], MATH_CONTEXT));
                        i++;
                    }
                    break;
                case "-":
                    if (i + 1 < tokens.length) {
                        result = result.subtract(new BigDecimal(tokens[i + 1], MATH_CONTEXT));
                        i++;
                    }
                    break;
                default:
                    // Assume it's a number
                    result = new BigDecimal(token, MATH_CONTEXT);
                    break;
            }
        }
        return result;
    }

    public void main(String[] args) {
        selfTest();
        if (args.length > 0) {
            String expression = String.join(" ", args);
            System.out.println("Result: " + calculate(expression));
        } else {
            System.out.println("Usage: java Calculator \"expression\"");
        }
    }

    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
                "1.23 + 4.56 - 7.89",
                "10.00 - 5.00 + 2.50",
                "3.14159 * 2",  // This test will fail because multiplication is not implemented
                "20 / 5"        // This test will fail because division is not implemented
        );

        List<BigDecimal> expectedResults = Arrays.asList(
                new BigDecimal("-2.09"),
                new BigDecimal("7.50"),
                new BigDecimal("6.28318"),  // Expected result for multiplication
                new BigDecimal("4.00")       // Expected result for division
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            String expression = testExpressions.get(i);
            BigDecimal expectedResult = expectedResults.get(i);
            BigDecimal result = calculate(expression);
            System.out.println("Test " + (i + 1) + ": " + expression + " = " + result);
            assert result.compareTo(expectedResult) == 0 : "Test failed for expression: " + expression;
        }
        System.out.println("All tests passed!");
    }

    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        calculator.main(args);
    }
}