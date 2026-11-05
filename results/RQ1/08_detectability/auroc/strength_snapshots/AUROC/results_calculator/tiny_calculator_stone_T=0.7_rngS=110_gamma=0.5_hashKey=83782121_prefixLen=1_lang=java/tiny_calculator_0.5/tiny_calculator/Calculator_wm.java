package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Arrays;
import java.util.List;

public class Calculator {

    private static final MathContext MATH_CONTEXT = MathContext.DECIMAL128;

    public BigDecimal calculate(String expression) {
        // Basic implementation for addition, subtraction, multiplication, division
        String[] tokens = expression.split(" ");
        if (tokens.length != 3) {
            throw new IllegalArgumentException("Invalid expression format");
        }

        BigDecimal leftOperand = new BigDecimal(tokens[0], MATH_CONTEXT);
        BigDecimal rightOperand = new BigDecimal(tokens[2], MATH_CONTEXT);
        String operator = tokens[1];

        switch (operator) {
            case "+":
                return leftOperand.add(rightOperand, MATH_CONTEXT);
            case "-":
                return leftOperand.subtract(rightOperand, MATH_CONTEXT);
            case "*":
                return leftOperand.multiply(rightOperand, MATH_CONTEXT);
            case "/":
                return leftOperand.divide(rightOperand, MATH_CONTEXT);
            default:
                throw new UnsupportedOperationException("Unsupported operation: " + operator);
        }
    }

    public void main(String[] args) {
        selfTest();
        if (args.length == 1) {
            try {
                BigDecimal result = calculate(args[0]);
                System.out.println("Result: " + result);
            } catch (Exception e) {
                System.err.println("Error: " + e.getMessage());
            }
        } else {
            System.out.println("Usage: java Calculator \"<operand1> <operator> <operand2>\"");
        }
    }

    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
            "1.1 + 2.2",
            "5.5 - 3.3",
            "4.4 * 2.5",
            "10.0 / 2.0"
        );

        List<BigDecimal> expectedResults = Arrays.asList(
            new BigDecimal("3.3"),
            new BigDecimal("2.2"),
            new BigDecimal("11.0"),
            new BigDecimal("5.0")
        );

        for (int i = 0; i < testExpressions.size(); i++) {
            BigDecimal result = calculate(testExpressions.get(i));
            assert result.compareTo(expectedResults.get(i)) == 0 : 
                "Test failed for expression: " + testExpressions.get(i) + ". Expected: " + expectedResults.get(i) + ", but got: " + result;
        }

        System.out.println("All tests passed.");
    }

    public static void main(String[] args) {
        new Calculator().main(args);
    }
}