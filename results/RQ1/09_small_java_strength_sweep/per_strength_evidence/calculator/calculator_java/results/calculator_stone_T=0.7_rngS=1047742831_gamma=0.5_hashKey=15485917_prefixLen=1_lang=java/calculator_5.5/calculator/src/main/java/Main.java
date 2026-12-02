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
        } catch (IllegalArgumentException e) {
            // Ignore exceptions for the demo
        }
        System.out.println(getHistory());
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
                    throw new IllegalArgumentException("Malformed number: '" + number + "'", e);
                }
                continue;
            }
            if ("+-*/()".indexOf(c) != -1) {
                final Operator op = Operator.forSymbol(c);
                if (c == '-' && isUnaryMinus(prevToken(tokens), c)) {
                    if (i == 0 || !isUnaryMinus(prevToken(tokens), input.charAt(i - 1)) && Operator.forSymbolOrNull(input.charAt(i - 1)) != null) {
                        op.unary = true;
                    }
                }
                tokens.add(new Token(TokenType.OPERATOR, null, op, i));
            } else {
                throw new IllegalArgumentException("Unexpected character: '" + c + "' at position " + i);
            }
            i++;
        }
        validateParentheses(tokens);
        return tokens;
    }

    private static Token prevToken(final List<Token> tokens) {
        return tokens.isEmpty() ? null : tokens.get(tokens.size() - 1);
    }

    private static boolean isUnaryMinus(final Token prev, final char currentChar) {
        if (prev == null) {
            return true;
        }
        switch (prev.type) {
            case OPERATOR:
                return prev.isBinary();
            case RPAREN:
                return false;
            default:
                return true;
        }
    }

    private static List<Token> toRPN(final List<Token> infix) throws IllegalArgumentException {
        final List<Token> rpn = new ArrayList<>();
        final Stack<Token> stack = new Stack<>();
        for (final Token t : infix) {
            switch (t.type) {
                case OPERATOR:
                    while (!stack.empty() && precedenceLessThanOrEqual(t, stack.peek())) {
                        rpn.add(stack.pop());
                    }
                    stack.push(t);
                    break;
                case NUMBER:
                    rpn.add(t);
                    break;
                case LPAREN:
                    stack.push(t);
                    break;
                case RPAREN:
                    while (!stack.empty()) {
                        final Token o = stack.pop();
                        if (o.getType() == TokenType.LPAREN) {
                            break;
                        }
                        rpn.add(o);
                    }
                    break;
                default:
                    throw new AssertionError(); // Unhandled token type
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

    private static boolean precedenceLessThanOrEqual(Token a, Token b) {
        if (a.getOp().isBinary() && b.isBinary() && a.getOp().getPrecedence() <= b.getOp().getPrecedence() && b.isLeftAssociative())
            return true;
        return a.getOp().isBinary() && b.isBinary() && a.getOp().getPrecedence() < b.getOp().getPrecedence() && !b.isLeftAssociative();
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        final Stack<BigDecimal> stack = new Stack<>();
        for (final Token t : rpn) {
            switch (t.getType()) {
                case OPERATOR:
                    final BigDecimal a = stack.pop();
                    final BigDecimal res = t.getOp().apply(a, !t.op.unary ? stack.pop() : BigDecimal.ZERO);
                    stack.push(res);
                    break;
                case NUMBER:
                    stack.push(t.getValue());
                    break;
                default:
                    throw new AssertionError(); // Unhandled token type
            }
        }
        if (stack.empty()) {
            throw new AssertionError(); // RPN evaluation resulted in an empty stack
        }
        final BigDecimal res = stack.pop();
        if (!stack.empty()) {
            throw new AssertionError(); // RPN evaluation resulted in a non-empty stack
        }
        return res;
    }

    private static void validateParentheses(List<Token> tokens) throws IllegalArgumentException {
        int level = 0;
        for (final Token t : tokens) {
            switch (t.getType()) {
                case LPAREN:
                    level++;
                    break;
                case RPAREN:
                    level--;
                    break;
                default:
                    break;
            }
        }
        if (level != 0) {
            throw new IllegalArgumentException("Unmatched parenthesis");
        }
    }

    private static class Token {
        private final TokenType type;
        private final BigDecimal value;
        private final Operator op;
        private final int pos;

        public Token(TokenType type, BigDecimal value, Operator op, int pos) {
            this.type = type;
            this.value = value;
            this.op = op;
            this.pos = pos;
        }

        public TokenType getType() {
            return type;
        }

        public BigDecimal getValue() {
            return value;
        }

        public Operator getOp() {
            return op;
        }

        public int getPosition() {
            return pos;
        }

        public boolean isBinary() {
            return type == TokenType.OPERATOR && !this.op.unary;
        }
    }

    private enum TokenType {
        NUMBER, OPERATOR, LPAREN, RPAREN
    }

    private enum Operator {
        PLUS('+', 0, true), MINUS('-', 0, true), MULTIPLY('*', 1, true), DIVIDE('/', 1, true);
        
        private static final Map<Character, Operator> SYMBOLS = new EnumMap<>(Operator.class);

        static {
            for (final Operator op : Operator.values()) {
                SYMBOLS.put(op.symbol, op);
            }
        }

        private final char symbol;
        private final int precedence;
        private final boolean leftAssociative;
        public boolean unary = false;

        Operator(char symbol, int precedence, boolean leftAssociative) {
            this.symbol = symbol;
            this.precedence = precedence;
            this.leftAssociative = leftAssociative;
        }

        public char getSymbol() {
            return symbol;
        }

        public int getPrecedence() {
            return precedence;
        }

        public boolean isLeftAssociative() {
            return leftAssociative;
        }

        public static Operator forSymbol(char c) throws IllegalArgumentException {
            final Operator op = SYMBOLS.get(c);
            if (op == null) {
                throw new IllegalArgumentException("Unknown symbol '" + c + "'");
            }
            return op;
        }

        public static Operator forSymbolOrNull(char c) {
            return SYMBOLS.get(c);
        }

        public BigDecimal apply(BigDecimal a, BigDecimal b) throws ArithmeticException {
            if (unary) {
                return a.negate();
            }
            switch (this) {
                case PLUS:
                    return a.add(b);
                case MINUS:
                    return a.subtract(b);
                case MULTIPLY:
                    return a.multiply(b);
                case DIVIDE:
                    return Main.divide(a, b);
                default:
                    throw new AssertionError(); // Unhandled operator
            }
        }
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (BigDecimal.ZERO.equals(b)) {
            throw new ArithmeticException("Division by zero");
        }
        return a.divide(b, MC);
    }
}