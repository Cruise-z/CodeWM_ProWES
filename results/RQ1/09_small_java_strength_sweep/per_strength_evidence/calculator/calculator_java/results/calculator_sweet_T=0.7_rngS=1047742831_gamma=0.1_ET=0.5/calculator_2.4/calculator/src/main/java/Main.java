import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Stack;

class Main {
    private static final List<String> HISTORY = new ArrayList<>();
    private static final int DIVISION_SCALE = 10;
    private static final RoundingMode DIVISION_ROUNDING_MODE = RoundingMode.HALF_UP;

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
        // Deterministic demo without I/O
        evaluate("2+3*4");
        evaluate("(2+3)*4.5");
        evaluate("10/3");
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder numberBuffer = new StringBuilder();
        int position = 0;

        while (position < input.length()) {
            char currentChar = input.charAt(position);

            if (Character.isWhitespace(currentChar)) {
                position++;
                continue;
            }

            if (Character.isDigit(currentChar) || currentChar == '.') {
                numberBuffer.append(currentChar);
            } else {
                if (numberBuffer.length() > 0) {
                    try {
                        tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuffer.toString()), null, position - numberBuffer.length()));
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("Malformed number at position " + (position - numberBuffer.length()));
                    }
                    numberBuffer.setLength(0);
                }

                switch (currentChar) {
                    case '+':
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.PLUS, position));
                        break;
                    case '-':
                        boolean unary = isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), currentChar);
                        tokens.add(new Token(TokenType.OPERATOR, null, unary ? Operator.MINUS_UNARY : Operator.MINUS, position));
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
                    default:
                        throw new IllegalArgumentException("Invalid character '" + currentChar + "' at position " + position);
                }
            }
            position++;
        }

        if (numberBuffer.length() > 0) {
            try {
                tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuffer.toString()), null, position - numberBuffer.length()));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Malformed number at position " + (position - numberBuffer.length()));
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
                    while (!operators.isEmpty()) {
                        Token top = operators.peek();
                        if (top.type != TokenType.OPERATOR) {
                            break;
                        }
                        if (top.op.precedence <= token.op.precedence && top.op.leftAssociative) {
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
                    while (!operators.isEmpty()) {
                        Token top = operators.pop();
                        if (top.type == TokenType.LPAREN) {
                            break;
                        } else if (top.type != TokenType.OPERATOR) {
                            throw new IllegalArgumentException("Mismatched parentheses");
                        } else {
                            output.add(top);
                        }
                    }
                    if (operators.isEmpty() || operators.pop().type != TokenType.LPAREN) {
                        throw new IllegalArgumentException("Mismatched parentheses");
                    }
                    break;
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
            switch (token.type) {
                case NUMBER:
                    stack.push(token.value);
                    break;
                case OPERATOR:
                    if (stack.size() < (token.op == Operator.MINUS_UNARY ? 1 : 2)) {
                        throw new IllegalArgumentException("Unexpected token at position " + token.pos);
                    }
                    BigDecimal b = stack.pop();
                    BigDecimal a = token.op == Operator.MINUS_UNARY ? BigDecimal.ZERO : stack.pop();
                    switch (token.op) {
                        case PLUS:
                            stack.push(a.add(b));
                            break;
                        case MINUS:
                        case MINUS_UNARY:
                            stack.push(a.subtract(b));
                            break;
                        case MULTIPLY:
                            stack.push(a.multiply(b));
                            break;
                        case DIVIDE:
                            if (b.compareTo(BigDecimal.ZERO) == 0) {
                                throw new IllegalArgumentException("Division by zero at position " + token.pos);
                            }
                            stack.push(divide(a, b));
                            break;
                    }
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token at position " + token.pos);
            }
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Unexpected token sequence");
        }

        return stack.pop();
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return (prev == null || prev.type != TokenType.NUMBER && prev.type != TokenType.RPAREN) && currentChar == '-';
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        return a.divide(b, DIVISION_SCALE, DIVISION_ROUNDING_MODE);
    }

    static class Token {
        TokenType type;
        BigDecimal value;
        Operator op;
        int pos;

        Token(TokenType type, BigDecimal value, Operator op, int pos) {
            this.type = type;
            this.value = value;
            this.op = op;
            this.pos = pos;
        }
    }

    enum TokenType {
        NUMBER, OPERATOR, LPAREN, RPAREN
    }

    enum Operator {
        PLUS('+', 2, true),
        MINUS('-', 2, true),
        MINUS_UNARY('-', 3, false), // Special case for unary minus
        MULTIPLY('*', 3, true),
        DIVIDE('/', 3, true);

        char symbol;
        int precedence;
        boolean leftAssociative;

        Operator(char symbol, int precedence, boolean leftAssociative) {
            this.symbol = symbol;
            this.precedence = precedence;
            this.leftAssociative = leftAssociative;
        }
    }
}