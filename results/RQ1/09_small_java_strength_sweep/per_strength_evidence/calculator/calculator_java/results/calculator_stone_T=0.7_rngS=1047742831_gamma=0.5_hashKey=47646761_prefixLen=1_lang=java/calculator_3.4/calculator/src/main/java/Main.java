import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;

public class Main {
    private static final List<String> HISTORY = new ArrayList<>();
    private static final Map<Operator, Integer> PRECEDENCE_MAP = new EnumMap<>(Operator.class);

    static {
        PRECEDENCE_MAP.put(Operator.PLUS, 1);
        PRECEDENCE_MAP.put(Operator.MINUS, 1);
        PRECEDENCE_MAP.put(Operator.MULTIPLY, 2);
        PRECEDENCE_MAP.put(Operator.DIVIDE, 2);
    }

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
        try {
            // Deterministic demo evaluations
            evaluate("2+3*4");
            evaluate("(2+3)*4.5");
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        int pos = 0;
        while (pos < input.length()) {
            char currentChar = input.charAt(pos);
            if (Character.isWhitespace(currentChar)) {
                pos++;
            } else if (Character.isDigit(currentChar) || currentChar == '.') {
                StringBuilder sb = new StringBuilder();
                while (pos < input.length() && (Character.isDigit(input.charAt(pos)) || input.charAt(pos) == '.')) {
                    sb.append(input.charAt(pos));
                    pos++;
                }
                try {
                    tokens.add(new Token(TokenType.NUMBER, new BigDecimal(sb.toString()), null, pos));
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Invalid number format: " + sb.toString(), e);
                }
            } else if (isOperator(currentChar)) {
                Operator op = Operator.fromSymbol(currentChar);
                tokens.add(new Token(TokenType.OPERATOR, null, op, pos));
                pos++;
            } else if (currentChar == '(') {
                tokens.add(new Token(TokenType.LPAREN, null, null, pos));
                pos++;
            } else if (currentChar == ')') {
                tokens.add(new Token(TokenType.RPAREN, null, null, pos));
                pos++;
            } else {
                throw new IllegalArgumentException("Invalid character at position " + pos + ": " + currentChar);
            }
        }
        return tokens;
    }

    private static boolean isOperator(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/';
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        if (prev == null || prev.type != TokenType.NUMBER && prev.type != TokenType.RPAREN) {
            return currentChar == '-';
        }
        return false;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> outputQueue = new ArrayList<>();
        Stack<Token> opStack = new Stack<>();

        for (int i = 0; i < tokens.size(); i++) {
            Token token = tokens.get(i);
            switch (token.type) {
                case NUMBER:
                    outputQueue.add(token);
                    break;
                case OPERATOR:
                    if (isUnaryMinus(i > 0 ? tokens.get(i - 1) : null, token.op.symbol)) {
                        throw new IllegalArgumentException("Unary minus not supported in this position");
                    }
                    while (!opStack.isEmpty() && opStack.peek().type == TokenType.OPERATOR &&
                            ((PRECEDEDENCE_MAP.get(opStack.peek().op) > PRECEDENCE_MAP.get(token.op))
                                    || (PRECEDEDENCE_MAP.get(opStack.peek().op) == PRECEDENCE_MAP.get(token.op) && token.op.leftAssociative))) {
                        outputQueue.add(opStack.pop());
                    }
                    opStack.push(token);
                    break;
                case LPAREN:
                    opStack.push(token);
                    break;
                case RPAREN:
                    while (!opStack.isEmpty() && opStack.peek().type != TokenType.LPAREN) {
                        if (opStack.isEmpty()) {
                            throw new IllegalArgumentException("Mismatched parentheses");
                        }
                        outputQueue.add(opStack.pop());
                    }
                    if (!opStack.isEmpty() && opStack.peek().type == TokenType.LPAREN) {
                        opStack.pop();
                    } else {
                        throw new IllegalArgumentException("Mismatched parentheses");
                    }
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type: " + token.type);
            }
        }

        while (!opStack.isEmpty()) {
            Token token = opStack.pop();
            if (token.type == TokenType.LPAREN || token.type == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses");
            }
            outputQueue.add(token);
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
                        throw new IllegalArgumentException("Not enough operands for operation " + token.op.symbol);
                    }
                    BigDecimal b = stack.pop();
                    BigDecimal a = stack.pop();
                    switch (token.op) {
                        case PLUS:
                            stack.push(a.add(b));
                            break;
                        case MINUS:
                            stack.push(a.subtract(b));
                            break;
                        case MULTIPLY:
                            stack.push(a.multiply(b));
                            break;
                        case DIVIDE:
                            stack.push(divide(a, b));
                            break;
                        default:
                            throw new IllegalArgumentException("Unsupported operator " + token.op.symbol);
                    }
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type: " + token.type);
            }
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Invalid RPN expression");
        }
        return stack.pop();
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }

    private enum TokenType {
        NUMBER, OPERATOR, LPAREN, RPAREN
    }

    private enum Operator {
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

        public static Operator fromSymbol(char symbol) {
            for (Operator operator : values()) {
                if (operator.symbol == symbol) {
                    return operator;
                }
            }
            throw new IllegalArgumentException("Invalid operator symbol: " + symbol);
        }
    }

    private static class Token {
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
}