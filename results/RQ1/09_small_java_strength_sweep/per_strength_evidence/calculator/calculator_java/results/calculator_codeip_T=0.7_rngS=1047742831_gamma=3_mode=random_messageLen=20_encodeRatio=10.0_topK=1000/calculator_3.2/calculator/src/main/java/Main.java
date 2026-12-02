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
            evaluate("1/0");
        } catch (IllegalArgumentException ignored) {
            // Expected exception
        }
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
                        Token.Operator op = getOperator(c);
                        Token prevToken = tokens.isEmpty() ? null : tokens.get(tokens.size() - 1);
                        boolean unary = isUnaryMinus(prevToken, c);
                        tokens.add(new Token(unary ? TokenType.NUMBER : TokenType.OPERATOR, null, op, i));
                        break;
                    case '(':
                    case ')':
                        tokens.add(new Token(c == '(' ? TokenType.LPAREN : TokenType.RPAREN, null));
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

    private static boolean isUnaryMinus(Token prevToken, char currentChar) {
        return currentChar == '-' && (prevToken == null || prevToken.type == TokenType.LPAREN || prevToken.type == TokenType.OPERATOR);
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        Deque<Token> stack = new ArrayDeque<>();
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
                if (stack.isEmpty()) {
                    throw new IllegalArgumentException("Mismatched parentheses");
                }
                stack.pop();
            } else if (token.type == TokenType.OPERATOR) {
                while (!stack.isEmpty() && precedence(stack.peek().op) >= precedence(token.op)) {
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
        Deque<BigDecimal> stack = new ArrayDeque<>();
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
                        throw new IllegalArgumentException("Invalid operator '" + token.op + "'");
                }
                stack.push(result);
            }
        }
        return stack.pop();
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }

    private static Operator getOperator(char symbol) {
        switch (symbol) {
            case '+':
                return Operator.PLUS;
            case '-':
                return Operator.MINUS;
            case '*':
                return Operator.MULTIPLY;
            case '/':
                return Operator.DIVIDE;
            default:
                throw new IllegalArgumentException("Invalid operator '" + symbol + "'");
        }
    }

    private static int precedence(Operator op) {
        return op.precedence;
    }

    private static class Token {
        TokenType type;
        BigDecimal value;
        Operator op;
        int pos;

        Token(TokenType type, BigDecimal value) {
            this(type, value, null, -1);
        }

        Token(TokenType type, BigDecimal value, Operator op, int pos) {
            this.type = type;
            this.value = value;
            this.op = op;
            this.pos = pos;
        }

        Token(TokenType type, BigDecimal value, Operator op) {
            this(type, value, op, -1);
        }

        @Override
        public String toString() {
            if (type == TokenType.NUMBER) {
                return value.toString();
            }
            if (type == TokenType.OPERATOR && op != null) {
                return op.symbol + "";
            }
            if (type == TokenType.LPAREN) {
                return "(";
            }
            if (type == TokenType.RPAREN) {
                return ")";
            }
            return "";
        }

        enum TokenType {
            NUMBER, OPERATOR, LPAREN, RPAREN
        }

        enum Operator {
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
}