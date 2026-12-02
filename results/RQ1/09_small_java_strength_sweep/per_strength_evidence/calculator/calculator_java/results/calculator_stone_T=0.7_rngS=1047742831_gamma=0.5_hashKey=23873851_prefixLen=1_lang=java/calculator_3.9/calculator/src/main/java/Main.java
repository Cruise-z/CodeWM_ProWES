import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

class Main {
    private static final MathContext MC = new MathContext(10, RoundingMode.HALF_UP);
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
            evaluate("5/0");
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder numberBuffer = new StringBuilder();
        int position = 0;

        while (position < input.length()) {
            char current = input.charAt(position);

            if (Character.isWhitespace(current)) {
                position++;
                continue;
            }

            if (numberBuffer.length() > 0 && !Character.isDigit(current) && current != '.') {
                try {
                    BigDecimal number = new BigDecimal(numberBuffer.toString(), MC);
                    tokens.add(new Token(TokenType.NUMBER, number, null, position));
                    numberBuffer.setLength(0);
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Malformed number at position " + position, e);
                }
            }

            if (current == '+' || current == '-' || current == '*' || current == '/') {
                Operator operator = Operator.fromSymbol(current, position, tokens);
                tokens.add(new Token(TokenType.OPERATOR, null, operator, position));
                position++;
            } else if (current == '(') {
                tokens.add(new Token(TokenType.LPAREN, null, null, position));
                position++;
            } else if (current == ')') {
                tokens.add(new Token(TokenType.RPAREN, null, null, position));
                position++;
            } else if (Character.isDigit(current) || current == '.') {
                numberBuffer.append(current);
                position++;
            } else {
                throw new IllegalArgumentException("Unexpected character at position " + position);
            }
        }

        if (numberBuffer.length() > 0) {
            try {
                BigDecimal number = new BigDecimal(numberBuffer.toString(), MC);
                tokens.add(new Token(TokenType.NUMBER, number, null, position));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Malformed number at end of input", e);
            }
        }

        return tokens;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> outputQueue = new ArrayList<>();
        Stack<Token> operatorStack = new Stack<>();
        Token lastToken = null;

        for (Token token : tokens) {
            switch (token.type) {
                case NUMBER:
                    outputQueue.add(token);
                    break;
                case OPERATOR:
                    while (!operatorStack.isEmpty() &&
                           operatorStack.peek().type == TokenType.OPERATOR &&
                           ((token.op.leftAssociative && token.op.precedence <= operatorStack.peek().op.precedence) ||
                            (!token.op.leftAssociative && token.op.precedence < operatorStack.peek().op.precedence))) {
                        outputQueue.add(operatorStack.pop());
                    }
                    operatorStack.push(token);
                    break;
                case LPAREN:
                    operatorStack.push(token);
                    break;
                case RPAREN:
                    while (!operatorStack.isEmpty() && operatorStack.peek().type != TokenType.LPAREN) {
                        if (operatorStack.isEmpty()) {
                            throw new IllegalArgumentException("Mismatched parenthesis", new Throwable());
                        }
                        outputQueue.add(operatorStack.pop());
                    }
                    if (operatorStack.isEmpty() || operatorStack.pop().type != TokenType.LPAREN) {
                        throw new IllegalArgumentException("Mismatched parenthesis", new Throwable());
                    }
                    break;
            }
            lastToken = token;
        }

        while (!operatorStack.isEmpty()) {
            if (operatorStack.peek().type == TokenType.LPAREN || operatorStack.peek().type == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parenthesis", new Throwable());
            }
            outputQueue.add(operatorStack.pop());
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
                        throw new IllegalArgumentException("Unexpected operator");
                    }
                    BigDecimal b = stack.pop();
                    BigDecimal a = stack.pop();
                    BigDecimal result = switch (token.op) {
                        case PLUS -> a.add(b, MC);
                        case MINUS -> a.subtract(b, MC);
                        case MULTIPLY -> a.multiply(b, MC);
                        case DIVIDE -> divide(a, b, token.pos);
                    };
                    stack.push(result);
                    break;
            }
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Malformed expression");
        }

        return stack.pop();
    }

    private static boolean isUnaryMinus(Token prev, char current, int position) {
        if (prev == null || prev.type == TokenType.OPERATOR || prev.type == TokenType.LPAREN) {
            return current == '-';
        }
        return false;
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b, int position) throws IllegalArgumentException {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero at position " + position);
        }
        return a.divide(b, MC);
    }

    private static final class Token {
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

        static Operator fromSymbol(char symbol, int position, List<Token> previousTokens) throws IllegalArgumentException {
            for (Operator operator : Operator.values()) {
                if (operator.symbol == symbol) {
                    return operator;
                }
            }
            if (symbol == '-') {
                return MINUS;
            }
            throw new IllegalArgumentException("Unexpected operator symbol at position " + position);
        }
    }
}