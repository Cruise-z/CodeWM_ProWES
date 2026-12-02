
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

class Main {
    private static final List<String> HISTORY = new ArrayList<>();

    // Public API methods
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

    // Runtime entry point
    public static void main(String[] args) {
        try {
            evaluate("2+3*4");
            evaluate("(2+3)*4.5");
            evaluate("-5+3");
        } catch (IllegalArgumentException e) {
            // Handle exceptions if any during demonstration
            e.printStackTrace();
        }
    }

    // Helper methods

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder number = new StringBuilder();
        input = input.replaceAll("\\s+", "");  // Remove whitespace
        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);

            if (Character.isDigit(ch) || ch == '.') {
                number.append(ch);
                continue;
            }

            if (number.length() > 0) {
                try {
                    BigDecimal numValue = new BigDecimal(number.toString());
                    tokens.add(new Token(TokenType.NUMBER, numValue));
                    number.setLength(0);
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Invalid number format: " + number, e);
                }
            }

            if (ch == '+' || ch == '-' || ch == '*' || ch == '/') {
                tokens.add(new Token(getOperator(ch), i));
            } else if (ch == '(') {
                tokens.add(new Token(TokenType.LPAREN, null));
            } else if (ch == ')') {
                tokens.add(new Token(TokenType.RPAREN, null));
            } else {
                throw new IllegalArgumentException("Invalid character at position " + i + ": '" + ch + "'");
            }
        }

        if (number.length() > 0) {
            tokens.add(new Token(TokenType.NUMBER, new BigDecimal(number.toString())));
        }

        return tokens;
    }

    private static Operator getOperator(char symbol) {
        switch (symbol) {
            case '+': return Operator.PLUS;
            case '-': return Operator.MINUS;
            case '*': return Operator.MULTIPLY;
            case '/': return Operator.DIVIDE;
            default: throw new IllegalArgumentException("Invalid operator: '" + symbol + "'");
        }
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        Stack<Token> stack = new Stack<>();
        List<Token> output = new ArrayList<>();

        for (Token token : tokens) {
            if (token.type == TokenType.NUMBER) {
                output.add(token);
            } else if (isUnaryMinus(output.isEmpty() ? null : output.get(output.size() - 1), token.op)) {
                stack.push(new Token(getOperator('-'), Operator.MINUS.precedence + 1, token.pos));  // Increase precedence for unary minus
            } else if (token.type == TokenType.OPERATOR) {
                while (!stack.isEmpty() && stack.peek().type != TokenType.LPAREN &&
                       ((stack.peek().op.leftAssociative && stack.peek().op.precedence >= token.op.precedence) ||
                        (!stack.peek().op.leftAssociative && stack.peek().op.precedence > token.op.precedence))) {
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
                    throw new IllegalArgumentException("Mismatched parentheses at position " + token.pos);
                }
                stack.pop();
            }
        }

        while (!stack.isEmpty()) {
            Token t = stack.pop();
            if (t.type == TokenType.LPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses at position " + t.pos);
            }
            output.add(t);
        }

        return output;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Stack<BigDecimal> stack = new Stack<>();
        for (Token token : rpn) {
            if (token.type == TokenType.NUMBER) {
                stack.push(token.value);
            } else if (token.type == TokenType.OPERATOR) {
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
                        throw new UnsupportedOperationException("Invalid operator: '" + token.op + "'");
                }

                stack.push(result);
            }
        }

        return stack.pop();
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.equals(BigDecimal.ZERO)) {
            throw new IllegalArgumentException("Division by zero error");
        }
        return a.divide(b, 10, RoundingMode.HALF_UP).stripTrailingZeros(); // Use toPlainString() when displaying
    }

    private static boolean isUnaryMinus(Token prevToken, Operator currentOp) {
        return (prevToken == null || prevToken.type == TokenType.LPAREN)
               && currentOp == Operator.MINUS;
    }

    // Nested classes
    private static class Token {
        TokenType type;
        BigDecimal value;  // Only set for numbers
        Operator op;     // Only set for operators and unary minuses
        Integer pos;     // Used for error messages and debugging

        Token(TokenType type, Operator op, int pos) {
            this.type = type;
            this.value = null;
            this.op = op;
            this.pos = pos;
        }

        Token(TokenType type, Operator op) {
            this(type, op, null);
        }

        Token(TokenType type, BigDecimal value) {
            this.type = type;
            this.value = value;
            this.op = null;
            this.pos = null;
        }

        Token(TokenType type, Integer pos) {
            this.type = type;
            this.value = null;
            this.op = null;
            this.pos = pos;
        }
    }

    private enum TokenType {
        NUMBER,
        OPERATOR,
        LPAREN,
        RPAREN
    }

    private enum Operator {
        PLUS('+', 2, true),
        MINUS('-', 2, true),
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