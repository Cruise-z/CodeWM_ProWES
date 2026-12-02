import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EmptyStackException;
import java.util.List;
import java.util.Stack;

class Main {
    private static final int DIVISION_SCALE = 10;
    private static final RoundingMode ROUNDING_MODE = RoundingMode.HALF_UP;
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
        // Example usage without any I/O
        evaluate("2+3*4");
        evaluate("(2+3)*4.5");
        evaluate("3-(-1)");
        evaluate("3/(3-3)");
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder numberBuffer = new StringBuilder();
        int pos = 0;

        while (pos < input.length()) {
            char currentChar = input.charAt(pos);

            if (Character.isDigit(currentChar) || currentChar == '.') {
                numberBuffer.append(currentChar);
            } else {
                if (numberBuffer.length() > 0) {
                    String numberStr = numberBuffer.toString();
                    try {
                        BigDecimal numberValue = new BigDecimal(numberStr);
                        tokens.add(new Token(TokenType.NUMBER, numberValue, null, pos - numberStr.length()));
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("Malformed number starting at position " + (pos - numberStr.length()), e);
                    }
                    numberBuffer.setLength(0);
                }

                switch (currentChar) {
                    case '+':
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.PLUS, pos));
                        break;
                    case '-':
                        boolean unaryMinus = isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), currentChar);
                        if (unaryMinus) {
                            numberBuffer.append('-');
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
                    case ' ':
                        // Ignore spaces
                        break;
                    default:
                        throw new IllegalArgumentException("Invalid character '" + currentChar + "' at position " + pos);
                }
            }
            pos++;
        }

        if (numberBuffer.length() > 0) {
            String numberStr = numberBuffer.toString();
            try {
                BigDecimal numberValue = new BigDecimal(numberStr);
                tokens.add(new Token(TokenType.NUMBER, numberValue, null, input.length() - numberStr.length()));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Malformed number starting at position " + (input.length() - numberStr.length()), e);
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
                        Token o2 = operatorStack.peek();
                        boolean leftAssociative = token.op.leftAssociative;
                        boolean precedes = token.op.precedence <= o2.op.precedence;
                        if (leftAssociative && precedes) {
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
                        throw new IllegalArgumentException("Mismatched parentheses: ')' at position " + token.pos);
                    }
                    operatorStack.pop(); // Pop the left parenthesis
                    break;
            }
        }

        while (!operatorStack.isEmpty()) {
            Token token = operatorStack.pop();
            if (token.type == TokenType.LPAREN || token.type == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses: '(' at position " + token.pos);
            }
            outputQueue.add(token);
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
                        throw new IllegalArgumentException("Insufficient arguments for operator '" + token.op.symbol + "' at position " + token.pos);
                    }
                    BigDecimal b = stack.pop();
                    BigDecimal a = stack.pop();
                    BigDecimal result = switch (token.op) {
                        case PLUS -> a.add(b);
                        case MINUS -> a.subtract(b);
                        case MULTIPLY -> a.multiply(b);
                        case DIVIDE -> divide(a, b);
                    };
                    stack.push(result);
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token: " + token + " at position " + token.pos);
            }
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Postfix expression didn't fully reduce to one item.");
        }

        return stack.pop();
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return (prev == null || prev.type != TokenType.NUMBER && prev.type != TokenType.RPAREN) && currentChar == '-';
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero.");
        }
        return a.divide(b, DIVISION_SCALE, ROUNDING_MODE);
    }

    private static class Token {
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

        @Override
        public String toString() {
            return "Token{" +
                    "type=" + type +
                    ", value=" + value +
                    ", op=" + op +
                    ", pos=" + pos +
                    '}';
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