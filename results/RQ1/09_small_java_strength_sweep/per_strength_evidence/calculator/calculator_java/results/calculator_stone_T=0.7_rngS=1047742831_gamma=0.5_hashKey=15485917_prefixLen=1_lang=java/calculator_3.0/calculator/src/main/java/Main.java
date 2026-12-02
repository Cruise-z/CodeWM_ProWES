import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;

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

    char getSymbol() {
        return symbol;
    }

    int getPrecedence() {
        return precedence;
    }

    boolean isLeftAssociative() {
        return leftAssociative;
    }

    private static final Map<Character, Operator> symbolToOperator = new EnumMap<>(Operator.class);

    static {
        for (Operator op : Operator.values()) {
            symbolToOperator.put(op.symbol, op);
        }
    }

    static Operator getOperatorBySymbol(char symbol) {
        return symbolToOperator.get(symbol);
    }
}

enum TokenType {
    NUMBER, OPERATOR, LPAREN, RPAREN
}

class Token {
    final TokenType type;
    final BigDecimal value;
    final Operator op;
    final int pos;

    Token(TokenType type, int pos) {
        this.type = type;
        this.value = null;
        this.op = null;
        this.pos = pos;
    }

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
}

public class Main {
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
        // Deterministic demo
        try {
            evaluate("2+3*4");
            evaluate("(2+3)*4.5");
            evaluate("3/0"); // This will throw an exception
        } catch (IllegalArgumentException e) {
            // Handle exception for demonstration purposes
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder number = new StringBuilder();
        int i = 0;

        while (i < input.length()) {
            char c = input.charAt(i);
            if (c == ' ') {
                i++;
                continue;
            }
            if (Character.isDigit(c) || c == '.') {
                number.append(c);
            } else {
                if (number.length() > 0) {
                    try {
                        BigDecimal value = new BigDecimal(number.toString());
                        tokens.add(new Token(TokenType.NUMBER, value, i - number.length()));
                        number.setLength(0);
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("Invalid number at position " + (i - number.length()), e);
                    }
                }
                if (c == '(') {
                    tokens.add(new Token(TokenType.LPAREN, i));
                } else if (c == ')') {
                    tokens.add(new Token(TokenType.RPAREN, i));
                } else if (isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), c)) {
                    number.append('-'); // Handle unary minus
                } else if (Operator.symbolToOperator.containsKey(c)) {
                    Operator op = Operator.symbolToOperator.get(c);
                    tokens.add(new Token(TokenType.OPERATOR, op, i));
                } else {
                    throw new IllegalArgumentException("Unexpected character '" + c + "' at position " + i);
                }
            }
            i++;
        }
        if (number.length() > 0) {
            try {
                BigDecimal value = new BigDecimal(number.toString());
                tokens.add(new Token(TokenType.NUMBER, value, i - number.length()));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Invalid number at position " + (i - number.length()), e);
            }
        }
        return tokens;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> rpn = new ArrayList<>();
        Stack<Token> stack = new Stack<>();
        for (Token token : tokens) {
            switch (token.type) {
                case NUMBER:
                    rpn.add(token);
                    break;
                case OPERATOR:
                    while (!stack.isEmpty() && stack.peek().type == TokenType.OPERATOR) {
                        Token op = stack.peek();
                        if ((token.op.isLeftAssociative() && token.op.getPrecedence() <= op.op.getPrecedence()) ||
                            (!token.op.isLeftAssociative() && token.op.getPrecedence() < op.op.getPrecedence())) {
                            rpn.add(stack.pop());
                        } else {
                            break;
                        }
                    }
                    stack.push(token);
                    break;
                case LPAREN:
                    stack.push(token);
                    break;
                case RPAREN:
                    while (!stack.isEmpty() && stack.peek().type != TokenType.LPAREN) {
                        rpn.add(stack.pop());
                    }
                    if (stack.isEmpty() || stack.pop().type != TokenType.LPAREN) {
                        throw new IllegalArgumentException("Mismatched parentheses");
                    }
                    break;
                default:
                    throw new IllegalStateException("Unexpected token type: " + token.type);
            }
        }
        while (!stack.isEmpty()) {
            Token op = stack.pop();
            if (op.type == TokenType.LPAREN || op.type == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses");
            }
            rpn.add(op);
        }
        return rpn;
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
                        throw new IllegalArgumentException("Missing operand for operator " + token.op.symbol);
                    }
                    BigDecimal b = stack.pop();
                    BigDecimal a = stack.pop();
                    BigDecimal result = switch (token.op) {
                        case PLUS -> a.add(b);
                        case MINUS -> a.subtract(b);
                        case MULTIPLY -> a.multiply(b);
                        case DIVIDE -> divide(a, b);
                    };
                    stack.push(result);
                    break;
                default:
                    throw new IllegalStateException("Unexpected token type: " + token.type);
            }
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("Internal error: RPN evaluation resulted in more than one value on the stack");
        }
        return stack.pop();
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return currentChar == '-' &&
            (prev == null || prev.type == TokenType.OPERATOR || prev.type == TokenType.LPAREN);
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }
}