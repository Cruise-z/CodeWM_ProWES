import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;

class Main {
    private static final List<String> HISTORY = new ArrayList<>();

    public static BigDecimal evaluate(String expr) throws IllegalArgumentException {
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

    public static void main(String[] args) {
        // Deterministic demo evaluates fixed expressions (no I/O)
        evaluate("2+3*4");
        evaluate("(2+3)*4.5");
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder numberBuffer = new StringBuilder();
        Operator prevOperator = null;

        for (int pos = 0; pos < input.length(); pos++) {
            char c = input.charAt(pos);

            if (Character.isWhitespace(c)) {
                continue;
            }

            if (Character.isDigit(c) || c == '.') {
                if (prevOperator == Operator.MINUS && (numberBuffer.length() == 0 || (numberBuffer.length() == 1 && numberBuffer.charAt(0) == '-'))) {
                    numberBuffer.append(c);
                } else {
                    if (numberBuffer.length() > 0) {
                        addNumberToken(tokens, numberBuffer);
                        numberBuffer.setLength(0);
                    }
                    numberBuffer.append(c);
                }
            } else if (isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), c)) {
                if (numberBuffer.length() == 0) {
                    numberBuffer.append('-');
                } else {
                    addNumberToken(tokens, numberBuffer);
                    numberBuffer.setLength(0);
                    numberBuffer.append('-');
                }
            } else if (Operator.isOperator(c)) {
                if (numberBuffer.length() > 0) {
                    addNumberToken(tokens, numberBuffer);
                    numberBuffer.setLength(0);
                }
                tokens.add(new Token(TokenType.OPERATOR, BigDecimal.ZERO, Operator.valueOfSymbol(c), pos));
            } else if (c == '(') {
                if (numberBuffer.length() > 0) {
                    addNumberToken(tokens, numberBuffer);
                    numberBuffer.setLength(0);
                }
                tokens.add(new Token(TokenType.LPAREN, BigDecimal.ZERO, null, pos));
            } else if (c == ')') {
                if (numberBuffer.length() > 0) {
                    addNumberToken(tokens, numberBuffer);
                    numberBuffer.setLength(0);
                }
                tokens.add(new Token(TokenType.RPAREN, BigDecimal.ZERO, null, pos));
            } else {
                throw new IllegalArgumentException("Invalid character '" + c + "' at position " + pos);
            }
            if (Operator.isOperator(c)) {
                prevOperator = Operator.valueOfSymbol(c);
            } else {
                prevOperator = null;
            }
        }

        if (numberBuffer.length() > 0) {
            addNumberToken(tokens, numberBuffer);
        }

        return tokens;
    }

    private static void addNumberToken(List<Token> tokens, StringBuilder numberBuffer) throws IllegalArgumentException {
        try {
            BigDecimal number = new BigDecimal(numberBuffer.toString());
            tokens.add(new Token(TokenType.NUMBER, number, null, 0));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid number: " + numberBuffer.toString());
        }
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> outputQueue = new ArrayList<>();
        Stack<Token> operatorStack = new Stack<>();

        for (Token token : tokens) {
            switch (token.type) {
                case NUMBER:
                    outputQueue.add(token);
                    break;
                case OPERATOR:
                    while (!operatorStack.isEmpty()) {
                        Token o2 = operatorStack.peek();
                        if (o2.type != TokenType.OPERATOR) break;
                        if (token.op.precedence > o2.op.precedence ||
                                (token.op.precedence == o2.op.precedence && token.op.leftAssociative)) {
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
                    boolean foundLeftParen = false;
                    while (!operatorStack.isEmpty()) {
                        Token o2 = operatorStack.pop();
                        if (o2.type == TokenType.LPAREN) {
                            foundLeftParen = true;
                            break;
                        } else if (o2.type == TokenType.OPERATOR) {
                            outputQueue.add(o2);
                        } else {
                            throw new IllegalArgumentException("Unexpected token: " + o2.type + " at position " + o2.pos);
                        }
                    }
                    if (!foundLeftParen) {
                        throw new IllegalArgumentException("Mismatched parentheses");
                    }
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token: " + token.type + " at position " + token.pos);
            }
        }

        while (!operatorStack.isEmpty()) {
            Token o2 = operatorStack.pop();
            if (o2.type == TokenType.LPAREN || o2.type == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses");
            }
            if (o2.type != TokenType.OPERATOR) break;
            outputQueue.add(o2);
        }

        return outputQueue;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Stack<BigDecimal> valueStack = new Stack<>();

        for (Token token : rpn) {
            switch (token.type) {
                case NUMBER:
                    valueStack.push(token.value);
                    break;
                case OPERATOR:
                    if (valueStack.size() < 2) {
                        throw new IllegalArgumentException("Insufficient operands for operator '" + token.op.symbol + "'");
                    }
                    BigDecimal b = valueStack.pop();
                    BigDecimal a = valueStack.pop();
                    valueStack.push(token.op.execute(a, b));
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token: " + token.type + " at position " + token.pos);
            }
        }

        if (valueStack.size() != 1) {
            throw new IllegalArgumentException("Invalid expression, too many operands");
        }

        return valueStack.pop();
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return prev == null || prev.type != TokenType.NUMBER && prev.type != TokenType.RPAREN && currentChar == '-' &&
               (prev.type != TokenType.OPERATOR || prev.op == Operator.MINUS);
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }

    static class Token {
        TokenType type;
        BigDecimal value;
        Operator op;
        int pos;

        Token(TokenType type, BigDecimal value, Operator op, int pos) {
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
        MULTIPLY('*', 3, true),
        DIVIDE('/', 3, true);

        char symbol;
        int precedence;
        boolean leftAssociative;

        Operator(char symbol, int precedence, boolean leftAssociative) {
            this.symbol = symbol;
            this.precedence = precedence;
            this.leftAssociative = leftAssociative;
        }

        static Operator valueOfSymbol(char symbol) throws IllegalArgumentException {
            for (Operator o : Operator.values()) {
                if (o.symbol == symbol) {
                    return o;
                }
            }
            throw new IllegalArgumentException("Unknown operator '" + symbol + "'");
        }

        BigDecimal execute(BigDecimal a, BigDecimal b) {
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
                    throw new IllegalArgumentException("Unknown operator '" + this + "'");
            }
        }

        static boolean isOperator(char c) {
            for (Operator o : Operator.values()) {
                if (o.symbol == c) {
                    return true;
                }
            }
            return false;
        }
    }
}