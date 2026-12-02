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
        String numberBuffer = "";
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            if (Character.isWhitespace(c)) {
                continue;
            }
            if (Character.isDigit(c) || c == '.') {
                numberBuffer += c;
            } else {
                if (!numberBuffer.isEmpty()) {
                    tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuffer)));
                    numberBuffer = "";
                }
                Token newToken = switch (c) {
                    case '+' -> new Token(TokenType.OPERATOR, Operator.PLUS, i);
                    case '-' -> {
                        boolean isUnary = isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), c);
                        yield isUnary ? new Token(TokenType.NUMBER, BigDecimal.ZERO.subtract(tokens.remove(tokens.size() - 1).getValue())) : new Token(TokenType.OPERATOR, Operator.MINUS, i);
                    }
                    case '*' -> new Token(TokenType.OPERATOR, Operator.MULTIPLY, i);
                    case '/' -> new Token(TokenType.OPERATOR, Operator.DIVIDE, i);
                    case '(' -> new Token(TokenType.LPAREN, i);
                    case ')' -> new Token(TokenType.RPAREN, i);
                    default -> throw new IllegalArgumentException("Invalid character '" + c + "' at position " + i);
                };
                tokens.add(newToken);
            }
        }
        if (!numberBuffer.isEmpty()) {
            tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuffer)));
        }
        return tokens;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> rpn = new ArrayList<>();
        for (Token token : tokens) {
            switch (token.getType()) {
                case NUMBER -> rpn.add(token);
                case OPERATOR -> {
                    while (!operatorStack.isEmpty() && operatorStack.peek().getType() == TokenType.OPERATOR &&
                            ((Operator) operatorStack.peek().getOp()).getPrecedence() > ((Operator) token.getOp()).getPrecedence() ||
                            (((Operator) operatorStack.peek().getOp()).getPrecedence() == ((Operator) token.getOp()).getPrecedence() &&
                                    ((Operator) operatorStack.peek().getOp()).isLeftAssociative())) {
                        rpn.add(operatorStack.pop());
                    }
                    operatorStack.push(token);
                }
                case LPAREN -> operatorStack.push(token);
                case RPAREN -> {
                    while (!operatorStack.isEmpty() && operatorStack.peek().getType() != TokenType.LPAREN) {
                        rpn.add(operatorStack.pop());
                    }
                    if (operatorStack.isEmpty()) {
                        throw new IllegalArgumentException("Mismatched parentheses: found unmatched ')'");
                    }
                    operatorStack.pop(); // remove the LPAREN
                }
            }
        }
        while (!operatorStack.isEmpty()) {
            Token remaining = operatorStack.pop();
            if (remaining.getType() == TokenType.LPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses: found unmatched '('");
            }
            rpn.add(remaining);
        }
        return rpn;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        for (Token token : rpn) {
            switch (token.getType()) {
                case NUMBER -> operandStack.push(token.getValue());
                case OPERATOR -> {
                    BigDecimal b = operandStack.pop();
                    BigDecimal a = operandStack.pop();
                    Operate(a, b, (Operator) token.getOp());
                }
                default -> throw new IllegalArgumentException("Unexpected token " + token);
            }
        }
        if (operandStack.size() != 1) {
            throw new IllegalArgumentException("Invalid expression structure after parsing.");
        }
        return operandStack.pop();
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return a.divide(b, DIVISION_SCALE, RoundingMode.HALF_UP);
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return prev == null || prev.getType() != TokenType.NUMBER && prev.getType() != TokenType.RPAREN;
    }

    private static void Operate(BigDecimal a, BigDecimal b, Operator op) {
        switch (op) {
            case PLUS -> operandStack.push(a.add(b));
            case MINUS -> operandStack.push(a.subtract(b));
            case MULTIPLY -> operandStack.push(a.multiply(b));
            case DIVIDE -> operandStack.push(divide(a, b));
        }
    }

    enum TokenType {
        NUMBER, OPERATOR, LPAREN, RPAREN
    }

    enum Operator {
        PLUS('+', 1, true),
        MINUS('-', 1, true),
        MULTIPLY('*', 2, true),
        DIVIDE('/', 2, true);

        private final char symbol;
        private final int precedence;
        private final boolean leftAssociative;

        Operator(char symbol, int precedence, boolean leftAssociative) {
            this.symbol = symbol;
            this.precedence = precedence;
            this.leftAssociative = leftAssociative;
        }

        public char getSymbol() {
            return symbol;
        }

        public int getPrecedence() {
            return precedence;
        }

        public boolean isLeftAssociative() {
            return leftAssociative;
        }
    }

    static class Token {
        private final TokenType type;
        private final BigDecimal value;
        private final Operator op;
        private final int pos;

        Token(TokenType type, BigDecimal value) {
            this.type = type;
            this.value = value;
            this.op = null;
            this.pos = -1;
        }

        Token(TokenType type, Operator op, int pos) {
            this.type = type;
            this.value = null;
            this.op = op;
            this.pos = pos;
        }

        TokenType getType() {
            return type;
        }

        BigDecimal getValue() {
            return value;
        }

        Operator getOp() {
            return op;
        }

        int getPos() {
            return pos;
        }
    }
}