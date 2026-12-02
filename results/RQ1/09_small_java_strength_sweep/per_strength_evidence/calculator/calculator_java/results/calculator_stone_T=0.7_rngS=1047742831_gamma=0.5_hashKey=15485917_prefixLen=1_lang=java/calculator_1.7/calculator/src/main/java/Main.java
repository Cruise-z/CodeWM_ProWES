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
            System.out.println("Error during demo: " + e.getMessage());
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder numberBuffer = new StringBuilder();
        int pos = 0;

        while (pos < input.length()) {
            char currentChar = input.charAt(pos);

            if (Character.isWhitespace(currentChar)) {
                pos++;
                continue;
            }

            if (Character.isDigit(currentChar) || currentChar == '.') {
                numberBuffer.append(currentChar);
            } else {
                if (numberBuffer.length() > 0) {
                    try {
                        tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuffer.toString()), null, pos));
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("Invalid number at position " + pos);
                    }
                    numberBuffer.setLength(0);
                }

                switch (currentChar) {
                    case '+':
                    case '-':
                    case '*':
                    case '/':
                        if (isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), currentChar, pos)) {
                            numberBuffer.append('-'); // Handle unary minus
                        } else {
                            Operator op = Operator.fromChar(currentChar);
                            if (op == null) {
                                throw new IllegalArgumentException("Unexpected character '" + currentChar + "' at position " + pos);
                            }
                            tokens.add(new Token(TokenType.OPERATOR, null, op, pos));
                        }
                        break;
                    case '(':
                        tokens.add(new Token(TokenType.LPAREN, null, null, pos));
                        break;
                    case ')':
                        tokens.add(new Token(TokenType.RPAREN, null, null, pos));
                        break;
                    default:
                        throw new IllegalArgumentException("Unexpected character '" + currentChar + "' at position " + pos);
                }
            }
            pos++;
        }

        if (numberBuffer.length() > 0) {
            try {
                tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuffer.toString()), null, pos));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Invalid number at position " + pos);
            }
        }

        return tokens;
    }

    private static boolean isUnaryMinus(Token previousToken, char currentChar, int pos) {
        if (currentChar != '-') {
            return false;
        }
        if (previousToken == null) {
            return true;
        }
        switch (previousToken.getType()) {
            case OPERATOR:
            case LPAREN:
                return true;
            default:
                return false;
        }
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
                    while (!operatorStack.isEmpty()) {
                        Token o2 = operatorStack.peek();
                        if (o2.getType() == TokenType.OPERATOR &&
                            ((o2.getOp().isLeftAssociative() && o2.getOp().getPrecedence() >= token.getOp().getPrecedence()) ||
                             (o2.getOp().getPrecedence() > token.getOp().getPrecedence()))) {
                            operatorStack.pop();
                            outputQueue.add(o2);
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
                    if (operatorStack.isEmpty() || operatorStack.peek().getType() != TokenType.LPAREN) {
                        throw new IllegalArgumentException("Mismatched parentheses");
                    }
                    operatorStack.pop(); // Remove the '('
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type " + token.getType());
            }
        }

        while (!operatorStack.isEmpty()) {
            Token t = operatorStack.pop();
            if (t.getType() == TokenType.LPAREN || t.getType() == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses");
            }
            outputQueue.add(t);
        }

        return outputQueue;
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
                        throw new IllegalArgumentException("Insufficient operands for operator " + token.getOp());
                    }
                    BigDecimal b = stack.pop();
                    BigDecimal a = stack.pop();
                    BigDecimal result = null;
                    switch (token.getOp()) {
                        case PLUS:
                            result = a.add(b);
                            break;
                        case MINUS:
                            result = a.subtract(b);
                            break;
                        case MULTIPLY:
                            result = a.multiply(b);
                            break;
                        case DIVIDE:
                            if (b.compareTo(BigDecimal.ZERO) == 0) {
                                throw new IllegalArgumentException("Division by zero");
                            }
                            result = divide(a, b);
                            break;
                    }
                    stack.push(result);
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type " + token.getType());
            }
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Malformed expression");
        }

        return stack.pop();
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        return a.divide(b, DIVISION_SCALE, ROUNDING_MODE);
    }
}