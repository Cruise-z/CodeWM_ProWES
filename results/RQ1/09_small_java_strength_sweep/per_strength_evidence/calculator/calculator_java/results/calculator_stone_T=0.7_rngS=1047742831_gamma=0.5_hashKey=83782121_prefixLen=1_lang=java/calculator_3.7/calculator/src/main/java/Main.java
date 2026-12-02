import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class Main {
    private static final List<String> HISTORY = new ArrayList<>();

    public static BigDecimal evaluate(String expr) throws IllegalArgumentException {
        if (expr == null || expr.isEmpty()) {
            throw new IllegalArgumentException("Expression is empty");
        }
        try {
            List<Token> tokens = tokenize(expr);
            List<Token> rpn = toRPN(tokens);
            BigDecimal result = evalRPN(rpn);
            HISTORY.add(expr + " = " + result.toPlainString());
            return result;
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid expression: " + e.getMessage());
        }
    }

    public static List<String> getHistory() {
        return new ArrayList<>(HISTORY);
    }

    public static void clearHistory() {
        HISTORY.clear();
    }

    public static void main(String[] args) {
        // Deterministic demo: evaluate some fixed expressions
        try {
            evaluate("2+3*4");
            evaluate("(2+3)*4.5");
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        int pos = 0;

        while (pos < input.length()) {
            char ch = input.charAt(pos);
            if (ch == ' ') {
                pos++;
                continue;
            }
            if (sb.length() > 0 && (!Character.isDigit(ch) && ch != '.')) {
                try {
                    BigDecimal number = new BigDecimal(sb.toString());
                    tokens.add(new Token(TokenType.NUMBER, number, null, pos - sb.length()));
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Malformed number at position " + (pos - sb.length()));
                }
                sb.setLength(0);
            }
            if (ch == '+' || ch == '-' || ch == '*' || ch == '/') {
                Operator op = Operator.getOperatorFromSymbol(ch);
                if (isUnaryMinus(tokens, ch)) {
                    sb.append(ch); // Treat as part of number
                } else {
                    tokens.add(new Token(TokenType.OPERATOR, null, op, pos));
                }
            } else if (ch == '(' || ch == ')') {
                TokenType type = ch == '(' ? TokenType.LPAREN : TokenType.RPAREN;
                tokens.add(new Token(type, null, null, pos));
            } else if (Character.isDigit(ch) || ch == '.') {
                sb.append(ch);
            } else {
                throw new IllegalArgumentException("Invalid character at position " + pos);
            }
            pos++;
        }
        if (sb.length() > 0) {
            try {
                BigDecimal number = new BigDecimal(sb.toString());
                tokens.add(new Token(TokenType.NUMBER, number, null, input.length() - sb.length()));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Malformed number at position " + (input.length() - sb.length()));
            }
        }
        return tokens;
    }

    private static boolean isUnaryMinus(List<Token> tokens, char currentChar) {
        if (tokens.isEmpty() || (tokens.get(tokens.size() - 1).getType() == TokenType.OPERATOR &&
                !tokens.get(tokens.size() - 1).getOp().equals(Operator.MINUS)) ||
                (tokens.get(tokens.size() - 1).getType() == TokenType.LPAREN)) {
            return true;
        }
        return false;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        Stack<Token> stack = new Stack<>();
        List<Token> output = new ArrayList<>();

        for (Token token : tokens) {
            switch (token.getType()) {
                case NUMBER:
                    output.add(token);
                    break;
                case OPERATOR:
                    while (!stack.isEmpty() && stack.peek().getType() == TokenType.OPERATOR) {
                        Token top = stack.peek();
                        if ((top.getOp().getLeftAssociative() && top.getOp().getPrecedence() >= token.getOp().getPrecedence())
                                || (!top.getOp().getLeftAssociative() && top.getOp().getPrecedence() > token.getOp().getPrecedence())) {
                            output.add(stack.pop());
                        } else {
                            break;
                        }
                    }
                    stack.push(token);
                    break;
                case LPAREN:
                    stack.push(token);
                    break;
                case RPAREN:
                    while (!stack.isEmpty() && stack.peek().getType() != TokenType.LPAREN) {
                        output.add(stack.pop());
                    }
                    if (stack.isEmpty()) {
                        throw new IllegalArgumentException("Mismatched parentheses");
                    }
                    stack.pop(); // Pop the left parenthesis
                    break;
            }
        }
        while (!stack.isEmpty()) {
            Token top = stack.pop();
            if (top.getType() == TokenType.LPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses");
            }
            output.add(top);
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
                        throw new IllegalArgumentException("Invalid expression");
                    }
                    BigDecimal b = stack.pop();
                    BigDecimal a = stack.pop();
                    BigDecimal result = null;
                    switch (token.getOp()) {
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
                                throw new IllegalArgumentException("Division by zero");
                            }
                            result = divide(a, b);
                            break;
                    }
                    stack.push(result);
                    break;
            }
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("Invalid expression");
        }
        return stack.pop();
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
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
        PLUS('+', 1, true), MINUS('-', 1, true), MULTIPLY('*', 2, true), DIVIDE('/', 2, true);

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

        public boolean getLeftAssociative() {
            return leftAssociative;
        }

        public static Operator getOperatorFromSymbol(char symbol) {
            for (Operator op : values()) {
                if (op.symbol == symbol) {
                    return op;
                }
            }
            throw new IllegalArgumentException("Invalid operator symbol: " + symbol);
        }
    }
}