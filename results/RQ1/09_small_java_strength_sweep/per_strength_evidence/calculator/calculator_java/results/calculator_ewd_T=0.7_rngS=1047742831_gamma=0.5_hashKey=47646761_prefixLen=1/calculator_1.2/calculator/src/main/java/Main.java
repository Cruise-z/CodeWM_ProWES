import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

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

    TokenType getType() {
        return type;
    }

    BigDecimal getValue() {
        return value;
    }

    Operator getOp() {
        return op;
    }

    int getPos() {
        return pos;
    }
}

public class Main {
    private static final List<String> HISTORY = Collections.synchronizedList(new ArrayList<>());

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
            evaluate("2+3*4");
            evaluate("(2+3)*4.5");
        } catch (IllegalArgumentException e) {
            // Intentionally empty, as per the requirement to avoid I/O
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        int pos = 0;
        while (pos < input.length()) {
            char c = input.charAt(pos);
            if (Character.isWhitespace(c)) {
                pos++;
            } else if (c == '+' || c == '-' || c == '*' || c == '/') {
                Operator op = findOperator(c);
                Token token = new Token(TokenType.OPERATOR, null, op, pos);
                tokens.add(token);
                pos++;
            } else if (c == '(') {
                tokens.add(new Token(TokenType.LPAREN, null, null, pos));
                pos++;
            } else if (c == ')') {
                tokens.add(new Token(TokenType.RPAREN, null, null, pos));
                pos++;
            } else if (Character.isDigit(c) || c == '.') {
                int start = pos;
                while (pos < input.length() && (Character.isDigit(input.charAt(pos)) || input.charAt(pos) == '.')) {
                    pos++;
                }
                String numberStr = input.substring(start, pos);
                BigDecimal number;
                try {
                    number = new BigDecimal(numberStr);
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Invalid number format at position " + start);
                }
                tokens.add(new Token(TokenType.NUMBER, number, null, start));
            } else {
                throw new IllegalArgumentException("Unexpected character '" + c + "' at position " + pos);
            }
        }
        return tokens;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> outputQueue = new ArrayList<>();
        List<Token> operatorStack = new ArrayList<>();

        for (Token token : tokens) {
            if (token.getType() == TokenType.NUMBER) {
                outputQueue.add(token);
            } else if (token.getType() == TokenType.OPERATOR) {
                Operator op1 = token.getOp();
                while (!operatorStack.isEmpty() && operatorStack.get(operatorStack.size() - 1).getType() == TokenType.OPERATOR) {
                    Token topToken = operatorStack.get(operatorStack.size() - 1);
                    Operator op2 = topToken.getOp();
                    if ((op2.getPrecedence() > op1.getPrecedence()) ||
                            (op2.getPrecedence() == op1.getPrecedence() && op1.isLeftAssociative())) {
                        operatorStack.remove(operatorStack.size() - 1);
                        outputQueue.add(topToken);
                    } else {
                        break;
                    }
                }
                operatorStack.add(token);
            } else if (token.getType() == TokenType.LPAREN) {
                operatorStack.add(token);
            } else if (token.getType() == TokenType.RPAREN) {
                boolean foundLParen = false;
                while (!operatorStack.isEmpty()) {
                    Token topToken = operatorStack.remove(operatorStack.size() - 1);
                    if (topToken.getType() == TokenType.LPAREN) {
                        foundLParen = true;
                        break;
                    }
                    outputQueue.add(topToken);
                }
                if (!foundLParen) {
                    throw new IllegalArgumentException("Mismatched parentheses");
                }
            }
        }

        while (!operatorStack.isEmpty()) {
            Token topToken = operatorStack.remove(operatorStack.size() - 1);
            if (topToken.getType() == TokenType.LPAREN || topToken.getType() == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses");
            }
            outputQueue.add(topToken);
        }

        return outputQueue;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        List<BigDecimal> stack = new ArrayList<>();
        for (Token token : rpn) {
            if (token.getType() == TokenType.NUMBER) {
                stack.add(token.getValue());
            } else if (token.getType() == TokenType.OPERATOR) {
                if (stack.size() < 2) {
                    throw new IllegalArgumentException("Invalid expression");
                }
                BigDecimal b = stack.remove(stack.size() - 1);
                BigDecimal a = stack.remove(stack.size() - 1);
                BigDecimal result = applyOperator(a, b, token.getOp());
                stack.add(result);
            }
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("Invalid expression");
        }
        return stack.get(0);
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return prev == null || prev.getType() == TokenType.OPERATOR || prev.getType() == TokenType.LPAREN;
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }

    private static Operator findOperator(char symbol) {
        for (Operator op : Operator.values()) {
            if (op.getSymbol() == symbol) {
                return op;
            }
        }
        return null;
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
}