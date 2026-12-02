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

    private static final Map<Character, Operator> OPERATOR_MAP = new EnumMap<>(Operator.class);

    static {
        for (Operator op : Operator.values()) {
            OPERATOR_MAP.put(op.getSymbol(), op);
        }
    }

    public static Operator getOperatorBySymbol(char symbol) {
        return OPERATOR_MAP.get(symbol);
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
    private static final List<String> HISTORY = Collections.synchronizedList(new ArrayList<>());
    private static final int SCALE = 10;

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
        try {
            // Deterministic demo evaluations
            evaluate("2+3*4");
            evaluate("(2+3)*4.5");
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        int pos = 0;
        while (pos < input.length()) {
            char currentChar = input.charAt(pos);
            if (Character.isWhitespace(currentChar)) {
                pos++;
            } else if (Character.isDigit(currentChar) || currentChar == '.') {
                StringBuilder numberBuffer = new StringBuilder();
                while (pos < input.length() && (Character.isDigit(input.charAt(pos)) || input.charAt(pos) == '.')) {
                    numberBuffer.append(input.charAt(pos));
                    pos++;
                }
                try {
                    tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuffer.toString()), null, pos));
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Malformed number at position " + pos);
                }
            } else if (isOperatorChar(currentChar)) {
                Operator op = Operator.getOperatorBySymbol(currentChar);
                boolean unaryMinus = isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), currentChar);
                if (unaryMinus) {
                    tokens.add(new Token(TokenType.NUMBER, BigDecimal.ZERO, null, pos));
                }
                tokens.add(new Token(TokenType.OPERATOR, null, op, pos));
                pos++;
            } else if (currentChar == '(') {
                tokens.add(new Token(TokenType.LPAREN, null, null, pos));
                pos++;
            } else if (currentChar == ')') {
                tokens.add(new Token(TokenType.RPAREN, null, null, pos));
                pos++;
            } else {
                throw new IllegalArgumentException("Invalid character at position " + pos);
            }
        }
        return tokens;
    }

    private static boolean isOperatorChar(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/';
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        if (currentChar != '-') {
            return false;
        }
        return prev == null || prev.getType() == TokenType.OPERATOR || prev.getType() == TokenType.LPAREN;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> outputQueue = new ArrayList<>();
        Stack<Token> opStack = new Stack<>();

        for (Token token : tokens) {
            switch (token.getType()) {
                case NUMBER:
                    outputQueue.add(token);
                    break;
                case OPERATOR:
                    while (!opStack.isEmpty() && isOperator(opStack.peek().getOp())
                           && ((opStack.peek().getOp().isLeftAssociative() && opStack.peek().getOp().getPrecedence() >= token.getOp().getPrecedence())
                           || (!opStack.peek().getOp().isLeftAssociative() && opStack.peek().getOp().getPrecedence() > token.getOp().getPrecedence()))) {
                        outputQueue.add(opStack.pop());
                    }
                    opStack.push(token);
                    break;
                case LPAREN:
                    opStack.push(token);
                    break;
                case RPAREN:
                    while (!opStack.isEmpty() && opStack.peek().getType() != TokenType.LPAREN) {
                        if (opStack.isEmpty()) {
                            throw new IllegalArgumentException("Mismatched parentheses");
                        }
                        outputQueue.add(opStack.pop());
                    }
                    if (opStack.isEmpty() || opStack.peek().getType() != TokenType.LPAREN) {
                        throw new IllegalArgumentException("Mismatched parentheses");
                    }
                    opStack.pop(); // Discard '('
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type");
            }
        }

        while (!opStack.isEmpty()) {
            Token token = opStack.pop();
            if (token.getType() == TokenType.LPAREN || token.getType() == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses");
            }
            outputQueue.add(token);
        }

        return outputQueue;
    }

    private static boolean isOperator(Operator op) {
        return op != null;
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
                        throw new IllegalArgumentException("Invalid expression");
                    }
                    BigDecimal b = stack.pop();
                    BigDecimal a = stack.pop();
                    BigDecimal result = applyOperator(a, b, token.getOp());
                    stack.push(result);
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type in RPN evaluation");
            }
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Invalid expression");
        }

        return stack.pop();
    }

    private static BigDecimal applyOperator(BigDecimal a, BigDecimal b, Operator op) {
        switch (op) {
            case PLUS:
                return a.add(b);
            case MINUS:
                return a.subtract(b);
            case MULTIPLY:
                return a.multiply(b);
            case DIVIDE:
                return divide(a, b);
            default:
                throw new IllegalArgumentException("Unsupported operator");
        }
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return a.divide(b, SCALE, RoundingMode.HALF_UP);
    }
}