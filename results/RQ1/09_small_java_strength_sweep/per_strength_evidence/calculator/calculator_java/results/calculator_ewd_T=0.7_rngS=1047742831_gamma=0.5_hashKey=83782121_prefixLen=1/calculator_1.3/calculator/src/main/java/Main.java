import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

class Main {
    private static final List<String> HISTORY = new ArrayList<>();
    private static final int DIVISION_SCALE = 10;
    private static final RoundingMode DIVISION_ROUNDING_MODE = RoundingMode.HALF_UP;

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
        evaluate("2+3*4");
        evaluate("(2+3)*4.5");
        try {
            evaluate("1/0");
        } catch (IllegalArgumentException e) {
            // Expected exception
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder numberBuffer = new StringBuilder();
        int position = 0;

        while (position < input.length()) {
            char currentChar = input.charAt(position);

            if (Character.isWhitespace(currentChar)) {
                position++;
                continue;
            }

            if (Character.isDigit(currentChar) || currentChar == '.') {
                numberBuffer.append(currentChar);
            } else {
                if (numberBuffer.length() > 0) {
                    tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuffer.toString()), null, position));
                    numberBuffer.setLength(0);
                }

                switch (currentChar) {
                    case '+':
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.PLUS, position));
                        break;
                    case '-':
                        if (isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), currentChar)) {
                            numberBuffer.append(currentChar); // Treat as part of a number
                        } else {
                            tokens.add(new Token(TokenType.OPERATOR, null, Operator.MINUS, position));
                        }
                        break;
                    case '*':
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.MULTIPLY, position));
                        break;
                    case '/':
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.DIVIDE, position));
                        break;
                    case '(':
                        tokens.add(new Token(TokenType.LPAREN, null, null, position));
                        break;
                    case ')':
                        tokens.add(new Token(TokenType.RPAREN, null, null, position));
                        break;
                    default:
                        throw new IllegalArgumentException("Invalid character at position " + position + ": " + currentChar);
                }
            }
            position++;
        }

        if (numberBuffer.length() > 0) {
            tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuffer.toString()), null, tokens.size()));
        }

        return tokens;
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return (prev == null || prev.type == TokenType.OPERATOR || prev.type == TokenType.LPAREN)
                && currentChar == '-';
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
                                (topToken.op.precedence == token.op.precedence && topToken.op.leftAssociative)) {
                            operatorStack.pop();
                            outputQueue.add(topToken);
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
                    if (operatorStack.isEmpty() || operatorStack.peek().type != TokenType.LPAREN) {
                        throw new IllegalArgumentException("Mismatched parentheses");
                    }
                    operatorStack.pop(); // Pop the left parenthesis
                    break;
            }
        }

        while (!operatorStack.isEmpty()) {
            Token topToken = operatorStack.pop();
            if (topToken.type == TokenType.LPAREN || topToken.type == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses");
            }
            outputQueue.add(topToken);
        }

        return outputQueue;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Stack<BigDecimal> stack = new Stack<>();

        for (Token token : rpn) {
            if (token.type == TokenType.NUMBER) {
                stack.push(token.value);
            } else if (token.type == TokenType.OPERATOR) {
                BigDecimal b = stack.pop();
                BigDecimal a = stack.isEmpty() ? BigDecimal.ZERO : stack.pop();
                BigDecimal result;

                switch (token.op) {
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
                        throw new IllegalArgumentException("Unexpected operator: " + token.op);
                }
                stack.push(result);
            }
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Malformed expression");
        }

        return stack.pop();
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return a.divide(b, DIVISION_SCALE, DIVISION_ROUNDING_MODE);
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

    enum TokenType {
        NUMBER, OPERATOR, LPAREN, RPAREN
    }

    enum Operator {
        PLUS('+', 2, true),
        MINUS('-', 2, true),
        MULTIPLY('*', 3, true),
        DIVIDE('/', 3, true);

        char symbol;
        int precedence;
        boolean leftAssociative;

        Operator(char symbol, int precedence, boolean leftAssociative) {
            this.symbol = symbol;
            this.precedence = precedence;
            this.leftAssociative = leftAssociative;
        }
    }
}