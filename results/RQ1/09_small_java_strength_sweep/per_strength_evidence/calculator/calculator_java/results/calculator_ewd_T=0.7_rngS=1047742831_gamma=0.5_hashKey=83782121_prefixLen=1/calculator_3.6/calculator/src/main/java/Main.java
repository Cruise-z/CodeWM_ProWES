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
            throw e;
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

    private static List<Token> tokenize(String input) {
        List<Token> tokens = new ArrayList<>();
        int length = input.length();
        int pos = 0;

        while (pos < length) {
            char ch = input.charAt(pos);
            if (ch == ' ') {
                pos++;
                continue;
            } else if (ch >= '0' && ch <= '9') {
                StringBuilder sb = new StringBuilder();
                boolean hasDecimal = false;
                while (pos < length && ((ch >= '0' && ch <= '9') || (ch == '.' && !hasDecimal))) {
                    sb.append(ch);
                    if (ch == '.') {
                        hasDecimal = true;
                    }
                    pos++;
                    if (pos < length) {
                        ch = input.charAt(pos);
                    } else {
                        break;
                    }
                }
                BigDecimal number = new BigDecimal(sb.toString());
                tokens.add(new Token(TokenType.NUMBER, number, null, pos));
            } else if (ch == '(') {
                tokens.add(new Token(TokenType.LPAREN, null, null, pos));
                pos++;
            } else if (ch == ')') {
                tokens.add(new Token(TokenType.RPAREN, null, null, pos));
                pos++;
            } else if (ch == '+' || ch == '-' || ch == '*' || ch == '/') {
                Operator op = Operator.fromSymbol(ch);
                if (isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), ch)) {
                    // Handle unary minus
                    StringBuilder sb = new StringBuilder("-0.");
                    pos++;
                    while (pos < length && ch >= '0' && ch <= '9') {
                        sb.append(ch);
                        pos++;
                        if (pos < length) {
                            ch = input.charAt(pos);
                        } else {
                            break;
                        }
                    }
                    BigDecimal number = new BigDecimal(sb.toString());
                    tokens.add(new Token(TokenType.NUMBER, number, null, pos));
                } else {
                    tokens.add(new Token(TokenType.OPERATOR, null, op, pos));
                    pos++;
                }
            } else {
                throw new IllegalArgumentException("Unexpected character '" + ch + "' at position " + pos);
            }
        }
        return tokens;
    }

    private static List<Token> toRPN(List<Token> tokens) {
        Stack<Token> stack = new Stack<>();
        List<Token> output = new ArrayList<>();

        for (Token token : tokens) {
            if (token.type == TokenType.NUMBER) {
                output.add(token);
            } else if (token.type == TokenType.OPERATOR) {
                Operator thisOp = token.op;
                while (!stack.isEmpty() && stack.peek().type == TokenType.OPERATOR &&
                        ((thisOp.leftAssociative && thisOp.precedence <= stack.peek().op.precedence) ||
                         (!thisOp.leftAssociative && thisOp.precedence < stack.peek().op.precedence))) {
                    output.add(stack.pop());
                }
                stack.push(token);
            } else if (token.type == TokenType.LPAREN) {
                stack.push(token);
            } else if (token.type == TokenType.RPAREN) {
                boolean match = false;
                while (!stack.isEmpty()) {
                    Token topToken = stack.pop();
                    if (topToken.type == TokenType.LPAREN) {
                        match = true;
                        break;
                    } else {
                        output.add(topToken);
                    }
                }
                if (!match) {
                    throw new IllegalArgumentException("Mismatched parentheses");
                }
            } else {
                throw new IllegalArgumentException("Unexpected token type");
            }
        }
        while (!stack.isEmpty()) {
            Token topToken = stack.pop();
            if (topToken.type == TokenType.LPAREN || topToken.type == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses");
            } else {
                output.add(topToken);
            }
        }
        return output;
    }

    private static BigDecimal evalRPN(List<Token> rpn) {
        Stack<BigDecimal> stack = new Stack<>();
        for (Token token : rpn) {
            if (token.type == TokenType.NUMBER) {
                stack.push(token.value);
            } else if (token.type == TokenType.OPERATOR) {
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

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        if (prev == null) {
            return true;
        }
        if (currentChar == '-') {
            return prev.type == TokenType.OPERATOR || prev.type == TokenType.LPAREN;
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