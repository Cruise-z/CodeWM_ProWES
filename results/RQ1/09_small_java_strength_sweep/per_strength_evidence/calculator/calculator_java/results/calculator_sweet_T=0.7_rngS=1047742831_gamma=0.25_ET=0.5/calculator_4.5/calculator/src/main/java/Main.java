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
                    // Peek next number
                    if (++pos >= input.length() || !Character.isDigit(input.charAt(pos))) {
                        throw new IllegalArgumentException("Invalid unary minus usage", new Exception("Invalid operand"));
                    }
                    // Read number
                    int startPos = pos;
                    while (pos < input.length() && (Character.isDigit(input.charAt(pos)) || input.charAt(pos) == '.')) {
                        pos++;
                    }
                    try {
                        BigDecimal value = new BigDecimal(input.substring(startPos, pos));
                        value = value.multiply(currentToken.value);
                        tokens.add(new Token(TokenType.NUMBER, value, null, startPos));
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("Invalid number after unary minus: " + input.substring(startPos, pos), e);
                    }
                } else {
                    tokens.add(currentToken);
                    pos++;
                }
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
                        if (o2.type != TokenType.OPERATOR) {
                            break;
                        }
                        if ((token.op.leftAssociative && token.op.precedence <= o2.op.precedence)
                                || (token.op.precedence < o2.op.precedence)) {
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
                        } else if (o2.type != TokenType.OPERATOR) {
                            throw new IllegalArgumentException("Invalid symbol '" + o2.value + "'");
                        }
                        outputQueue.add(o2);
                    }
                    if (operatorStack.isEmpty()) {
                        throw new IllegalArgumentException("Mismatched parentheses");
                    }
                    // Check top stack operator is '('
                    Token o2 = operatorStack.peek();
                    if (o2.type != TokenType.LPAREN) {
                        throw new IllegalArgumentException("Mismatched parentheses");
                    }
                    // If operator stack ran out without finding ')', mismatched parentheses
                    // If current Token isn't ')' also raise issue
                    // If current Token isn't ')' also raise issue
                    break;
            }
        }
        while (!operatorStack.isEmpty()) {
            Token o2 = operatorStack.pop();
            if (o2.type == TokenType.LPAREN) {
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
                    // Requires two operands in reverse polish notation
                    if (operandStack.size() < 2) {
                        throw new IllegalArgumentException("Invalid operand size");
                    }
                    BigDecimal b = operandStack.pop();
                    BigDecimal a = operandStack.pop();
                    BigDecimal result;
                    switch (token.op) {
                        case PLUS:
                            result = a.add(b);
                            break;
                        case MINUS:
                            result = a.subtract(b);
                            break;
                        case MULTIPLY:
                            result = a.multiply(b);
                            break;
                        case DIVIDE:
                            try {
                                result = divide(a, b);
                            } catch (ArithmeticException e) {
                                throw new IllegalArgumentException("Division by zero");
                            }
                            break;
                        default:
                            throw new IllegalArgumentException("Invalid operator");
                    }
                    operandStack.push(result);
                    break;
                default:
                    throw new IllegalArgumentException("Invalid symbol '" + token.value + "'");
            }
        }
        if (operandStack.size() != 1) {
            throw new IllegalArgumentException("Invalid operand size");
        }
        return operandStack.pop();
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return prev == null || (prev.type != TokenType.NUMBER && prev.type != TokenType.RPAREN);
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

        static Operator fromSymbol(char symbol) {
            for (Operator op : values()) {
                if (op.symbol == symbol) {
                    return op;
                }
            }
            throw new IllegalArgumentException("Unknown operator symbol '" + symbol + "'");
        }

        public final char symbol;
        public final int precedence;
        public final boolean leftAssociative;

        Operator(char symbol, int precedence, boolean leftAssociative) {
            this.symbol = symbol;
            this.precedence = precedence;
            this.leftAssociative = leftAssociative;
        }
    }

    static class Token {
        public final TokenType type;
        public final BigDecimal value;
        public final Operator op;
        public final int pos;

        Token(TokenType type, BigDecimal value, Operator op, int pos) {
            this.type = type;
            this.value = value;
            this.op = op;
            this.pos = pos;
        }
    }
}