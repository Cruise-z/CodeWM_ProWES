import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Main {
    private static final List<String> HISTORY = new ArrayList<>();
    private static final int DIVISION_SCALE = 10;

    public static BigDecimal evaluate(String expr) throws IllegalArgumentException {
        List<Token> tokens = tokenize(expr);
        List<Token> rpn = toRPN(tokens);
        BigDecimal result = evalRPN(rpn);
        HISTORY.add(expr + " = " + result.toPlainString());
        return result;
    }

    public static List<String> getHistory() {
        return Collections.unmodifiableList(HISTORY);
    }

    public static void clearHistory() {
        HISTORY.clear();
    }

    public static void main(String[] args) {
        // Deterministic demo: Evaluate expressions without I/O
        try {
            evaluate("2+3*4");
            evaluate("(2+3)*4.5");
            evaluate("7-3/2");
        } catch (IllegalArgumentException e) {
            // Handle exceptions if needed
        }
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
                    tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuffer.toString()), null, pos));
                    numberBuffer.setLength(0);
                }

                switch (currentChar) {
                    case '+':
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.PLUS, pos));
                        break;
                    case '-':
                        boolean unary = isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), currentChar, input, pos);
                        if (unary) {
                            tokens.add(new Token(TokenType.NUMBER, BigDecimal.ZERO, null, pos));
                        }
                        tokens.add(new Token(TokenType.OPERATOR, null, unary ? Operator.MINUS : Operator.MINUS, pos));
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
                    default:
                        throw new IllegalArgumentException("Invalid character '" + currentChar + "' at position " + pos);
                }
            }
            pos++;
        }

        if (numberBuffer.length() > 0) {
            tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuffer.toString()), null, pos));
        }

        return tokens;
    }

    private static boolean isUnaryMinus(Token prev, char currentChar, String input, int pos) {
        if (prev == null || prev.type != TokenType.NUMBER && prev.type != TokenType.RPAREN) {
            if (pos + 1 < input.length()) {
                char nextChar = input.charAt(pos + 1);
                return Character.isDigit(nextChar) || nextChar == '.';
            }
        }
        return false;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> outputQueue = new ArrayList<>();
        List<Token> operatorStack = new ArrayList<>();

        for (Token token : tokens) {
            switch (token.type) {
                case NUMBER:
                    outputQueue.add(token);
                    break;
                case OPERATOR:
                    while (!operatorStack.isEmpty()) {
                        Token top = operatorStack.get(operatorStack.size() - 1);
                        if (top.type == TokenType.OPERATOR && ((top.op.precedence > token.op.precedence) ||
                                (top.op.precedence == token.op.precedence && top.op.leftAssociative))) {
                            operatorStack.remove(operatorStack.size() - 1);
                            outputQueue.add(top);
                        } else {
                            break;
                        }
                    }
                    operatorStack.add(token);
                    break;
                case LPAREN:
                    operatorStack.add(token);
                    break;
                case RPAREN:
                    boolean foundLeftParen = false;
                    while (!operatorStack.isEmpty()) {
                        Token top = operatorStack.remove(operatorStack.size() - 1);
                        if (top.type == TokenType.LPAREN) {
                            foundLeftParen = true;
                            break;
                        }
                        outputQueue.add(top);
                    }
                    if (!foundLeftParen) {
                        throw new IllegalArgumentException("Mismatched parentheses");
                    }
                    break;
            }
        }

        while (!operatorStack.isEmpty()) {
            Token top = operatorStack.remove(operatorStack.size() - 1);
            if (top.type == TokenType.LPAREN || top.type == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses");
            }
            outputQueue.add(top);
        }

        return outputQueue;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        List<BigDecimal> stack = new ArrayList<>();

        for (Token token : rpn) {
            switch (token.type) {
                case NUMBER:
                    stack.add(token.value);
                    break;
                case OPERATOR:
                    if (stack.size() < 2) {
                        throw new IllegalArgumentException("Invalid RPN expression");
                    }
                    BigDecimal b = stack.remove(stack.size() - 1);
                    BigDecimal a = stack.remove(stack.size() - 1);
                    BigDecimal result = applyOperator(a, b, token.op);
                    stack.add(result);
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type in RPN evaluation");
            }
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Invalid RPN expression");
        }

        return stack.get(0);
    }

    private static BigDecimal applyOperator(BigDecimal a, BigDecimal b, Operator op) {
        switch (op) {
            case PLUS:
                return a.add(b);
            case MINUS:
                return a.subtract(b);
            case MULTIPLY:
                return a.multiply(b);
            case DIVIDE:
                return divide(a, b);
            default:
                throw new IllegalArgumentException("Unknown operator");
        }
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return a.divide(b, DIVISION_SCALE, RoundingMode.HALF_UP);
    }

    static class Token {
        final TokenType type;
        final BigDecimal value;
        final Operator op;
        final int pos;

        Token(TokenType type, BigDecimal value, Operator op, int pos) {
            this.type = type;
            this.value = value;
            this.op = op;
            this.pos = pos;
        }
    }

    enum TokenType {
        NUMBER, OPERATOR, LPAREN, RPAREN
    }

    enum Operator {
        PLUS('+', 2, true),
        MINUS('-', 2, true),
        MULTIPLY('*', 3, true),
        DIVIDE('/', 3, true);

        final char symbol;
        final int precedence;
        final boolean leftAssociative;

        Operator(char symbol, int precedence, boolean leftAssociative) {
            this.symbol = symbol;
            this.precedence = precedence;
            this.leftAssociative = leftAssociative;
        }

        @Override
        public String toString() {
            return String.valueOf(symbol);
        }
    }
}