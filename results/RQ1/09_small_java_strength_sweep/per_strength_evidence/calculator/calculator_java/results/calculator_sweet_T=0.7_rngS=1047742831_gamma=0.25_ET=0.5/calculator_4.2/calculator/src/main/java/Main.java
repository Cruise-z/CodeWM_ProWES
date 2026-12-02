import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;

class Main {
    private static final int DIVISION_SCALE = 10;
    private static final Stack<BigDecimal> operandStack = new Stack<>();
    private static final Stack<Token> operatorStack = new Stack<>();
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
        // Example deterministic evaluations
        evaluate("2+3*4");
        evaluate("(2+3)*4.5");
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        int pos = 0;
        while (pos < input.length()) {
            char c = input.charAt(pos);
            if (Character.isWhitespace(c)) {
                pos++;
            } else if (Character.isDigit(c) || c == '.') {
                int startPos = pos;
                while (pos < input.length() && (Character.isDigit(input.charAt(pos)) || input.charAt(pos) == '.')) {
                    pos++;
                }
                try {
                    BigDecimal value = new BigDecimal(input.substring(startPos, pos));
                    tokens.add(new Token(TokenType.NUMBER, value, null, startPos));
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Invalid number: " + input.substring(startPos, pos), e);
                }
            } else if (c == '+' || c == '-' || c == '*' || c == '/') {
                Token currentToken = new Token(TokenType.OPERATOR, null, Operator.fromSymbol(c), pos);
                if (isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), c)) {
                    // Handle unary minus
                    // Replace '-' token with '-' unary operation token
                    currentToken.value = new BigDecimal("-1");
                    currentToken.type = TokenType.NUMBER;
                    tokens.add(currentToken);
                    // Add implicit '*' before unary operation token to handle "-1 * (rest)"
                    if (!tokens.isEmpty() && tokens.get(tokens.size() - 2).type != TokenType.OPERATOR) {
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.MULTIPLY, pos));
                    }
                } else {
                    tokens.add(currentToken);
                }
                pos++;
            } else if (c == '(') {
                tokens.add(new Token(TokenType.LPAREN, null, null, pos));
                pos++;
            } else if (c == ')') {
                tokens.add(new Token(TokenType.RPAREN, null, null, pos));
                pos++;
            } else {
                throw new IllegalArgumentException("Invalid character '" + c + "' at position " + pos);
            }
        }
        return tokens;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> outputQueue = new ArrayList<>();
        for (Token token : tokens) {
            switch (token.type) {
                case NUMBER:
                    outputQueue.add(token);
                    break;
                case OPERATOR:
                    while (!operatorStack.isEmpty()) {
                        Token o2 = operatorStack.peek();
                        if (o2.type == TokenType.OPERATOR && ((Operator.LEFT_ASSOCIATIVE && token.op.precedence <= o2.op.precedence)
                                || (!Operator.LEFT_ASSOCIATIVE && token.op.precedence < o2.op.precedence))) {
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
                    while (!operatorStack.isEmpty()) {
                        Token o2 = operatorStack.pop();
                        if (o2.type == TokenType.LPAREN) {
                            break;
                        } else {
                            outputQueue.add(o2);
                        }
                    }
                    if (operatorStack.isEmpty()) {
                        throw new IllegalArgumentException("Mismatched parentheses");
                    }
                    break;
            }
        }
        while (!operatorStack.isEmpty()) {
            Token o2 = operatorStack.pop();
            if (o2.type == TokenType.LPAREN || o2.type == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses");
            }
            outputQueue.add(o2);
        }
        return outputQueue;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        for (Token token : rpn) {
            switch (token.type) {
                case NUMBER:
                    operandStack.push(token.value);
                    break;
                case OPERATOR:
                    if (operandStack.size() < 2) {
                        throw new IllegalArgumentException("Invalid expression at position " + token.pos);
                    }
                    BigDecimal b = operandStack.pop();
                    BigDecimal a = operandStack.pop();
                    BigDecimal result = switch (token.op) {
                        case PLUS -> a.add(b);
                        case MINUS -> a.subtract(b);
                        case MULTIPLY -> a.multiply(b);
                        case DIVIDE -> divide(a, b);
                    };
                    operandStack.push(result);
                    break;
            }
        }
        if (operandStack.size() != 1) {
            throw new IllegalArgumentException("Invalid expression");
        }
        return operandStack.pop();
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return currentChar == '-' && (prev == null || prev.type == TokenType.OPERATOR || prev.type == TokenType.LPAREN);
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero at position");
        }
        return a.divide(b, DIVISION_SCALE, RoundingMode.HALF_UP);
    }

    enum TokenType {
        NUMBER, OPERATOR, LPAREN, RPAREN
    }

    enum Operator {
        PLUS('+', 2, true),
        MINUS('-', 2, true),
        MULTIPLY('*', 3, true),
        DIVIDE('/', 3, true);

        static final boolean LEFT_ASSOCIATIVE = true;

        private final char symbol;
        private final int precedence;

        Operator(char symbol, int precedence, boolean leftAssociative) {
            this.symbol = symbol;
            this.precedence = precedence;
            Operator.LEFT_ASSOCIATIVE = leftAssociative;
        }

        static Operator fromSymbol(char symbol) throws IllegalArgumentException {
            for (Operator op : Operator.values()) {
                if (op.symbol == symbol) {
                    return op;
                }
            }
            throw new IllegalArgumentException("Invalid operator symbol '" + symbol + "'");
        }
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
}