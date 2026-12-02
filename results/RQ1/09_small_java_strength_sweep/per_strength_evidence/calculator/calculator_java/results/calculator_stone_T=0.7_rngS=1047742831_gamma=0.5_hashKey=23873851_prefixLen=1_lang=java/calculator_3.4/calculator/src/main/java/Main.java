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
            evaluate("10/2-1");
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        int position = 0;
        while (position < input.length()) {
            char currentChar = input.charAt(position);
            if (Character.isWhitespace(currentChar)) {
                position++;
                continue;
            }
            if (Character.isDigit(currentChar) || currentChar == '.') {
                int startPos = position;
                while (position < input.length() && (Character.isDigit(input.charAt(position)) || input.charAt(position) == '.')) {
                    position++;
                }
                String numberStr = input.substring(startPos, position);
                try {
                    BigDecimal number = new BigDecimal(numberStr);
                    tokens.add(new Token(TokenType.NUMBER, number, null, startPos));
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Malformed number at position " + startPos + ": " + numberStr);
                }
            } else if (currentChar == '+' || currentChar == '-' || currentChar == '*' || currentChar == '/') {
                Operator operator = Operator.fromSymbol(currentChar);
                if (isUnaryMinus(tokens, currentChar)) {
                    // Handle unary minus as a separate case
                    int startPos = position;
                    position++; // move past unary minus
                    String numberStr = "-";
                    while (position < input.length() && (Character.isDigit(input.charAt(position)) || input.charAt(position) == '.')) {
                        numberStr += input.charAt(position);
                        position++;
                    }
                    try {
                        BigDecimal number = new BigDecimal(numberStr);
                        tokens.add(new Token(TokenType.NUMBER, number, null, startPos));
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("Malformed number at position " + startPos + ": " + numberStr);
                    }
                    continue;
                }
                tokens.add(new Token(TokenType.OPERATOR, null, operator, position));
                position++;
            } else if (currentChar == '(') {
                tokens.add(new Token(TokenType.LPAREN, null, null, position));
                position++;
            } else if (currentChar == ')') {
                tokens.add(new Token(TokenType.RPAREN, null, null, position));
                position++;
            } else {
                throw new IllegalArgumentException("Unexpected character at position " + position + ": " + currentChar);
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
                    while (!operatorStack.isEmpty() && operatorStack.peek().type == TokenType.OPERATOR &&
                           ((token.op.leftAssociative && token.op.precedence <= operatorStack.peek().op.precedence) ||
                            token.op.precedence < operatorStack.peek().op.precedence)) {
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
                            throw new IllegalArgumentException("Mismatched parenthesis at position " + token.pos);
                        }
                        outputQueue.add(operatorStack.pop());
                    }
                    if (operatorStack.isEmpty() || operatorStack.pop().type != TokenType.LPAREN) {
                        throw new IllegalArgumentException("Mismatched parenthesis at position " + token.pos);
                    }
                    break;
            }
        }
        while (!operatorStack.isEmpty()) {
            if (operatorStack.peek().type == TokenType.LPAREN) {
                throw new IllegalArgumentException("Mismatched parenthesis at position " + operatorStack.pop().pos);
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
                        throw new IllegalArgumentException("Insufficient operands for operation at position " + token.pos);
                    }
                    BigDecimal operand2 = stack.pop();
                    BigDecimal operand1 = stack.pop();
                    BigDecimal result = null;
                    switch (token.op) {
                        case PLUS:
                            result = operand1.add(operand2);
                            break;
                        case MINUS:
                            result = operand1.subtract(operand2);
                            break;
                        case MULTIPLY:
                            result = operand1.multiply(operand2);
                            break;
                        case DIVIDE:
                            result = divide(operand1, operand2);
                            break;
                    }
                    stack.push(result);
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type in RPN evaluation: " + token.type);
            }
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("Unexpected state after RPN evaluation: too many operands remain");
        }
        return stack.pop();
    }

    private static boolean isUnaryMinus(List<Token> tokens, char currentChar) {
        if (currentChar != '-') {
            return false;
        }
        if (tokens.isEmpty() || tokens.get(tokens.size() - 1).type == TokenType.LPAREN || tokens.get(tokens.size() - 1).type == TokenType.OPERATOR) {
            return true;
        }
        return false;
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }

    enum TokenType {
        NUMBER, OPERATOR, LPAREN, RPAREN
    }

    enum Operator {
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
            for (Operator operator : values()) {
                if (operator.symbol == symbol) {
                    return operator;
                }
            }
            throw new IllegalArgumentException("Unexpected operator symbol: " + symbol);
        }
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
}