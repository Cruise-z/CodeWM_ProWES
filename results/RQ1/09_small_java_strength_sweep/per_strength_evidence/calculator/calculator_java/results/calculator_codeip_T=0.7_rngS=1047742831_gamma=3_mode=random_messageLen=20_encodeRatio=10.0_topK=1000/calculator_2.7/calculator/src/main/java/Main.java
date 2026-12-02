import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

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
        // Deterministic demo: evaluate a fixed expression
        try {
            evaluate("2 + 3 * 4");
            evaluate("(2 + 3) * 4.5");
            evaluate("-5 + -10 / 2");
        } catch (IllegalArgumentException e) {
            // Handle potential errors in demo
            e.printStackTrace();
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder numberBuffer = new StringBuilder();
        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);

            if (Character.isDigit(ch) || ch == '.') {
                numberBuffer.append(ch);
            } else {
                if (numberBuffer.length() > 0) {
                    BigDecimal numValue = new BigDecimal(numberBuffer.toString());
                    tokens.add(new Token(TokenType.NUMBER, numValue));
                    numberBuffer.setLength(0);
                }
                switch (ch) {
                    case '+':
                    case '-':
                    case '*':
                    case '/':
                        Operator op = Operator.forSymbol(ch, isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), ch));
                        tokens.add(new Token(TokenType.OPERATOR, null, op, i));
                        break;
                    case '(':
                    case ')':
                        tokens.add(new Token(ch == '(' ? TokenType.LPAREN : TokenType.RPAREN, null, null, i));
                        break;
                    case ' ':
                    case '\t':
                    case '\n':
                    case '\r':
                        // Ignore whitespace
                        break;
                    default:
                        throw new IllegalArgumentException("Invalid character at position " + i + ": '" + ch + "'");
                }
            }
        }
        if (numberBuffer.length() > 0) {
            tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuffer.toString())));
        }
        return tokens;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        Deque<Token> stack = new ArrayDeque<>();
        List<Token> output = new ArrayList<>();

        for (Token token : tokens) {
            if (token.type == TokenType.NUMBER) {
                output.add(token);
            } else if (token.type == TokenType.OPERATOR) {
                while (!stack.isEmpty() && stack.peek().type == TokenType.OPERATOR) {
                    Operator topOp = stack.peek().op;
                    Operator currentOp = token.op;

                    if ((topOp.leftAssociative && topOp.precedence >= currentOp.precedence) ||
                        (!topOp.leftAssociative && topOp.precedence > currentOp.precedence)) {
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
                    output.add(stack.pop());
                }
                if (stack.isEmpty()) {
                    throw new IllegalArgumentException("Mismatched parentheses at position " + token.pos);
                }
                stack.pop();
            }
        }
        while (!stack.isEmpty()) {
            Token top = stack.pop();
            if (top.type == TokenType.LPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses at position " + top.pos);
            }
            output.add(top);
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
                        throw new UnsupportedOperationException("Operator not implemented");
                }
                stack.push(result);
            }
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("Invalid expression: too many values on the stack after evaluation");
        }
        return stack.pop();
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero error");
        }
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return (prev == null || prev.type == TokenType.OPERATOR || prev.type == TokenType.LPAREN) && currentChar == '-';
    }

    private static class Token {
        TokenType type;
        BigDecimal value;
        Operator op;
        int pos;

        Token(TokenType type, BigDecimal value) {
            this.type = type;
            this.value = value;
            this.op = null;
            this.pos = -1;
        }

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
        DIVIDE('/', 3, true);

        public final char symbol;
        public final int precedence;
        public final boolean leftAssociative;

        Operator(char symbol, int precedence, boolean leftAssociative) {
            this.symbol = symbol;
            this.precedence = precedence;
            this.leftAssociative = leftAssociative;
        }

        public static Operator forSymbol(char symbol, boolean unary) {
            for (Operator op : Operator.values()) {
                if (op.symbol == symbol && (!unary || op != MINUS)) {
                    return op;
                }
            }
            if (symbol == '-' && unary) {
                return MINUS;
            }
            throw new IllegalArgumentException("Invalid operator symbol '" + symbol + "'");
        }
    }
}