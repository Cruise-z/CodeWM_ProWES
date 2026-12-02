import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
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
        return new ArrayList<>(HISTORY);
    }

    public static void clearHistory() {
        HISTORY.clear();
    }

    public static void main(String[] args) {
        try {
            evaluate("2+3*4");
            evaluate("(2+3)*4.5");
        } catch (IllegalArgumentException e) {
            // Handle exceptions for demonstration purposes
            System.err.println(e.getMessage());
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        int pos = 0;

        while (pos < input.length()) {
            char ch = input.charAt(pos);

            if (Character.isWhitespace(ch)) {
                pos++;
                continue;
            } else if (ch == '(' || ch == ')') {
                if (sb.length() > 0) {
                    addNumberToken(sb, tokens, pos);
                }
                tokens.add(new Token(TokenType.LPAREN, null, null, pos));
                if (ch == ')') {
                    tokens.add(new Token(TokenType.RPAREN, null, null, pos));
                }
            } else if (ch == '+' || ch == '-' || ch == '*' || ch == '/') {
                if (sb.length() > 0) {
                    addNumberToken(sb, tokens, pos);
                }
                Operator op = Operator.fromSymbol(ch);
                if (isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), ch)) {
                    op = Operator.UNARY_MINUS;
                }
                tokens.add(new Token(TokenType.OPERATOR, null, op, pos));
            } else if (Character.isDigit(ch) || ch == '.') {
                sb.append(ch);
            } else {
                throw new IllegalArgumentException("Invalid character '" + ch + "' at position " + pos);
            }
            pos++;
        }

        if (sb.length() > 0) {
            addNumberToken(sb, tokens, pos);
        }

        return tokens;
    }

    private static void addNumberToken(StringBuilder sb, List<Token> tokens, int pos) {
        try {
            BigDecimal number = new BigDecimal(sb.toString());
            tokens.add(new Token(TokenType.NUMBER, number, null, pos));
            sb.setLength(0); // clear the buffer
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Malformed number at position " + pos);
        }
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        if (prev == null) {
            return currentChar == '-';
        }
        return (currentChar == '-' && 
                (prev.type == TokenType.OPERATOR || prev.type == TokenType.LPAREN));
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        Stack<Token> stack = new Stack<>();
        List<Token> output = new ArrayList<>();

        for (Token token : tokens) {
            if (token.type == TokenType.NUMBER) {
                output.add(token);
            } else if (token.type == TokenType.OPERATOR) {
                while (!stack.isEmpty() && 
                       stack.peek().type == TokenType.OPERATOR &&
                       ((token.op.leftAssociative && token.op.precedence <= stack.peek().op.precedence) ||
                        (!token.op.leftAssociative && token.op.precedence < stack.peek().op.precedence))) {
                    output.add(stack.pop());
                }
                stack.push(token);
            } else if (token.type == TokenType.LPAREN) {
                stack.push(token);
            } else if (token.type == TokenType.RPAREN) {
                while (!stack.isEmpty() && stack.peek().type != TokenType.LPAREN) {
                    output.add(stack.pop());
                }
                if (stack.isEmpty()) {
                    throw new IllegalArgumentException("Mismatched parentheses");
                }
                stack.pop(); // pop '('
            } else {
                throw new IllegalArgumentException("Unexpected token type at position " + token.pos);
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
                if (token.op == Operator.UNARY_MINUS) {
                    BigDecimal a = stack.pop();
                    stack.push(a.negate());
                } else {
                    BigDecimal b = stack.pop();
                    BigDecimal a = stack.pop();
                    switch (token.op) {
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
                        default:
                            throw new IllegalArgumentException("Unexpected operator at position " + token.pos);
                    }
                }
            } else {
                throw new IllegalArgumentException("Unexpected token type in RPN");
            }
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Malformed expression");
        }

        return stack.pop();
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
        PLUS('+', 1, true),
        MINUS('-', 1, true),
        MULTIPLY('*', 2, true),
        DIVIDE('/', 2, true),
        UNARY_MINUS('-', 3, true);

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
}