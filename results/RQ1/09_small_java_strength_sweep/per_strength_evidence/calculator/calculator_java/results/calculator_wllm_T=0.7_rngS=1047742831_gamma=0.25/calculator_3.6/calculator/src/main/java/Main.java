
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;

class Main {
    private static final int DIVISION_SCALE = 10;
    private static final List<String> HISTORY = new ArrayList<>();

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

        static Operator forSymbol(char symbol) {
            for (Operator op : Operator.values()) {
                if (op.symbol == symbol) {
                    return op;
                }
            }
            return null;
        }
    }

    static class Token {
        TokenType type;
        BigDecimal value;
        Operator op;
        int pos;

        Token(TokenType type, BigDecimal value, Operator op, int pos) {
            this.type = type;
            this.value = value;
            this.op = op;
            this.pos = pos;
        }
    }

    public static BigDecimal evaluate(String expr) throws IllegalArgumentException {
        List<Token> tokens = tokenize(expr);
        List<Token> rpn = toRPN(tokens);
        BigDecimal result = evalRPN(rpn);
        HISTORY.add(expr + " = " + result.toPlainString());
        return result;
    }

    public static List<String> getHistory() {
        return Collections.unmodifiableList(new ArrayList<>(HISTORY));
    }

    public static void clearHistory() {
        HISTORY.clear();
    }

    public static void main(String[] args) {
        // Deterministic demo
        evaluate("2+3*4");
        evaluate("(2+3)*4.5");
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        int pos = 0;
        while (pos < input.length()) {
            char c = input.charAt(pos);
            switch (c) {
                case ' ':
                    pos++;
                    break;
                case '+':
                case '-':
                case '*':
                case '/':
                    checkUnaryMinus(tokens, c, pos);
                    pos++;
                    break;
                case '(':
                case ')':
                    tokens.add(new Token(TokenType.valueOf(Character.toString(c) + "PAREN"), null, null, pos));
                    pos++;
                    break;
                case '0': case '1': case '2': case '3': case '4':
                case '5': case '6': case '7': case '8': case '9':
                case '.':
                    StringBuilder number = new StringBuilder();
                    number.append(c);
                    while (pos + 1 < input.length() && (isDigit(input.charAt(pos + 1)) || input.charAt(pos + 1) == '.')) {
                        number.append(input.charAt(++pos));
                    }
                    try {
                        tokens.add(new Token(TokenType.NUMBER, new BigDecimal(number.toString()), null, number.length()));
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("Invalid number format at position: " + pos);
                    }
                    pos++;
                    break;
                default:
                    throw new IllegalArgumentException("Invalid character '" + c + "' at position: " + pos);
            }
        }
        return tokens;
    }

    private static void checkUnaryMinus(List<Token> tokens, char currentChar, int pos) throws IllegalArgumentException {
        if (currentChar == '-' &&
            (tokens.isEmpty() ||
             tokens.get(tokens.size() - 1).type == TokenType.OPERATOR ||
             tokens.get(tokens.size() - 1).type == TokenType.LPAREN)) {
            if (pos + 1 >= tokens.get(tokens.size() - 1).pos + tokens.get(tokens.size() - 1).toString().length()) {
                throw new IllegalArgumentException("Invalid unary minus usage at position: " + pos);
            }
            char nextChar = tokens.get(tokens.size() - 1).toString().charAt(0);
            if (isDigit(nextChar) || nextChar == '.') {
                throw new IllegalArgumentException("Invalid unary minus usage at position: " + pos);
            }
            Token nextToken = tokenize("(" + String.valueOf(currentChar)).get(0);
            nextToken.pos = pos;
            tokens.add(nextToken);
        } else {
            Operator op = Operator.forSymbol(currentChar);
            if (op == null) {
                throw new IllegalArgumentException("Invalid operator '" + currentChar + "' at position: " + pos);
            }
            tokens.add(new Token(TokenType.OPERATOR, null, op, 1));
        }
    }

    private static boolean isDigit(char c) {
        return Character.isDigit(c) || c == '.';
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> outputQueue = new ArrayList<>();
        Stack<Token> operators = new Stack<>();

        for (Token t : tokens) {
            switch (t.type) {
                case NUMBER:
                    outputQueue.add(t);
                    break;
                case OPERATOR:
                    while (!operators.isEmpty()) {
                        Token o2 = operators.peek();
                        if (o2.type != TokenType.OPERATOR) {
                            break;
                        }
                        if ((t.op.leftAssociative && t.op.precedence <= o2.op.precedence)
                            || (t.op.precedence < o2.op.precedence)) {
                            outputQueue.add(operators.pop());
                        } else {
                            break;
                        }
                    }
                    operators.push(t);
                    break;
                case LPAREN:
                    operators.push(t);
                    break;
                case RPAREN:
                    while (!operators.isEmpty()) {
                        Token o2 = operators.peek();
                        if (o2.type != TokenType.LPAREN) {
                            outputQueue.add(operators.pop());
                        } else {
                            operators.pop();
                            break;
                        }
                    }
                    if (operators.isEmpty()) {
                        throw new IllegalArgumentException("Mismatched parentheses.");
                    }
                    break;
            }
        }

        while (!operators.isEmpty()) {
            Token o2 = operators.peek();
            if (o2.type == TokenType.LPAREN || o2.type == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses.");
            }
            outputQueue.add(operators.pop());
        }

        return outputQueue;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Stack<BigDecimal> stack = new Stack<>();

        for (Token t : rpn) {
            switch (t.type) {
                case NUMBER:
                    stack.push(t.value);
                    break;
                case OPERATOR:
                    BigDecimal b = pop(stack, t);
                    BigDecimal a = pop(stack, t);
                    stack.push(applyOperator(a, b, t.op));
                    break;
                default:
                    throw new IllegalArgumentException("Invalid token type during RPN evaluation.");
            }
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Invalid arithmetic expression.");
        }
        return stack.pop();
    }

    private static BigDecimal pop(Stack<BigDecimal> stack, Token t) throws IllegalArgumentException {
        if (stack.isEmpty()) {
            throw new IllegalArgumentException("Invalid arithmetic expression at position: " + t.pos);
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
                    throw new IllegalArgumentException("Division by zero.");
                }
                return divide(a, b);
            default:
                throw new IllegalArgumentException("Unknown operator.");
        }
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        return a.divide(b, DIVISION_SCALE, RoundingMode.HALF_UP);
    }
}