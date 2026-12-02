import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Stack;

public class Main {
    private static final List<String> HISTORY = new ArrayList<>();
    private static final DecimalFormat DECIMAL_FORMAT = new DecimalFormat("#.##########", new DecimalFormatSymbols(Locale.US));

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
        // Deterministic demo, no I/O
        try {
            evaluate("2+3*4");
            evaluate("(2+3)*4.5");
            evaluate("2-3");
            evaluate("2/3");
            evaluate("2/0"); // This should throw an exception and not record in history
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage()); // Just to demonstrate, ideally this should be logged
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder buffer = new StringBuilder();
        int pos = 0;

        while (pos < input.length()) {
            char ch = input.charAt(pos);

            switch (ch) {
                case '0': case '1': case '2': case '3': case '4':
                case '5': case '6': case '7': case '8': case '9':
                case '.':
                    buffer.append(ch);
                    break;
                case '+': case '-':
                    if (buffer.length() > 0) {
                        addNumberToken(buffer, tokens);
                        buffer.setLength(0);
                    }
                    tokens.add(new Token(TokenType.OPERATOR, null, isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), ch) ? Operator.UNARY_MINUS : Operator.valueOf(String.valueOf(ch)), pos));
                    break;
                case '*': case '/':
                    if (buffer.length() == 0) {
                        throw invalidExpressionError(pos, ch);
                    }
                    addNumberToken(buffer, tokens);
                    tokens.add(new Token(TokenType.OPERATOR, null, Operator.valueOf(String.valueOf(ch)), pos));
                    buffer.setLength(0);
                    break;
                case '(':
                    tokens.add(new Token(TokenType.LPAREN, null, null, pos));
                    break;
                case ')':
                    if (buffer.length() > 0) {
                        addNumberToken(buffer, tokens);
                        buffer.setLength(0);
                    }
                    tokens.add(new Token(TokenType.RPAREN, null, null, pos));
                    break;
                case ' ': // Ignore whitespace
                    if (buffer.length() > 0) {
                        addNumberToken(buffer, tokens);
                        buffer.setLength(0);
                    }
                    break;
                default:
                    throw invalidCharacterError(pos, ch);
            }
            pos++;
        }

        if (buffer.length() > 0) {
            addNumberToken(buffer, tokens);
        }

        return tokens;
    }

    private static void addNumberToken(StringBuilder buffer, List<Token> tokens) throws IllegalArgumentException {
        try {
            tokens.add(new Token(TokenType.NUMBER, new BigDecimal(buffer.toString()), null, tokens.size()));
        } catch (NumberFormatException e) {
            throw invalidNumberError(buffer.length() - 1);
        }
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return prev != null && prev.type != TokenType.NUMBER && prev.type != TokenType.RPAREN;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> output = new ArrayList<>();
        Stack<Token> stack = new Stack<>();

        for (Token token : tokens) {
            switch (token.type) {
                case NUMBER:
                    output.add(token);
                    break;
                case OPERATOR:
                    while (!stack.isEmpty() && stack.peek().type == TokenType.OPERATOR && precedence(stack.peek().op) >= precedence(token.op) && stack.peek().op.leftAssociative) {
                        output.add(stack.pop());
                    }
                    stack.push(token);
                    break;
                case LPAREN:
                    stack.push(token);
                    break;
                case RPAREN:
                    Token top;
                    while ((top = stack.pop()).type != TokenType.LPAREN) {
                        output.add(top);
                        if (stack.isEmpty()) {
                            throw mismatchedParenthesesError(top.pos);
                        }
                    }
                    if (!stack.isEmpty() && stack.peek().type == TokenType.OPERATOR && stack.peek().op == Operator.UNARY_MINUS) {
                        output.add(stack.pop());
                    }
                    break;
                default:
                    throw invalidTokenError(token.pos);
            }
        }

        while (!stack.isEmpty()) {
            Token top = stack.pop();
            if (top.type == TokenType.LPAREN || top.type == TokenType.RPAREN) {
                throw mismatchedParenthesesError(top.pos);
            }
            output.add(top);
        }

        return output;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Stack<BigDecimal> stack = new Stack<>();

        for (Token token : rpn) {
            switch (token.type) {
                case NUMBER:
                    stack.push(token.value);
                    break;
                case OPERATOR:
                    BigDecimal b = stack.pop();
                    BigDecimal a = !stack.isEmpty() && !(token.op == Operator.UNARY_MINUS) ? stack.pop() : BigDecimal.ZERO; // Handle unary minus

                    BigDecimal result = switch (token.op) {
                        case PLUS -> a.add(b);
                        case MINUS -> a.subtract(b);
                        case MULTIPLY -> a.multiply(b);
                        case DIVIDE -> divide(a, b);
                        case UNARY_MINUS -> a.subtract(b);
                        default -> throw invalidTokenError(token.pos);
                    };
                    stack.push(result);
                    break;
                default:
                    throw invalidTokenError(token.pos);
            }
        }

        return stack.size() == 1 ? stack.pop() : throwInvalidRPNError();
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.equals(BigDecimal.ZERO)) {
            throw divisionByZeroError();
        }
        return a.divide(b, 10, RoundingMode.HALF_UP).stripTrailingZeros();
    }

    enum TokenType {
        NUMBER, OPERATOR, LPAREN, RPAREN
    }

    enum Operator {
        PLUS('+', 1, true),
        MINUS('-', 1, true),
        MULTIPLY('*', 2, true),
        DIVIDE('/', 2, true),
        UNARY_MINUS('~', 3, false);

        final char symbol;
        final int precedence;
        final boolean leftAssociative;

        Operator(char symbol, int precedence, boolean leftAssociative) {
            this.symbol = symbol;
            this.precedence = precedence;
            this.leftAssociative = leftAssociative;
        }

        static Operator valueOf(char c) {
            for (Operator op : Operator.values()) {
                if (op.symbol == c) {
                    return op;
                }
            }
            throw invalidOperatorError(c);
        }

        static Operator valueOf(String name) {
            for (Operator op : Operator.values()) {
                if (op.name().equals(name.toUpperCase())) {
                    return op;
                }
            }
            throw invalidOperatorError(name.toCharArray()[0]);
        }

        @Override
        public String toString() {
            return String.valueOf(symbol);
        }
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

        @Override
        public String toString() {
            switch (type) {
                case NUMBER -> {
                    return DECIMAL_FORMAT.format(value);
                }
                case OPERATOR -> {
                    return op.toString();
                }
                case LPAREN, RPAREN -> {
                    return type.name();
                }
                default -> {
                    throw invalidTokenError(pos);
                }
            }
        }

        static Token invalidToken(int pos) {
            throw invalidTokenError(pos);
        }

        static Token invalidOperator(char c) {
            throw invalidOperatorError(c);
        }

        static Token invalidNumber(int pos) {
            throw invalidNumberError(pos);
        }

        static Token invalidExpression(int pos, char ch) {
            throw invalidExpressionError(pos, ch);
        }

        static Token mismatchedParentheses(int pos) {
            throw mismatchedParenthesesError(pos);
        }

        static Token divisionByZero() {
            throw divisionByZeroError();
        }

        static Token invalidRPN() {
            throwInvalidRPNError();
            return null; // unreachable
        }

        private static IllegalArgumentException invalidTokenError(int pos) {
            return new IllegalArgumentException(String.format("Unexpected token at position %d", pos));
        }

        private static IllegalArgumentException invalidOperatorError(char c) {
            return new IllegalArgumentException(String.format("Unknown operator: '%c'", c));
        }

        private static IllegalArgumentException invalidNumberError(int pos) {
            return new IllegalArgumentException(String.format("Malformed number at position %d", pos));
        }

        private static IllegalArgumentException invalidExpressionError(int pos, char ch) {
            return new IllegalArgumentException(String.format("Unexpected character '%c' at position %d", ch, pos));
        }

        private static IllegalArgumentException mismatchedParenthesesError(int pos) {
            return new IllegalArgumentException(String.format("Mismatched parentheses starting at position %d", pos));
        }

        private static IllegalArgumentException divisionByZeroError() {
            return new IllegalArgumentException("Attempt to divide by zero");
        }

        private static IllegalArgumentException throwInvalidRPNError() {
            throw new IllegalArgumentException("Invalid Reverse Polish Notation");
        }

        private static int precedence(Operator op) {
            return op.precedence;
        }
    }

    // Utility methods
    static Token invalidTokenError(int pos) {
        return Token.invalidToken(pos);
    }

    static Token invalidOperatorError(char c) {
        return Token.invalidOperator(c);
    }

    static Token invalidNumberError(int pos) {
        return Token.invalidNumber(pos);
    }

    static Token invalidExpressionError(int pos, char ch) {
        return Token.invalidExpression(pos, ch);
    }

    static Token mismatchedParenthesesError(int pos) {
        return Token.mismatchedParentheses(pos);
    }

    static Token divisionByZeroError() {
        return Token.divisionByZero();
    }

    static Token invalidRPNErrror() {
        return Token.invalidRPN();
    }

    static int precedence(Operator op) {
        return Token.precedence(op);
    }
}