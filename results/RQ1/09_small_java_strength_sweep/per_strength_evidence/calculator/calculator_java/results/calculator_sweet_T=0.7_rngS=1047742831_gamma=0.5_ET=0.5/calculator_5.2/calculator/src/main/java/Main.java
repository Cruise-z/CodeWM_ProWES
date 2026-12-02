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
                    Operator currentOperator = Operator.valueOfSymbol(c);
                    if (isUnaryMinus(prevOperator, c)) {
                        numberBuffer.append('-');
                    } else {
                        tokens.add(new Token(TokenType.OPERATOR, null, currentOperator, i));
                        prevOperator = currentOperator;
                    }
                } else if (c == '(') {
                    tokens.add(new Token(TokenType.LPAREN, null, null, i));
                    prevOperator = null;
                } else if (c == ')') {
                    tokens.add(new Token(TokenType.RPAREN, null, null, i));
                    prevOperator = null;
                } else {
                    throw new IllegalArgumentException("Invalid character '" + c + "' at position " + i);
                }
            }
        }
        if (numberBuffer.length() > 0) {
            tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuffer.toString()), null, input.length()));
        }
        return tokens;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> output = new ArrayList<>();
        Stack<Token> operators = new Stack<>();
        for (Token token : tokens) {
            switch (token.type) {
                case NUMBER:
                    output.add(token);
                    break;
                case OPERATOR:
                    while (!operators.isEmpty() && operators.peek().type == TokenType.OPERATOR) {
                        Token o2 = operators.peek();
                        if (o2.op.precedence >= token.op.precedence &&
                            (o2.op.precedence > token.op.precedence || !o2.op.leftAssociative)) {
                            output.add(operators.pop());
                        } else {
                            break;
                        }
                    }
                    operators.push(token);
                    break;
                case LPAREN:
                    operators.push(token);
                    break;
                case RPAREN:
                    while (!operators.isEmpty() && operators.peek().type != TokenType.LPAREN) {
                        output.add(operators.pop());
                    }
                    if (operators.isEmpty()) {
                        throw new IllegalArgumentException("Mismatched parentheses: ')' at position " + token.pos);
                    }
                    operators.pop();
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type: " + token.type + " at position " + token.pos);
            }
        }
        while (!operators.isEmpty()) {
            Token o2 = operators.pop();
            if (o2.type == TokenType.LPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses: '(' at position " + o2.pos);
            }
            output.add(o2);
        }
        return output;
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
                        throw new IllegalArgumentException("Insufficient operands for operator '" + token.op.symbol + "'");
                    }
                    BigDecimal b = stack.pop();
                    BigDecimal a = stack.pop();
                    stack.push(token.op.apply(a, b));
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type: " + token.type + " at position " + token.pos);
            }
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("Invalid expression: leftover values after evaluation");
        }
        return stack.pop();
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return prev == null || prev.type != TokenType.NUMBER && prev.type != TokenType.RPAREN && currentChar == '-';
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }

    enum TokenType {
        NUMBER, OPERATOR, LPAREN, RPAREN
    }

    enum Operator {
        PLUS('+', 2, true, (a, b) -> a.add(b)),
        MINUS('-', 2, true, (a, b) -> a.subtract(b)),
        MULTIPLY('*', 3, true, (a, b) -> a.multiply(b)),
        DIVIDE('/', 3, true, Main::divide);

        private final char symbol;
        private final int precedence;
        private final boolean leftAssociative;
        private final Operation operation;

        Operator(char symbol, int precedence, boolean leftAssociative, Operation operation) {
            this.symbol = symbol;
            this.precedence = precedence;
            this.leftAssociative = leftAssociative;
            this.operation = operation;
        }

        public static Operator valueOfSymbol(char symbol) {
            for (Operator op : Operator.values()) {
                if (op.symbol == symbol) {
                    return op;
                }
            }
            throw new IllegalArgumentException("Invalid operator symbol: " + symbol);
        }

        public BigDecimal apply(BigDecimal a, BigDecimal b) {
            return operation.apply(a, b);
        }

        @FunctionalInterface
        interface Operation {
            BigDecimal apply(BigDecimal a, BigDecimal b);
        }

        public static boolean isOperator(char c) {
            for (Operator op : Operator.values()) {
                if (op.symbol == c) {
                    return true;
                }
            }
            return false;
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