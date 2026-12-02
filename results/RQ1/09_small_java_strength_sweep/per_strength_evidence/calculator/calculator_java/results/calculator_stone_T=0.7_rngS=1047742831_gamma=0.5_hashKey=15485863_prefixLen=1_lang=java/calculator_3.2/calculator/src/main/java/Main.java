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
            evaluate("2-3");
            evaluate("2/3");
            evaluate("2/-3");
            evaluate("2-(-3)");
            evaluate("2*-(3)");
            evaluate("2-3*4+5/2");
            evaluate("2+3*(4-5)");
            evaluate("2+(3-5)*4");
            evaluate("2+3*(4-5)/2");
            evaluate("2+3*(4-5)/(2+1)");
            evaluate("2+3*(4-5)/(2+1)-6");
            evaluate("2+3*(4-5)/(2+1)-6*7");
            evaluate("2+3*(4-5)/(2+1)-6*7/8");
            evaluate("2+3*(4-5)/(2+1)-6*7/8+9");
            evaluate("2+3*(4-5)/(2+1)-6*7/8+9-10");
            evaluate("2+3*(4-5)/(2+1)-6*7/8+9-10*11");
            evaluate("2+3*(4-5)/(2+1)-6*7/8+9-10*11/12");
            evaluate("2+3*(4-5)/(2+1)-6*7/8+9-10*11/12+13");
            evaluate("2+3*(4-5)/(2+1)-6*7/8+9-10*11/12+13-14");
            evaluate("2+3*(4-5)/(2+1)-6*7/8+9-10*11/12+13-14*15");
            evaluate("2+3*(4-5)/(2+1)-6*7/8+9-10*11/12+13-14*15/16");
            evaluate("2+3*(4-5)/(2+1)-6*7/8+9-10*11/12+13-14*15/16+17");
            evaluate("2+3*(4-5)/(2+1)-6*7/8+9-10*11/12+13-14*15/16+17-18");
            evaluate("2+3*(4-5)/(2+1)-6*7/8+9-10*11/12+13-14*15/16+17-18*19");
            evaluate("2+3*(4-5)/(2+1)-6*7/8+9-10*11/12+13-14*15/16+17-18*19/20");
        } catch (IllegalArgumentException e) {
            System.out.println("Evaluation failed: " + e.getMessage());
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder buffer = new StringBuilder();
        int pos = 0;

        while (pos < input.length()) {
            char ch = input.charAt(pos);

            if (Character.isDigit(ch) || ch == '.') {
                buffer.append(ch);
            } else {
                if (buffer.length() > 0) {
                    tokens.add(new Token(TokenType.NUMBER, new BigDecimal(buffer.toString()), null, pos));
                    buffer.setLength(0);
                }

                switch (ch) {
                    case '+':
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.PLUS, pos));
                        break;
                    case '-':
                        if (isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), input.charAt(pos + 1))) {
                            tokens.add(new Token(TokenType.OPERATOR, null, Operator.MINUS, pos, true));
                        } else {
                            tokens.add(new Token(TokenType.OPERATOR, null, Operator.MINUS, pos));
                        }
                        break;
                    case '*':
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.MULTIPLY, pos));
                        break;
                    case '/':
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.DIVIDE, pos));
                        break;
                    case '(':
                        tokens.add(new Token(TokenType.LPAREN, null, null, pos));
                        break;
                    case ')':
                        tokens.add(new Token(TokenType.RPAREN, null, null, pos));
                        break;
                    default:
                        throw new IllegalArgumentException("Invalid character '" + ch + "' at position " + pos);
                }
            }
            pos++;
        }

        if (buffer.length() > 0) {
            tokens.add(new Token(TokenType.NUMBER, new BigDecimal(buffer.toString()), null, pos));
        }

        return tokens;
    }

    private static boolean isUnaryMinus(Token prev, char next) {
        if (prev == null) {
            return true;
        }
        return prev.type != TokenType.NUMBER && prev.type != TokenType.RPAREN;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> output = new ArrayList<>();
        Stack<Token> stack = new Stack<>();

        for (int i = 0; i < tokens.size(); i++) {
            Token token = tokens.get(i);

            if (token.type == TokenType.NUMBER) {
                output.add(token);
            } else if (token.type == TokenType.OPERATOR) {
                while (!stack.isEmpty() && stack.peek().type == TokenType.OPERATOR) {
                    Token top = stack.peek();
                    if (top.op.precedence > token.op.precedence ||
                            (top.op.precedence == token.op.precedence && top.op.leftAssociative)) {
                        output.add(stack.pop());
                    } else {
                        break;
                    }
                }
                stack.push(token);
            } else if (token.type == TokenType.LPAREN) {
                stack.push(token);
            } else if (token.type == TokenType.RPAREN) {
                while (!stack.isEmpty() && stack.peek().type != TokenType.LPAREN) {
                    Token top = stack.pop();
                    if (top.type != TokenType.LPAREN) {
                        output.add(top);
                    } else {
                        throw new IllegalArgumentException("Mismatched parentheses at position " + token.pos);
                    }
                }
                stack.pop(); // Pop the left parenthesis
            } else {
                throw new IllegalArgumentException("Unexpected token type " + token.type + " at position " + token.pos);
            }
        }

        while (!stack.isEmpty()) {
            Token top = stack.pop();
            if (top.type == TokenType.LPAREN || top.type == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses at position " + top.pos);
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
                    throw new IllegalArgumentException("Unexpected token type " + token.type + " at position " + token.pos);
                }
                BigDecimal b = stack.pop();
                BigDecimal a = stack.pop();

                BigDecimal result;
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
                        result = divide(a, b);
                        break;
                    default:
                        throw new IllegalArgumentException("Unknown operator " + token.op + " at position " + token.pos);
                }
                stack.push(result);
            } else {
                throw new IllegalArgumentException("Unexpected token type " + token.type + " at position " + token.pos);
            }
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Unexpected stack size " + stack.size());
        }

        return stack.pop();
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) throws IllegalArgumentException {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }

    static class Token {
        final TokenType type;
        final BigDecimal value;
        final Operator op;
        final int pos;
        final boolean unary;

        Token(TokenType type, BigDecimal value, Operator op, int pos) {
            this.type = type;
            this.value = value;
            this.op = op;
            this.pos = pos;
            this.unary = false;
        }

        Token(TokenType type, BigDecimal value, Operator op, int pos, boolean unary) {
            this.type = type;
            this.value = value;
            this.op = op;
            this.pos = pos;
            this.unary = unary;
        }
    }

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
    }
}