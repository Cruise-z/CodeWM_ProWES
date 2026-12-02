import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Stack;

public class Main {
    private static final List<String> HISTORY = new ArrayList<>();
    private static final MathContext MC = new MathContext(10, RoundingMode.HALF_UP);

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
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder number = new StringBuilder();
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            if (c == ' ') {
                continue;
            }
            if (Character.isDigit(c) || c == '.') {
                number.append(c);
            } else {
                if (number.length() > 0) {
                    try {
                        tokens.add(new Token(TokenType.NUMBER, new BigDecimal(number.toString()), null, i));
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("Malformed number at position " + i);
                    }
                    number.setLength(0);
                }
                switch (c) {
                    case '+':
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.PLUS, i));
                        break;
                    case '-':
                        if (isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), c)) {
                            number.append('-'); // Handle unary minus by appending to number
                        } else {
                            tokens.add(new Token(TokenType.OPERATOR, null, Operator.MINUS, i));
                        }
                        break;
                    case '*':
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.MULTIPLY, i));
                        break;
                    case '/':
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.DIVIDE, i));
                        break;
                    case '(':
                        tokens.add(new Token(TokenType.LPAREN, null, null, i));
                        break;
                    case ')':
                        tokens.add(new Token(TokenType.RPAREN, null, null, i));
                        break;
                    default:
                        throw new IllegalArgumentException("Invalid character '" + c + "' at position " + i);
                }
            }
        }
        if (number.length() > 0) {
            try {
                tokens.add(new Token(TokenType.NUMBER, new BigDecimal(number.toString()), null, number.length()));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Malformed number at end of string");
            }
        }
        return tokens;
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
                    while (!operators.isEmpty() && operators.peek().type == TokenType.OPERATOR &&
                           ((operators.peek().op.precedence > token.op.precedence) ||
                            (operators.peek().op.precedence == token.op.precedence && token.op.leftAssociative))) {
                        output.add(operators.pop());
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
                    if (operators.isEmpty() || operators.pop().type != TokenType.LPAREN) {
                        throw new IllegalArgumentException("Mismatched parentheses");
                    }
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type: " + token.type);
            }
        }
        while (!operators.isEmpty()) {
            Token op = operators.pop();
            if (op.type == TokenType.LPAREN || op.type == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses");
            }
            output.add(op);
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
                    throw new IllegalArgumentException("Insufficient operands for operator " + token.op.symbol);
                }
                BigDecimal b = stack.pop();
                BigDecimal a = stack.pop();
                switch (token.op) {
                    case PLUS:
                        stack.push(a.add(b, MC));
                        break;
                    case MINUS:
                        stack.push(a.subtract(b, MC));
                        break;
                    case MULTIPLY:
                        stack.push(a.multiply(b, MC));
                        break;
                    case DIVIDE:
                        if (b.compareTo(BigDecimal.ZERO) == 0) {
                            throw new IllegalArgumentException("Division by zero");
                        }
                        stack.push(divide(a, b));
                        break;
                    default:
                        throw new IllegalArgumentException("Unexpected operator: " + token.op.symbol);
                }
            }
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("Invalid RPN expression");
        }
        return stack.pop();
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return currentChar == '-' && (prev == null || prev.type != TokenType.NUMBER && prev.type != TokenType.RPAREN);
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        return a.divide(b, MC);
    }

    private static class Token {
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

        @Override
        public String toString() {
            if (type == TokenType.NUMBER) {
                return "NUMBER(" + value + ")";
            } else if (type == TokenType.OPERATOR) {
                return "OPERATOR(" + op.symbol + ")";
            } else {
                return type.name();
            }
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

        @Override
        public String toString() {
            return Character.toString(symbol);
        }
    }
}