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
        String numberLiteral = "";
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            if (Character.isDigit(c) || c == '.') {
                numberLiteral += c;
            } else {
                if (!numberLiteral.isEmpty()) {
                    addNumberToken(tokens, numberLiteral, i);
                    numberLiteral = "";
                }
                Token token = switch (c) {
                    case '+' -> new Token(TokenType.OPERATOR, BigDecimal.ZERO, Operator.PLUS, i);
                    case '-' -> createMinusToken(tokens, i - 1 > 0 ? tokens.get(tokens.size() - 1) : null, i);
                    case '*' -> new Token(TokenType.OPERATOR, BigDecimal.ZERO, Operator.MULTIPLY, i);
                    case '/' -> new Token(TokenType.OPERATOR, BigDecimal.ZERO, Operator.DIVIDE, i);
                    case '(' -> new Token(TokenType.LPAREN, BigDecimal.ZERO, null, i);
                    case ')' -> new Token(TokenType.RPAREN, BigDecimal.ZERO, null, i);
                    default -> throw new IllegalArgumentException("Invalid character '" + c + "' at position " + i);
                };
                tokens.add(token);
            }
        }
        if (!numberLiteral.isEmpty()) {
            addNumberToken(tokens, numberLiteral, input.length());
        }
        return tokens;
    }

    private static Token createMinusToken(List<Token> tokens, Token prevToken, int pos) {
        if (prevToken != null && (prevToken.type == TokenType.NUMBER || prevToken.type == TokenType.RPAREN)) {
            return new Token(TokenType.OPERATOR, BigDecimal.ZERO, Operator.MINUS, pos);
        } else {
            return new Token(TokenType.OPERATOR, BigDecimal.ZERO, Operator.PLUS, pos - 1); // Fake unary as binary
        }
    }

    private static void addNumberToken(List<Token> tokens, String literal, int pos) throws IllegalArgumentException {
        try {
            BigDecimal value = new BigDecimal(literal);
            tokens.add(new Token(TokenType.NUMBER, value, null, pos));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Malformed number literal at position " + pos);
        }
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> outputQueue = new ArrayList<>();
        for (Token token : tokens) {
            switch (token.type) {
                case NUMBER -> outputQueue.add(token);
                case OPERATOR -> processOperatorForRPN(outputQueue, token);
                case LPAREN -> operatorStack.push(token);
                case RPAREN -> processRpARENForRPN(outputQueue);
                default -> throw new IllegalArgumentException("Unexpected token type " + token.type + " at position " + token.pos);
            }
        }
        while (!operatorStack.isEmpty()) {
            Token o2 = operatorStack.pop();
            if (o2.type == TokenType.LPAREN || o2.type == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses found");
            }
            outputQueue.add(o2);
        }
        return outputQueue;
    }

    private static void processOperatorForRPN(List<Token> outputQueue, Token token) {
        while (!operatorStack.isEmpty()) {
            Token o2 = operatorStack.peek();
            if (((token.op.leftAssociative && token.op.precedence <= o2.op.precedence)
                    || (token.op.precedence < o2.op.precedence)) && ((o2.type == TokenType.OPERATOR))) {
                outputQueue.add(operatorStack.pop());
            } else {
                break;
            }
        }
        operatorStack.push(token);
    }

    private static void processRpARENForRPN(List<Token> outputQueue) throws IllegalArgumentException {
        while (!operatorStack.isEmpty()) {
            Token o2 = operatorStack.pop();
            if (o2.type == TokenType.LPAREN) {
                break;
            } else if (o2.type == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses found");
            } else {
                outputQueue.add(o2);
            }
        }
        if (operatorStack.isEmpty()) {
            throw new IllegalArgumentException("Mismatched parentheses found");
        }
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        for (Token token : rpn) {
            switch (token.type) {
                case NUMBER -> operandStack.push(token.value);
                case OPERATOR -> processOperatorForEval(token);
                default -> throw new IllegalArgumentException("Unexpected token type " + token.type + " at position " + token.pos);
            }
        }
        if (operandStack.size() != 1) {
            throw new IllegalArgumentException("Invalid expression syntax");
        }
        return operandStack.pop();
    }

    private static void processOperatorForEval(Token token) {
        BigDecimal b = operandStack.pop();
        BigDecimal a = operandStack.pop();
        operatorSwitch:
        switch (token.op) {
            case PLUS -> operandStack.push(a.add(b));
            case MINUS -> operandStack.push(a.subtract(b));
            case MULTIPLY -> operandStack.push(a.multiply(b));
            case DIVIDE -> {
                if (b.compareTo(BigDecimal.ZERO) == 0) {
                    throw new IllegalArgumentException("Division by zero");
                }
                operandStack.push(divide(a, b));
            }
            default -> throw new IllegalArgumentException("Unknown operator symbol '" + token.op.symbol + "'");
        }
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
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

        final char symbol;
        final int precedence;
        final boolean leftAssociative;

        Operator(char symbol, int precedence, boolean leftAssociative) {
            this.symbol = symbol;
            this.precedence = precedence;
            this.leftAssociative = leftAssociative;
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
    }
}