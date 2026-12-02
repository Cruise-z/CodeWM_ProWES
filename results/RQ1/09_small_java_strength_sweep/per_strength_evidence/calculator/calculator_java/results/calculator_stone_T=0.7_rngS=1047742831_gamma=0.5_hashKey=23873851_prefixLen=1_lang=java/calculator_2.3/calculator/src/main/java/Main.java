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
            evaluate("5-(-3)");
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
                StringBuilder numberBuilder = new StringBuilder();
                while (position < input.length() && (Character.isDigit(input.charAt(position)) || input.charAt(position) == '.')) {
                    numberBuilder.append(input.charAt(position));
                    position++;
                }
                try {
                    BigDecimal numberValue = new BigDecimal(numberBuilder.toString());
                    tokens.add(new Token(TokenType.NUMBER, numberValue, null, position));
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Malformed number at position " + position);
                }
                continue;
            }
            switch (currentChar) {
                case '+':
                case '-':
                case '*':
                case '/':
                    Operator op = Operator.fromSymbol(currentChar);
                    if (op == null) {
                        throw new IllegalArgumentException("Unexpected operator '" + currentChar + "' at position " + position);
                    }
                    // Handle unary minus
                    if (op == Operator.MINUS && (tokens.isEmpty() || tokens.get(tokens.size() - 1).type != TokenType.NUMBER)) {
                        if (position + 1 < input.length() && (Character.isDigit(input.charAt(position + 1)) || input.charAt(position + 1) == '.')) {
                            position++; // Skip the unary minus sign
                            StringBuilder numberBuilder = new StringBuilder("-");
                            while (position < input.length() && (Character.isDigit(input.charAt(position)) || input.charAt(position) == '.')) {
                                numberBuilder.append(input.charAt(position));
                                position++;
                            }
                            try {
                                BigDecimal numberValue = new BigDecimal(numberBuilder.toString());
                                tokens.add(new Token(TokenType.NUMBER, numberValue, null, position));
                            } catch (NumberFormatException e) {
                                throw new IllegalArgumentException("Malformed number at position " + position);
                            }
                            continue;
                        }
                    }
                    tokens.add(new Token(TokenType.OPERATOR, null, op, position));
                    break;
                case '(':
                    tokens.add(new Token(TokenType.LPAREN, null, null, position));
                    break;
                case ')':
                    tokens.add(new Token(TokenType.RPAREN, null, null, position));
                    break;
                default:
                    throw new IllegalArgumentException("Invalid character '" + currentChar + "' at position " + position);
            }
            position++;
        }
        return tokens;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> outputQueue = new ArrayList<>();
        Stack<Token> operatorStack = new Stack<>();
        for (int i = 0; i < tokens.size(); i++) {
            Token token = tokens.get(i);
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
                    boolean leftParenFound = false;
                    while (!operatorStack.isEmpty() && operatorStack.peek().type != TokenType.LPAREN) {
                        outputQueue.add(operatorStack.pop());
                        leftParenFound = true;
                    }
                    if (!operatorStack.isEmpty() && operatorStack.peek().type == TokenType.LPAREN) {
                        operatorStack.pop(); // Pop left parenthesis
                    } else {
                        throw new IllegalArgumentException("Mismatched parentheses");
                    }
                    // Check for unmatched left parentheses after popping
                    if (!leftParenFound) {
                        throw new IllegalArgumentException("Mismatched parentheses");
                    }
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
            switch (token.type) {
                case NUMBER:
                    stack.push(token.value);
                    break;
                case OPERATOR:
                    if (stack.size() < 2) {
                        throw new IllegalArgumentException("Insufficient operands for operation at position " + token.pos);
                    }
                    BigDecimal b = stack.pop();
                    BigDecimal a = stack.pop();
                    BigDecimal result = null;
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
                            if (b.compareTo(BigDecimal.ZERO) == 0) {
                                throw new IllegalArgumentException("Division by zero at position " + token.pos);
                            }
                            result = divide(a, b);
                            break;
                    }
                    stack.push(result);
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type at position " + token.pos);
            }
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("Malformed expression: too many operands or operators");
        }
        return stack.pop();
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        if (prev == null || prev.type != TokenType.NUMBER) {
            return currentChar == '-';
        }
        return false;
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
        NUMBER,
        OPERATOR,
        LPAREN,
        RPAREN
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
            for (Operator op : Operator.values()) {
                if (op.symbol == symbol) {
                    return op;
                }
            }
            return null;
        }
    }
}