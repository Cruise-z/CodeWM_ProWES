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
            evaluate("10/3");
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder number = new StringBuilder();
        int position = 0;

        for (char c : input.toCharArray()) {
            if (Character.isDigit(c) || c == '.') {
                number.append(c);
            } else {
                if (number.length() > 0) {
                    try {
                        tokens.add(new Token(TokenType.NUMBER, new BigDecimal(number.toString()), null, position));
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("Malformed number at position " + position, e);
                    }
                    number.setLength(0);
                }
                switch (c) {
                    case '+':
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.PLUS, position));
                        break;
                    case '-':
                        if (tokens.isEmpty() || tokens.get(tokens.size() - 1).getType() == TokenType.OPERATOR ||
                            tokens.get(tokens.size() - 1).getType() == TokenType.LPAREN) {
                            tokens.add(new Token(TokenType.OPERATOR, null, Operator.MINUS, position));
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
                    case ' ':
                        // Ignore whitespace
                        break;
                    default:
                        throw new IllegalArgumentException("Unexpected character at position " + position);
                }
            }
            position++;
        }

        if (number.length() > 0) {
            try {
                tokens.add(new Token(TokenType.NUMBER, new BigDecimal(number.toString()), null, position));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Malformed number at position " + position, e);
            }
        }

        return tokens;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> output = new ArrayList<>();
        Stack<Token> operators = new Stack<>();

        for (Token token : tokens) {
            switch (token.getType()) {
                case NUMBER:
                    output.add(token);
                    break;
                case OPERATOR:
                    while (!operators.isEmpty() && operators.peek().getType() == TokenType.OPERATOR &&
                           ((Operator) operators.peek().getOp()).getPrecedence() >= token.getOp().getPrecedence()) {
                        output.add(operators.pop());
                    }
                    operators.push(token);
                    break;
                case LPAREN:
                    operators.push(token);
                    break;
                case RPAREN:
                    while (!operators.isEmpty() && operators.peek().getType() != TokenType.LPAREN) {
                        output.add(operators.pop());
                    }
                    if (operators.isEmpty() || operators.peek().getType() != TokenType.LPAREN) {
                        throw new IllegalArgumentException("Mismatched parenthesis at position " + token.getPosition());
                    }
                    operators.pop(); // Remove the left parenthesis
                    break;
            }
        }

        while (!operators.isEmpty()) {
            Token operator = operators.pop();
            if (operator.getType() == TokenType.LPAREN) {
                throw new IllegalArgumentException("Mismatched parenthesis at position " + operator.getPosition());
            }
            output.add(operator);
        }

        return output;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Stack<BigDecimal> stack = new Stack<>();

        for (Token token : rpn) {
            switch (token.getType()) {
                case NUMBER:
                    stack.push(token.getValue());
                    break;
                case OPERATOR:
                    if (stack.size() < 2) {
                        throw new IllegalArgumentException("Unexpected operator " + token.getOp() + " at position " + token.getPosition());
                    }
                    BigDecimal b = stack.pop();
                    BigDecimal a = stack.pop();
                    switch (token.getOp()) {
                        case PLUS:
                            stack.push(a.add(b));
                            break;
                        case MINUS:
                            stack.push(a.subtract(b));
                            break;
                        case MULTIPLY:
                            stack.push(a.multiply(b));
                            break;
                        case DIVIDE:
                            stack.push(divide(a, b));
                            break;
                    }
                    break;
            }
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Expression resulted in invalid state");
        }

        return stack.pop();
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        if (prev == null || (prev.getType() == TokenType.OPERATOR && !((Operator) prev.getOp()).isLeftAssociative())
            || prev.getType() == TokenType.LPAREN) {
            return true;
        }
        return false;
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) throws IllegalArgumentException {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero is not allowed");
        }
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }

    static class Token {
        private final TokenType type;
        private final BigDecimal value;
        private final Operator op;
        private final int position;

        public Token(TokenType type, BigDecimal value, Operator op, int position) {
            this.type = type;
            this.value = value;
            this.op = op;
            this.position = position;
        }

        public TokenType getType() {
            return type;
        }

        public BigDecimal getValue() {
            return value;
        }

        public Operator getOp() {
            return op;
        }

        public int getPosition() {
            return position;
        }
    }

    enum TokenType {
        NUMBER,
        OPERATOR,
        LPAREN,
        RPAREN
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

        public char getSymbol() {
            return symbol;
        }

        public int getPrecedence() {
            return precedence;
        }

        public boolean isLeftAssociative() {
            return leftAssociative;
        }
    }
}