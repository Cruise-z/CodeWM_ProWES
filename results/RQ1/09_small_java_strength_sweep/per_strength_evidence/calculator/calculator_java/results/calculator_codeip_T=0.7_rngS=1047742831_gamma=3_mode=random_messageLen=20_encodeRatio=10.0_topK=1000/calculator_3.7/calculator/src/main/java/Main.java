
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
            // Handle exceptions if needed
            e.printStackTrace();
        }
    }

    // Helper methods for tokenization
    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder numberBuilder = new StringBuilder();
        Operator currentOp = null;
        Token previousToken = null;
        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);

            if (Character.isDigit(ch) || ch == '.') {
                numberBuilder.append(ch);
                continue;
            }

            if (numberBuilder.length() > 0) {
                tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuilder.toString())));
                numberBuilder.setLength(0);
                previousToken = tokens.get(tokens.size() - 1);
            }

            if (ch == '+' || ch == '-' || ch == '*' || ch == '/') {
                currentOp = Operator.forSymbol(ch);
                tokens.add(new Token(currentOp, currentOp, i));
            } else if (ch == '(') {
                tokens.add(new Token(TokenType.LPAREN, null));
            } else if (ch == ')') {
                tokens.add(new Token(TokenType.RPAREN, null));
            } else {
                throw new IllegalArgumentException("Invalid character at position " + i + ": '" + ch + "'");
            }
        }

        if (numberBuilder.length() > 0) {
            tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuilder.toString())));
            previousToken = tokens.get(tokens.size() - 1);
        }

        // Handle unary minus
        for (int i = 0; i < tokens.size(); i++) {
            Token token = tokens.get(i);
            if (isUnaryMinus(previousToken, token.type == TokenType.NUMBER ? '-' : token.op.symbol)) {
                BigDecimal negatedValue = tokens.get(i + 1).value.negate();
                tokens.get(i + 1).value = negatedValue;
                tokens.remove(i);
                i--;
            }
            previousToken = token;
        }

        return tokens;
    }

    // Helper method for checking unary minus
    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return (prev == null || prev.type == TokenType.LPAREN || prev.type == TokenType.OPERATOR)
               && currentChar == '-';
    }

    // Helper method for converting tokens to Reverse Polish Notation (RPN)
    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        Deque<Token> stack = new ArrayDeque<>();
        List<Token> output = new ArrayList<>();

        for (Token token : tokens) {
            if (token.type == TokenType.NUMBER) {
                output.add(token);
            } else if (token.type == TokenType.OP) {
                while (!stack.isEmpty() && stack.peek().type == TokenType.OP) {
                    Token top = stack.peek();
                    if (((!top.op.leftAssociative && top.op.precedence >= token.op.precedence) ||
                         (top.op.leftAssociative && top.op.precedence > token.op.precedence))) {
                        stack.pop();
                        output.add(top);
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
                    throw new IllegalArgumentException("Mismatched parentheses in expression.");
                }
                stack.pop();
            }
        }

        while (!stack.isEmpty()) {
            Token top = stack.pop();
            if (top.type == TokenType.LPAREN || top.type == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses in expression.");
            }
            output.add(top);
        }

        return output;
    }

    // Helper method for evaluating RPN expressions
    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Deque<BigDecimal> stack = new ArrayDeque<>();

        for (Token token : rpn) {
            if (token.type == TokenType.NUMBER) {
                stack.push(token.value);
            } else if (token.type == TokenType.OP) {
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
                        throw new UnsupportedOperationException("Unsupported operator.");
                }

                stack.push(result);
            }
        }

        return stack.pop();
    }

    // Helper method for dividing two BigDecimal numbers
    private static BigDecimal divide(BigDecimal a, BigDecimal b) throws IllegalArgumentException {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero.");
        }
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }

    // Enum definitions
    enum TokenType {
        NUMBER,
        OPERATOR,
        LPAREN,
        RPAREN
    }

    enum Operator {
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

        public static Operator forSymbol(char symbol) {
            for (Operator op : values()) {
                if (op.symbol == symbol) {
                    return op;
                }
            }
            throw new IllegalArgumentException("Invalid operator.");
        }
    }

    // Token class definition
    static class Token {
        public final TokenType type;
        public BigDecimal value; // Nullable for non-NUMBER types
        public Operator op;
        public int pos; // Used for debugging, not critical for evaluation

        public Token(TokenType type, BigDecimal value) {
            if (type != TokenType.NUMBER) {
                throw new IllegalArgumentException("Value can only be provided for NUMBERS.");
            }
            this.type = type;
            this.value = value;
            this.op = null;
            this.pos = -1; // Unspecified position
        }

        public Token(Operator op, Operator operator, int pos) {
            if (type != TokenType.OP) {
                throw new IllegalArgumentException("Operator can only be provided for OPERATORS.");
            }
            this.type = TokenType.OP;
            this.value = null;
            this.op = operator;
            this.pos = pos;
        }

        public Token(TokenType type, null ignoredValue) {
            if (type == TokenType.NUMBER) {
                throw new IllegalArgumentException("Value is required for NUMBERS.");
            }
            if (type != TokenType.LPAREN && type != TokenType.RPAREN) {
                throw new IllegalArgumentException("Invalid type for token creation with ignored value.");
            }
            this.type = type;
            this.value = null;
            this.op = null;
            this.pos = -1; // Unspecified position
        }
    }
}