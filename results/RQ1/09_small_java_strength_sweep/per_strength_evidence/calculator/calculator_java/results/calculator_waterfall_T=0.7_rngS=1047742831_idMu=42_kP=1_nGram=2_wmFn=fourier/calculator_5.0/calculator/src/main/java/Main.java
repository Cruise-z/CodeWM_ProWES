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

    public static Operator fromSymbol(char symbol) throws IllegalArgumentException {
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
    private static final List<String> HISTORY = Collections.synchronizedList(new ArrayList<>());
    private static final int DIVISION_SCALE = 10;
    private static final RoundingMode ROUNDING_MODE = RoundingMode.HALF_UP;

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
            evaluate("10/2-3");
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder numberBuilder = new StringBuilder();
        for (int i = 0; i < input.length(); i++) {
            char currentChar = input.charAt(i);
            if (Character.isWhitespace(currentChar)) {
                continue;
            } else if (Character.isDigit(currentChar) || currentChar == '.') {
                numberBuilder.append(currentChar);
            } else {
                if (numberBuilder.length() > 0) {
                    tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuilder.toString()), i - numberBuilder.length()));
                    numberBuilder.setLength(0);
                }
                if ("+-*/".indexOf(currentChar) != -1) {
                    Operator op = Operator.fromSymbol(currentChar);
                    boolean isUnary = isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), currentChar, i, input);
                    if (isUnary) {
                        tokens.add(new Token(TokenType.OPERATOR, Operator.MINUS, i));
                    } else {
                        tokens.add(new Token(TokenType.OPERATOR, op, i));
                    }
                } else if (currentChar == '(') {
                    tokens.add(new Token(TokenType.LPAREN, null, i));
                } else if (currentChar == ')') {
                    tokens.add(new Token(TokenType.RPAREN, null, i));
                } else {
                    throw new IllegalArgumentException("Invalid character at position " + i + ": " + currentChar);
                }
            }
        }
        if (numberBuilder.length() > 0) {
            tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuilder.toString()), input.length() - numberBuilder.length()));
        }
        return tokens;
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
                    while (!operators.isEmpty() && operators.peek().getType() == TokenType.OPERATOR) {
                        Token topOperator = operators.peek();
                        Operator currentOp = token.getOp();
                        Operator topOp = topOperator.getOp();
                        if ((currentOp.isLeftAssociative() && currentOp.getPrecedence() <= topOp.getPrecedence())
                                || (!currentOp.isLeftAssociative() && currentOp.getPrecedence() < topOp.getPrecedence())) {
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
                    while (!operators.isEmpty() && operators.peek().getType() != TokenType.LPAREN) {
                        output.add(operators.pop());
                    }
                    if (operators.isEmpty()) {
                        throw new IllegalArgumentException("Mismatched parentheses");
                    }
                    operators.pop(); // pop '('
                    break;
                default:
                    throw new IllegalStateException("Unexpected token type: " + token.getType());
            }
        }
        while (!operators.isEmpty()) {
            Token operator = operators.pop();
            if (operator.getType() == TokenType.LPAREN || operator.getType() == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses");
            }
            output.add(operator);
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
                        throw new IllegalArgumentException("Insufficient operands for operator: " + token.getOp().getSymbol());
                    }
                    BigDecimal right = stack.pop();
                    BigDecimal left = stack.pop();
                    stack.push(applyOperator(left, right, token.getOp()));
                    break;
                default:
                    throw new IllegalStateException("Unexpected token type in RPN: " + token.getType());
            }
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("Malformed expression, stack size: " + stack.size());
        }
        return stack.pop();
    }

    private static BigDecimal applyOperator(BigDecimal left, BigDecimal right, Operator op) throws IllegalArgumentException {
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
                return left.divide(right, DIVISION_SCALE, ROUNDING_MODE);
            default:
                throw new IllegalStateException("Unexpected operator: " + op.getSymbol());
        }
    }

    private static boolean isUnaryMinus(Token prev, char currentChar, int currentIndex, String input) {
        if (prev == null || prev.getType() == TokenType.LPAREN || prev.getType() == TokenType.OPERATOR) {
            return currentChar == '-' && (currentIndex == 0 || input.charAt(currentIndex - 1) == '(');
        }
        return false;
    }
}