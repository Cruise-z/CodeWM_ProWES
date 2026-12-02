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
                    BigDecimal a = !stack.isEmpty() && token.op != Operator.UNARY_MINUS ? stack.pop() : BigDecimal.ZERO;
                    stack.push(evaluateOperator(a, b, token.op, token.pos));
                    break;
                default:
                    throw invalidTokenInRPNErrror(token.pos);
            }
        }

        return stack.size() == 1 ? stack.pop() : throwInvalidStateError();
    }

    private static BigDecimal evaluateOperator(BigDecimal a, BigDecimal b, Operator op, int pos) throws IllegalArgumentException {
        switch (op) {
            case PLUS:
                return a.add(b);
            case MINUS:
                return a.subtract(b);
            case UNARY_MINUS:
                return b.multiply(BigDecimal.valueOf(-1));
            case MULTIPLY:
                return a.multiply(b);
            case DIVIDE:
                if (b.compareTo(BigDecimal.ZERO) == 0) {
                    throw divisionByZeroError(pos);
                }
                return a.divide(b, 10, RoundingMode.HALF_UP);
            default:
                throw invalidOperatorError(pos, op.symbol);
        }
    }

    private static int precedence(Operator op) {
        return switch (op) {
            case PLUS, MINUS -> 1;
            case MULTIPLY, DIVIDE -> 2;
            case UNARY_MINUS -> 3;
        };
    }

    // Error handling methods
    private static IllegalArgumentException invalidExpressionError(int pos, char ch) {
        return new IllegalArgumentException(String.format("Invalid expression at position %d. Unexpected character '%c'.", pos, ch));
    }

    private static IllegalArgumentException invalidCharacterError(int pos, char ch) {
        return new IllegalArgumentException(String.format("Illegal character '%c' at position %d", ch, pos));
    }

    private static IllegalArgumentException invalidNumberError(int pos) {
        return new IllegalArgumentException(String.format("Invalid number at position %d", pos));
    }

    private static IllegalArgumentException mismatchedParenthesesError(int pos) {
        return new IllegalArgumentException(String.format("Mismatched parentheses starting at position %d", pos));
    }

    private static IllegalArgumentException invalidTokenError(int pos) {
        return new IllegalArgumentException(String.format("Unexpected token at position %d", pos));
    }

    private static IllegalArgumentException invalidTokenInRPNErrror(int pos) {
        return new IllegalArgumentException(String.format("Unexpected token in Reverse Polish Notation at position %d", pos));
    }

    private static IllegalArgumentException divisionByZeroError(int pos) {
        return new IllegalArgumentException(String.format("Attempted division by zero at position %d", pos));
    }

    private static IllegalArgumentException invalidOperatorError(int pos, char ch) {
        return new IllegalArgumentException(String.format("Unknown operator at position %d. Unexpected character '%c'.", pos, ch));
    }

    private static BigDecimal throwInvalidStateError() {
        throw new IllegalArgumentException("Unexpected internal state: stack size is incorrect after evaluation.");
    }

    // Nested classes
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
                    return Character.toString(op.symbol);
                }
                case LPAREN, RPAREN -> {
                    return type.name();
                }
                default -> {
                    return "";
                }
            }
        }
    }

    enum TokenType {
        NUMBER, OPERATOR, LPAREN, RPAREN
    }

    enum Operator {
        PLUS('+', 1, true),
        MINUS('-', 1, true),
        UNARY_MINUS('-', 3, false),
        MULTIPLY('*', 2, true),
        DIVIDE('/', 2, true);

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
            return Character.toString(symbol);
        }
    }
}