
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

class Main {
    private static final List<String> HISTORY = new ArrayList<>();

    public static BigDecimal evaluate(String expr) throws IllegalArgumentException {
        try {
            List<Token> tokens = tokenize(expr);
            List<Token> rpn = toRPN(tokens);
            BigDecimal result = evalRPN(rpn);
            HISTORY.add(expr + " = " + result.toPlainString());
            return result;
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid expression: " + expr, e);
        }
    }

    public static List<String> getHistory() {
        return new ArrayList<>(HISTORY);
    }

    public static void clearHistory() {
        HISTORY.clear();
    }

    public static void main(String[] args) {
        // Deterministic demo without I/O
        evaluate("2+3*4");
        evaluate("(2+3)*4.5");
        evaluate("-3.5+4");
        try {
            evaluate("10/0");
        } catch (IllegalArgumentException e) {
            // Expected division by zero error
        }
        // Check history
        getHistory().forEach(System.out::println); // This line is just for the demonstration, not required
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder number = new StringBuilder();
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            if (Character.isDigit(c) || c == '.') {
                number.append(c);
            } else {
                if (number.length() > 0) {
                    tokens.add(new Token(TokenType.NUMBER, new BigDecimal(number.toString())));
                    number.setLength(0);
                }
                switch (c) {
                    case '+':
                    case '-':
                    case '*':
                    case '/':
                    case '(':
                    case ')':
                        tokens.add(new Token(getTokenTypeForChar(c), null));
                        break;
                    case ' ':
                        // Ignore spaces
                        break;
                    default:
                        throw new IllegalArgumentException("Invalid character '" + c + "' at position " + i);
                }
            }
        }
        if (number.length() > 0) {
            tokens.add(new Token(TokenType.NUMBER, new BigDecimal(number.toString())));
        }
        return tokens;
    }

    private static TokenType getTokenTypeForChar(char c) {
        switch (c) {
            case '+':
                return TokenType.OPERATOR;
            case '-':
                return TokenType.OPERATOR;
            case '*':
                return TokenType.OPERATOR;
            case '/':
                return TokenType.OPERATOR;
            case '(':
                return TokenType.LPAREN;
            case ')':
                return TokenType.RPAREN;
            default:
                return null; // Should never reach here due to earlier checks
        }
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        Stack<Token> stack = new Stack<>();
        List<Token> output = new ArrayList<>();

        for (Token token : tokens) {
            if (token.type == TokenType.NUMBER) {
                output.add(token);
            } else if (token.type == TokenType.LPAREN) {
                stack.push(token);
            } else if (token.type == TokenType.RPAREN) {
                while (!stack.isEmpty() && stack.peek().type != TokenType.LPAREN) {
                    output.add(stack.pop());
                }
                stack.pop(); // Remove LPAREN
            } else if (token.type == TokenType.OPERATOR) {
                while (!stack.isEmpty() &&
                       (stack.peek().type == TokenType.OPERATOR &&
                        (stack.peek().op.precedence >= token.op.precedence ||
                        (!stack.peek().op.leftAssociative && stack.peek().op.precedence <= token.op.precedence)))) {
                    output.add(stack.pop());
                }
                stack.push(token);
            }
        }

        while (!stack.isEmpty()) {
            Token t = stack.pop();
            if (t.type == TokenType.LPAREN || t.type == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses");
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
                BigDecimal a;
                try {
                    a = stack.pop();
                } catch (EmptyStackException e) {
                    throw new IllegalArgumentException("Invalid expression: too few operands");
                }
                BigDecimal result = switch (token.op) {
                    case PLUS -> a.add(b);
                    case MINUS -> a.subtract(b);
                    case MULTIPLY -> a.multiply(b);
                    case DIVIDE -> divide(a, b);
                };
                stack.push(result);
            }
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("Invalid expression: too many operands");
        }
        return stack.pop();
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return (prev == null || prev.type == TokenType.LPAREN || prev.type == TokenType.OPERATOR)
               && currentChar == '-';
    }

    private static class Token {
        TokenType type;
        BigDecimal value;
        Operator op;
        int pos;

        Token(TokenType type, BigDecimal value) {
            this.type = type;
            if (type == TokenType.NUMBER) {
                this.value = value;
            }
        }

        Token(TokenType type, Operator op, int pos) {
            this.type = type;
            if (type == TokenType.OPERATOR) {
                this.op = op;
            }
            this.pos = pos;
        }

        Token(TokenType type) {
            this.type = type;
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

        public char symbol;
        public int precedence;
        public boolean leftAssociative;

        Operator(char symbol, int precedence, boolean leftAssociative) {
            this.symbol = symbol;
            this.precedence = precedence;
            this.leftAssociative = leftAssociative;
        }
    }
}