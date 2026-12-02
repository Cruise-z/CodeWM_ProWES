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
                    if (buffer.length() != 0) {
                        addNumberToken(buffer, tokens);
                        buffer.setLength(0);
                    }
                    tokens.add(new Token(TokenType.OPERATOR, pos, isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), input.charAt(pos)) ? Operator.UNARY_MINUS : Operator.valueOf(String.valueOf(ch))));
                    break;
                case '*': case '/':
                    if (buffer.length() != 0) {
                        addNumberToken(buffer, tokens);
                        buffer.setLength(0);
                    }
                    tokens.add(new Token(TokenType.OPERATOR, pos, Operator.valueOf(String.valueOf(ch))));
                    break;
                case '(':
                    tokens.add(new Token(TokenType.LPAREN, pos, null));
                    break;
                case ')':
                    if (buffer.length() != 0) {
                        addNumberToken(buffer, tokens);
                        buffer.setLength(0);
                    }
                    tokens.add(new Token(TokenType.RPAREN, pos, null));
                    break;
                default:
                    if (!Character.isWhitespace(ch)) {
                        throw new IllegalArgumentException("Unexpected character '" + ch + "' at position " + pos);
                    }
                    break;
            }
            pos++;
        }

        if (buffer.length() != 0) {
            addNumberToken(buffer, tokens);
        }

        return tokens;
    }

    private static void addNumberToken(StringBuilder buffer, List<Token> tokens) throws IllegalArgumentException {
        try {
            tokens.add(new Token(TokenType.NUMBER, buffer.length() == 0 ? -1 : buffer.length() - 1 - buffer.lastIndexOf("."),
                                  new BigDecimal(buffer.toString())));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Malformed number at position " + buffer.length() - 1);
        }
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return prev != null && prev.type != TokenType.NUMBER && prev.type != TokenType.RPAREN
                && ((prev.type == TokenType.OPERATOR && prev.op == Operator.UNARY_MINUS) || prev.type != TokenType.OPERATOR);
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
                    while (!stack.isEmpty() && stack.peek().type == TokenType.OPERATOR && 
                           stack.peek().op.precedence >= token.op.precedence && 
                           stack.peek().op.leftAssociative) {
                        output.add(stack.pop());
                    }
                    stack.push(token);
                    break;
                case LPAREN:
                    stack.push(token);
                    break;
                case RPAREN:
                    while (!stack.isEmpty() && stack.peek().type != TokenType.LPAREN) {
                        output.add(stack.pop());
                        if (stack.isEmpty()) {
                            throw new IllegalArgumentException("Mismatched parentheses in expression");
                        }
                    }
                    stack.pop(); // Pop the left parenthesis
                    break;
            }
        }

        while (!stack.isEmpty()) {
            if (stack.peek().type == TokenType.LPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses in expression");
            }
            output.add(stack.pop());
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
                    BigDecimal b;
                    BigDecimal a;

                    if (stack.isEmpty()) {
                        throw new IllegalArgumentException("Unexpected end of expression during evaluation");
                    }
                    b = stack.pop();

                    if (stack.isEmpty()) {
                        throw new IllegalArgumentException("Unexpected end of expression during evaluation");
                    }
                    a = stack.pop();

                    BigDecimal result = applyOperator(a, b, token.op);
                    stack.push(result);
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type " + token.type + " during evaluation");
            }
        }

        if (stack.isEmpty()) {
            throw new IllegalArgumentException("Unexpected end of expression during evaluation");
        }

        BigDecimal result = stack.pop();
        if (!stack.isEmpty()) {
            throw new IllegalArgumentException("Unexpected extra values in expression during evaluation");
        }

        return result;
    }

    private static BigDecimal applyOperator(BigDecimal a, BigDecimal b, Operator op) throws IllegalArgumentException {
        switch (op) {
            case PLUS:
                return a.add(b);
            case MINUS:
                return a.subtract(b);
            case MULTIPLY:
                return a.multiply(b);
            case DIVIDE:
                if (b.signum() == 0) {
                    throw new IllegalArgumentException("Attempt to divide by zero");
                }
                return divide(a, b);
            case UNARY_MINUS:
                return a.negate();
            default:
                throw new IllegalArgumentException("Unexpected operator " + op + " during evaluation");
        }
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }

    static class Token {
        final TokenType type;
        final BigDecimal value;
        final Operator op;
        final int pos;

        Token(TokenType type, int pos, Operator op) {
            this.type = type;
            this.value = null;
            this.op = op;
            this.pos = pos;
        }

        Token(TokenType type, int pos, BigDecimal value) {
            this.type = type;
            this.value = value;
            this.op = null;
            this.pos = pos;
        }

        @Override
        public String toString() {
            switch (type) {
                case NUMBER:
                    return DECIMAL_FORMAT.format(value);
                case OPERATOR:
                    return "" + op.symbol;
                case LPAREN:
                case RPAREN:
                default:
                    return "" + type;
            }
        }
    }

    enum TokenType {
        NUMBER,
        OPERATOR,
        LPAREN,
        RPAREN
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
            switch (c) {
                case '+': return PLUS;
                case '-': return MINUS;
                case '*': return MULTIPLY;
                case '/': return DIVIDE;
                default: throw new IllegalArgumentException("Unknown operator '" + c + "'");
            }
        }

        @Override
        public String toString() {
            return "" + symbol;
        }
    }
}