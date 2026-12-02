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
            evaluate("10/3");
            evaluate("5-(-3)");
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        int pos = 0;
        while (pos < input.length()) {
            char currentChar = input.charAt(pos);
            if (Character.isWhitespace(currentChar)) {
                pos++;
                continue;
            }
            if (Character.isDigit(currentChar) || currentChar == '.') {
                int startPos = pos;
                while (pos < input.length() && (Character.isDigit(input.charAt(pos)) || input.charAt(pos) == '.')) {
                    pos++;
                }
                String numberStr = input.substring(startPos, pos);
                try {
                    BigDecimal number = new BigDecimal(numberStr);
                    tokens.add(new Token(TokenType.NUMBER, number, null, startPos));
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Malformed number at position " + startPos + ": " + numberStr);
                }
            } else if (currentChar == '+' || currentChar == '-' || currentChar == '*' || currentChar == '/') {
                Operator operator = Operator.fromSymbol(currentChar);
                Token previousToken = tokens.isEmpty() ? null : tokens.get(tokens.size() - 1);
                boolean unary = isUnaryMinus(previousToken, currentChar);
                if (unary) {
                    operator = Operator.NEGATE;
                }
                tokens.add(new Token(TokenType.OPERATOR, null, operator, pos));
                pos++;
            } else if (currentChar == '(' || currentChar == ')') {
                TokenType type = (currentChar == '(') ? TokenType.LPAREN : TokenType.RPAREN;
                tokens.add(new Token(type, null, null, pos));
                pos++;
            } else {
                throw new IllegalArgumentException("Unexpected character at position " + pos + ": " + currentChar);
            }
        }
        return tokens;
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        if (prev == null || prev.type == TokenType.OPERATOR || prev.type == TokenType.LPAREN) {
            return currentChar == '-';
        }
        return false;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> output = new ArrayList<>();
        Stack<Token> stack = new Stack<>();
        for (Token token : tokens) {
            switch (token.type) {
                case NUMBER:
                    output.add(token);
                    break;
                case OPERATOR:
                    while (!stack.isEmpty() && stack.peek().type == TokenType.OPERATOR) {
                        Token top = stack.peek();
                        if ((top.op.precedence > token.op.precedence) ||
                            (top.op.precedence == token.op.precedence && token.op.leftAssociative)) {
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
                    while (!stack.isEmpty() && stack.peek().type != TokenType.LPAREN) {
                        if (stack.peek().type == TokenType.OPERATOR) {
                            output.add(stack.pop());
                        } else {
                            throw new IllegalArgumentException("Mismatched parentheses");
                        }
                    }
                    if (stack.isEmpty() || stack.pop().type != TokenType.LPAREN) {
                        throw new IllegalArgumentException("Mismatched parentheses");
                    }
                    break;
            }
        }
        while (!stack.isEmpty()) {
            Token token = stack.pop();
            if (token.type == TokenType.OPERATOR) {
                output.add(token);
            } else {
                throw new IllegalArgumentException("Mismatched parentheses");
            }
        }
        return output;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Stack<BigDecimal> stack = new Stack<>();
        for (Token token : rpn) {
            if (token.type == TokenType.NUMBER) {
                stack.push(token.value);
            } else if (token.type == TokenType.OPERATOR) {
                if (stack.size() < (token.op == Operator.NEGATE ? 1 : 2)) {
                    throw new IllegalArgumentException("Insufficient operands for operator");
                }
                BigDecimal right = stack.pop();
                BigDecimal left = (token.op == Operator.NEGATE) ? null : stack.pop();
                BigDecimal result = applyOperator(token.op, left, right);
                stack.push(result);
            }
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("Unexpected end of expression");
        }
        return stack.pop();
    }

    private static BigDecimal applyOperator(Operator op, BigDecimal left, BigDecimal right) {
        switch (op) {
            case PLUS:
                return left.add(right);
            case MINUS:
                return left.subtract(right);
            case MULTIPLY:
                return left.multiply(right);
            case DIVIDE:
                if (right.compareTo(BigDecimal.ZERO) == 0) {
                    throw new IllegalArgumentException("Division by zero");
                }
                return left.divide(right, 10, RoundingMode.HALF_UP);
            case NEGATE:
                return right.negate();
            default:
                throw new IllegalArgumentException("Unknown operator");
        }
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
    }

    private enum TokenType {
        NUMBER, OPERATOR, LPAREN, RPAREN
    }

    private enum Operator {
        PLUS('+', 2, true),
        MINUS('-', 2, true),
        MULTIPLY('*', 3, true),
        DIVIDE('/', 3, true),
        NEGATE('-', 4, false);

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
            throw new IllegalArgumentException("Unknown operator symbol: " + symbol);
        }
    }
}