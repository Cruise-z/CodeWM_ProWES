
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
            // Deterministic demo
            evaluate("2+3*4");
            evaluate("(2+3)*4.5");
        } catch (IllegalArgumentException e) {
            // Handle exceptions if needed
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
                int start = pos;
                while (pos < input.length() && (Character.isDigit(input.charAt(pos)) || input.charAt(pos) == '.')) {
                    pos++;
                }
                BigDecimal number = new BigDecimal(input.substring(start, pos));
                tokens.add(new Token(TokenType.NUMBER, number, null, start));
            } else if (isOperatorChar(currentChar)) {
                Operator op = Operator.fromSymbol(currentChar);
                Token previousToken = tokens.isEmpty() ? null : tokens.get(tokens.size() - 1);
                boolean unary = isUnaryMinus(previousToken, currentChar);
                if (unary) {
                    op = Operator.UNARY_MINUS;
                }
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

    private static boolean isOperatorChar(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/';
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return (prev == null || prev.type == TokenType.OPERATOR || prev.type == TokenType.LPAREN) && currentChar == '-';
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> output = new ArrayList<>();
        Stack<Token> stack = new Stack<>();

        for (Token token : tokens) {
            if (token.type == TokenType.NUMBER) {
                output.add(token);
            } else if (token.type == TokenType.OPERATOR) {
                Operator op = token.op;
                while (!stack.isEmpty() && stack.peek().type == TokenType.OPERATOR) {
                    Operator topOp = stack.peek().op;
                    if ((topOp.leftAssociative && PRECEDENCE_MAP.get(topOp) >= PRECEDENCE_MAP.get(op)) ||
                        (PRECEDENCE_MAP.get(topOp) > PRECEDENCE_MAP.get(op))) {
                        output.add(stack.pop());
                    } else {
                        break;
                    }
                }
                stack.push(token);
            } else if (token.type == TokenType.LPAREN) {
                stack.push(token);
            } else if (token.type == TokenType.RPAREN) {
                while (!stack.isEmpty() && stack.peek().type != TokenType.LPAREN) {
                    output.add(stack.pop());
                }
                if (stack.isEmpty() || stack.peek().type != TokenType.LPAREN) {
                    throw new IllegalArgumentException("Mismatched parentheses at position " + token.pos);
                }
                stack.pop(); // Pop left parenthesis
            }
        }

        while (!stack.isEmpty()) {
            if (stack.peek().type == TokenType.LPAREN || stack.peek().type == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses at position " + stack.peek().pos);
            }
            output.add(stack.pop());
        }

        return output;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Stack<BigDecimal> stack = new Stack<>();

        for (Token token : rpn) {
            if (token.type == TokenType.NUMBER) {
                stack.push(token.value);
            } else if (token.type == TokenType.OPERATOR) {
                Operator op = token.op;
                BigDecimal right = stack.pop();

                BigDecimal left;
                if (op == Operator.UNARY_MINUS) {
                    stack.push(right.negate());
                    continue;
                }
                left = stack.pop();

                switch (op) {
                    case PLUS:
                        stack.push(left.add(right));
                        break;
                    case MINUS:
                        stack.push(left.subtract(right));
                        break;
                    case MULTIPLY:
                        stack.push(left.multiply(right));
                        break;
                    case DIVIDE:
                        if (right.compareTo(BigDecimal.ZERO) == 0) {
                            throw new IllegalArgumentException("Division by zero at position " + token.pos);
                        }
                        stack.push(divide(left, right));
                        break;
                }
            }
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Malformed expression");
        }

        return stack.pop();
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        return a.divide(b, 10, RoundingMode.HALF_UP);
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

    static enum TokenType {
        NUMBER,
        OPERATOR,
        LPAREN,
        RPAREN
    }

    static enum Operator {
        PLUS('+', 1, true),
        MINUS('-', 1, true),
        MULTIPLY('*', 2, true),
        DIVIDE('/', 2, true),
        UNARY_MINUS('-', 1, false);

        private final char symbol;
        private final int precedence;
        private final boolean leftAssociative;

        Operator(char symbol, int precedence, boolean leftAssociative) {
            this.symbol = symbol;
            this.precedence = precedence;
            this.leftAssociative = leftAssociative;
        }

        public static Operator fromSymbol(char symbol) {
            for (Operator operator : Operator.values()) {
                if (operator.symbol == symbol) {
                    return operator;
                }
            }
            throw new IllegalArgumentException("Invalid operator symbol: " + symbol);
        }
    }
}