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
        // Deterministic demo
        try {
            evaluate("2+3*4");
            evaluate("(2+3)*4.5");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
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
                int start = pos;
                while (pos < input.length() && (Character.isDigit(input.charAt(pos)) || input.charAt(pos) == '.')) {
                    pos++;
                }
                String numberStr = input.substring(start, pos);
                try {
                    BigDecimal number = new BigDecimal(numberStr);
                    tokens.add(new Token(TokenType.NUMBER, number, null, start));
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Invalid number format at position " + start);
                }
            } else if (currentChar == '+' || currentChar == '-' || currentChar == '*' || currentChar == '/') {
                Operator op = parseOperator(currentChar);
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
                throw new IllegalArgumentException("Unexpected character '" + currentChar + "' at position " + pos);
            }
        }
        return tokens;
    }

    private static Operator parseOperator(char symbol) {
        for (Operator op : Operator.values()) {
            if (op.getSymbol() == symbol) {
                return op;
            }
        }
        return null;
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return currentChar == '-' && (prev == null || prev.getType() != TokenType.NUMBER && prev.getType() != TokenType.RPAREN);
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> output = new ArrayList<>();
        List<Token> operators = new ArrayList<>();
        for (Token token : tokens) {
            switch (token.getType()) {
                case NUMBER:
                    output.add(token);
                    break;
                case OPERATOR:
                    while (!operators.isEmpty() && operators.get(operators.size() - 1).getType() == TokenType.OPERATOR) {
                        Token lastOperator = operators.get(operators.size() - 1);
                        if ((lastOperator.getOp().isLeftAssociative() && lastOperator.getOp().getPrecedence() >= token.getOp().getPrecedence()) ||
                            (!lastOperator.getOp().isLeftAssociative() && lastOperator.getOp().getPrecedence() > token.getOp().getPrecedence())) {
                            output.add(operators.remove(operators.size() - 1));
                        } else {
                            break;
                        }
                    }
                    operators.add(token);
                    break;
                case LPAREN:
                    operators.add(token);
                    break;
                case RPAREN:
                    while (!operators.isEmpty() && operators.get(operators.size() - 1).getType() != TokenType.LPAREN) {
                        output.add(operators.remove(operators.size() - 1));
                    }
                    if (operators.isEmpty() || operators.get(operators.size() - 1).getType() != TokenType.LPAREN) {
                        throw new IllegalArgumentException("Mismatched parentheses");
                    }
                    operators.remove(operators.size() - 1); // Remove the LPAREN
                    break;
            }
        }
        while (!operators.isEmpty()) {
            Token operator = operators.remove(operators.size() - 1);
            if (operator.getType() == TokenType.LPAREN || operator.getType() == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses");
            }
            output.add(operator);
        }
        return output;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        List<BigDecimal> stack = new ArrayList<>();
        for (Token token : rpn) {
            switch (token.getType()) {
                case NUMBER:
                    stack.add(token.getValue());
                    break;
                case OPERATOR:
                    if (stack.size() < 2) {
                        throw new IllegalArgumentException("Invalid expression");
                    }
                    BigDecimal b = stack.remove(stack.size() - 1);
                    BigDecimal a = stack.remove(stack.size() - 1);
                    stack.add(applyOperator(a, b, token.getOp()));
                    break;
                default:
                    throw new IllegalArgumentException("Invalid token in RPN expression");
            }
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("Invalid expression");
        }
        return stack.get(0);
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
                throw new IllegalArgumentException("Unknown operator");
        }
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }
}