
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;

class Main {
    private static final int DIVISION_SCALE = 10;
    private static final List<String> HISTORY = new ArrayList<>();

    enum TokenType {
        NUMBER, OPERATOR, LPAREN, RPAREN
    }

    enum Operator {
        PLUS('+', 1, true),
        MINUS('-', 1, true),
        MULTIPLY('*', 2, true),
        DIVIDE('/', 2, true);

        private final char symbol;
        private final int precedence;
        private final boolean leftAssociative;

        Operator(char symbol, int precedence, boolean leftAssociative) {
            this.symbol = symbol;
            this.precedence = precedence;
            this.leftAssociative = leftAssociative;
        }

        static Operator forSymbol(char symbol) {
            for (Operator op : Operator.values()) {
                if (op.symbol == symbol) {
                    return op;
                }
            }
            return null;
        }
    }

    static class Token {
        TokenType type;
        BigDecimal value;
        Operator op;
        int pos;

        Token(TokenType type, BigDecimal value, Operator op, int pos) {
            this.type = type;
            this.value = value;
            this.op = op;
            this.pos = pos;
        }
    }

    public static BigDecimal evaluate(String expr) throws IllegalArgumentException {
        List<Token> tokens = tokenize(expr);
        List<Token> rpn = toRPN(tokens);
        BigDecimal result = evalRPN(rpn);
        HISTORY.add(expr + " = " + result.toPlainString());
        return result;
    }

    public static List<String> getHistory() {
        return Collections.unmodifiableList(new ArrayList<>(HISTORY));
    }

    public static void clearHistory() {
        HISTORY.clear();
    }

    public static void main(String[] args) {
        // Deterministic demo
        evaluate("2+3*4");
        evaluate("(2+3)*4.5");
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder numberBuffer = new StringBuilder();
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            if (Character.isWhitespace(c)) {
                continue;
            }
            if (isDigit(c) || c == '.') {
                numberBuffer.append(c);
            } else if (Operator.forSymbol(c) != null || c == '(' || c == ')') {
                if (numberBuffer.length() > 0) {
                    try {
                        tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuffer.toString()), null, i - numberBuffer.length()));
                        numberBuffer.setLength(0);
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("Invalid number: " + numberBuffer.toString(), e);
                    }
                }
                if (c == '+' || (c == '-' && isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), input.charAt(i + 1)))) {
                    tokens.add(new Token(TokenType.OPERATOR, null, Operator.PLUS, i));
                } else if (c == '-') {
                    tokens.add(new Token(TokenType.OPERATOR, null, Operator.MINUS, i));
                } else if (c == '*') {
                    tokens.add(new Token(TokenType.OPERATOR, null, Operator.MULTIPLY, i));
                } else if (c == '/') {
                    tokens.add(new Token(TokenType.OPERATOR, null, Operator.DIVIDE, i));
                } else if (c == '(') {
                    tokens.add(new Token(TokenType.LPAREN, null, null, i));
                } else if (c == ')') {
                    tokens.add(new Token(TokenType.RPAREN, null, null, i));
                } else {
                    throw new IllegalArgumentException("Invalid character '" + c + "' at position " + i);
                }
            } else {
                throw new IllegalArgumentException("Invalid character '" + c + "' at position " + i);
            }
        }
        if (numberBuffer.length() > 0) {
            try {
                tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuffer.toString()), null, input.length() - numberBuffer.length()));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Invalid number: " + numberBuffer.toString(), e);
            }
        }
        return tokens;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> outputQueue = new ArrayList<>();
        Stack<Token> operatorStack = new Stack<>();

        for (Token token : tokens) {
            switch (token.type) {
                case NUMBER:
                    outputQueue.add(token);
                    break;
                case OPERATOR:
                    while (!operatorStack.isEmpty()) {
                        Token o2 = operatorStack.peek();
                        if ((o2.type != TokenType.OPERATOR) ||
                                ((token.op.leftAssociative && token.op.precedence <= o2.op.precedence) ||
                                 (!token.op.leftAssociative && token.op.precedence < o2.op.precedence))) {
                            outputQueue.add(operatorStack.pop());
                        } else {
                            break;
                        }
                    }
                    operatorStack.push(token);
                    break;
                case LPAREN:
                    operatorStack.push(token);
                    break;
                case RPAREN:
                    while (!operatorStack.isEmpty()) {
                        Token o2 = operatorStack.pop();
                        if (o2.type != TokenType.LPAREN) {
                            outputQueue.add(o2);
                        } else {
                            break;
                        }
                    }
                    if (operatorStack.isEmpty()) {
                        throw new IllegalArgumentException("Mismatched parentheses");
                    }
                    break;
            }
        }

        while (!operatorStack.isEmpty()) {
            Token o2 = operatorStack.pop();
            if (o2.type == TokenType.LPAREN || o2.type == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses");
            }
            outputQueue.add(o2);
        }

        return outputQueue;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Stack<BigDecimal> operandStack = new Stack<>();

        for (Token token : rpn) {
            switch (token.type) {
                case NUMBER:
                    operandStack.push(token.value);
                    break;
                case OPERATOR:
                    BigDecimal b = operandStack.pop();
                    BigDecimal a = operandStack.pop();
                    switch (token.op) {
                        case PLUS:
                            operandStack.push(a.add(b));
                            break;
                        case MINUS:
                            operandStack.push(a.subtract(b));
                            break;
                        case MULTIPLY:
                            operandStack.push(a.multiply(b));
                            break;
                        case DIVIDE:
                            operandStack.push(divide(a, b));
                            break;
                    }
                    break;
            }
        }

        if (operandStack.size() != 1) {
            throw new IllegalArgumentException("Invalid expression");
        }

        return operandStack.pop();
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.equals(BigDecimal.ZERO)) {
            throw new IllegalArgumentException("Division by zero");
        }
        return a.divide(b, DIVISION_SCALE, RoundingMode.HALF_UP);
    }

    private static boolean isDigit(char c) {
        return Character.isDigit(c) || c == '.';
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return prev == null || prev.type != TokenType.NUMBER && prev.type != TokenType.RPAREN;
    }
}