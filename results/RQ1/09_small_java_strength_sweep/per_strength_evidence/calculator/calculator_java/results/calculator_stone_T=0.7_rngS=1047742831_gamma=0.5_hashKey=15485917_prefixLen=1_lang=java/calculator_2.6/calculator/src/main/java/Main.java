import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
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

    private static final Map<Character, Operator> operatorMap = new EnumMap<>(Operator.class);

    static {
        for (Operator op : Operator.values()) {
            operatorMap.put(op.symbol, op);
        }
    }

    public static Operator fromChar(char c) {
        return operatorMap.get(c);
    }
}

class Token {
    private final TokenType type;
    private final BigDecimal value;
    private final Operator op;
    private final int pos;

    public Token(TokenType type, BigDecimal value, Operator op, int pos) {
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
        return new ArrayList<>(HISTORY);
    }

    public static void clearHistory() {
        HISTORY.clear();
    }

    public static void main(String[] args) {
        // Deterministic demo
        try {
            evaluate("2+3*4");
            evaluate("(2+3)*4.5");
            evaluate("5-3/2");
        } catch (IllegalArgumentException e) {
            // Handle exception if needed
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder numberBuffer = new StringBuilder();
        int position = 0;

        while (position < input.length()) {
            char currentChar = input.charAt(position);

            if (Character.isWhitespace(currentChar)) {
                position++;
                continue;
            }

            if (Character.isDigit(currentChar) || currentChar == '.') {
                numberBuffer.append(currentChar);
            } else {
                if (numberBuffer.length() > 0) {
                    try {
                        BigDecimal number = new BigDecimal(numberBuffer.toString());
                        tokens.add(new Token(TokenType.NUMBER, number, null, position - numberBuffer.length()));
                        numberBuffer.setLength(0);
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("Malformed number at position " + (position - numberBuffer.length()), e);
                    }
                }

                if (isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), currentChar)) {
                    numberBuffer.append('-');
                } else {
                    Operator op = Operator.fromChar(currentChar);
                    if (op != null) {
                        tokens.add(new Token(TokenType.OPERATOR, null, op, position));
                    } else if (currentChar == '(') {
                        tokens.add(new Token(TokenType.LPAREN, null, null, position));
                    } else if (currentChar == ')') {
                        tokens.add(new Token(TokenType.RPAREN, null, null, position));
                    } else {
                        throw new IllegalArgumentException("Invalid character '" + currentChar + "' at position " + position);
                    }
                }
            }
            position++;
        }

        if (numberBuffer.length() > 0) {
            try {
                BigDecimal number = new BigDecimal(numberBuffer.toString());
                tokens.add(new Token(TokenType.NUMBER, number, null, position - numberBuffer.length()));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Malformed number at position " + (position - numberBuffer.length()), e);
            }
        }

        return tokens;
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return currentChar == '-' && (prev == null || prev.getType() == TokenType.OPERATOR || prev.getType() == TokenType.LPAREN);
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
                        Token top = operators.peek();
                        if ((top.getOp().isLeftAssociative() && top.getOp().getPrecedence() >= token.getOp().getPrecedence()) ||
                            (!top.getOp().isLeftAssociative() && top.getOp().getPrecedence() > token.getOp().getPrecedence())) {
                            operators.pop();
                            output.add(top);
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
                    if (operators.isEmpty() || operators.pop().getType() != TokenType.LPAREN) {
                        throw new IllegalArgumentException("Mismatched parentheses");
                    }
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type " + token.getType());
            }
        }

        while (!operators.isEmpty()) {
            Token top = operators.pop();
            if (top.getType() == TokenType.LPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses");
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
                        throw new IllegalArgumentException("Insufficient operands for operator " + token.getOp().getSymbol() + " at position " + token.getPos());
                    }
                    BigDecimal rhs = stack.pop();
                    BigDecimal lhs = stack.pop();
                    switch (token.getOp()) {
                        case PLUS:
                            stack.push(lhs.add(rhs));
                            break;
                        case MINUS:
                            stack.push(lhs.subtract(rhs));
                            break;
                        case MULTIPLY:
                            stack.push(lhs.multiply(rhs));
                            break;
                        case DIVIDE:
                            if (rhs.compareTo(BigDecimal.ZERO) == 0) {
                                throw new IllegalArgumentException("Division by zero at position " + token.getPos());
                            }
                            stack.push(divide(lhs, rhs));
                            break;
                        default:
                            throw new IllegalArgumentException("Unexpected operator " + token.getOp().getSymbol() + " at position " + token.getPos());
                    }
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type " + token.getType());
            }
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Invalid RPN expression");
        }

        return stack.pop();
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        return a.divide(b, DIVISION_SCALE, ROUNDING_MODE);
    }
}