import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EmptyStackException;
import java.util.List;
import java.util.Stack;

class Main {
    private static final Stack<List<String>> HISTORY = new Stack<>();

    public static BigDecimal evaluate(final String expr) throws IllegalArgumentException {
        final List<Token> tokens = tokenize(expr);
        final List<Token> rpn = toRPN(tokens);
        final BigDecimal result = evalRPN(rpn);
        HISTORY.push(Arrays.asList(expr, result.toPlainString()));
        return result;
    }

    public static List<String> getHistory() {
        final List<String> history = new ArrayList<>();
        while (!HISTORY.isEmpty()) {
            final List<String> entry = HISTORY.pop();
            history.add(entry.get(0) + " = " + entry.get(1));
        }
        return history;
    }

    public static void clearHistory() {
        HISTORY.clear();
    }

    public static void main(final String[] args) {
        evaluate("2+3*4");
        evaluate("(2+3)*4.5");
        evaluate("3-(-1)");
        evaluate("3-3-3");
    }

    private static List<Token> tokenize(final String input) throws IllegalArgumentException {
        final List<Token> tokens = new ArrayList<>();
        final StringBuilder numberBuffer = new StringBuilder();
        TokenType lastType = null;
        for (int i = 0; i < input.length(); i++) {
            final char c = input.charAt(i);
            if (Character.isDigit(c) || c == '.') {
                numberBuffer.append(c);
                lastType = TokenType.NUMBER;
            } else {
                if (numberBuffer.length() > 0) {
                    tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuffer.toString()), null, i - numberBuffer.length()));
                    numberBuffer.setLength(0);
                }
                switch (c) {
                    case '+':
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.PLUS, i));
                        break;
                    case '-':
                        boolean unary = isUnaryMinus(lastType, i == 0 ? '\0' : input.charAt(i - 1));
                        tokens.add(new Token(TokenType.OPERATOR, null, unary ? Operator.MINUS_U : Operator.MINUS, i));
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
                        throw new IllegalArgumentException("Invalid character '" + c + "' at position " + i);
                }
                lastType = switch (c) {
                    case '+', '-', '*', '/' -> TokenType.OPERATOR;
                    case '(', ')' -> TokenType.TOKEN_TYPE.UNMATCHED_PARENTHESIS;
                    default -> TokenType.INVALID;
                };
            }
        }
        if (numberBuffer.length() > 0) {
            tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuffer.toString()), null, input.length() - numberBuffer.length()));
        }
        return tokens;
    }

    private static List<Token> toRPN(final List<Token> tokens) throws IllegalArgumentException {
        final List<Token> outputQueue = new ArrayList<>();
        final Stack<Token> operatorStack = new Stack<>();
        for (final Token token : tokens) {
            switch (token.type) {
                case NUMBER:
                    outputQueue.add(token);
                    break;
                case OPERATOR:
                    while (!operatorStack.isEmpty()) {
                        final Token o2 = operatorStack.peek();
                        if ((o2.type == TokenType.OPERATOR && token.op.precedence <= o2.op.precedence &&
                                !!(token.op.leftAssociative ^ (token.op.precedence <= o2.op.precedence)))
                                || o2.type == TokenType.LPAREN) {
                            break;
                        }
                        outputQueue.add(operatorStack.pop());
                    }
                    operatorStack.push(token);
                    break;
                case LPAREN:
                    operatorStack.push(token);
                    break;
                case RPAREN:
                    while (!operatorStack.isEmpty() && operatorStack.peek().type != TokenType.LPAREN) {
                        outputQueue.add(operatorStack.pop());
                    }
                    if (operatorStack.isEmpty() || operatorStack.peek().type != TokenType.LPAREN) {
                        throw new IllegalArgumentException("Mismatched parentheses");
                    }
                    operatorStack.pop();
                    break;
            }
        }
        while (!operatorStack.isEmpty()) {
            final Token o = operatorStack.pop();
            if (o.type == TokenType.LPAREN || o.type == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses");
            }
            outputQueue.add(o);
        }
        return outputQueue;
    }

    private static BigDecimal evalRPN(final List<Token> rpn) throws IllegalArgumentException {
        final Stack<BigDecimal> stack = new Stack<>();
        for (final Token token : rpn) {
            switch (token.type) {
                case NUMBER:
                    stack.push(token.value);
                    break;
                case OPERATOR:
                    try {
                        final BigDecimal b = stack.pop();
                        final BigDecimal a = stack.pop();
                        switch (token.op) {
                            case PLUS:
                                stack.push(a.add(b));
                                break;
                            case MINUS:
                                stack.push(a.subtract(b));
                                break;
                            case MINUS_U:
                                stack.push(b.negate());
                                break;
                            case MULTIPLY:
                                stack.push(a.multiply(b));
                                break;
                            case DIVIDE:
                                stack.push(divide(a, b));
                                break;
                        }
                    } catch (EmptyStackException e) {
                        throw new IllegalArgumentException("Malformed expression");
                    }
                    break;
            }
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("Malformed expression");
        }
        return stack.pop();
    }

    private static boolean isUnaryMinus(final TokenType prev, final char prevChar) {
        return prev == null || prev == TokenType.OPERATOR || prev == TokenType.LPAREN || (prev == TokenType.TOKEN_TYPE.UNMATCHED_PARENTHESIS && prevChar == '(');
    }

    private static BigDecimal divide(final BigDecimal a, final BigDecimal b) throws IllegalArgumentException {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }

    private static class Token {
        TokenType type;
        BigDecimal value;
        Operator op;
        int pos;

        Token(final TokenType type, final BigDecimal value, final Operator op, final int pos) {
            this.type = type;
            this.value = value;
            this.op = op;
            this.pos = pos;
        }
    }

    private enum TokenType {
        NUMBER, OPERATOR, LPAREN, RPAREN, INVALID, UNMATCHED_PARENTHESIS
    }

    private enum Operator {
        PLUS('+', 2, true),
        MINUS('-', 2, true),
        MINUS_U('-', 4, true), // Unary_minus has higher precedence
        MULTIPLY('*', 3, true),
        DIVIDE('/', 3, true);

        char symbol;
        int precedence;
        boolean leftAssociative;

        Operator(final char symbol, final int precedence, final boolean leftAssociative) {
            this.symbol = symbol;
            this.precedence = precedence;
            this.leftAssociative = leftAssociative;
        }
    }
}