import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Stack;

public class Main {
    private static final List<String> HISTORY = new ArrayList<>();
    private static final int DIVISION_SCALE = 10;
    private static final MathContext MC = new MathContext(DIVISION_SCALE, RoundingMode.HALF_UP);

    public static BigDecimal evaluate(final String expr) throws IllegalArgumentException {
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

    public static void main(final String[] args) {
        try {
            evaluate("2+3*4");
            evaluate("(2+3)*4.5");
            evaluate("2/0"); // This will throw an exception
        } catch (IllegalArgumentException e) {
            // Expected error for division by zero
        }
    }

    private static List<Token> tokenize(final String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder number = new StringBuilder();
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            if (Character.isWhitespace(c)) {
                continue;
            }
            if (c == '.' || Character.isDigit(c)) {
                number.append(c);
            } else {
                addNumberToTokens(number, tokens, i);
                switch (c) {
                    case '+':
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.PLUS, i));
                        break;
                    case '-':
                        if (isUnaryMinus(prevToken(tokens), c)) {
                            number.append('-'); // Handle unary minus by appending to number
                        } else {
                            tokens.add(new Token(TokenType.OPERATOR, null, Operator.MINUS, i));
                        }
                        break;
                    case '*':
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.MULTIPLY, i));
                        break;
                    case '/':
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.DIVIDE, i));
                        break;
                    case '(':
                        tokens.add(new Token(TokenType.LPAREN, null, null, i));
                        break;
                    case ')':
                        tokens.add(new Token(TokenType.RPAREN, null, null, i));
                        break;
                    default:
                        throw invalidChar(c, i);
                }
            }
        }
        addNumberToTokens(number, tokens, input.length());
        return tokens;
    }

    private static Token prevToken(final List<Token> tokens) {
        return tokens.isEmpty() ? null : tokens.get(tokens.size() - 1);
    }

    private static void addNumberToTokens(final StringBuilder number, final List<Token> tokens, final int pos) {
        if (number.length() > 0) {
            try {
                tokens.add(new Token(TokenType.NUMBER, new BigDecimal(number.toString()), null, pos));
            } catch (NumberFormatException e) {
                throw invalidNumber(e.getMessage(), pos);
            }
            number.setLength(0); // Clear the buffer for reuse
        }
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> rpn = new ArrayList<>();
        Stack<Token> stack = new Stack<>();
        for (Token token : tokens) {
            switch (token.type) {
                case NUMBER:
                    rpn.add(token);
                    break;
                case OPERATOR:
                    while (!stack.isEmpty() && precedence(token.op, stack.peek().op) <= 0) {
                        rpn.add(stack.pop());
                    }
                    stack.push(token);
                    break;
                case LPAREN:
                    stack.push(token);
                    break;
                case RPAREN:
                    while (!stack.isEmpty() && stack.peek().type != TokenType.LPAREN) {
                        rpn.add(stack.pop());
                    }
                    if (!stack.isEmpty() && stack.peek().type == TokenType.LPAREN) {
                        stack.pop(); // Discard the matching left parenthesis
                    } else {
                        throw unmatchedParentheses("Unmatched right parenthesis", token.pos);
                    }
                    break;
                default:
                    throw unknownToken(token.type, token.pos);
            }
        }
        while (!stack.isEmpty()) {
            if (stack.peek().type == TokenType.LPAREN || stack.peek().type == TokenType.RPAREN) {
                throw unmatchedParentheses("Unmatched left parenthesis", stack.pop().pos);
            }
            rpn.add(stack.pop());
        }
        return rpn;
    }

    private static int precedence(final Operator op1, final Operator op2) {
        return Integer.compare(op2.precedence, op1.precedence);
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
                        throw insufficientOperands("Missing operand for " + token.op.symbol, token.pos);
                    }
                    BigDecimal b = stack.pop();
                    BigDecimal a = stack.pop();
                    switch (token.op) {
                        case PLUS:
                            stack.push(a.add(b, MC));
                            break;
                        case MINUS:
                            stack.push(a.subtract(b, MC));
                            break;
                        case MULTIPLY:
                            stack.push(a.multiply(b, MC));
                            break;
                        case DIVIDE:
                            if (b.compareTo(BigDecimal.ZERO) == 0) {
                                throw divideByZero("Division by zero", token.pos);
                            }
                            stack.push(divide(a, b));
                            break;
                    }
                    break;
                default:
                    throw unknownToken(token.type, token.pos);
            }
        }
        if (stack.size() != 1) {
            throw malformedExpression("Expected exactly one result", rpn.size() > 0 ? rpn.get(rpn.size() - 1).pos : -1);
        }
        return stack.pop();
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        return a.divide(b, MC);
    }

    private static boolean isUnaryMinus(final Token prev, final char currentChar) {
        return prev == null ||
               prev.type != TokenType.NUMBER &&
               prev.type != TokenType.RPAREN;
    }

    private static IllegalArgumentException invalidChar(char c, int pos) {
        return new IllegalArgumentException("Unexpected character '" + c + "' at position " + pos);
    }

    private static IllegalArgumentException invalidNumber(String message, int pos) {
        return new IllegalArgumentException("Invalid number at position " + pos + ": " + message);
    }

    private static IllegalArgumentException unmatchedParentheses(String message, int pos) {
        return new IllegalArgumentException(message + " at position " + pos);
    }

    private static IllegalArgumentException unknownToken(TokenType type, int pos) {
        return new IllegalArgumentException("Unknown token type " + type + " at position " + pos);
    }

    private static IllegalArgumentException insufficientOperands(String message, int pos) {
        return new IllegalArgumentException(message + " at position " + pos);
    }

    private static IllegalArgumentException divideByZero(String message, int pos) {
        return new IllegalArgumentException(message + " at position " + pos);
    }

    private static IllegalArgumentException malformedExpression(String message, int pos) {
        return new IllegalArgumentException(message + " around position " + pos);
    }

    public static class Token {
        public final TokenType type;
        public final BigDecimal value;
        public final Operator op;
        public final int pos;

        public Token(TokenType type, BigDecimal value, Operator op, int pos) {
            this.type = type;
            this.value = value;
            this.op = op;
            this.pos = pos;
        }
    }

    public enum TokenType {
        NUMBER, OPERATOR, LPAREN, RPAREN
    }

    public enum Operator {
        PLUS('+', 1, true),
        MINUS('-', 1, true),
        MULTIPLY('*', 2, true),
        DIVIDE('/', 2, true);

        public final char symbol;
        public final int precedence;
        public final boolean leftAssociative;

        Operator(char symbol, int precedence, boolean leftAssociative) {
            this.symbol = symbol;
            this.precedence = precedence;
            this.leftAssociative = leftAssociative;
        }

        @Override
        public String toString() {
            return String.valueOf(symbol);
        }

        public static Operator fromChar(char c) {
            switch (c) {
                case '+': return PLUS;
                case '-': return MINUS;
                case '*': return MULTIPLY;
                case '/': return DIVIDE;
                default: return null; // This should never happen due to checks in tokenization
            }
        }
    }
}