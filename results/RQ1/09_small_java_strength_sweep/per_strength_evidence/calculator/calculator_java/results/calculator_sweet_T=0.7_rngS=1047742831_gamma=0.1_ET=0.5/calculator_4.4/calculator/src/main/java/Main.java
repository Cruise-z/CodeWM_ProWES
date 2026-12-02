import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EmptyStackException;
import java.util.List;
import java.util.Stack;

class Main {
    private static final int DIVISION_SCALE = 10;
    private static final RoundingMode ROUNDING_MODE = RoundingMode.HALF_UP;
    private static final List<String> HISTORY = new ArrayList<>();

    public static BigDecimal evaluate(String expr) throws IllegalArgumentException {
        List<Token> tokens = tokenize(expr);
        List<Token> rpn = toRPN(tokens);
        BigDecimal result = evalRPN(rpn);
        HISTORY.add(expr + " = " + result.toPlainString());
        return result;
    }

    public static List<String> getHistory() {
        return new ArrayList<>(HISTORY);
    }

    public static void clearHistory() {
        HISTORY.clear();
    }

    public static void main(String[] args) {
        // Example usage without any I/O
        evaluate("2+3*4");
        evaluate("(2+3)*4.5");
        evaluate("3-(-1)");
        evaluate("3/(3-3)");
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder numberBuffer = new StringBuilder();
        int pos = 0;

        while (pos < input.length()) {
            char currentChar = input.charAt(pos);

            if (Character.isDigit(currentChar) || currentChar == '.') {
                numberBuffer.append(currentChar);
            } else {
                if (numberBuffer.length() > 0) {
                    String numberStr = numberBuffer.toString();
                    try {
                        BigDecimal numberValue = new BigDecimal(numberStr);
                        tokens.add(new Token(TokenType.NUMBER, numberValue, null, pos - numberStr.length()));
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("Malformed number starting at position " + (pos - numberStr.length()), e);
                    }
                    numberBuffer.setLength(0);
                }

                switch (currentChar) {
                    case '+':
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.PLUS, pos));
                        break;
                    case '-':
                        boolean unaryMinus = isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), currentChar);
                        if (unaryMinus) {
                            numberBuffer.append('-');
                        } else {
                            tokens.add(new Token(TokenType.OPERATOR, null, Operator.MINUS, pos));
                        }
                        break;
                    case '*':
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.MULTIPLY, pos));
                        break;
                    case '/':
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.DIVIDE, pos));
                        break;
                    case '(':
                        tokens.add(new Token(TokenType.LPAREN, null, null, pos));
                        break;
                    case ')':
                        tokens.add(new Token(TokenType.RPAREN, null, null, pos));
                        break;
                    case ' ':
                        // Ignore spaces
                        break;
                    default:
                        throw new IllegalArgumentException("Invalid character '" + currentChar + "' at position " + pos);
                }
            }
            pos++;
        }

        if (numberBuffer.length() > 0) {
            String numberStr = numberBuffer.toString();
            try {
                BigDecimal numberValue = new BigDecimal(numberStr);
                tokens.add(new Token(TokenType.NUMBER, numberValue, null, input.length() - numberStr.length()));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Malformed number starting at position " + (input.length() - numberStr.length()), e);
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
                    while (!operatorStack.isEmpty() && operatorStack.peek().type == TokenType.OPERATOR) {
                        Token o2 = operatorStack.peek();
                        boolean leftAssociative = token.op.leftAssociative;
                        boolean hasHigherPrecedence = token.op.precedence > o2.op.precedence;
                        boolean hasEqualPrecedenceAndLeftAssociative = token.op.precedence == o2.op.precedence && leftAssociative;

                        if (hasHigherPrecedence || hasEqualPrecedenceAndLeftAssociative) {
                            break;
                        }

                        outputQueue.add(operatorStack.pop());
                    }
                    operatorStack.push(token);
                    break;
                case LPAREN:
                    operatorStack.push(token);
                    break;
                case RPAREN:
                    while (!operatorStack.isEmpty() && operatorStack.peek().type != TokenType.LPAREN) {
                        outputQueue.add(operatorStack.pop());
                    }
                    if (operatorStack.isEmpty()) {
                        throw new IllegalArgumentException("Mismatched parentheses: ')' at position " + token.pos);
                    }
                    operatorStack.pop(); // Pop left parenthesis

                    // If operator stack is not empty and the top is a function, pop it
                    // Note: No functions supported in this implementation
                    break;
            }
        }

        while (!operatorStack.isEmpty()) {
            Token o = operatorStack.pop();
            if (o.type == TokenType.LPAREN || o.type == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses: '(' at position " + o.pos);
            }
            outputQueue.add(o);
        }

        return outputQueue;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Stack<BigDecimal> stack = new Stack<>();

        for (Token token : rpn) {
            switch (token.type) {
                case NUMBER:
                    stack.push(token.value);
                    break;
                case OPERATOR:
                    if (stack.size() < 2) {
                        throw new IllegalArgumentException("Insufficient operands for operator at position " + token.pos);
                    }
                    BigDecimal b = stack.pop();
                    BigDecimal a = stack.pop();
                    BigDecimal result;

                    switch (token.op) {
                        case PLUS:
                            result = a.add(b);
                            break;
                        case MINUS:
                            result = a.subtract(b);
                            break;
                        case MULTIPLY:
                            result = a.multiply(b);
                            break;
                        case DIVIDE:
                            if (b.compareTo(BigDecimal.ZERO) == 0) {
                                throw new IllegalArgumentException("Division by zero at position " + token.pos);
                            }
                            result = divide(a, b);
                            break;
                        default:
                            throw new IllegalArgumentException("Unknown operator at position " + token.pos);
                    }

                    stack.push(result);
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type at position " + token.pos);
            }
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Invalid expression: too many operands");
        }

        return stack.pop();
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        if (prev == null || prev.type != TokenType.NUMBER && prev.type != TokenType.RPAREN) {
            return true;
        }
        return false;
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        return a.divide(b, DIVISION_SCALE, ROUNDING_MODE);
    }

    private static class Token {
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

    private enum TokenType {
        NUMBER, OPERATOR, LPAREN, RPAREN
    }

    private enum Operator {
        PLUS('+', 1, true),
        MINUS('-', 1, true),
        MULTIPLY('*', 2, true),
        DIVIDE('/', 2, true);

        char symbol;
        int precedence;
        boolean leftAssociative;

        Operator(char symbol, int precedence, boolean leftAssociative) {
            this.symbol = symbol;
            this.precedence = precedence;
            this.leftAssociative = leftAssociative;
        }
    }
}