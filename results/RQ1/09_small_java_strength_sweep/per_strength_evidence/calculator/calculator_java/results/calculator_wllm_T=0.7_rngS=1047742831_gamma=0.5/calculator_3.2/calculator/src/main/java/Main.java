
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;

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
        return Collections.unmodifiableList(HISTORY);
    }

    public static void clearHistory() {
        HISTORY.clear();
    }

    public static void main(String[] args) {
        // Deterministic demo evaluating fixed expressions
        evaluate("2+3*4");
        evaluate("(2+3)*4.5");
        evaluate("5-3/2");
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder numBuilder = new StringBuilder();
        input = input.replaceAll("\\s+", "");

        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);

            if (Character.isDigit(c) || c == '.') {
                numBuilder.append(c);
                continue;
            }

            if (numBuilder.length() > 0) {
                try {
                    tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numBuilder.toString()), null, i));
                    numBuilder.setLength(0);
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Invalid number at position " + (i - numBuilder.length()) + ": " + e.getMessage());
                }
            }

            switch (c) {
                case '+':
                    tokens.add(new Token(TokenType.OPERATOR, null, Operator.PLUS, i));
                    break;
                case '-':
                    if (isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), c, i, input)) {
                        numBuilder.append(c); // Unary minus becomes part of the number
                    } else {
                        tokens.add(new Token(TokenType.OPERATOR, null, Operator.MINUS, i));
                    }
                    break;
                case '*':
                    tokens.add(new Token(TokenType.OPERATOR, null, Operator.MULTIPLY, i));
                    break;
                case '/':
                    tokens.add(new Token(TokenType.OPERATOR, null, Operator.DIVIDE, i));
                    break;
                case '(':
                    tokens.add(new Token(TokenType.LPAREN, null, null, i));
                    break;
                case ')':
                    tokens.add(new Token(TokenType.RPAREN, null, null, i));
                    break;
                default:
                    throw new IllegalArgumentException("Invalid character at position " + i + ": " + c);
            }
        }

        if (numBuilder.length() > 0) {
            try {
                tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numBuilder.toString()), null, input.length() - numBuilder.length()));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Invalid number at position " + (input.length() - numBuilder.length()) + ": " + e.getMessage());
            }
        }

        return tokens;
    }

    private static boolean isUnaryMinus(Token prev, char currentChar, int pos, String input) {
        // Unary minus occurs if '-' is the first char, or if it's preceded by an operator or '('
        return prev == null || 
               prev.type != TokenType.NUMBER && prev.type != TokenType.RPAREN ||
               currentChar == '-' && (pos + 1 < input.length() && Character.isDigit(input.charAt(pos + 1)));
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> rpn = new ArrayList<>();
        Stack<Token> operators = new Stack<>();

        for (Token token : tokens) {
            switch (token.type) {
                case NUMBER:
                    rpn.add(token);
                    break;
                case OPERATOR:
                    while (!operators.isEmpty() && precedenceOf(operators.peek()) >= precedenceOf(token) &&
                            isLeftAssociative(operators.peek())) {
                        rpn.add(operators.pop());
                    }
                    operators.push(token);
                    break;
                case LPAREN:
                    operators.push(token);
                    break;
                case RPAREN:
                    if (operators.isEmpty()) {
                        throw new IllegalArgumentException("Mismatched parentheses: no matching '(' for ')'");
                    }
                    while (operators.peek().type != TokenType.LPAREN) {
                        rpn.add(operators.pop());
                        if (operators.isEmpty()) {
                            throw new IllegalArgumentException("Mismatched parentheses: no matching '(' for ')'");
                        }
                    }
                    operators.pop();
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token at position " + token.pos + ": " + token);
            }
        }

        while (!operators.isEmpty()) {
            Token op = operators.pop();
            if (op.type == TokenType.LPAREN || op.type == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses: no matching ')' for '('" + op.pos);
            }
            rpn.add(op);
        }

        return rpn;
    }

    private static int precedenceOf(Token token) {
        return token.op != null ? token.op.precedence : 0;
    }

    private static boolean isLeftAssociative(Token token) {
        return token.op != null && token.op.leftAssociative;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Stack<BigDecimal> operands = new Stack<>();

        for (Token token : rpn) {
            if (token.type == TokenType.NUMBER) {
                operands.push(token.value);
            } else if (token.type == TokenType.OPERATOR) {
                if (operands.size() < 2) {
                    throw new IllegalArgumentException("Insufficient operands for operator '" + token.op.symbol + "'");
                }

                BigDecimal b = operands.pop();
                BigDecimal a = operands.pop();
                operands.push(token.op.eval(a, b));
            } else {
                throw new IllegalArgumentException("Unexpected token at position " + token.pos + ": " + token);
            }
        }

        if (operands.size() != 1) {
            throw new IllegalArgumentException("Evaluation stack should have exactly one result");
        }

        return operands.pop();
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return a.divide(b, 10, RoundingMode.HALF_UP);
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
        PLUS('+', 2, true) {
            BigDecimal eval(BigDecimal a, BigDecimal b) { return a.add(b); }
        },
        MINUS('-', 2, true) {
            BigDecimal eval(BigDecimal a, BigDecimal b) { return a.subtract(b); }
        },
        MULTIPLY('*', 3, true) {
            BigDecimal eval(BigDecimal a, BigDecimal b) { return a.multiply(b); }
        },
        DIVIDE('/', 3, true) {
            BigDecimal eval(BigDecimal a, BigDecimal b) { return Main.divide(a, b); }
        };

        char symbol;
        int precedence;
        boolean leftAssociative;

        Operator(char symbol, int precedence, boolean leftAssociative) {
            this.symbol = symbol;
            this.precedence = precedence;
            this.leftAssociative = leftAssociative;
        }

        abstract BigDecimal eval(BigDecimal a, BigDecimal b);
    }
}