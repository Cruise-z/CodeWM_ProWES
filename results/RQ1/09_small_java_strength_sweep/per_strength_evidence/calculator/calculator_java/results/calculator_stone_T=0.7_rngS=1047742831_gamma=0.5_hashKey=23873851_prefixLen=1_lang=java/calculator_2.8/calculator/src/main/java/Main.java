import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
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

    public static Operator fromChar(char ch) throws IllegalArgumentException {
        switch (ch) {
            case '+':
                return PLUS;
            case '-':
                return MINUS;
            case '*':
                return MULTIPLY;
            case '/':
                return DIVIDE;
            default:
                throw new IllegalArgumentException("Invalid operator: " + ch);
        }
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
    private static final List<String> HISTORY = new ArrayList<>();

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
            evaluate("5-2/2+1");
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        int i = 0;
        while (i < input.length()) {
            char c = input.charAt(i);
            if (c == ' ') {
                i++;
                continue;
            }
            if (c == '+' || c == '-' || c == '*' || c == '/') {
                tokens.add(new Token(TokenType.OPERATOR, null, Operator.fromChar(c), i));
                i++;
            } else if (c == '(') {
                tokens.add(new Token(TokenType.LPAREN, null, null, i));
                i++;
            } else if (c == ')') {
                tokens.add(new Token(TokenType.RPAREN, null, null, i));
                i++;
            } else if (Character.isDigit(c) || c == '.') {
                int start = i;
                while (i < input.length() && (Character.isDigit(input.charAt(i)) || input.charAt(i) == '.')) {
                    i++;
                }
                try {
                    BigDecimal number = new BigDecimal(input.substring(start, i));
                    tokens.add(new Token(TokenType.NUMBER, number, null, start));
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Malformed number at position " + start, e);
                }
            } else {
                throw new IllegalArgumentException("Unexpected character at position " + i + ": " + c);
            }
        }
        return tokens;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> output = new ArrayList<>();
        Stack<Token> stack = new Stack<>();
        for (int i = 0; i < tokens.size(); i++) {
            Token token = tokens.get(i);
            if (token.getType() == TokenType.NUMBER) {
                output.add(token);
            } else if (token.getType() == TokenType.OPERATOR) {
                Operator currentOp = token.getOp();
                while (!stack.isEmpty() && stack.peek().getType() == TokenType.OPERATOR) {
                    Token top = stack.peek();
                    Operator topOp = top.getOp();
                    if ((currentOp.isLeftAssociative() && currentOp.getPrecedence() <= topOp.getPrecedence()) ||
                        currentOp.getPrecedence() < topOp.getPrecedence()) {
                        output.add(stack.pop());
                    } else {
                        break;
                    }
                }
                stack.push(token);
            } else if (token.getType() == TokenType.LPAREN) {
                stack.push(token);
            } else if (token.getType() == TokenType.RPAREN) {
                while (!stack.isEmpty() && stack.peek().getType() != TokenType.LPAREN) {
                    Token top = stack.pop();
                    if (top.getType() == TokenType.OPERATOR) {
                        output.add(top);
                    } else {
                        throw new IllegalArgumentException("Mismatched parenthesis at position " + token.getPos());
                    }
                }
                if (stack.isEmpty() || stack.pop().getType() != TokenType.LPAREN) {
                    throw new IllegalArgumentException("Mismatched parenthesis at position " + token.getPos());
                }
            }
        }
        while (!stack.isEmpty()) {
            Token top = stack.pop();
            if (top.getType() == TokenType.LPAREN || top.getType() == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parenthesis at position " + top.getPos());
            }
            output.add(top);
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
                BigDecimal result;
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
                        throw new UnsupportedOperationException("Unsupported operator: " + token.getOp());
                }
                stack.push(result);
            }
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("Malformed expression: too many operands or operators");
        }
        return stack.pop();
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        if (prev == null) {
            return currentChar == '-';
        }
        switch (prev.getType()) {
            case OPERATOR:
                return prev.getOp().getSymbol() == '(' || prev.getOp().getSymbol() == '+' || prev.getOp().getSymbol() == '-';
            case LPAREN:
                return true;
            default:
                return false;
        }
    }
}