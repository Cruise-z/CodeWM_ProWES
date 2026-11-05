package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.Arrays;
import java.util.List;

public class Calculator {

    private static final MathContext MATH_CONTEXT = MathContext.DECIMAL128;

    public BigDecimal calculate(String expression) {
        if (expression == null || expression.isEmpty()) {
            throw new IllegalArgumentException("Expression cannot be null or empty");
        }

        try {
            // Simple expression parser and evaluator
            String[] tokens = expression.split("\\s+");
            List<String> validOperators = Arrays.asList("+", "-", "*", "/");

            if (tokens.length != 3) {
                throw new IllegalArgumentException("Invalid expression format. Expected: operand1 operator operand2");
            }

            BigDecimal operand1 = new BigDecimal(tokens[0], MATH_CONTEXT);
            BigDecimal operand2 = new BigDecimal(tokens[2], MATH_CONTEXT);
            String operator = tokens[1];

            if (!validOperators.contains(operator)) {
                throw new IllegalArgumentException("Invalid operator. Supported operators: +, -, *, /");
            }

            switch (operator) {
                case "+":
                    return operand1.add(operand2, MATH_CONTEXT);
                case "-":
                    return operand1.subtract(operand2, MATH_CONTEXT);
                case "*":
                    return operand1.multiply(operand2, MATH_CONTEXT);
                case "/":
                    if (operand2.compareTo(BigDecimal.ZERO) == 0) {
                        throw new ArithmeticException("Division by zero");
                    }
                    return operand1.divide(operand2, MATH_CONTEXT);
                default:
                    throw new IllegalArgumentException("Unexpected error");
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid number format in expression", e);
        }
    }

    public void selfTest() {
        List<String> testExpressions = Arrays.asList(
                "10 + 5",
                "10 - 5",
                "10 * 5",
                "10 / 5",
                "123.456 + 789.012",
                "123.456 - 789.012",
                "123.456 * 789.012",
                "123.456 / 789.012"
        );

        for (String expression : testExpressions) {
            BigDecimal result = calculate(expression);
            System.out.println("Expression: " + expression + " = " + result);
        }

        try {
            calculate("10 / 0"); // This should throw an exception
        } catch (ArithmeticException e) {
            System.out.println("Caught expected exception: " + e.getMessage());
        }

        try {
            calculate("invalid + 5"); // This should throw an exception
        } catch (IllegalArgumentException e) {
            System.out.println("Caught expected exception: " + e.getMessage());
        }

        try {
            calculate("10 invalid 5"); // This should throw an exception
        } catch (IllegalArgumentException e) {
            System.out.println("Caught expected exception: " + e.getMessage());
        }

        try {
            calculate("10 + 5 + 5"); // This should throw an exception
        } catch (IllegalArgumentException e) {
            System.out.println("Caught expected exception: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        calculator.selfTest();

        if (args.length > 0) {
            String expression = String.join(" ", args);
            BigDecimal result = calculator.calculate(expression);
            System.out.println("Result: " + result);
        }
    }
}