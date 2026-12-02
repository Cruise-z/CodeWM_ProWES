import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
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

class Token {
    private final TokenType type;
    private final BigDecimal value;
    private final Operator op;
    private final int pos;

    Token(TokenType type, BigDecimal value, Operator op, int pos) {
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
        // Deterministic demo: evaluate fixed expressions
        try {
            evaluate("2+3*4");
            evaluate("(2+3)*4.5");
        } catch (IllegalArgumentException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder numberBuilder = new StringBuilder();
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            if (Character.isWhitespace(c)) {
                continue;
            }
            if (Character.isDigit(c) || c == '.') {
                numberBuilder.append(c);
            } else {
                if (numberBuilder.length() > 0) {
                    try {
                        tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuilder.toString()), null, i));
                        numberBuilder.setLength(0);
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("Malformed number at position " + i, e);
                    }
                }
                if (c == '(') {
                    tokens.add(new Token(TokenType.LPAREN, null, null, i));
                } else if (c == ')') {
                    tokens.add(new Token(TokenType.RPAREN, null, null, i));
                } else {
                    Operator op = findOperator(c);
                    if (op != null && (isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), c))) {
                        throw new IllegalArgumentException("Unary minus is not supported at position " + i);
                    }
                    if (op != null) {
                        tokens.add(new Token(TokenType.OPERATOR, null, op, i));
                    } else {
                        throw new IllegalArgumentException("Invalid character '" + c + "' at position " + i);
                    }
                }
            }
        }
        if (numberBuilder.length() > 0) {
            try {
                tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuilder.toString()), null, input.length()));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Malformed number at end of expression", e);
            }
        }
        return tokens;
    }

    private static Operator findOperator(char symbol) {
        for (Operator op : Operator.values()) {
            if (op.getSymbol() == symbol) {
                return op;
            }
        }
        return null;
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        if (prev == null || prev.getType() == TokenType.LPAREN || prev.getType() == TokenType.OPERATOR) {
            return currentChar == '-';
        }
        return false;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        Stack<Token> stack = new Stack<>();
        List<Token> output = new ArrayList<>();

        for (Token token : tokens) {
            switch (token.getType()) {
                case NUMBER:
                    output.add(token);
                    break;
                case OPERATOR:
                    while (!stack.isEmpty()) {
                        Token top = stack.peek();
                        if (top.getType() == TokenType.OPERATOR && ((top.getOp().getPrecedence() > token.getOp().getPrecedence())
                                || (top.getOp().getPrecedence() == token.getOp().getPrecedence() && token.getOp().isLeftAssociative()))) {
                            output.add(stack.pop());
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
                    while (!stack.isEmpty() && stack.peek().getType() != TokenType.LPAREN) {
                        output.add(stack.pop());
                    }
                    if (stack.isEmpty()) {
                        throw new IllegalArgumentException("Mismatched parentheses");
                    }
                    stack.pop(); // pop the left parenthesis
                    break;
                default:
                    throw new IllegalStateException("Unexpected token type");
            }
        }
        while (!stack.isEmpty()) {
            Token token = stack.pop();
            if (token.getType() == TokenType.LPAREN || token.getType() == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses");
            }
            output.add(token);
        }
        return output;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Stack<BigDecimal> stack = new Stack<>();
        for (Token token : rpn) {
            switch (token.getType()) {
                case NUMBER:
                    stack.push(token.getValue());
                    break;
                case OPERATOR:
                    BigDecimal right = stack.pop();
                    BigDecimal left = stack.pop();
                    stack.push(applyOperation(token.getOp(), left, right));
                    break;
                default:
                    throw new IllegalStateException("Unexpected token type in RPN");
            }
        }
        if (stack.size() != 1) {
            throw new IllegalStateException("Evaluation error: invalid RPN");
        }
        return stack.pop();
    }

    private static BigDecimal applyOperation(Operator op, BigDecimal left, BigDecimal right) throws IllegalArgumentException {
        switch (op) {
            case PLUS:
                return left.add(right);
            case MINUS:
                return left.subtract(right);
            case MULTIPLY:
                return left.multiply(right);
            case DIVIDE:
                if (right.compareTo(BigDecimal.ZERO) == 0) {
                    throw new IllegalArgumentException("Division by zero");
                }
                return divide(left, right);
            default:
                throw new UnsupportedOperationException("Unsupported operation: " + op);
        }
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }
}