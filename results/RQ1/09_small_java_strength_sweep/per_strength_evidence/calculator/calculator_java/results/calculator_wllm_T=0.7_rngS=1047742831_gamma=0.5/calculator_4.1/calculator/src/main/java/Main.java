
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
        // Perform a deterministic demo to ensure the calculator works as expected
        evaluate("2+3*4");
        evaluate("(2+3)*4.5");
        evaluate("5-3/2");
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder numBuilder = new StringBuilder();
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);

            if (Character.isWhitespace(c)) {
                continue;
            } else if (isDigit(c) || c == '.') {
                numBuilder.append(c);
                if (i + 1 == input.length() || !isDigit(input.charAt(i + 1)) && input.charAt(i + 1) != '.') {
                    try {
                        tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numBuilder.toString()), null, i));
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("Invalid number: " + numBuilder.toString(), e);
                    }
                    numBuilder.setLength(0);
                }
            } else if (isOperator(c) || c == '(' || c == ')') {
                if (!numBuilder.isEmpty()) {
                    try {
                        tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numBuilder.toString()), null, i));
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("Invalid number: " + numBuilder.toString(), e);
                    }
                    numBuilder.setLength(0);
                }

                if (c == '-' && (tokens.isEmpty() || isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), c))) {
                    if (i + 1 == input.length() || !isDigit(input.charAt(i + 1)) && input.charAt(i + 1) != '.') {
                        throw new IllegalArgumentException("Unexpected '-' at position " + i);
                    }
                }

                TokenType type = switch (c) {
                    case '+' -> TokenType.OPERATOR;
                    case '-' -> TokenType.OPERATOR;
                    case '*' -> TokenType.OPERATOR;
                    case '/' -> TokenType.OPERATOR;
                    case '(' -> TokenType.LPAREN;
                    case ')' -> TokenType.RPAREN;
                    default -> throw new IllegalArgumentException("Invalid character: " + c);
                };
                Operator op = type == TokenType.OPERATOR ? switch (c) {
                    case '+' -> Operator.PLUS;
                    case '-' -> Operator.MINUS;
                    case '*' -> Operator.MULTIPLY;
                    case '/' -> Operator.DIVIDE;
                    default -> throw new IllegalArgumentException("Invalid operator character: " + c);
                } : null;

                tokens.add(new Token(type, null, op, i));
            } else {
                throw new IllegalArgumentException("Invalid character: " + c);
            }
        }
        return tokens;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> rpn = new ArrayList<>();
        Stack<Token> operators = new Stack<>();

        for (Token token : tokens) {
            switch (token.type) {
                case NUMBER -> rpn.add(token);
                case OPERATOR -> {
                    while (!operators.isEmpty() && precedenceOf(operators.peek().op) >= precedenceOf(token.op)
                            && (associativityOf(operators.peek().op) || !operators.peek().op.equals(token.op))) {
                        rpn.add(operators.pop());
                    }
                    operators.push(token);
                }
                case LPAREN -> operators.push(token);
                case RPAREN -> {
                    boolean matchLparenFound = false;
                    while (!operators.isEmpty()) {
                        Token poppedToken = operators.pop();
                        if (poppedToken.type.equals(TokenType.LPAREN)) {
                            matchLparenFound = true;
                            break;
                        } else if (poppedToken.type.equals(TokenType.OPERATOR)) {
                            rpn.add(poppedToken);
                        } else {
                            throw new IllegalArgumentException("Unexpected right parenthesis at position " + token.pos);
                        }
                    }
                    if (!matchLparenFound) {
                        throw new IllegalArgumentException("Mismatched parentheses: no matching left parenthesis for right parenthesis at position " + token.pos);
                    }
                }
            }
        }
        for (; !operators.empty(); ) {
            Token poppedToken = operators.pop();
            if (poppedToken.type.equals(TokenType.LPAREN) || poppedToken.type.equals(TokenType.RPAREN)) {
                throw new IllegalArgumentException("Mismatched parentheses: no matching right parenthesis for left parenthesis at position " + poppedToken.pos);
            }
            rpn.add(poppedToken);
        }
        return rpn;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Stack<BigDecimal> stack = new Stack<>();
        for (Token token : rpn) {
            if (token.type.equals(TokenType.NUMBER)) {
                stack.push(token.value);
            } else if (token.type.equals(TokenType.OPERATOR)) {
                if (stack.isEmpty() || stack.size() < 2) {
                    throw new IllegalArgumentException("Insufficient operands before operator '" + token.op.symbol + "'");
                }

                BigDecimal b = stack.pop();
                BigDecimal a = stack.pop();
                try {
                    stack.push(switch (token.op.symbol) {
                        case '+' -> a.add(b);
                        case '-' -> a.subtract(b);
                        case '*' -> a.multiply(b);
                        case '/' -> divide(a, b);
                        default -> throw new IllegalArgumentException("Invalid operator '" + token.op.symbol + "'");
                    });
                } catch (ArithmeticException e) {
                    throw new IllegalArgumentException("Division by zero", e);
                }
            }
        }
        if (stack.isEmpty() || stack.size() != 1) {
            throw new IllegalArgumentException("Invalid postfix expression evaluation: stack should contain a single operand after evaluation.");
        }
        return stack.pop();
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return prev == null || prev.type != TokenType.NUMBER && prev.type != TokenType.RPAREN;
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }

    enum TokenType {
        NUMBER, OPERATOR, LPAREN, RPAREN
    }

    enum Operator {
        PLUS('+', 2, true),
        MINUS('-', 2, true),
        MULTIPLY('*', 3, true),
        DIVIDE('/', 3, true);

        private final char symbol;
        private final int precedence;
        private final boolean associative;

        Operator(char symbol, int precedence, boolean associative) {
            this.symbol = symbol;
            this.precedence = precedence;
            this.associative = associative;
        }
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

    private static int precedenceOf(Operator op) {
        return op == null ? -1 : op.precedence;
    }

    private static boolean associativityOf(Operator op) {
        return op == null || op.associative;
    }

    private static boolean isDigit(char c) {
        return Character.isDigit(c) || c == '.';
    }

    private static boolean isOperator(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/';
    }
}