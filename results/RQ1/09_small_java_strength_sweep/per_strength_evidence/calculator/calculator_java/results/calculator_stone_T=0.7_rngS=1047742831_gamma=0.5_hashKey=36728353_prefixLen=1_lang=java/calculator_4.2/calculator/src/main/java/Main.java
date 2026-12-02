import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;

class Main {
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
        // Deterministic demo
        try {
            evaluate("2+3*4");
            evaluate("(2+3)*4.5");
            evaluate("1-2/3+4");
        } catch (IllegalArgumentException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder currentNumber = new StringBuilder();
        int pos = 0;

        while (pos < input.length()) {
            char ch = input.charAt(pos);

            if (Character.isDigit(ch) || (ch == '.' && currentNumber.length() > 0 && currentNumber.indexOf(".") == -1)) {
                currentNumber.append(ch);
            } else {
                if (currentNumber.length() > 0) {
                    try {
                        tokens.add(new Token(TokenType.NUMBER, new BigDecimal(currentNumber.toString()), null, pos - currentNumber.length()));
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("Malformed number at position " + (pos - currentNumber.length()));
                    }
                    currentNumber.setLength(0);
                }

                switch (ch) {
                    case '+':
                    case '-':
                    case '*':
                    case '/':
                        Operator op = Operator.bySymbol(ch);
                        if (op == null) {
                            throw new IllegalArgumentException("Unexpected operator '" + ch + "' at position " + pos);
                        }
                        tokens.add(new Token(TokenType.OPERATOR, null, op, pos));
                        break;
                    case '(':
                        tokens.add(new Token(TokenType.LPAREN, null, null, pos));
                        break;
                    case ')':
                        tokens.add(new Token(TokenType.RPAREN, null, null, pos));
                        break;
                    case ' ':
                        // Ignore whitespace
                        break;
                    default:
                        throw new IllegalArgumentException("Invalid character '" + ch + "' at position " + pos);
                }
            }
            pos++;
        }

        if (currentNumber.length() > 0) {
            try {
                tokens.add(new Token(TokenType.NUMBER, new BigDecimal(currentNumber.toString()), null, input.length() - currentNumber.length()));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Malformed number at position " + (input.length() - currentNumber.length()));
            }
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
                    while (!operatorStack.isEmpty() && operatorStack.peek().type == TokenType.OPERATOR &&
                            ((operatorStack.peek().op.precedence > token.op.precedence) ||
                            (operatorStack.peek().op.precedence == token.op.precedence && operatorStack.peek().op.leftAssociative))) {
                        outputQueue.add(operatorStack.pop());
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
                        throw new IllegalArgumentException("Mismatched parenthesis at position " + token.pos);
                    }
                    operatorStack.pop(); // Remove the left parenthesis
                    break;
            }
        }

        while (!operatorStack.isEmpty()) {
            if (operatorStack.peek().type == TokenType.LPAREN) {
                throw new IllegalArgumentException("Mismatched parenthesis at position " + operatorStack.peek().pos);
            }
            outputQueue.add(operatorStack.pop());
        }

        return outputQueue;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Stack<BigDecimal> valueStack = new Stack<>();

        for (Token token : rpn) {
            switch (token.type) {
                case NUMBER:
                    valueStack.push(token.value);
                    break;
                case OPERATOR:
                    if (valueStack.size() < 2) {
                        throw new IllegalArgumentException("Unexpected operator '" + token.op.symbol + "' at position " + token.pos);
                    }
                    BigDecimal b = valueStack.pop();
                    BigDecimal a = valueStack.pop();
                    switch (token.op) {
                        case PLUS:
                            valueStack.push(a.add(b));
                            break;
                        case MINUS:
                            valueStack.push(a.subtract(b));
                            break;
                        case MULTIPLY:
                            valueStack.push(a.multiply(b));
                            break;
                        case DIVIDE:
                            valueStack.push(divide(a, b));
                            break;
                    }
                    break;
            }
        }

        if (valueStack.size() != 1) {
            throw new IllegalArgumentException("Expression resulted in invalid state");
        }

        return valueStack.pop();
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        if (prev == null || (prev.type != TokenType.NUMBER && prev.type != TokenType.RPAREN)) {
            return currentChar == '-';
        }
        return false;
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero at position (untracked)");
        }
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }

    private static class Token {
        public final TokenType type;
        public final BigDecimal value;
        public final Operator op;
        public final int pos;

        public Token(TokenType type, BigDecimal value, Operator op, int pos) {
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

        public final char symbol;
        public final int precedence;
        public final boolean leftAssociative;

        private Operator(char symbol, int precedence, boolean leftAssociative) {
            this.symbol = symbol;
            this.precedence = precedence;
            this.leftAssociative = leftAssociative;
        }

        public static Operator bySymbol(char symbol) {
            for (Operator op : Operator.values()) {
                if (op.symbol == symbol) {
                    return op;
                }
            }
            return null;
        }
    }
}