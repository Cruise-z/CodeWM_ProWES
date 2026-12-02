import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;

class Main {
    private static final int DIVISION_SCALE = 10;
    private static final List<String> HISTORY = new ArrayList<>();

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

        static Operator forSymbol(char symbol) {
            for (Operator op : Operator.values()) {
                if (op.symbol == symbol) {
                    return op;
                }
            }
            throw new IllegalArgumentException("Invalid operator symbol: " + symbol);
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
        // Deterministic demo: Evaluate fixed expressions without I/O
        evaluate("2+3*4");
        evaluate("(2+3)*4.5");
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        for (int i = 0; i < input.length(); ) {
            char c = input.charAt(i);
            if (Character.isWhitespace(c)) {
                i++;
            } else if (c == '+' || c == '-' || c == '*' || c == '/') {
                // Check for unary minus
                if (isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), c)) {
                    c = '-';
                }
                tokens.add(new Token(TokenType.OPERATOR, null, Operator.forSymbol(c), i));
                i++;
            } else if (c == '(') {
                tokens.add(new Token(TokenType.LPAREN, null, null, i));
                i++;
            } else if (c == ')') {
                tokens.add(new Token(TokenType.RPAREN, null, null, i));
                i++;
            } else if (Character.isDigit(c) || c == '.') {
                int startPos = i;
                while (i < input.length() && (Character.isDigit(input.charAt(i)) || input.charAt(i) == '.')) {
                    i++;
                }
                String numStr = input.substring(startPos, i);
                try {
                    BigDecimal value = new BigDecimal(numStr);
                    tokens.add(new Token(TokenType.NUMBER, value, null, startPos));
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Invalid number: " + numStr, e);
                }
            } else {
                throw new IllegalArgumentException("Invalid character '" + c + "' at position: " + i);
            }
        }
        return tokens;
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return prev == null || (prev.type != TokenType.NUMBER && prev.type != TokenType.RPAREN);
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
                        if ((o2.type == TokenType.OPERATOR &&
                             ((o2.op.precedence > token.op.precedence) ||
                              (o2.op.precedence == token.op.precedence && token.op.leftAssociative)))) {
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
                            throw new IllegalArgumentException("Mismatched parentheses");
                        }
                        outputQueue.add(o2);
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
        Stack<BigDecimal> operandStack = new Stack<>();

        for (Token token : rpn) {
            switch (token.type) {
                case NUMBER:
                    operandStack.push(token.value);
                    break;
                case OPERATOR:
                    if (operandStack.size() < 2) {
                        throw new IllegalArgumentException("Invalid expression: insufficient operands");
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
                                throw new IllegalArgumentException("Division by zero", e);
                            }
                            break;
                        default:
                            throw new IllegalArgumentException("Unknown operator: " + token.op);
                    }
                    operandStack.push(result);
                    break;
            }
        }

        if (operandStack.size() != 1) {
            throw new IllegalArgumentException("Invalid expression: too many operands");
        }
        return operandStack.pop();
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        return a.divide(b, DIVISION_SCALE, RoundingMode.HALF_UP);
    }
}