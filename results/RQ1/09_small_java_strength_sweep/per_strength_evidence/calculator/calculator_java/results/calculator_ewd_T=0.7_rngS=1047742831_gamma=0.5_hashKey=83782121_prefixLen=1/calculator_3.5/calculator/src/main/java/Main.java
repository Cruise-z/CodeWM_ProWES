import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

class Main {
    private static final List<String> HISTORY = new ArrayList<>();
    
    enum TokenType {
        NUMBER, OPERATOR, LPAREN, RPAREN
    }

    enum Operator {
        PLUS('+', 1, true),
        MINUS('-', 1, true),
        MULTIPLY('*', 2, true),
        DIVIDE('/', 2, true);

        final char symbol;
        final int precedence;
        final boolean leftAssociative;

        Operator(char symbol, int precedence, boolean leftAssociative) {
            this.symbol = symbol;
            this.precedence = precedence;
            this.leftAssociative = leftAssociative;
        }

        static Operator fromSymbol(char symbol) {
            for (Operator op : values()) {
                if (op.symbol == symbol) {
                    return op;
                }
            }
            throw new IllegalArgumentException("Invalid operator symbol");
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
            throw new IllegalArgumentException("Error evaluating expression: " + e.getMessage());
        }
    }

    public static List<String> getHistory() {
        return new ArrayList<>(HISTORY);
    }

    public static void clearHistory() {
        HISTORY.clear();
    }

    public static void main(String[] args) {
        // Deterministic demo evaluates fixed expressions (no I/O)
        evaluate("2+3*4");
        evaluate("(2+3)*4.5");
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        Stack<Integer> positions = new Stack<>();
        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
            if (ch == ' ') {
                continue;
            } else if (Character.isDigit(ch) || ch == '.') {
                StringBuilder sb = new StringBuilder();
                sb.append(ch);
                while (i + 1 < input.length() && (Character.isDigit(input.charAt(i + 1)) || input.charAt(i + 1) == '.')) {
                    sb.append(input.charAt(++i));
                }
                try {
                    BigDecimal number = new BigDecimal(sb.toString());
                    tokens.add(new Token(TokenType.NUMBER, number, null, positions.size()));
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Malformed number at position: " + i);
                }
            } else if (ch == '(') {
                positions.push(tokens.size());
            } else if (ch == ')') {
                if (positions.isEmpty()) {
                    throw new IllegalArgumentException("Mismatched parentheses");
                }
                positions.pop();
            } else {
                Operator op = Operator.fromSymbol(ch);
                if (isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), ch)) {
                    throw new IllegalArgumentException("Unary minus is not supported");
                }
                tokens.add(new Token(TokenType.OPERATOR, null, op, positions.size()));
            }
            positions.push(tokens.size());
        }
        if (!positions.isEmpty()) {
            throw new IllegalArgumentException("Mismatched parentheses");
        }
        return tokens;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> output = new ArrayList<>();
        Stack<Token> stack = new Stack<>();
        for (Token token : tokens) {
            if (token.type == TokenType.NUMBER) {
                output.add(token);
            } else if (token.type == TokenType.OPERATOR) {
                Operator op = token.op;
                while (!stack.isEmpty() && stack.peek().type == TokenType.OPERATOR &&
                        ((op.leftAssociative && op.precedence <= stack.peek().op.precedence) ||
                         (!op.leftAssociative && op.precedence < stack.peek().op.precedence))) {
                    output.add(stack.pop());
                }
                stack.push(token);
            } else if (token.type == TokenType.LPAREN) {
                stack.push(token);
            } else if (token.type == TokenType.RPAREN) {
                if (stack.isEmpty() || stack.peek().type != TokenType.LPAREN) {
                    throw new IllegalArgumentException("Mismatched parentheses");
                }
                stack.pop();
            } else {
                throw new IllegalArgumentException("Unexpected token type");
            }
        }
        while (!stack.isEmpty()) {
            Token top = stack.pop();
            if (top.type == TokenType.LPAREN || top.type == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses");
            }
            output.add(top);
        }
        return output;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Stack<BigDecimal> stack = new Stack<>();
        for (Token token : rpn) {
            if (token.type == TokenType.NUMBER) {
                stack.push(token.value);
            } else if (token.type == TokenType.OPERATOR) {
                Operator op = token.op;
                BigDecimal b = stack.pop();
                BigDecimal a = stack.pop();
                switch (op) {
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
            } else {
                throw new IllegalArgumentException("Unexpected token type in RPN");
            }
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("Invalid expression");
        }
        return stack.pop();
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        if (prev == null) {
            return false;
        }
        if (currentChar == '-' &&
                (prev.type == TokenType.OPERATOR || prev.type == TokenType.LPAREN)) {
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
}