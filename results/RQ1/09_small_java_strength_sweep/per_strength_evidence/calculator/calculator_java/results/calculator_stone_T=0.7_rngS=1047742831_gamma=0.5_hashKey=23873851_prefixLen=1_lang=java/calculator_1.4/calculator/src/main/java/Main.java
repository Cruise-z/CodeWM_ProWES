import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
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
        return new ArrayList<>(HISTORY);
    }

    public static void clearHistory() {
        HISTORY.clear();
    }

    public static void main(String[] args) {
        // Deterministic demo without I/O
        try {
            evaluate("2+3*4");
            evaluate("(2+3)*4.5");
            evaluate("10/3");
            evaluate("-5+3");
            evaluate("3--2");
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        int pos = 0;
        while (pos < input.length()) {
            char c = input.charAt(pos);
            if (Character.isWhitespace(c)) {
                pos++;
                continue;
            }
            if (c == '+' || c == '-' || c == '*' || c == '/') {
                Operator op = Operator.fromSymbol(c);
                tokens.add(new Token(TokenType.OPERATOR, null, op, pos));
                pos++;
            } else if (c == '(') {
                tokens.add(new Token(TokenType.LPAREN, null, null, pos));
                pos++;
            } else if (c == ')') {
                tokens.add(new Token(TokenType.RPAREN, null, null, pos));
                pos++;
            } else if (Character.isDigit(c) || c == '.') {
                int startPos = pos;
                while (pos < input.length() && (Character.isDigit(input.charAt(pos)) || input.charAt(pos) == '.')) {
                    pos++;
                }
                String numberStr = input.substring(startPos, pos);
                try {
                    BigDecimal number = new BigDecimal(numberStr);
                    tokens.add(new Token(TokenType.NUMBER, number, null, startPos));
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Malformed number at position " + startPos);
                }
            } else {
                throw new IllegalArgumentException("Unexpected character '" + c + "' at position " + pos);
            }
        }
        return tokens;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> outputQueue = new ArrayList<>();
        Stack<Token> operatorStack = new Stack<>();
        for (Token token : tokens) {
            switch (token.type) {
                case NUMBER:
                    outputQueue.add(token);
                    break;
                case OPERATOR:
                    while (!operatorStack.isEmpty() && operatorStack.peek().type == TokenType.OPERATOR) {
                        Token topToken = operatorStack.peek();
                        if ((topToken.op.precedence > token.op.precedence) ||
                            (topToken.op.precedence == token.op.precedence && token.op.leftAssociative)) {
                            outputQueue.add(operatorStack.pop());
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
                    while (!operatorStack.isEmpty() && operatorStack.peek().type != TokenType.LPAREN) {
                        outputQueue.add(operatorStack.pop());
                    }
                    if (operatorStack.isEmpty()) {
                        throw new IllegalArgumentException("Mismatched parentheses");
                    }
                    operatorStack.pop(); // Pop left parenthesis
                    break;
            }
        }
        while (!operatorStack.isEmpty()) {
            Token topToken = operatorStack.pop();
            if (topToken.type == TokenType.LPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses");
            }
            outputQueue.add(topToken);
        }
        return outputQueue;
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
                        throw new IllegalArgumentException("Invalid expression: not enough operands for operator at position " + token.pos);
                    }
                    BigDecimal b = stack.pop();
                    BigDecimal a = stack.pop();
                    BigDecimal result = applyOperator(a, b, token.op);
                    stack.push(result);
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type in RPN: " + token.type);
            }
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("Invalid expression: too many operands remain");
        }
        return stack.pop();
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        if (prev == null) {
            return currentChar == '-';
        }
        switch (prev.type) {
            case OPERATOR:
            case LPAREN:
                return currentChar == '-';
            default:
                return false;
        }
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return a.divide(b, 10, RoundingMode.HALF_UP);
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
                throw new IllegalArgumentException("Unknown operator: " + op.symbol);
        }
    }

    private static class Token {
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

    private enum TokenType {
        NUMBER, OPERATOR, LPAREN, RPAREN
    }

    private enum Operator {
        PLUS('+', 2, true),
        MINUS('-', 2, true),
        MULTIPLY('*', 3, true),
        DIVIDE('/', 3, true);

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