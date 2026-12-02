import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Stack;

class Main {
    private static final int SCALE = 10;
    private static final List<String> HISTORY = new ArrayList<>();

    public static BigDecimal evaluate(String expr) throws IllegalArgumentException {
        List<Token> tokens = tokenize(expr);
        List<Token> rpn = toRPN(tokens);
        BigDecimal result = evalRPN(rpn);

        // Record expression history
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
            // Perform a short deterministic demo
            Main.evaluate("2+3*4");
        } catch (IllegalArgumentException e) {
            // This should not be triggered by the deterministic demo
            System.err.println(e.getMessage());
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        int pos = 0;
        StringBuilder buffer = new StringBuilder();

        while (pos < input.length()) {
            char currentChar = input.charAt(pos);

            if (Character.isDigit(currentChar) || currentChar == '.') {
                buffer.append(currentChar);
            } else {
                if (buffer.length() > 0) {
                    tokens.add(new Token(TokenType.NUMBER, new BigDecimal(buffer.toString()), null, pos));
                    buffer.setLength(0);
                }

                switch (currentChar) {
                    case '+':
                    case '-':
                    case '*':
                    case '/':
                        Operator op = parseOperator(input, pos, tokens);
                        tokens.add(new Token(TokenType.OPERATOR, null, op, pos));
                        break;
                    case '(':
                        tokens.add(new Token(TokenType.LPAREN, null, null, pos));
                        break;
                    case ')':
                        tokens.add(new Token(TokenType.RPAREN, null, null, pos));
                        break;
                    case ' ':
                        // Ignore whitespace
                        break;
                    default:
                        throw new IllegalArgumentException("Invalid character at position " + pos + ": " + currentChar);
                }
            }
            pos++;
        }

        if (buffer.length() > 0) {
            tokens.add(new Token(TokenType.NUMBER, new BigDecimal(buffer.toString()), null, pos));
        }

        return tokens;
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return prev == null || prev.type != TokenType.NUMBER && prev.type != TokenType.RPAREN;
    }

    private static Operator parseOperator(String input, int pos, List<Token> tokens) {
        char currentChar = input.charAt(pos);
        Token previousToken = tokens.isEmpty() ? null : tokens.get(tokens.size() - 1);
        if (isUnaryMinus(previousToken, currentChar)) {
            if (currentChar == '-') {
                return new Operator(currentChar, 6, true);  // Higher precedence for unary minus
            }
            throw new IllegalArgumentException("Invalid unary operator '" + currentChar + "' at position " + pos);
        }

        switch (currentChar) {
            case '+':
                return new Operator(currentChar, 2, true);
            case '-':
                return new Operator(currentChar, 2, true);
            case '*':
                return new Operator(currentChar, 3, true);
            case '/':
                return new Operator(currentChar, 3, true);
        }
        throw new IllegalArgumentException("Invalid operator '" + currentChar + "' at position " + pos);
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> output = new ArrayList<>();
        Stack<Token> ops = new Stack<>();

        for (Token token : tokens) {
            switch (token.type) {
                case NUMBER:
                    output.add(token);
                    break;
                case OPERATOR:
                    while (!ops.empty()) {
                        Token top = ops.peek();
                        if (top.type == TokenType.OPERATOR && ((top.op.precedence > token.op.precedence) ||
                            (top.op.precedence == token.op.precedence && token.op.leftAssociative))) {
                            output.add(ops.pop());
                        } else {
                            break;
                        }
                    }
                    ops.push(token);
                    break;
                case LPAREN:
                    ops.push(token);
                    break;
                case RPAREN:
                    while (!ops.empty()) {
                        Token top = ops.pop();
                        if (top.type == TokenType.LPAREN) {
                            break;
                        }
                        if (top.type == TokenType.OPERATOR) {
                            output.add(top);
                        } else {
                            throw new IllegalArgumentException("Mismatched parentheses");
                        }
                    }
                    if (ops.empty()) {
                        throw new IllegalArgumentException("Mismatched parentheses");
                    }
                    break;
            }
        }

        while (!ops.empty()) {
            Token token = ops.pop();
            if (token.type == TokenType.LPAREN || token.type == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses");
            }
            if (token.type == TokenType.OPERATOR) {
                output.add(token);
            }
        }

        return output;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Stack<BigDecimal> values = new Stack<>();

        for (Token token : rpn) {
            switch (token.type) {
                case NUMBER:
                    values.push(token.value);
                    break;
                case OPERATOR:
                    BigDecimal b = values.pop();
                    BigDecimal a = null;
                    if (!values.empty()) {
                        a = values.pop();
                    }
                    switch (token.op.symbol) {
                        case '+':
                            values.push(a.add(b));
                            break;
                        case '-':
                            if (a == null) {  // Handle unary minus
                                values.push(b.negate());
                            } else {
                                values.push(a.subtract(b));
                            }
                            break;
                        case '*':
                            values.push(a.multiply(b));
                            break;
                        case '/':
                            values.push(divide(a, b));
                            break;
                        default:
                            throw new IllegalArgumentException("Unsupported operator '" + token.op.symbol + "'");
                    }
                    break;
                default:
                    throw new IllegalArgumentException("Invalid RPN element: " + token);
            }
        }

        if (values.size() != 1) {
            throw new IllegalArgumentException("Invalid RPN evaluation, expected single result");
        }

        return values.pop().setScale(SCALE, RoundingMode.HALF_UP);
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return a.divide(b, SCALE, RoundingMode.HALF_UP);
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

        @Override
        public String toString() {
            return String.format("%s(value=%s, op=%s, pos=%d)", type, value, op, pos);
        }
    }

    private static enum TokenType {
        NUMBER, OPERATOR, LPAREN, RPAREN
    }

    private static class Operator {
        final char symbol;
        final int precedence;
        final boolean leftAssociative;

        private static final Map<Character, Operator> OPERATOR_MAP = new EnumMap<>(TokenType.class);

        static {
            OPERATOR_MAP.put('+', new Operator('+', 2, true));
            OPERATOR_MAP.put('-', 2, true));
            OPERATOR_MAP.put('*', 3, true));
            OPERATOR_MAP.put('/', 3, true));
        }

        private Operator(char symbol, int precedence, boolean leftAssociative) {
            this.symbol = symbol;
            this.precedence = precedence;
            this.leftAssociative = leftAssociative;
        }

        @Override
        public String toString() {
            return String.format("Operator(symbol=%c, precedence=%d, leftAssociative=%b)", symbol, precedence, leftAssociative);
        }
    }
}