import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;

enum TokenType {
    NUMBER,
    OPERATOR,
    LPAREN,
    RPAREN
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

    char symbol() { return symbol; }
    int precedence() { return precedence; }
    boolean isLeftAssociative() { return leftAssociative; }

    static Operator fromSymbol(char symbol) {
        switch (symbol) {
            case '+':
                return PLUS;
            case '-':
                return MINUS;
            case '*':
                return MULTIPLY;
            case '/':
                return DIVIDE;
            default:
                throw new IllegalArgumentException("Invalid operator: " + symbol);
        }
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

    TokenType getType() { return type; }
    BigDecimal getValue() { return value; }
    Operator getOp() { return op; }
    int getPosition() { return pos; }

    boolean isOperator() { return type == TokenType.OPERATOR; }
    boolean isNumber() { return type == TokenType.NUMBER; }
    boolean isLParen() { return type == TokenType.LPAREN; }
    boolean isRParen() { return type == TokenType.RPAREN; }
}

public class Main {
    private static final int DIVISION_SCALE = 10;
    private static final List<String> HISTORY = new ArrayList<>();

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return (prev == null || prev.isLParen() || prev.isOperator()) && currentChar == '-';
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        Token lastToken = null;

        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);

            if (Character.isDigit(c) || c == '.') {
                if (!sb.isEmpty() && !lastToken.isNumber()) {
                    throw new IllegalArgumentException("Unexpected digit after token at position " + i);
                }
                sb.append(c);
            } else {
                if (!sb.isEmpty()) {
                    try {
                        tokens.add(new Token(TokenType.NUMBER, new BigDecimal(sb.toString()), i - sb.length()));
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("Malformed number at position " + (i - sb.length()));
                    }
                    sb.setLength(0);
                }

                switch (c) {
                    case '+':
                    case '-':
                        if (!isUnaryMinus(lastToken, c)) {
                            tokens.add(new Token(TokenType.OPERATOR, Operator.fromSymbol(c), i));
                        } else {
                            sb.append(c); // Start a negative number
                        }
                        break;
                    case '*':
                    case '/':
                        tokens.add(new Token(TokenType.OPERATOR, Operator.fromSymbol(c), i));
                        break;
                    case '(':
                        tokens.add(new Token(TokenType.LPAREN, (BigDecimal) null, i));
                        break;
                    case ')':
                        tokens.add(new Token(TokenType.RPAREN, (BigDecimal) null, i));
                        break;
                    case ' ':
                        // Ignore whitespace
                        break;
                    default:
                        throw new IllegalArgumentException("Unexpected character at position " + i);
                }
            }
            lastToken = i - sb.length() >= 0 ? tokens.get(tokens.size() - 1) : null;
        }

        if (!sb.isEmpty()) {
            try {
                tokens.add(new Token(TokenType.NUMBER, new BigDecimal(sb.toString()), input.length() - sb.length()));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Malformed number at position " + (input.length() - sb.length()));
            }
        }

        return tokens;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> outputQueue = new ArrayList<>();
        Stack<Token> operatorStack = new Stack<>();

        for (Token token : tokens) {
            if (token.isNumber()) {
                outputQueue.add(token);
            } else if (token.isOperator()) {
                while (!operatorStack.isEmpty()) {
                    Token o2 = operatorStack.peek();
                    if (!o2.isOperator() ||
                            (token.getOp().isLeftAssociative() && token.getOp().precedence() <= o2.getOp().precedence()) ||
                            (!token.getOp().isLeftAssociative() && token.getOp().precedence() < o2.getOp().precedence())) {
                        outputQueue.add(operatorStack.pop());
                    } else {
                        break;
                    }
                }
                operatorStack.push(token);
            } else if (token.isLParen()) {
                operatorStack.push(token);
            } else if (token.isRParen()) {
                while (!operatorStack.isEmpty() && !operatorStack.peek().isLParen()) {
                    outputQueue.add(operatorStack.pop());
                }
                if (operatorStack.isEmpty()) {
                    throw new IllegalArgumentException("Mismatched parentheses");
                }
                operatorStack.pop(); // Remove the left parenthesis
            } else {
                throw new IllegalStateException("Unexpected token type");
            }
        }

        while (!operatorStack.isEmpty()) {
            Token o = operatorStack.pop();
            if (o.isLParen() || o.isRParen()) {
                throw new IllegalArgumentException("Mismatched parentheses");
            }
            outputQueue.add(o);
        }

        return outputQueue;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Stack<BigDecimal> stack = new Stack<>();

        for (Token token : rpn) {
            if (token.isNumber()) {
                stack.push(token.getValue());
            } else if (token.isOperator()) {
                BigDecimal b = stack.pop();
                BigDecimal a = stack.pop();

                switch (token.getOp()) {
                    case PLUS:
                        stack.push(a.add(b));
                        break;
                    case MINUS:
                        stack.push(a.subtract(b));
                        break;
                    case MULTIPLY:
                        stack.push(a.multiply(b));
                        break;
                    case DIVIDE:
                        stack.push(divide(a, b));
                        break;
                }
            } else {
                throw new IllegalStateException("Unexpected token type");
            }
        }

        if (stack.size() != 1) {
            throw new IllegalStateException("Internal evaluation error");
        }

        return stack.pop();
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero at position " + (b.precision()));
        }
        return a.divide(b, DIVISION_SCALE, RoundingMode.HALF_UP);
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
        try {
            evaluate("2 + 3 * 4");
            evaluate("(2 + 3) * 4.5");
            evaluate("1 / 0"); // This will throw an exception
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}