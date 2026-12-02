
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
        // Deterministic demo evaluations
        try {
            evaluate("2+3*4");
            evaluate("(2+3)*4.5");
            evaluate("-5+3");
        } catch (IllegalArgumentException e) {
            // Handle exceptions if any during the demo
            e.printStackTrace();
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder numberBuilder = new StringBuilder();
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            if (Character.isDigit(c) || c == '.') {
                numberBuilder.append(c);
            } else {
                if (numberBuilder.length() > 0) {
                    try {
                        BigDecimal number = new BigDecimal(numberBuilder.toString());
                        tokens.add(new Token(TokenType.NUMBER, number, null, i));
                        numberBuilder.setLength(0);
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("Malformed number at position " + i);
                    }
                }
                switch (c) {
                    case '+':
                    case '-':
                    case '*':
                    case '/':
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.forSymbol(c), i));
                        break;
                    case '(':
                    case ')':
                        tokens.add(new Token(TokenType.fromChar(c), null, null, i));
                        break;
                    case ' ':
                        // Ignore spaces
                        break;
                    default:
                        throw new IllegalArgumentException("Invalid character '" + c + "' at position " + i);
                }
            }
        }
        if (numberBuilder.length() > 0) {
            try {
                BigDecimal number = new BigDecimal(numberBuilder.toString());
                tokens.add(new Token(TokenType.NUMBER, number, null, i));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Malformed number at position " + input.length());
            }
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
                while (!stack.isEmpty() && stack.peek().type == TokenType.OPERATOR &&
                       ((token.op.leftAssociative && token.op.precedence <= stack.peek().op.precedence) ||
                        (!token.op.leftAssociative && token.op.precedence < stack.peek().op.precedence))) {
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
            if (t.type == TokenType.LPAREN || t.type == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses at position " + t.pos);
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
                BigDecimal a;
                if (!isUnaryMinus(rpn.get(rpn.indexOf(token) - 1), token.op.symbol)) {
                    a = stack.pop();
                } else {
                    a = BigDecimal.ZERO;
                }
                stack.push(token.op.apply(a, b));
            }
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("Invalid expression: stack size should be 1 but is " + stack.size());
        }
        return stack.pop();
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return (currentChar == '-' && prev == null) ||
               (currentChar == '-' && prev.type == TokenType.LPAREN) ||
               (currentChar == '-' && prev.type == TokenType.OPERATOR);
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }

    private static class Token {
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

    private enum TokenType {
        NUMBER,
        OPERATOR,
        LPAREN,
        RPAREN;

        static TokenType fromChar(char c) {
            if (c == '(') return LPAREN;
            if (c == ')') return RPAREN;
            throw new IllegalArgumentException("Invalid token character " + c);
        }
    }

    private enum Operator {
        PLUS('+', 1, true),
        MINUS('-', 1, true),
        MULTIPLY('*', 2, true),
        DIVIDE('/', 2, true);

        char symbol;
        int precedence;
        boolean leftAssociative;

        Operator(char symbol, int precedence, boolean leftAssociative) {
            this.symbol = symbol;
            this.precedence = precedence;
            this.leftAssociative = leftAssociative;
        }

        static Operator forSymbol(char symbol) {
            for (Operator op : values()) {
                if (op.symbol == symbol) {
                    return op;
                }
            }
            throw new IllegalArgumentException("Invalid operator symbol " + symbol);
        }

        BigDecimal apply(BigDecimal a, BigDecimal b) {
            switch (this) {
                case PLUS:
                    return a.add(b);
                case MINUS:
                    return a.subtract(b);
                case MULTIPLY:
                    return a.multiply(b);
                case DIVIDE:
                    return divide(a, b);
                default:
                    throw new UnsupportedOperationException("Operator not implemented");
            }
        }
    }
}