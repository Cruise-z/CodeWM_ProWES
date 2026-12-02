import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Stack;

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
        // Deterministic demo evaluations
        try {
            evaluate("2+3*4");
            evaluate("(2+3)*4.5");
            evaluate("10/3");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder numberBuffer = new StringBuilder();
        int pos = 0;

        while (pos < input.length()) {
            char c = input.charAt(pos);

            if (Character.isDigit(c) || c == '.') {
                numberBuffer.append(c);
            } else {
                if (numberBuffer.length() > 0) {
                    tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuffer.toString()), null, pos));
                    numberBuffer.setLength(0);
                }

                if (c == '+' || c == '-' || c == '*' || c == '/') {
                    Operator op = Operator.fromSymbol(c);
                    if (isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), c)) {
                        throw new IllegalArgumentException("Unary minus not supported");
                    }
                    tokens.add(new Token(TokenType.OPERATOR, null, op, pos));
                } else if (c == '(' || c == ')') {
                    TokenType type = (c == '(') ? TokenType.LPAREN : TokenType.RPAREN;
                    tokens.add(new Token(type, null, null, pos));
                } else if (!Character.isWhitespace(c)) {
                    throw new IllegalArgumentException("Invalid character at position " + pos);
                }
            }
            pos++;
        }

        if (numberBuffer.length() > 0) {
            tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuffer.toString()), null, pos));
        }

        return tokens;
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return currentChar == '-' && (prev == null || prev.type != TokenType.NUMBER && prev.type != TokenType.RPAREN);
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> output = new ArrayList<>();
        Stack<Token> operators = new Stack<>();
        int pos = 0;

        while (pos < tokens.size()) {
            Token token = tokens.get(pos);

            switch (token.type) {
                case NUMBER:
                    output.add(token);
                    break;
                case OPERATOR:
                    while (!operators.isEmpty() && operators.peek().type == TokenType.OPERATOR) {
                        Token top = operators.peek();
                        if (top.op.precedence >= token.op.precedence &&
                            (top.op.precedence > token.op.precedence || !top.op.leftAssociative)) {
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
                    while (!operators.isEmpty() && operators.peek().type != TokenType.LPAREN) {
                        Token top = operators.pop();
                        if (top.type == TokenType.LPAREN) {
                            throw new IllegalArgumentException("Mismatched parentheses at position " + token.pos);
                        }
                        output.add(top);
                    }
                    if (operators.isEmpty() || operators.peek().type != TokenType.LPAREN) {
                        throw new IllegalArgumentException("Mismatched parentheses at position " + token.pos);
                    }
                    operators.pop(); // Remove left parenthesis
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token at position " + token.pos);
            }
            pos++;
        }

        while (!operators.isEmpty()) {
            Token top = operators.pop();
            if (top.type == TokenType.LPAREN || top.type == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses at position " + top.pos);
            }
            output.add(top);
        }

        return output;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Stack<BigDecimal> stack = new Stack<>();

        for (Token token : rpn) {
            switch (token.type) {
                case NUMBER:
                    stack.push(token.value);
                    break;
                case OPERATOR:
                    if (stack.size() < 2) {
                        throw new IllegalArgumentException("Insufficient operands at position " + token.pos);
                    }
                    BigDecimal b = stack.pop();
                    BigDecimal a = stack.pop();
                    BigDecimal result = applyOperator(a, b, token.op);
                    stack.push(result);
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token at position " + token.pos);
            }
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Malformed expression");
        }

        return stack.pop();
    }

    private static BigDecimal applyOperator(BigDecimal a, BigDecimal b, Operator op) throws IllegalArgumentException {
        switch (op) {
            case PLUS:
                return a.add(b);
            case MINUS:
                return a.subtract(b);
            case MULTIPLY:
                return a.multiply(b);
            case DIVIDE:
                if (b.compareTo(BigDecimal.ZERO) == 0) {
                    throw new IllegalArgumentException("Division by zero");
                }
                return divide(a, b);
            default:
                throw new IllegalArgumentException("Unknown operator");
        }
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }

    static class Token {
        final TokenType type;
        final BigDecimal value;
        final Operator op;
        final int pos;

        Token(TokenType type, BigDecimal value, Operator op, int pos) {
            this.type = type;
            this.value = value;
            this.op = op;
            this.pos = pos;
        }
    }

    enum TokenType {
        NUMBER, OPERATOR, LPAREN, RPAREN
    }

    enum Operator {
        PLUS('+', 1, true),
        MINUS('-', 1, true),
        MULTIPLY('*', 2, true),
        DIVIDE('/', 2, true);

        final char symbol;
        final int precedence;
        final boolean leftAssociative;

        Operator(char symbol, int precedence, boolean leftAssociative) {
            this.symbol = symbol;
            this.precedence = precedence;
            this.leftAssociative = leftAssociative;
        }

        static Operator fromSymbol(char symbol) {
            for (Operator op : Operator.values()) {
                if (op.symbol == symbol) {
                    return op;
                }
            }
            throw new IllegalArgumentException("Unknown operator symbol: " + symbol);
        }
    }
}