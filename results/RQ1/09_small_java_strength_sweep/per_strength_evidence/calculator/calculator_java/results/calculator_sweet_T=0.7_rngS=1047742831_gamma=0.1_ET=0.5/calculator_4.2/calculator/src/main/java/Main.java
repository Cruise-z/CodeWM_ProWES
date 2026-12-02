import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EmptyStackException;
import java.util.List;
import java.util.Stack;

class Main {
    private static final int DIVISION_SCALE = 10;
    private static final RoundingMode ROUNDING_MODE = RoundingMode.HALF_UP;
    private static final List<String> HISTORY = new ArrayList<>();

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
        // Deterministic demo
        evaluate("2+3*4");
        evaluate("(2+3)*4.5");
        evaluate("3-(-2)");
        evaluate("3/(1-3)");
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder numberBuffer = new StringBuilder();
        int pos = 0;

        while (pos < input.length()) {
            char currentChar = input.charAt(pos);

            if (Character.isWhitespace(currentChar)) {
                pos++;
                continue;
            }

            if (Character.isDigit(currentChar) || currentChar == '.') {
                numberBuffer.append(currentChar);
            } else {
                if (numberBuffer.length() > 0) {
                    try {
                        tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuffer.toString()), null, pos));
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("Invalid number format at position " + pos);
                    }
                    numberBuffer.setLength(0);
                }

                if (Operator.hasSymbol(currentChar)) {
                    Operator op = Operator.fromSymbol(currentChar);
                    // Handle unary minus
                    if (op == Operator.MINUS && (tokens.isEmpty() || tokens.get(tokens.size() - 1).getType() != TokenType.NUMBER)) {
                        if (pos + 1 < input.length() && Character.isDigit(input.charAt(pos + 1))) {
                            numberBuffer.append('-');
                            pos++;
                            continue;
                        } else {
                            throw new IllegalArgumentException("Unary minus requires operand at position " + pos);
                        }
                    }
                    tokens.add(new Token(TokenType.OPERATOR, null, op, pos));
                } else if (currentChar == '(') {
                    tokens.add(new Token(TokenType.LPAREN, null, null, pos));
                } else if (currentChar == ')') {
                    tokens.add(new Token(TokenType.RPAREN, null, null, pos));
                } else {
                    throw new IllegalArgumentException("Unexpected character '" + currentChar + "' at position " + pos);
                }
            }
            pos++;
        }

        if (numberBuffer.length() > 0) {
            try {
                tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuffer.toString()), null, pos));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Invalid number format at position " + pos);
            }
        }

        return tokens;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> outputQueue = new ArrayList<>();
        Stack<Token> operatorStack = new Stack<>();

        for (Token token : tokens) {
            switch (token.getType()) {
                case NUMBER:
                    outputQueue.add(token);
                    break;
                case OPERATOR:
                    while (!operatorStack.isEmpty()) {
                        Token topToken = operatorStack.peek();
                        if (topToken.getType() == TokenType.OPERATOR && (
                                (topToken.getOp().getPrecedence() > token.getOp().getPrecedence()) ||
                                (topToken.getOp().getPrecedence() == token.getOp().getPrecedence() && token.getOp().isLeftAssociative()))) {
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
                    while (!operatorStack.isEmpty() && operatorStack.peek().getType() != TokenType.LPAREN) {
                        outputQueue.add(operatorStack.pop());
                    }
                    if (operatorStack.isEmpty()) {
                        throw new IllegalArgumentException("Mismatched parentheses: ')' at position " + token.getPos());
                    }
                    operatorStack.pop(); // Pop '('
                    break;
            }
        }

        while (!operatorStack.isEmpty()) {
            Token topToken = operatorStack.pop();
            if (topToken.getType() == TokenType.LPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses: '(' at position " + topToken.getPos());
            }
            outputQueue.add(topToken);
        }

        return outputQueue;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Stack<BigDecimal> stack = new Stack<>();

        for (Token token : rpn) {
            switch (token.getType()) {
                case NUMBER:
                    stack.push(token.getValue());
                    break;
                case OPERATOR:
                    try {
                        BigDecimal b = stack.pop();
                        BigDecimal a = stack.pop();
                        BigDecimal result = switch (token.getOp()) {
                            case PLUS -> a.add(b);
                            case MINUS -> a.subtract(b);
                            case MULTIPLY -> a.multiply(b);
                            case DIVIDE -> divide(a, b);
                        };
                        stack.push(result);
                    } catch (EmptyStackException e) {
                        throw new IllegalArgumentException("Insufficient operands for operator at position " + token.getPos());
                    }
                    break;
            }
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Expression resulted in invalid RPN stack state");
        }

        return stack.pop();
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return a.divide(b, DIVISION_SCALE, ROUNDING_MODE);
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return prev == null || (prev.getType() != TokenType.NUMBER && prev.getType() != TokenType.RPAREN);
    }

    private static class Token {
        private final TokenType type;
        private final BigDecimal value;
        private final Operator op;
        private final int pos;

        public Token(TokenType type, BigDecimal value, Operator op, int pos) {
            this.type = type;
            this.value = value;
            this.op = op;
            this.pos = pos;
        }

        public TokenType getType() {
            return type;
        }

        public BigDecimal getValue() {
            return value;
        }

        public Operator getOp() {
            return op;
        }

        public int getPos() {
            return pos;
        }
    }

    private enum TokenType {
        NUMBER, OPERATOR, LPAREN, RPAREN
    }

    private enum Operator {
        PLUS('+', 2, true),
        MINUS('-', 2, true),
        MULTIPLY('*', 3, true),
        DIVIDE('/', 3, true);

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

        public static boolean hasSymbol(char symbol) {
            return Arrays.stream(values()).anyMatch(op -> op.symbol == symbol);
        }

        public static Operator fromSymbol(char symbol) throws IllegalArgumentException {
            for (Operator op : values()) {
                if (op.symbol == symbol) {
                    return op;
                }
            }
            throw new IllegalArgumentException("Unknown operator symbol '" + symbol + "'");
        }
    }
}