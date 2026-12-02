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
            evaluate("5-2/2+1");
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
                while (position < input.length() &&
                       (Character.isDigit(input.charAt(position)) || input.charAt(position) == '.')) {
                    numberBuilder.append(input.charAt(position));
                    position++;
                }
                try {
                    BigDecimal number = new BigDecimal(numberBuilder.toString());
                    tokens.add(new Token(TokenType.NUMBER, number, null, position));
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Malformed number at position " + position, e);
                }
            } else if (currentChar == '+' || currentChar == '-' || currentChar == '*' || currentChar == '/') {
                Operator operator = Operator.fromSymbol(currentChar);
                if (isUnaryMinus(tokens, currentChar)) {
                    if (tokens.isEmpty() || tokens.get(tokens.size() - 1).getType() != TokenType.NUMBER) {
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.MINUS, position));
                    } else {
                        throw new IllegalArgumentException("Unexpected unary minus at position " + position);
                    }
                } else {
                    tokens.add(new Token(TokenType.OPERATOR, null, operator, position));
                }
                position++;
            } else if (currentChar == '(') {
                tokens.add(new Token(TokenType.LPAREN, null, null, position));
                position++;
            } else if (currentChar == ')') {
                tokens.add(new Token(TokenType.RPAREN, null, null, position));
                position++;
            } else {
                throw new IllegalArgumentException("Invalid character at position " + position);
            }
        }
        return tokens;
    }

    private static boolean isUnaryMinus(List<Token> tokens, char currentChar) {
        if (currentChar != '-') {
            return false;
        }
        if (tokens.isEmpty()) {
            return true;
        }
        Token lastToken = tokens.get(tokens.size() - 1);
        return lastToken.getType() == TokenType.OPERATOR ||
               lastToken.getType() == TokenType.LPAREN;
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
                    while (!operators.isEmpty() &&
                           operators.peek().getType() == TokenType.OPERATOR &&
                           ((operators.peek().getOp().getPrecedence() > token.getOp().getPrecedence()) ||
                            (operators.peek().getOp().getPrecedence() == token.getOp().getPrecedence() &&
                             operators.peek().getOp().isLeftAssociative()))) {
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
                        throw new IllegalArgumentException("Mismatched parentheses");
                    }
                    operators.pop();
                    break;
            }
        }
        while (!operators.isEmpty()) {
            if (operators.peek().getType() == TokenType.LPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses");
            }
            output.add(operators.pop());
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
            throw new IllegalArgumentException("Unexpected error during evaluation");
        }
        return stack.pop();
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }

    private static class Token {
        private final TokenType type;
        private final BigDecimal value;
        private final Operator op;
        private final int pos;

        public Token(TokenType type, BigDecimal value, Operator op, int pos) {
            this.type = type;
            this.value = value;
            this.op = op;
            this.pos = pos;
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

        public int getPos() {
            return pos;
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

        public static Operator fromSymbol(char symbol) throws IllegalArgumentException {
            for (Operator operator : Operator.values()) {
                if (operator.getSymbol() == symbol) {
                    return operator;
                }
            }
            throw new IllegalArgumentException("Unknown operator symbol: " + symbol);
        }
    }
}