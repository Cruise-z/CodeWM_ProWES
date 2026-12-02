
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
            default:
                throw new IllegalArgumentException("Invalid operator symbol: '" + symbol + "'");
        }
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        Deque<Token> stack = new ArrayDeque<>();
        List<Token> output = new ArrayList<>();

        for (Token token : tokens) {
            if (token.type == TokenType.NUMBER) {
                output.add(token);
            } else if (token.type == TokenType.OPERATOR) {
                while (!stack.isEmpty() && topPrecedenceHigher(stack.peek(), token)) {
                    output.add(stack.pop());
                }
                stack.push(token);
            } else if (token.type == TokenType.LPAREN) {
                stack.push(token);
            } else if (token.type == TokenType.RPAREN) {
                while (!stack.isEmpty() && stack.peek().type != TokenType.LPAREN) {
                    output.add(stack.pop());
                }
                stack.pop();
                if (stack.isEmpty() || stack.peek().type != TokenType.LPAREN) {
                    throw new IllegalArgumentException("Mismatched parentheses");
                }
            }
        }

        while (!stack.isEmpty()) {
            Token top = stack.pop();
            if (top.type == TokenType.LPAREN || top.type == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses");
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
                BigDecimal a;
                try {
                    a = stack.pop();
                } catch (NoSuchElementException e) {
                    throw new IllegalArgumentException("Invalid expression: Missing operand before operator '" + token.op + "'");
                }

                BigDecimal result = performOperation(a, token.op, b);
                stack.push(result);
            }
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Invalid expression: Extra operands");
        }

        return stack.pop();
    }

    private static BigDecimal performOperation(BigDecimal a, Operator op, BigDecimal b) {
        switch (op) {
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

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }

    private static boolean topPrecedenceHigher(Token top, Token curr) {
        return (top.precedence() > curr.precedence() || 
               (top.precedence() == curr.precedence() && top.leftAssociative()));
    }

    // Nested classes for Tokens, TokenTypes, Operators

    private static class Token {
        public final TokenType type;
        public final BigDecimal value;    // Only used when type==NUMBER
        public final Operator op;         // Only used when type==OPERATOR
        public final Integer pos;         // Used for error message precision

        public Token(TokenType type, Integer positionOrPredefined) {
            if (type != TokenType.NUMBER) {
                this.value = null;
            } else {
                this.value = new BigDecimal(positionOrPredefined);
                this.op = null;
            }
            if (type != TokenType.OPERATOR) {
                this.op = null;
            } else {
                this.op = Operator.values()[positionOrPredefined];  // Assuming predefined int corresponds to enum index
                this.value = null;
            }
            if (type != TokenType.LPAREN && type != TokenType.RPAREN) {
                this.pos = positionOrPredefined;
            } else {
                this.value = null;
                this.op = null;
            }
            this.type = type;
            if(type == null) 
            {
               throw new IllegalArgumentException ("Unexpected Token Type"); 
            }
        }

        public Token(TokenType type, Operator operator) {
            if (type != TokenType.OPERATOR)
                throw new IllegalArgumentException ("Incorrect constructor for non-operator token");
            this.type  = type;  
            this.value = null;  
            this.op    = operator;  
            this.pos   = null;  
        }

        public Token(TokenType type, BigDecimal bigDecimal) {
            if (type != TokenType.NUMBER) 
               throw new IllegalArgumentException ("Incorrect constructor for non-number token");
            this.type  = type;  
            this.value = bigDecimal;  
            this.op    = null;  
            this.pos   = null;  
        }

        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder("Token{type=");
            sb.append(type);
            if (type == TokenType.NUMBER) sb.append(", value=").append(value);
            if (type == TokenType.OPERATOR) sb.append(", operator=").append(op);
            if (pos != null) sb.append(", position=").append(pos);
            sb.append('}');
            return sb.toString();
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

        public final char symbol;
        public final int precedence;
        public final boolean leftAssociative;

        Operator(char symbol, int precedence, boolean leftAssociative) {
            this.symbol = symbol;
            this.precedence = precedence;
            this.leftAssociative = leftAssociative;
        }

        public int precedence() {
            return precedence;
        }

        public boolean leftAssociative() {
            return leftAssociative;
        }
    }
}