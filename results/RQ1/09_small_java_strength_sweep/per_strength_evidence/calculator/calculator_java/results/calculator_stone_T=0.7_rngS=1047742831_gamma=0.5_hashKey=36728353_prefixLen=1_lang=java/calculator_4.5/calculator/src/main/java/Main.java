import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

class Main {
    private static final MathContext DIVISION_MATH_CONTEXT = new MathContext(10, RoundingMode.HALF_UP);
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
        try {
            evaluate("2+3*4");
            evaluate("(2+3)*4.5");
            evaluate("5/2");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder currentNum = new StringBuilder();
        int pos = 0;

        while (pos < input.length()) {
            char c = input.charAt(pos);

            if (Character.isDigit(c) || c == '.') {
                currentNum.append(c);
            } else {
                if (currentNum.length() > 0) {
                    try {
                        tokens.add(new Token(TokenType.NUMBER, new BigDecimal(currentNum.toString()), null, pos));
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("Malformed number at position " + (pos - currentNum.length()));
                    }
                    currentNum.setLength(0);
                }

                switch (c) {
                    case '+':
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.PLUS, pos));
                        break;
                    case '-':
                        if (tokens.isEmpty() || tokens.get(tokens.size() - 1).type == TokenType.OPERATOR || tokens.get(tokens.size() - 1).type == TokenType.LPAREN) {
                            // Handle unary minus
                            tokens.add(new Token(TokenType.OPERATOR, null, Operator.MINUS, pos, true));
                        } else {
                            tokens.add(new Token(TokenType.OPERATOR, null, Operator.MINUS, pos));
                        }
                        break;
                    case '*':
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.MULTIPLY, pos));
                        break;
                    case '/':
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.DIVIDE, pos));
                        break;
                    case '(':
                        tokens.add(new Token(TokenType.LPAREN, null, null, pos));
                        break;
                    case ')':
                        tokens.add(new Token(TokenType.RPAREN, null, null, pos));
                        break;
                    default:
                        throw new IllegalArgumentException("Unexpected character at position " + pos);
                }
            }
            pos++;
        }

        if (currentNum.length() > 0) {
            try {
                tokens.add(new Token(TokenType.NUMBER, new BigDecimal(currentNum.toString()), null, input.length() - currentNum.length()));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Malformed number at position " + (input.length() - currentNum.length()));
            }
        }

        return tokens;
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return (prev == null || prev.type == TokenType.OPERATOR || prev.type == TokenType.LPAREN) && currentChar == '-';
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
                        if (!token.op.leftAssociative && operatorStack.peek().op.precedence < token.op.precedence ||
                            token.op.leftAssociative && operatorStack.peek().op.precedence <= token.op.precedence) {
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
                        throw new IllegalArgumentException("Mismatched parenthesis");
                    }
                    operatorStack.pop(); // Remove the left parenthesis
                    break;
            }
        }

        while (!operatorStack.isEmpty()) {
            if (operatorStack.peek().type == TokenType.LPAREN || operatorStack.peek().type == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parenthesis");
            }
            outputQueue.add(operatorStack.pop());
        }

        return outputQueue;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Stack<BigDecimal> valueStack = new Stack<>();

        for (Token token : rpn) {
            if (token.type == TokenType.NUMBER) {
                valueStack.push(token.value);
            } else if (token.type == TokenType.OPERATOR) {
                BigDecimal b = valueStack.pop();
                BigDecimal a = valueStack.isEmpty() ? BigDecimal.ZERO : valueStack.pop(); // Handle unary minus

                switch (token.op) {
                    case PLUS:
                        valueStack.push(a.add(b));
                        break;
                    case MINUS:
                        if (a.equals(BigDecimal.ZERO)) { // Handle unary minus
                            valueStack.push(b.negate());
                        } else {
                            valueStack.push(a.subtract(b));
                        }
                        break;
                    case MULTIPLY:
                        valueStack.push(a.multiply(b));
                        break;
                    case DIVIDE:
                        if (b.compareTo(BigDecimal.ZERO) == 0) {
                            throw new IllegalArgumentException("Division by zero at position " + token.pos);
                        }
                        valueStack.push(divide(a, b));
                        break;
                }
            }
        }

        if (valueStack.size() != 1) {
            throw new IllegalStateException("Unexpected result size: " + valueStack.size());
        }

        return valueStack.pop();
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        return a.divide(b, DIVISION_MATH_CONTEXT);
    }

    private enum TokenType {
        NUMBER, OPERATOR, LPAREN, RPAREN
    }

    private enum Operator {
        PLUS('+', 2, true),
        MINUS('-', 2, true),
        MULTIPLY('*', 3, true),
        DIVIDE('/', 3, true);

        public final char symbol;
        public final int precedence;
        public final boolean leftAssociative;

        Operator(char symbol, int precedence, boolean leftAssociative) {
            this.symbol = symbol;
            this.precedence = precedence;
            this.leftAssociative = leftAssociative;
        }
    }

    private static class Token {
        public final TokenType type;
        public final BigDecimal value;
        public final Operator op;
        public final int pos;

        public Token(TokenType type, BigDecimal value, Operator op, int pos) {
            this(type, value, op, pos, false);
        }

        public Token(TokenType type, BigDecimal value, Operator op, int pos, boolean isUnaryMinus) {
            this.type = type;
            this.value = value;
            this.op = isUnaryMinus ? (op == null ? Operator.MINUS : op) : op;
            this.pos = pos;
        }
    }
}