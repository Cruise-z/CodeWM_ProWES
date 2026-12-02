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
                           stack.peek().getOp().compare(t.getOp(), false) >= 0) {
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
                    if (stack.empty() || stack.pop().getType() != TokenType.LPAREN) {
                        throw new IllegalArgumentException("Mismatched parenthesis");
                    }
                    break;
                default:
                    throw new AssertionError(); // Cannot reach
            }
        }
        while (!stack.empty()) {
            final Token t = stack.pop();
            if (t.getType() == TokenType.LPAREN) {
                throw new IllegalArgumentException("Mismatched parenthesis");
            }
            if (t.getType() == TokenType.OPERATOR) {
                rpn.add(t);
            }
        }
        return rpn;
    }

    private static BigDecimal evalRPN(final List<Token> rpn) throws IllegalArgumentException {
        final Stack<BigDecimal> stack = new Stack<>();
        for (final Token t : rpn) {
            switch (t.getType()) {
                case NUMBER:
                    stack.push(t.getValue());
                    break;
                case OPERATOR:
                    if (stack.empty()) {
                        throw new IllegalArgumentException("Unexpected operator: no left operand at position " + t.getPos());
                    }
                    final BigDecimal rhs = stack.pop();
                    if (stack.empty()) {
                        throw new IllegalArgumentException("Unexpected operator: no left operand at position " + t.getPos());
                    }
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
                                throw new IllegalArgumentException("Division by zero error");
                            }
                            stack.push(lhs.divide(rhs, MC));
                            break;
                    }
                    break;
                default:
                    throw new AssertionError(); // Cannot reach
            }
        }
        if (stack.empty() || stack.size() > 1) {
            throw new IllegalArgumentException("Unexpected end of RPN expression");
        }
        return stack.pop();
    }

    private static boolean isUnaryMinus(final Token prev, final char cur) {
        if (cur != '-') {
            return false;
        }
        if (prev == null) {
            return true;
        }
        switch (prev.getType()) {
            case OPERATOR:
                return true;
            case RPAREN:
                return false;
            default:
                return false;
        }
    }

    private static class Token {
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
    }

    private enum TokenType {
        NUMBER,
        OPERATOR,
        LPAREN,
        RPAREN
    }

    private enum Operator {
        PLUS('+', 2, true),
        MINUS('-', 2, true),
        MULTIPLY('*', 3, true),
        DIVIDE('/', 3, true);

        private static final Map<Character, Operator> BY_SYMBOL = new EnumMap<>(Character.class);

        static {
            for (final Operator o : Operator.values()) {
                BY_SYMBOL.put(o.symbol, o);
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

        int compare(final Operator other, final boolean isEqualPrecedence) {
            final int cmp = Integer.compare(this.precedence, other.precedence);
            if (cmp != 0 || !isEqualPrecedence) {
                return cmp;
            }
            return Boolean.compare(this.leftAssociative, other.leftAssociative);
        }

        static Operator bySymbol(final char s) {
            return BY_SYMBOL.get(s);
        }
    }
}