import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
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

    char symbol() {
        return symbol;
    }

    int precedence() {
        return precedence;
    }

    boolean isLeftAssociative() {
        return leftAssociative;
    }

    static Operator fromSymbol(char symbol) {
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

    TokenType getType() {
        return type;
    }

    BigDecimal getValue() {
        return value;
    }

    Operator getOp() {
        return op;
    }

    int getPosition() {
        return pos;
    }
}

public class Main {
    private static final int DIVISION_SCALE = 10;
    private static final List<String> HISTORY = Collections.synchronizedList(new ArrayList<>());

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

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        int pos = 0;

        while (pos < input.length()) {
            char c = input.charAt(pos);

            if (Character.isWhitespace(c)) {
                if (sb.length() > 0) {
                    tokens.add(parseNumber(sb, pos - sb.length()));
                    sb.setLength(0);
                }
            } else if (Character.isDigit(c) || (c == '.' && sb.length() > 0 && Character.isDigit(sb.charAt(0)))) {
                sb.append(c);
            } else {
                if (sb.length() > 0) {
                    tokens.add(parseNumber(sb, pos - sb.length()));
                    sb.setLength(0);
                }
                if (c == '-' && isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), input, pos)) {
                    sb.append(c); // Handle unary minus
                } else if ("()+*/".indexOf(c) != -1) {
                    Operator op = Operator.fromSymbol(c);
                    tokens.add(new Token(TokenType.OPERATOR, op, pos));
                } else {
                    throw new IllegalArgumentException("Unexpected character at position " + pos + ": " + c);
                }
            }
            pos++;
        }

        if (sb.length() > 0) {
            tokens.add(parseNumber(sb, pos - sb.length()));
        }

        return tokens;
    }

    private static Token parseNumber(StringBuilder sb, int startPos) throws IllegalArgumentException {
        try {
            BigDecimal value = new BigDecimal(sb.toString());
            return new Token(TokenType.NUMBER, value, startPos);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Malformed number at position " + startPos, e);
        }
    }

    private static boolean isUnaryMinus(Token prev, String input, int pos) {
        if (prev == null || prev.getType() == TokenType.LPAREN || prev.getType() == TokenType.OPERATOR) {
            return true; // Unary minus
        }
        return false; // Binary minus
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> output = new ArrayList<>();
        Stack<Token> operators = new Stack<>();

        for (Token token : tokens) {
            if (token.getType() == TokenType.NUMBER) {
                output.add(token);
            } else if (token.getType() == TokenType.OPERATOR) {
                while (!operators.isEmpty() && operators.peek().getType() == TokenType.OPERATOR) {
                    Token o2 = operators.peek();
                    if (!o2.getOp().isLeftAssociative() && o2.getOp().precedence() <= token.getOp().precedence()) {
                        break;
                    }
                    if (o2.getOp().isLeftAssociative() && o2.getOp().precedence() < token.getOp().precedence()) {
                        break;
                    }
                    output.add(operators.pop());
                }
                operators.push(token);
            } else if (token.getType() == TokenType.LPAREN) {
                operators.push(token);
            } else if (token.getType() == TokenType.RPAREN) {
                while (!operators.isEmpty() && operators.peek().getType() != TokenType.LPAREN) {
                    output.add(operators.pop());
                }
                if (operators.isEmpty()) {
                    throw new IllegalArgumentException("Mismatched parentheses");
                }
                operators.pop(); // Remove '('
            } else {
                throw new IllegalStateException("Unexpected token type: " + token.getType());
            }
        }

        while (!operators.isEmpty()) {
            Token op = operators.pop();
            if (op.getType() == TokenType.LPAREN || op.getType() == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses");
            }
            output.add(op);
        }

        return output;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Stack<BigDecimal> stack = new Stack<>();

        for (Token token : rpn) {
            if (token.getType() == TokenType.NUMBER) {
                stack.push(token.getValue());
            } else if (token.getType() == TokenType.OPERATOR) {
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
                        result = divide(a, b);
                        break;
                    default:
                        throw new IllegalStateException("Unexpected operator: " + token.getOp());
                }

                stack.push(result);
            } else {
                throw new IllegalStateException("Unexpected token type: " + token.getType());
            }
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Invalid expression");
        }

        return stack.pop();
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) throws IllegalArgumentException {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return a.divide(b, DIVISION_SCALE, RoundingMode.HALF_UP);
    }

    public static void main(String[] args) {
        try {
            evaluate("2 + 3 * 4");
            evaluate("(2 + 3) * 4.5");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}