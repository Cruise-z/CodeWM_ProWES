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
        String historyEntry = expr + " = " + result.toPlainString();
        HISTORY.add(historyEntry);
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
            evaluate("10/2");
            evaluate("5-3");
            evaluate("7*7");
            evaluate("3/0"); // This should throw an exception
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        int position = 0;
        StringBuilder numberBuffer = new StringBuilder();

        while (position < input.length()) {
            char currentChar = input.charAt(position);

            if (Character.isWhitespace(currentChar)) {
                position++;
                continue;
            }

            if (numberBuffer.length() > 0 && !Character.isDigit(currentChar) && currentChar != '.') {
                try {
                    BigDecimal numberValue = new BigDecimal(numberBuffer.toString());
                    tokens.add(new Token(TokenType.NUMBER, numberValue, null, position));
                    numberBuffer.setLength(0);
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Malformed number at position " + position);
                }
            }

            switch (currentChar) {
                case '+':
                case '-':
                case '*':
                case '/':
                    tokens.add(new Token(TokenType.OPERATOR, null, Operator.fromSymbol(currentChar), position));
                    break;
                case '(':
                    tokens.add(new Token(TokenType.LPAREN, null, null, position));
                    break;
                case ')':
                    tokens.add(new Token(TokenType.RPAREN, null, null, position));
                    break;
                case '0': case '1': case '2': case '3': case '4':
                case '5': case '6': case '7': case '8': case '9':
                case '.':
                    numberBuffer.append(currentChar);
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected character at position " + position + ": " + currentChar);
            }
            position++;
        }

        if (numberBuffer.length() > 0) {
            try {
                BigDecimal numberValue = new BigDecimal(numberBuffer.toString());
                tokens.add(new Token(TokenType.NUMBER, numberValue, null, position));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Malformed number at position " + position);
            }
        }

        return tokens;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> outputQueue = new ArrayList<>();
        Stack<Token> stack = new Stack<>();
        int position = 0;

        while (position < tokens.size()) {
            Token token = tokens.get(position);

            switch (token.type) {
                case NUMBER:
                    outputQueue.add(token);
                    break;
                case OPERATOR:
                    while (!stack.isEmpty() && stack.peek().type == TokenType.OPERATOR &&
                           (stack.peek().op.precedence > token.op.precedence ||
                            (stack.peek().op.precedence == token.op.precedence && token.op.leftAssociative))) {
                        outputQueue.add(stack.pop());
                    }
                    stack.push(token);
                    break;
                case LPAREN:
                    stack.push(token);
                    break;
                case RPAREN:
                    while (!stack.isEmpty() && stack.peek().type != TokenType.LPAREN) {
                        if (stack.peek().type == TokenType.OPERATOR) {
                            outputQueue.add(stack.pop());
                        } else {
                            throw new IllegalArgumentException("Mismatched parenthesis at position " + token.pos);
                        }
                    }
                    if (!stack.isEmpty() && stack.peek().type == TokenType.LPAREN) {
                        stack.pop();
                    } else {
                        throw new IllegalArgumentException("Mismatched parenthesis at position " + token.pos);
                    }
                    break;
            }
            position++;
        }

        while (!stack.isEmpty()) {
            Token top = stack.pop();
            if (top.type == TokenType.OPERATOR) {
                outputQueue.add(top);
            } else {
                throw new IllegalArgumentException("Mismatched parenthesis at position " + top.pos);
            }
        }

        return outputQueue;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Stack<BigDecimal> stack = new Stack<>();

        for (Token token : rpn) {
            if (token.type == TokenType.NUMBER) {
                stack.push(token.value);
            } else if (token.type == TokenType.OPERATOR) {
                if (stack.size() < 2) {
                    throw new IllegalArgumentException("Insufficient arguments for operation at position " + token.pos);
                }
                BigDecimal b = stack.pop();
                BigDecimal a = stack.pop();
                BigDecimal result = applyOperation(a, b, token.op, token.pos);
                stack.push(result);
            } else {
                throw new IllegalArgumentException("Unexpected token type in RPN: " + token.type);
            }
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Malformed expression: leftover elements in evaluation stack");
        }

        return stack.pop();
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return prev == null || prev.type == TokenType.OPERATOR || prev.type == TokenType.LPAREN;
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }

    private static BigDecimal applyOperation(BigDecimal a, BigDecimal b, Operator operator, int position) {
        switch (operator) {
            case PLUS:
                return a.add(b);
            case MINUS:
                return a.subtract(b);
            case MULTIPLY:
                return a.multiply(b);
            case DIVIDE:
                return divide(a, b);
            default:
                throw new IllegalArgumentException("Unexpected operator at position " + position);
        }
    }

    static class Token {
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
                for (Operator operator : Operator.values()) {
                    if (operator.symbol == symbol) {
                        return operator;
                    }
                }
                throw new IllegalArgumentException("Unexpected operator symbol: " + symbol);
            }
        }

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