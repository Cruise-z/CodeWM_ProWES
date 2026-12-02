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
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            if (Character.isWhitespace(c)) {
                continue;
            }
            if (Character.isDigit(c) || c == '.') {
                numberBuffer.append(c);
            } else {
                if (numberBuffer.length() > 0) {
                    tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuffer.toString()), null, i));
                    numberBuffer.setLength(0);
                }
                if (Operator.isOperator(c)) {
                    Operator current = Operator.valueOfSymbol(c);
                    if (isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), c)) {
                        numberBuffer.append('-');
                    } else {
                        tokens.add(new Token(TokenType.OPERATOR, null, current, i));
                        prevOperator = current;
                    }
                } else if (c == '(') {
                    tokens.add(new Token(TokenType.LPAREN, null, null, i));
                } else if (c == ')') {
                    tokens.add(new Token(TokenType.RPAREN, null, null, i));
                } else {
                    throw new IllegalArgumentException("Invalid character at position " + i + ": " + c);
                }
            }
        }
        if (numberBuffer.length() > 0) {
            tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuffer.toString()), null, input.length() - 1));
        }
        return tokens;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> outputQueue = new ArrayList<>();
        Stack<Token> opStack = new Stack<>();
        for (Token token : tokens) {
            switch (token.type) {
                case NUMBER:
                    outputQueue.add(token);
                    break;
                case OPERATOR:
                    while (!opStack.isEmpty()) {
                        Token top = opStack.peek();
                        if (top.type != TokenType.OPERATOR) {
                            break;
                        }
                        boolean precCond = top.op.precedence > token.op.precedence;
                        boolean assocCond = top.op.precedence == token.op.precedence && token.op.leftAssociative;
                        if (precCond || assocCond) {
                            outputQueue.add(opStack.pop());
                        } else {
                            break;
                        }
                    }
                    opStack.push(token);
                    break;
                case LPAREN:
                    opStack.push(token);
                    break;
                case RPAREN:
                    boolean hasLeftParen = false;
                    while (!opStack.isEmpty()) {
                        Token top = opStack.pop();
                        if (top.type == TokenType.LPAREN) {
                            hasLeftParen = true;
                            break;
                        }
                        outputQueue.add(top);
                    }
                    if (!hasLeftParen) {
                        throw new IllegalArgumentException("Mismatched parentheses.");
                    }
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type: " + token.type);
            }
        }
        while (!opStack.isEmpty()) {
            Token top = opStack.pop();
            if (top.type == TokenType.LPAREN || top.type == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses.");
            }
            outputQueue.add(top);
        }
        return outputQueue;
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
                        throw new IllegalArgumentException("Insufficient operands for operator " + token.op.symbol + " at position " + token.pos);
                    }
                    BigDecimal b = stack.pop();
                    BigDecimal a = stack.pop();
                    stack.push(switch (token.op) {
                        case PLUS -> a.add(b);
                        case MINUS -> a.subtract(b);
                        case MULTIPLY -> a.multiply(b);
                        case DIVIDE -> divide(a, b);
                    });
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type: " + token.type);
            }
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("Invalid expression: leftover values on stack.");
        }
        return stack.pop();
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return prev == null || (prev.type != TokenType.NUMBER && prev.type != TokenType.RPAREN);
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero.");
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

        static Operator valueOfSymbol(char symbol) {
            for (Operator op : Operator.values()) {
                if (op.symbol == symbol) {
                    return op;
                }
            }
            throw new IllegalArgumentException("Invalid operator symbol: " + symbol);
        }

        static boolean isOperator(char c) {
            for (Operator op : Operator.values()) {
                if (op.symbol == c) {
                    return true;
                }
            }
            return false;
        }
    }
}