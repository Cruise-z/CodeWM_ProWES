import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;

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

    char symbol() {
        return symbol;
    }

    int precedence() {
        return precedence;
    }

    boolean isLeftAssociative() {
        return leftAssociative;
    }

    static Operator fromSymbol(char symbol) {
        for (Operator op : Operator.values()) {
            if (op.symbol == symbol) {
                return op;
            }
        }
        throw new IllegalArgumentException("Invalid operator: " + symbol);
    }
}

class Token {
    private final TokenType type;
    private final BigDecimal value;
    private final Operator op;
    private final int pos;

    Token(TokenType type, BigDecimal value, int pos) {
        this.type = type;
        this.value = value;
        this.op = null;
        this.pos = pos;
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

    int getPosition() {
        return pos;
    }
}

public class Main {
    private static final int DIVISION_SCALE = 10;
    private static final List<String> HISTORY = Collections.synchronizedList(new ArrayList<>());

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
        // Deterministic demo
        try {
            evaluate("2+3*4");
            evaluate("(2+3)*4.5");
            evaluate("10/2");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        int pos = 0;

        while (pos < input.length()) {
            char ch = input.charAt(pos);

            if (Character.isWhitespace(ch)) {
                pos++;
            } else if (Character.isDigit(ch) || ch == '.') {
                int start = pos;
                while (pos < input.length() && (Character.isDigit(input.charAt(pos)) || input.charAt(pos) == '.')) {
                    pos++;
                }
                String numStr = input.substring(start, pos);
                try {
                    BigDecimal value = new BigDecimal(numStr);
                    tokens.add(new Token(TokenType.NUMBER, value, start));
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Invalid number: " + numStr);
                }
            } else if (ch == '+' || ch == '-' || ch == '*' || ch == '/') {
                if (isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), input.charAt(pos))) {
                    if (tokens.isEmpty() || tokens.get(tokens.size() - 1).getType() != TokenType.NUMBER) {
                        tokens.add(new Token(TokenType.NUMBER, BigDecimal.ZERO, pos));
                    }
                    tokens.add(new Token(TokenType.OPERATOR, Operator.MINUS, pos));
                } else {
                    Operator op = Operator.fromSymbol(ch);
                    tokens.add(new Token(TokenType.OPERATOR, op, pos));
                }
                pos++;
            } else if (ch == '(') {
                tokens.add(new Token(TokenType.LPAREN, null, pos));
                pos++;
            } else if (ch == ')') {
                tokens.add(new Token(TokenType.RPAREN, null, pos));
                pos++;
            } else {
                throw new IllegalArgumentException("Unexpected character: " + ch);
            }
        }

        return tokens;
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return currentChar == '-' && (prev == null || prev.getType() == TokenType.LPAREN || prev.getType() == TokenType.OPERATOR);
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
                    while (!operatorStack.isEmpty() && operatorStack.peek().getType() == TokenType.OPERATOR) {
                        Operator topOp = operatorStack.peek().getOp();
                        Operator currentOp = token.getOp();
                        if ((topOp.isLeftAssociative() && topOp.precedence() >= currentOp.precedence())
                                || (topOp.precedence() > currentOp.precedence())) {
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
                        throw new IllegalArgumentException("Mismatched parentheses");
                    }
                    operatorStack.pop(); // Remove '('
                    break;
            }
        }

        while (!operatorStack.isEmpty()) {
            Token top = operatorStack.pop();
            if (top.getType() == TokenType.LPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses");
            }
            outputQueue.add(top);
        }

        return outputQueue;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Stack<BigDecimal> valueStack = new Stack<>();

        for (Token token : rpn) {
            if (token.getType() == TokenType.NUMBER) {
                valueStack.push(token.getValue());
            } else if (token.getType() == TokenType.OPERATOR) {
                if (valueStack.size() < 2) {
                    throw new IllegalArgumentException("Malformed expression");
                }
                BigDecimal b = valueStack.pop();
                BigDecimal a = valueStack.pop();
                switch (token.getOp()) {
                    case PLUS:
                        valueStack.push(a.add(b));
                        break;
                    case MINUS:
                        valueStack.push(a.subtract(b));
                        break;
                    case MULTIPLY:
                        valueStack.push(a.multiply(b));
                        break;
                    case DIVIDE:
                        if (b.compareTo(BigDecimal.ZERO) == 0) {
                            throw new IllegalArgumentException("Division by zero");
                        }
                        valueStack.push(divide(a, b));
                        break;
                }
            }
        }

        if (valueStack.size() != 1) {
            throw new IllegalArgumentException("Malformed expression");
        }

        return valueStack.pop();
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        return a.divide(b, DIVISION_SCALE, RoundingMode.HALF_UP);
    }
}