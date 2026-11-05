package com.example;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Calculator {

    private static final MathContext MATH_CONTEXT = MathContext.DECIMAL128;

    public BigDecimal calculate(String expression) {
        // Trim the input expression
        expression = expression.trim();

        // Regular expression for matching numbers and operators
        String regex = "(\\d+(\\.\\d*)?)|([+\\-*/])";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(expression);

        // Use a stack to handle the operations
        java.util.Stack<BigDecimal> values = new java.util.Stack<>();
        java.util.Stack<Character> operators = new java.util.Stack<>();

        while (matcher.find()) {
            String token = matcher.group();
            if (isNumber(token)) {
                values.push(new BigDecimal(token, MATH_CONTEXT));
            } else if (isOperator(token.charAt(0))) {
                while (!operators.isEmpty() && hasPrecedence(token.charAt(0), operators.peek())) {
                    values.push(applyOperation(operators.pop(), values.pop(), values.pop()));
                }
                operators.push(token.charAt(0));
            }
        }

        // Apply remaining operations in the stack
        while (!operators.isEmpty()) {
            values.push(applyOperation(operators.pop(), values.pop(), values.pop()));
        }

        return values.pop();
    }

    private boolean isNumber(String token) {
        return token.matches("\\d+(\\.\\d*)?");
    }

    private boolean isOperator(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/';
    }

    private boolean hasPrecedence(char op1, char op2) {
        if ((op1 == '*' || op1 == '/') && (op2 == '+' || op2 == '-')) {
            return false;
        }
        return true;
    }

    private BigDecimal applyOperation(char operator, BigDecimal b, BigDecimal a) {
        switch (operator) {
            case '+':
                return a.add(b, MATH_CONTEXT);
            case '-':
                return a.subtract(b, MATH_CONTEXT);
            case '*':
                return a.multiply(b, MATH_CONTEXT);
            case '/':
                if (b.compareTo(BigDecimal.ZERO) == 0) {
                    throw new ArithmeticException("Division by zero");
                }
                return a.divide(b, MATH_CONTEXT);
        }
        return BigDecimal.ZERO;
    }

    public void selfTest() {
        // Define test cases
        String[] expressions = {
            "3 + 5",
            "10 - 2",
            "4 * 6",
            "20 / 4",
            "3 + 5 * 2 - 8 / 4",
            "100.5 + 200.25",
            "500 - 250.75",
            "10 * 10 * 10",
            "1000 / 25 / 2",
            "3.5 * 2 + 4.5 / 1.5"
        };

        // Expected results
        BigDecimal[] expectedResults = {
            new BigDecimal("8"),
            new BigDecimal("8"),
            new BigDecimal("24"),
            new BigDecimal("5"),
            new BigDecimal("11"),
            new BigDecimal("300.75"),
            new BigDecimal("249.25"),
            new BigDecimal("1000"),
            new BigDecimal("20"),
            new BigDecimal("11")
        };

        // Run tests
        for (int i = 0; i < expressions.length; i++) {
            BigDecimal result = calculate(expressions[i]);
            if (result.compareTo(expectedResults[i]) != 0) {
                System.err.println("Test failed for expression: " + expressions[i] +
                                   ". Expected: " + expectedResults[i] +
                                   ", but got: " + result);
            } else {
                System.out.println("Test passed for expression: " + expressions[i]);
            }
        }
    }

    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        calculator.selfTest();

        // Example of user input
        String userInput = "3 + 5 * 2";
        BigDecimal result = calculator.calculate(userInput);
        System.out.println("Result of expression '" + userInput + "' is: " + result);
    }
}