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
        // Deterministic demo: evaluate some expressions and print history
        try {
            evaluate("2+3*4");
            evaluate("(2+3)*4.5");
        } catch (IllegalArgumentException e) {
            System.err.println("Error: " + e.getMessage());
        }
        System.out.println(getHistory());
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
                    Operator op = findOperatorBySymbol(c);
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
                boolean isUnary = isUnaryMinus((i > 0 ? tokens.get(i - 1) : null), current.getOp().getSymbol());
                if (isUnary) {
                    Token previousNumber = new Token(TokenType.NUMBER, new BigDecimal("-" + tokens.get(i + 1).getValue()), null, current.getPos());
                    tokens.remove(i); // Remove the unary '-'
                    tokens.remove(i); // Remove the positive number after unary '-'
                    tokens.add(i, previousNumber); // Add the new negative number
                }
            }
        }
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        if (prev == null) {
            return true;
        }
        return (prev.getType() == TokenType.OPERATOR && prev.getOp() == Operator.MINUS) ||
               prev.getType() == TokenType.LPAREN ||
               prev.getType() == TokenType.OPERATOR && prev.getOp() == Operator.PLUS;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> output = new ArrayList<>();
        Stack<Token> operators = new Stack<>();
        for (Token token : tokens) {
            switch (token.getType()) {
                case NUMBER:
                    output.add(token);
                    break;
                case OPERATOR:
                    while (!operators.isEmpty()) {
                        Token top = operators.peek();
                        if (top.getType() == TokenType.OPERATOR &&
                            ((top.getOp().getPrecedence() > token.getOp().getPrecedence()) ||
                             (top.getOp().getPrecedence() == token.getOp().getPrecedence() && token.getOp().isLeftAssociative()))) {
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
                    while (!operators.isEmpty()) {
                        Token top = operators.pop();
                        if (top.getType() == TokenType.LPAREN) {
                            break;
                        }
                        output.add(top);
                    }
                    if (operators.isEmpty()) {
                        throw new IllegalArgumentException("Mismatched parentheses.");
                    }
                    break;
                default:
                    throw new IllegalStateException("Unexpected token type: " + token.getType());
            }
        }
        while (!operators.isEmpty()) {
            Token top = operators.pop();
            if (top.getType() == TokenType.LPAREN || top.getType() == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses.");
            }
            output.add(top);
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
                        throw new IllegalArgumentException("Insufficient operands for operator '" + token.getOp().getSymbol() + "' at position " + token.getPos());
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
            throw new IllegalArgumentException("Invalid expression.");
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

    private static Operator findOperatorBySymbol(char symbol) throws IllegalArgumentException {
        for (Operator op : Operator.values()) {
            if (op.getSymbol() == symbol) {
                return op;
            }
        }
        throw new IllegalArgumentException("Invalid operator '" + symbol + "'.");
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