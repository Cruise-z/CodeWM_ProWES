import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;

class Main {
    private static final List<String> HISTORY = new ArrayList<>();
    private static final int DEFAULT_DIVISION_SCALE = 10;
    private static final MathContext MC = new MathContext(DEFAULT_DIVISION_SCALE, RoundingMode.HALF_UP);

    public static BigDecimal evaluate(final String expr) throws IllegalArgumentException {
        final List<Token> tokens = tokenize(expr);
        final List<Token> rpn = toRPN(tokens);
        final BigDecimal result = evalRPN(rpn);
        HISTORY.add(expr + " = " + result.toPlainString());
        return result;
    }

    public static List<String> getHistory() {
        return Collections.unmodifiableList(HISTORY);
    }

    public static void clearHistory() {
        HISTORY.clear();
    }

    public static void main(final String[] args) {
        // Deterministic demo
        try {
            evaluate("2+3*4");
            evaluate("(2+3)*4.5");
            evaluate("3-(-2)");
        } catch (IllegalArgumentException e) {
            // Handle exception if needed
        }
    }

    private static List<Token> tokenize(final String input) throws IllegalArgumentException {
        final List<Token> tokens = new ArrayList<>();
        final int len = input.length();
        int i = 0;
        while (i < len) {
            final char c = input.charAt(i);
            if (c == ' ') {
                i++;
                continue;
            }
            if (c >= '0' && c <= '9') {
                int start = i;
                while (i < len && (input.charAt(i) >= '0' && input.charAt(i) <= '9' || input.charAt(i) == '.')) {
                    i++;
                }
                final String number = input.substring(start, i);
                try {
                    final BigDecimal value = new BigDecimal(number);
                    tokens.add(new Token(TokenType.NUMBER, value, null, start));
                } catch (final NumberFormatException e) {
                    throw new IllegalArgumentException("Malformed number: " + number, e);
                }
                continue;
            }
            final Operator op = Operator.bySymbol(c);
            if (op != null) {
                if (isUnaryMinus(op, tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), c)) {
                    if (tokens.size() > 0 && tokens.get(tokens.size() - 1).getType() == TokenType.NUMBER) {
                        throw new IllegalArgumentException("Unexpected token: unary minus following number at position " + i);
                    }
                    final BigDecimal value = BigDecimal.ZERO.subtract(new BigDecimal("1"));
                    tokens.add(new Token(TokenType.NUMBER, value, null, i));
                    tokens.add(new Token(TokenType.OPERATOR, null, Operator.MULTIPLY, i));
                    i++;
                    continue;
                }
                tokens.add(new Token(TokenType.OPERATOR, null, op, i));
            } else if (c == '(') {
                tokens.add(new Token(TokenType.LPAREN, null, null, i));
            } else if (c == ')') {
                tokens.add(new Token(TokenType.RPAREN, null, null, i));
            } else {
                throw new IllegalArgumentException("Unexpected character: '" + c + "' at position " + i);
            }
            i++;
        }
        return tokens;
    }

    private static List<Token> toRPN(final List<Token> tokens) throws IllegalArgumentException {
        final List<Token> rpn = new ArrayList<>();
        final Stack<Token> stack = new Stack<>();
        for (final Token t : tokens) {
            switch (t.getType()) {
                case NUMBER:
                    rpn.add(t);
                    break;
                case OPERATOR:
                    while (!stack.empty() && stack.peek().getType() == TokenType.OPERATOR &&
                           stack.peek().getOp().comparePrecedenceTo(t.getOp()) >= 0) {
                        rpn.add(stack.pop());
                    }
                    stack.push(t);
                    break;
                case LPAREN:
                    stack.push(t);
                    break;
                case RPAREN:
                    while (!stack.empty() && stack.peek().getType() != TokenType.LPAREN) {
                        rpn.add(stack.pop());
                    }
                    if (stack.empty()) {
                        throw new IllegalArgumentException("Unmatched parenthesis");
                    }
                    if (stack.peek().getType() == TokenType.LPAREN) {
                        stack.pop(); // Discard the matching left parenthesis
                    }
                    break;
                default:
                    throw new AssertionError("Unexpected token type: " + t.getType());
            }
        }
        while (!stack.empty()) {
            final Token t = stack.pop();
            if (t.getType() == TokenType.LPAREN || t.getType() == TokenType.RPAREN) {
                throw new IllegalArgumentException("Unmatched parenthesis");
            }
            rpn.add(t);
        }
        return rpn;
    }

    private static BigDecimal evalRPN(final List<Token> rpn) throws IllegalArgumentException {
        final Stack<BigDecimal> stack = new Stack<>();
        for (final Token t : rpn) {
            if (t.getType() == TokenType.NUMBER) {
                stack.push(t.getValue());
            } else if (t.getType() == TokenType.OPERATOR) {
                if (stack.size() < 2) {
                    throw new IllegalArgumentException("Missing operand before: '" + t.getOp().getSymbol() + "' at position " + t.getPos());
                }
                final BigDecimal rhs = stack.pop();
                final BigDecimal lhs = stack.pop();
                switch (t.getOp()) {
                    case PLUS:
                        stack.push(lhs.add(rhs));
                        break;
                    case MINUS:
                        stack.push(lhs.subtract(rhs));
                        break;
                    case MULTIPLY:
                        stack.push(lhs.multiply(rhs));
                        break;
                    case DIVIDE:
                        if (rhs.compareTo(BigDecimal.ZERO) == 0) {
                            throw new IllegalArgumentException("Division by zero at position " + t.getPos());
                        }
                        stack.push(divide(lhs, rhs));
                        break;
                    default:
                        throw new AssertionError("Unexpected operator: " + t.getOp());
                }
            } else {
                throw new AssertionError("Unexpected token type in RPN: " + t.getType());
            }
        }
        if (stack.size() != 1) {
            throw new AssertionError("Incorrect RPN evaluation");
        }
        return stack.pop();
    }

    private static boolean isUnaryMinus(final Token prev, final char currentChar) {
        if (currentChar != '-') {
            return false;
        }
        if (prev == null || !TokenType.isOperatorOrLeftParentheses(prev.getType())) {
            return true;
        }
        return false;
    }

    private static BigDecimal divide(final BigDecimal a, final BigDecimal b) {
        return a.divide(b, MC);
    }

    static class Token {
        private final TokenType type;
        private final BigDecimal value;
        private final Operator op;
        private final int pos;

        Token(final TokenType type, final BigDecimal value, final Operator op, final int pos) {
            this.type = type;
            this.value = value;
            this.op = op;
            this.pos = pos;
        }

        Token(final TokenType type, final BigDecimal value, final int pos) {
            this(type, value, null, pos);
        }

        Token(final TokenType type, final Operator op, final int pos) {
            this(type, null, op, pos);
        }

        Token getThisOrNullIf(final Predicate<Token> predicate) {
            return predicate.apply(this) ? this : null;
        }

        Token getThisOrNullIf(final Predicate<Token> predicate, final String failureMessage) throws IllegalArgumentException {
            if (predicate.apply(this)) {
                return this;
            }
            throw new IllegalArgumentException(failureMessage + " at position " + getPos());
        }

        Token getThisOrNullIf(final Predicate<Token> predicate, final String failureMessage, final Object... args) throws IllegalArgumentException {
            return getThisOrNullIf(predicate, String.format(failureMessage, args));
        }

        Token getThisOrNullIf(final Predicate<Token> predicate, final Function<Integer, String> failureMessageGenerator) throws IllegalArgumentException {
            return predicate.apply(this) ? this : throwWithFailureMessage(failureMessageGenerator);
        }

        private Token throwWithFailureMessage(final Function<Integer, String> failureMessageGenerator) throws IllegalArgumentException {
            throw new IllegalArgumentException(failureMessageGenerator.apply(getPos()));
        }

        Token getThisIf(final Predicate<Token> predicate) throws AssertionError {
            if (predicate.apply(this)) {
                return this;
            }
            throw new AssertionError(this.toString());
        }

        Token getThisIf(final Predicate<Token> predicate, final String failureMessage) throws AssertionError {
            if (predicate.apply(this)) {
                return this;
            }
            throw new AssertionError(failureMessage + " for " + this.toString());
        }

        Token getThisIf(final Predicate<Token> predicate, final String failureMessage, final Object... args) throws AssertionError {
            return predicate.apply(this) ? this : throwWithFailureAssertionMessage(failureMessage, args);
        }

        private Token throwWithFailureAssertionMessage(final String failureMessage, final Object... args) throws AssertionError {
            throw new AssertionError(String.format(failureMessage, args));
        }

        boolean isEqual(final Predicate<Token> predicate) {
            return predicate.apply(this);
        }

        TokenType getType() {
            return type;
        }

        BigDecimal getValue() {
            return value;
        }

        Operator getOp() {
            return op;
        }

        int getPos() {
            return pos;
        }

        @Override
        public String toString() {
            return "Token{" +
                    "type=" + type +
                    ", value=" + value +
                    ", op=" + op +
                    ", pos=" + pos +
                    '}';
        }
    }

    enum TokenType {
        NUMBER,
        OPERATOR,
        LPAREN,
        RPAREN;

        static boolean isNumber(final TokenType tokenType) {
            return NUMBER == tokenType;
        }

        static boolean isOperatorOrLeftParentheses(final TokenType tokenType) {
            return LPAREN == tokenType || OPERATOR == tokenType;
        }
    }

    enum Operator {
        PLUS('+', 1, true),
        MINUS('-', 1, true),
        MULTIPLY('*', 2, true),
        DIVIDE('/', 2, true);

        private static final Map<Character, Operator> BY_SYMBOL = new EnumMap<>(Character.class);

        static {
            for (final Operator op : Operator.values()) {
                BY_SYMBOL.put(op.symbol, op);
            }
        }

        private final char symbol;
        private final int precedence;
        private final boolean leftAssociative;

        Operator(char symbol, int precedence, boolean leftAssociative) {
            this.symbol = symbol;
            this.precedence = precedence;
            this.leftAssociative = leftAssociative;
        }

        char getSymbol() {
            return symbol;
        }

        int comparePrecedenceTo(Operator that) {
            final int cmp = Integer.compare(this.precedence, that.precedence);
            if (cmp == 0 && this.leftAssociative) {
                return -1;
            }
            return cmp;
        }

        static Operator bySymbol(char c) {
            return BY_SYMBOL.get(c);
        }
    }

    @FunctionalInterface
    interface Predicate<T> {
        boolean apply(T item);
    }

    @FunctionalInterface
    interface Function<F, T> {
        T apply(F from);
    }
}