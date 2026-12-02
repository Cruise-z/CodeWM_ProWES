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
        // Deterministic demo: evaluate fixed expressions (no I/O)
        try {
            evaluate("2+3*4");
            evaluate("(2+3)*4.5");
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
            }
            if (Character.isDigit(c) || c == '.') {
                numberBuilder.append(c);
            } else {
                if (numberBuilder.length() > 0) {
                    tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuilder.toString()), null, i));
                    numberBuilder.setLength(0);
                }
                if (isOperator(c)) {
                    Operator op = Operator.valueOf(Character.toString(c).toUpperCase());
                    tokens.add(new Token(TokenType.OPERATOR, null, op, i));
                } else if (c == '(') {
                    tokens.add(new Token(TokenType.LPAREN, null, null, i));
                } else if (c == ')') {
                    tokens.add(new Token(TokenType.RPAREN, null, null, i));
                } else {
                    throw new IllegalArgumentException("Invalid character '" + c + "' at position " + i);
                }
            }
        }
        if (numberBuilder.length() > 0) {
            tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuilder.toString()), null, input.length()));
        }
        handleUnaryMinus(tokens);
        return tokens;
    }

    private static void handleUnaryMinus(List<Token> tokens) {
        for (int i = 0; i < tokens.size(); i++) {
            Token current = tokens.get(i);
            if (current.getType() == TokenType.OPERATOR && current.getOp() == Operator.MINUS) {
                if (i == 0 || (tokens.get(i - 1).getType() == TokenType.OPERATOR && tokens.get(i - 1).getOp() != Operator.RIGHT_PAREN)
                        || tokens.get(i - 1).getType() == TokenType.LPAREN) {
                    // Unary minus
                    tokens.remove(i);
                    Token next = tokens.get(i);
                    tokens.set(i, new Token(TokenType.NUMBER, next.getValue().negate(), null, next.getPos()));
                    i--;
                }
            }
        }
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
                    while (!stack.isEmpty() && stack.peek().getType() == TokenType.OPERATOR) {
                        Token opTop = stack.peek();
                        Operator opTopOperator = opTop.getOp();
                        Operator tokenOperator = token.getOp();
                        if ((opTopOperator.isLeftAssociative() && opTopOperator.getPrecedence() >= tokenOperator.getPrecedence())
                                || (!opTopOperator.isLeftAssociative() && opTopOperator.getPrecedence() > tokenOperator.getPrecedence())) {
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
                    if (stack.isEmpty() || stack.peek().getType() != TokenType.LPAREN) {
                        throw new IllegalArgumentException("Mismatched parentheses");
                    }
                    stack.pop(); // pop '('
                    break;
                default:
                    throw new IllegalStateException("Unexpected token type: " + token.getType());
            }
        }
        while (!stack.isEmpty()) {
            Token t = stack.pop();
            if (t.getType() == TokenType.LPAREN || t.getType() == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses");
            }
            output.add(t);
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
                        throw new IllegalArgumentException("Insufficient operands for operator '" + token.getOp().getSymbol() + "'");
                    }
                    BigDecimal b = stack.pop();
                    BigDecimal a = stack.pop();
                    stack.push(applyOperator(a, b, token.getOp()));
                    break;
                default:
                    throw new IllegalStateException("Unexpected token type in RPN: " + token.getType());
            }
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("Expression resulted in too many values on stack");
        }
        return stack.pop();
    }

    private static BigDecimal applyOperator(BigDecimal a, BigDecimal b, Operator op) throws IllegalArgumentException {
        switch (op) {
            case PLUS:
                return a.add(b);
            case MINUS:
                return a.subtract(b);
            case MULTIPLY:
                return a.multiply(b);
            case DIVIDE:
                if (b.compareTo(BigDecimal.ZERO) == 0) {
                    throw new IllegalArgumentException("Division by zero");
                }
                return divide(a, b);
            default:
                throw new IllegalStateException("Unexpected operator: " + op);
        }
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }

    private static boolean isOperator(char c) {
        for (Operator op : Operator.values()) {
            if (op.getSymbol() == c) {
                return true;
            }
        }
        return false;
    }
}