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
        final List<String> historyLog = new ArrayList<>();
        for (final List<String> entry : HISTORY) {
            historyLog.add(entry.get(0) + " = " + entry.get(1));
        }
        return historyLog;
    }

    public static void clearHistory() {
        HISTORY.clear();
    }

    public static void main(final String[] args) {
        evaluate("2+3*4");
        evaluate("(2+3)*4.5");
        evaluate("3-(-1)");
        evaluate("3/(3-3)");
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
                    try {
                        tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuffer.toString()), null, i - numberBuffer.length()));
                        numberBuffer.setLength(0);
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("Malformed number starting at position " + (i - numberBuffer.length()), e);
                    }
                }

                switch (c) {
                    case '+':
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.PLUS, i));
                        lastType = TokenType.OPERATOR;
                        break;
                    case '-':
                        boolean unary = isUnaryMinus(lastType, i == 0 ? '\0' : input.charAt(i - 1));
                        tokens.add(new Token(TokenType.OPERATOR, null, unary ? Operator.UNARY_MINUS : Operator.MINUS, i));
                        lastType = TokenType.OPERATOR;
                        break;
                    case '*':
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.MULTIPLY, i));
                        lastType = TokenType.OPERATOR;
                        break;
                    case '/':
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.DIVIDE, i));
                        lastType = TokenType.OPERATOR;
                        break;
                    case '(':
                        tokens.add(new Token(TokenType.LPAREN, null, null, i));
                        lastType = TokenType.LPAREN;
                        break;
                    case ')':
                        tokens.add(new Token(TokenType.RPAREN, null, null, i));
                        lastType = TokenType.RPAREN;
                        break;
                    default:
                        throw new IllegalArgumentException("Invalid character '" + c + "' at position " + i);
                }
            }
        }

        if (numberBuffer.length() > 0) {
            try {
                tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuffer.toString()), null, input.length() - numberBuffer.length()));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Malformed number at the end of input", e);
            }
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
                    while (!operatorStack.isEmpty() && operatorStack.peek().type == TokenType.OPERATOR) {
                        final Token o2 = operatorStack.peek();
                        boolean checkAssoc = o2.op.leftAssociative && token.op.precedence <= o2.op.precedence ||
                                !o2.op.leftAssociative && token.op.precedence < o2.op.precedence;
                        if (checkAssoc) {
                            outputQueue.add(operatorStack.pop());
                        } else {
                            break;
                        }
                    }
                    operatorStack.push(token);
                    break;
                case LPAREN:
                    operatorStack.push(token);
                    break;
                case RPAREN:
                    boolean unbalanced = true;
                    while (!operatorStack.isEmpty()) {
                        final Token o = operatorStack.pop();
                        if (o.type == TokenType.LPAREN) {
                            unbalanced = false;
                            break;
                        } else {
                            outputQueue.add(o);
                        }
                    }
                    if (unbalanced) {
                        throw new IllegalArgumentException("Mismatched right parenthesis at position " + token.pos);
                    }
                    break;
            }
        }

        while (!operatorStack.isEmpty()) {
            final Token o = operatorStack.pop();
            if (o.type == TokenType.LPAREN || o.type == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched left parenthesis at position " + o.pos);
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
                        BigDecimal a = BigDecimal.ZERO;
                        if (token.op != Operator.UNARY_MINUS) {
                            a = stack.pop();
                        }
                        switch (token.op) {
                            case PLUS:
                                stack.push(a.add(b));
                                break;
                            case MINUS:
                                stack.push(a.subtract(b));
                                break;
                            case UNARY_MINUS:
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
                        throw new IllegalArgumentException("Unexpected mismatch in elements count during RPN evaluation.");
                    }
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type during RPN evaluation.");
            }
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Non-balanced elements count during RPN evaluation.");
        }

        return stack.pop();
    }

    private static boolean isUnaryMinus(final TokenType prev, final char prevChar) {
        return prev == null || prev == TokenType.LPAREN || (prev == TokenType.OPERATOR && tokenAsUnaryOperator(prevChar));
    }

    private static BigDecimal divide(final BigDecimal a, final BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero.");
        }
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }

    private static boolean tokenAsUnaryOperator(final char prevChar) {
        return prevChar == '+' || prevChar == '-' || prevChar == '*' || prevChar == '/' || prevChar == '(';
    }

    static class Token {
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

    enum TokenType {
        NUMBER, OPERATOR, LPAREN, RPAREN
    }

    enum Operator {
        PLUS('+', 2, true),
        MINUS('-', 2, true),
        UNARY_MINUS('-', 3, true),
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