import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

class Main {
    private static final List<String> HISTORY = new ArrayList<>();
    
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

        static Operator fromSymbol(char symbol) {
            for (Operator op : values()) {
                if (op.symbol == symbol) {
                    return op;
                }
            }
            throw new IllegalArgumentException("Invalid operator symbol");
        }
    }

    record Token(TokenType type, BigDecimal value, Operator op, int pos) {
        public Token(TokenType type, Operator op, int pos) {
            this(type, null, op, pos);
        }
    }

    public static BigDecimal evaluate(String expr) throws IllegalArgumentException {
        if (expr == null || expr.isEmpty()) {
            throw new IllegalArgumentException("Empty expression");
        }
        try {
            List<Token> tokens = tokenize(expr);
            List<Token> rpn = toRPN(tokens);
            BigDecimal result = evalRPN(rpn);
            HISTORY.add(expr + " = " + result.toPlainString());
            return result;
        } catch (ArithmeticException e) {
            throw new IllegalArgumentException("Arithmetic error: " + e.getMessage());
        }
    }

    public static List<String> getHistory() {
        return new ArrayList<>(HISTORY);
    }

    public static void clearHistory() {
        HISTORY.clear();
    }

    public static void main(String[] args) {
        evaluate("2+3*4");
        evaluate("(2+3)*4.5");
        try {
            evaluate("1/0");
        } catch (IllegalArgumentException ignored) {}
        System.out.println(getHistory()); // For demonstration purposes only; not part of API contract
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        Stack<Integer> positions = new Stack<>();
        for (int i = 0; i < input.length(); ++i) {
            char ch = input.charAt(i);
            if (ch == ' ') {
                continue;
            } else if (Character.isDigit(ch) || ch == '.') {
                StringBuilder sb = new StringBuilder();
                positions.push(i);
                for (; i < input.length() && (Character.isDigit(input.charAt(i)) || input.charAt(i) == '.'); ++i) {
                    sb.append(input.charAt(i));
                }
                i--;
                try {
                    BigDecimal number = new BigDecimal(sb.toString());
                    tokens.add(new Token(TokenType.NUMBER, number, null, positions.pop()));
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Malformed number at " + positions.pop() + ": " + sb.toString());
                }
            } else if (isOperator(ch)) {
                Operator op = Operator.fromSymbol(ch);
                boolean unary = (tokens.isEmpty() || (tokens.get(tokens.size() - 1).op != null && isRightAssociative(tokens.get(tokens.size() - 1).op))
                        && isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), ch));
                if (unary) {
                    throw new IllegalArgumentException("Unary operators not supported yet"); // Placeholder for future unary handling
                }
                positions.push(i);
                tokens.add(new Token(TokenType.OPERATOR, null, op, positions.pop()));
            } else if (ch == '(') {
                positions.push(i);
                tokens.add(new Token(TokenType.LPAREN, null, null, positions.pop()));
            } else if (ch == ')') {
                positions.push(i);
                tokens.add(new Token(TokenType.RPAREN, null, null, positions.pop()));
            } else {
                throw new IllegalArgumentException("Invalid character at " + i + ": " + ch);
            }
        }
        return tokens;
    }

    private static boolean isOperator(char ch) {
        return ch == '+' || ch == '-' || ch == '*' || ch == '/';
    }

    private static boolean isRightAssociative(Operator op) {
        return !op.leftAssociative;
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return (prev == null || prev.type == TokenType.OPERATOR || prev.type == TokenType.LPAREN)
                && currentChar == '-';
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        Stack<Token> stack = new Stack<>();
        List<Token> output = new ArrayList<>();

        for (Token t : tokens) {
            if (t.type == TokenType.NUMBER) {
                output.add(t);
            } else if (t.type == TokenType.OPERATOR) {
                while (!stack.isEmpty() && isOperator(stack.peek())
                       && ((t.op.precedence < stack.peek().op.precedence)
                       || (t.op.precedence == stack.peek().op.precedence && isRightAssociative(stack.peek())))) {
                    output.add(stack.pop());
                }
                stack.push(t);
            } else if (t.type == TokenType.LPAREN) {
                stack.push(t);
            } else if (t.type == TokenType.RPAREN) {
                boolean matchFound = false;
                while (!stack.isEmpty() && stack.peek().type != TokenType.LPAREN) {
                    output.add(stack.pop());
                    matchFound = true;
                }
                if (!matchFound || stack.isEmpty()) {
                    throw new IllegalArgumentException("Mismatched parentheses");
                }
                stack.pop(); // Pop matching LPAREN
            } else {
                throw new IllegalArgumentException("Unexpected token type: " + t);
            }
        }

        while (!stack.isEmpty()) {
            Token top = stack.pop();
            if (top.type == TokenType.LPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses");
            } else {
                output.add(top);
            }
        }

        return output;
    }

    private static BigDecimal evalRPN(List<Token> rpn) {
        Stack<BigDecimal> stack = new Stack<>();
        for (Token t : rpn) {
            if (t.type == TokenType.NUMBER) {
                stack.push(t.value);
            } else if (t.type == TokenType.OPERATOR) {
                BigDecimal b = stack.pop();
                BigDecimal a = stack.pop();
                switch (t.op) {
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
                }
            } else {
                throw new IllegalArgumentException("Unexpected token type in RPN: " + t);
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
}