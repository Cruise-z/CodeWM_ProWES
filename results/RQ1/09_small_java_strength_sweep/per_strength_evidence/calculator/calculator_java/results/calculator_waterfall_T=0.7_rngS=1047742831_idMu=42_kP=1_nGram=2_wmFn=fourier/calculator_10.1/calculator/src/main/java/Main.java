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
        if (expr == null || expr.trim().isEmpty()) {
            throw new IllegalArgumentException("Expression cannot be null or empty.");
        }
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
        // Deterministic demo: evaluate some fixed expressions
        try {
            evaluate("2+3*4");
            evaluate("(2+3)*4.5");
            evaluate("10/2-3");
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder numberBuilder = new StringBuilder();
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            if (Character.isWhitespace(c)) {
                continue;
            } else if (Character.isDigit(c) || c == '.') {
                numberBuilder.append(c);
            } else {
                if (numberBuilder.length() > 0) {
                    try {
                        tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuilder.toString()), i));
                        numberBuilder.setLength(0);
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("Invalid number format at position " + i);
                    }
                }
                if (c == '(') {
                    tokens.add(new Token(TokenType.LPAREN, null, i));
                } else if (c == ')') {
                    tokens.add(new Token(TokenType.RPAREN, null, i));
                } else if ("+-*/".indexOf(c) != -1) {
                    Operator op = Operator.PLUS;
                    switch (c) {
                        case '+':
                            op = Operator.PLUS;
                            break;
                        case '-':
                            if (isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), input, i)) {
                                continue; // Unary minus handled separately
                            }
                            op = Operator.MINUS;
                            break;
                        case '*':
                            op = Operator.MULTIPLY;
                            break;
                        case '/':
                            op = Operator.DIVIDE;
                            break;
                    }
                    tokens.add(new Token(TokenType.OPERATOR, op, i));
                } else {
                    throw new IllegalArgumentException("Invalid character '" + c + "' at position " + i);
                }
            }
        }
        if (numberBuilder.length() > 0) {
            try {
                tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuilder.toString()), input.length()));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Invalid number format at end of expression.");
            }
        }
        return tokens;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        Stack<Token> stack = new Stack<>();
        List<Token> output = new ArrayList<>();

        for (int i = 0; i < tokens.size(); i++) {
            Token token = tokens.get(i);
            switch (token.getType()) {
                case NUMBER:
                    output.add(token);
                    break;
                case OPERATOR:
                    while (!stack.isEmpty()) {
                        Token topToken = stack.peek();
                        if (topToken.getType() == TokenType.OPERATOR && ((Operator) topToken.getOp()).getPrecedence() >
                                ((Operator) token.getOp()).getPrecedence() ||
                                (((Operator) topToken.getOp()).getPrecedence() == ((Operator) token.getOp()).getPrecedence()
                                        && ((Operator) token.getOp()).isLeftAssociative())) {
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
                    boolean foundLeftParen = false;
                    while (!stack.isEmpty()) {
                        Token topToken = stack.pop();
                        if (topToken.getType() == TokenType.LPAREN) {
                            foundLeftParen = true;
                            break;
                        }
                        output.add(topToken);
                    }
                    if (!foundLeftParen) {
                        throw new IllegalArgumentException("Mismatched parentheses.");
                    }
                    break;
                default:
                    throw new IllegalStateException("Unexpected token type: " + token.getType());
            }
        }
        while (!stack.isEmpty()) {
            Token token = stack.pop();
            if (token.getType() == TokenType.LPAREN || token.getType() == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses.");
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
                    if (stack.size() < 2) {
                        throw new IllegalArgumentException("Insufficient operands for operator '" +
                                token.getOp().getSymbol() + "'.");
                    }
                    BigDecimal right = stack.pop();
                    BigDecimal left = stack.pop();
                    stack.push(applyOperation(left, right, token.getOp()));
                    break;
                default:
                    throw new IllegalStateException("Unexpected token type in RPN: " + token.getType());
            }
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("Evaluation error: unexpected result stack size.");
        }
        return stack.pop();
    }

    private static BigDecimal applyOperation(BigDecimal left, BigDecimal right, Operator op) throws IllegalArgumentException {
        switch (op) {
            case PLUS:
                return left.add(right);
            case MINUS:
                return left.subtract(right);
            case MULTIPLY:
                return left.multiply(right);
            case DIVIDE:
                if (right.compareTo(BigDecimal.ZERO) == 0) {
                    throw new IllegalArgumentException("Division by zero.");
                }
                return divide(left, right);
            default:
                throw new UnsupportedOperationException("Unsupported operation: " + op);
        }
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }

    private static boolean isUnaryMinus(Token prev, String input, int pos) {
        if (prev == null || prev.getType() == TokenType.LPAREN || prev.getType() == TokenType.OPERATOR) {
            return true;
        }
        return false;
    }
}