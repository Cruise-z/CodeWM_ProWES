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

    private static final Map<Character, Operator> operatorMap = new EnumMap<>(Character.class);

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
            // Expected errors should be handled gracefully
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder number = new StringBuilder();
        int position = 0;

        while (position < input.length()) {
            char ch = input.charAt(position);
            if (Character.isWhitespace(ch)) {
                position++;
                continue;
            }
            if (Character.isDigit(ch) || ch == '.') {
                number.append(ch);
            } else {
                if (number.length() > 0) {
                    try {
                        tokens.add(new Token(TokenType.NUMBER, new BigDecimal(number.toString()), null, position - number.length()));
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("Invalid number at position " + (position - number.length()), e);
                    }
                    number.setLength(0);
                }
                if (ch == '(') {
                    tokens.add(new Token(TokenType.LPAREN, null, null, position));
                } else if (ch == ')') {
                    tokens.add(new Token(TokenType.RPAREN, null, null, position));
                } else if (isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), ch)) {
                    number.append('-');
                } else {
                    Operator op = Operator.fromChar(ch);
                    if (op != null) {
                        tokens.add(new Token(TokenType.OPERATOR, null, op, position));
                    } else {
                        throw new IllegalArgumentException("Unexpected character '" + ch + "' at position " + position);
                    }
                }
            }
            position++;
        }

        if (number.length() > 0) {
            try {
                tokens.add(new Token(TokenType.NUMBER, new BigDecimal(number.toString()), null, position - number.length()));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Invalid number at position " + (position - number.length()), e);
            }
        }

        return tokens;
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
                        Token o2 = operatorStack.peek();
                        Operator op = token.getOp();
                        Operator op2 = o2.getOp();
                        if ((op2.isLeftAssociative() && op.getPrecedence() <= op2.getPrecedence()) ||
                            (!op2.isLeftAssociative() && op.getPrecedence() < op2.getPrecedence())) {
                            operatorStack.pop();
                            outputQueue.add(o2);
                            continue;
                        }
                        break;
                    }
                    operatorStack.push(token);
                    break;
                case LPAREN:
                    operatorStack.push(token);
                    break;
                case RPAREN:
                    boolean foundLeftParen = false;
                    while (!operatorStack.isEmpty() && !foundLeftParen) {
                        Token o = operatorStack.pop();
                        if (o.getType() == TokenType.LPAREN) {
                            foundLeftParen = true;
                        } else {
                            outputQueue.add(o);
                        }
                    }
                    if (!foundLeftParen) {
                        throw new IllegalArgumentException("Mismatched parentheses", new Throwable("at position " + token.getPos()));
                    }
                    break;
                default:
                    throw new AssertionError("Unknown token type");
            }
        }
        while (!operatorStack.isEmpty()) {
            Token t = operatorStack.pop();
            if (t.getType() == TokenType.LPAREN || t.getType() == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses", new Throwable("at position " + t.getPos()));
            }
            outputQueue.add(t);
        }
        return outputQueue;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Stack<BigDecimal> stack = new Stack<>();
        for (Token token : rpn) {
            if (token.getType() == TokenType.NUMBER) {
                stack.push(token.getValue());
            } else if (token.getType() == TokenType.OPERATOR) {
                if (stack.size() < 2) {
                    throw new IllegalArgumentException("Too few operands for operator " + token.getOp().getSymbol() + " at position " + token.getPos());
                }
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
                        try {
                            stack.push(divide(a, b));
                        } catch (ArithmeticException e) {
                            throw new IllegalArgumentException("Division by zero at position " + token.getPos());
                        }
                        break;
                    default:
                        throw new AssertionError("Unknown operator");
                }
            }
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("Unexpected end of expression");
        }
        return stack.pop();
    }

    private static boolean isUnaryMinus(Token previousToken, char currentChar) {
        if (previousToken == null || previousToken.getType() != TokenType.NUMBER) {
            if (currentChar == '-') {
                return true;
            }
        }
        return false;
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        return a.divide(b, DIVISION_SCALE, ROUNDING_MODE);
    }
}