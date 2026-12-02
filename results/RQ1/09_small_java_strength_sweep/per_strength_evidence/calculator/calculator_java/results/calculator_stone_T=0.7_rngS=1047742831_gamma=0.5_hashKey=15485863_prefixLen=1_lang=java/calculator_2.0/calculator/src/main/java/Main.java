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
            e.printStackTrace();
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        int pos = 0;

        while (pos < input.length()) {
            char ch = input.charAt(pos);

            if (Character.isDigit(ch) || ch == '.') {
                sb.append(ch);
            } else {
                if (sb.length() > 0) {
                    tokens.add(new Token(TokenType.NUMBER, new BigDecimal(sb.toString()), null, pos));
                    sb.setLength(0);
                }

                if (ch == '+' || ch == '-' || ch == '*' || ch == '/') {
                    Operator op = Operator.fromSymbol(ch);
                    if (op != null) {
                        Token lastToken = tokens.isEmpty() ? null : tokens.get(tokens.size() - 1);
                        if (isUnaryMinus(lastToken, ch)) {
                            tokens.add(new Token(TokenType.OPERATOR, null, op, pos, true));
                        } else {
                            tokens.add(new Token(TokenType.OPERATOR, null, op, pos));
                        }
                    } else {
                        throw new IllegalArgumentException("Invalid operator '" + ch + "' at position " + pos);
                    }
                } else if (ch == '(' || ch == ')') {
                    TokenType type = (ch == '(') ? TokenType.LPAREN : TokenType.RPAREN;
                    tokens.add(new Token(type, null, null, pos));
                } else if (!Character.isWhitespace(ch)) {
                    throw new IllegalArgumentException("Unexpected character '" + ch + "' at position " + pos);
                }
            }
            pos++;
        }

        if (sb.length() > 0) {
            tokens.add(new Token(TokenType.NUMBER, new BigDecimal(sb.toString()), null, pos));
        }

        return tokens;
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return prev == null || prev.type == TokenType.OPERATOR || prev.type == TokenType.LPAREN;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> output = new ArrayList<>();
        Stack<Token> operators = new Stack<>();

        for (Token token : tokens) {
            switch (token.type) {
                case NUMBER:
                    output.add(token);
                    break;
                case OPERATOR:
                    while (!operators.isEmpty() && operators.peek().type == TokenType.OPERATOR) {
                        Token top = operators.peek();
                        if (top.op.precedence > token.op.precedence ||
                                (top.op.precedence == token.op.precedence && top.op.leftAssociative)) {
                            operators.pop();
                            output.add(top);
                        } else {
                            break;
                        }
                    }
                    operators.push(token);
                    break;
                case LPAREN:
                    operators.push(token);
                    break;
                case RPAREN:
                    while (!operators.isEmpty() && operators.peek().type != TokenType.LPAREN) {
                        output.add(operators.pop());
                    }
                    if (operators.isEmpty() || operators.peek().type != TokenType.LPAREN) {
                        throw new IllegalArgumentException("Mismatched parentheses");
                    }
                    operators.pop(); // Remove the left parenthesis
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type " + token.type);
            }
        }

        while (!operators.isEmpty()) {
            Token top = operators.pop();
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
                if (stack.size() < 2) {
                    throw new IllegalArgumentException("Missing operand for operator " + token.op.symbol + " at position " + token.pos);
                }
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
                        throw new IllegalArgumentException("Unknown operator " + token.op.symbol + " at position " + token.pos);
                }
            }
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Unexpected end of expression");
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
        final TokenType type;
        final BigDecimal value;
        final Operator op;
        final int pos;
        final boolean unary;

        Token(TokenType type, BigDecimal value, Operator op, int pos) {
            this(type, value, op, pos, false);
        }

        Token(TokenType type, BigDecimal value, Operator op, int pos, boolean unary) {
            this.type = type;
            this.value = value;
            this.op = op;
            this.pos = pos;
            this.unary = unary;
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