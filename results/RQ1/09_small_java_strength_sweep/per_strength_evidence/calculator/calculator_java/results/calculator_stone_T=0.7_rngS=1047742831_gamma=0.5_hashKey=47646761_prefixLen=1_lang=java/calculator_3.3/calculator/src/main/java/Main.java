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
                    tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuffer.toString()), null, pos - numberBuffer.length()));
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Malformed number: " + numberBuffer.toString(), e);
                }
            } else if (isOperator(currentChar)) {
                Operator op = Operator.getOperatorBySymbol(currentChar);
                if (isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), currentChar)) {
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
                throw new IllegalArgumentException("Invalid character at position " + pos + ": " + currentChar);
            }
        }
        return tokens;
    }

    private static boolean isOperator(char c) {
        return Operator.OPERATOR_MAP.containsKey(c);
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        if (currentChar != '-') {
            return false;
        }
        if (prev == null || prev.getType() == TokenType.OPERATOR || prev.getType() == TokenType.LPAREN) {
            return true;
        }
        return false;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> outputQueue = new ArrayList<>();
        Stack<Token> operatorStack = new Stack<>();
        for (int i = 0; i < tokens.size(); i++) {
            Token token = tokens.get(i);
            if (token.getType() == TokenType.NUMBER) {
                outputQueue.add(token);
            } else if (token.getType() == TokenType.OPERATOR) {
                Operator op = token.getOp();
                while (!operatorStack.isEmpty()) {
                    Token o2 = operatorStack.peek();
                    if (o2.getType() != TokenType.OPERATOR) {
                        break;
                    }
                    Operator op2 = o2.getOp();
                    if ((op2.getPrecedence() > op.getPrecedence()) ||
                            (op2.getPrecedence() == op.getPrecedence() && op.isLeftAssociative())) {
                        operatorStack.pop();
                        outputQueue.add(o2);
                    } else {
                        break;
                    }
                }
                operatorStack.push(token);
            } else if (token.getType() == TokenType.LPAREN) {
                operatorStack.push(token);
            } else if (token.getType() == TokenType.RPAREN) {
                boolean matchingLParanthesis = false;
                while (!operatorStack.isEmpty()) {
                    Token stackItem = operatorStack.pop();
                    if (stackItem.getType() == TokenType.LPAREN) {
                        matchingLParanthesis = true;
                        break;
                    }
                    outputQueue.add(stackItem);
                }
                if (!matchingLParanthesis) {
                    throw new IllegalArgumentException("Mismatched Parentheses: missing left parenthesis");
                }
            }
        }
        while (!operatorStack.isEmpty()) {
            Token stackItem = operatorStack.pop();
            if (stackItem.getType() == TokenType.LPAREN) {
                throw new IllegalArgumentException("Mismatched Parentheses: missing right parenthesis");
            }
            if (stackItem.getType() == TokenType.OPERATOR) {
                outputQueue.add(stackItem);
            }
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
                    throw new IllegalArgumentException("Malformed expression: insufficient operands for operation at position " + token.getPos());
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
                        if (b.compareTo(BigDecimal.ZERO) == 0) {
                            throw new IllegalArgumentException("Division by zero");
                        }
                        stack.push(divide(a, b));
                        break;
                }
            }
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("Malformed expression: too many remaining operands");
        }
        return stack.pop();
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        return a.divide(b, SCALE, RoundingMode.HALF_UP);
    }
}