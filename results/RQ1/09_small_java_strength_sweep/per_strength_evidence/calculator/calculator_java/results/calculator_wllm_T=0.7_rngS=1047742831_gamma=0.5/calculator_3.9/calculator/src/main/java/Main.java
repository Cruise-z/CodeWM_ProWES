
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
            } else if (Operator.isOperator(c) || c == '(' || c == ')') {
                if (numBuilder.length() > 0) {
                    tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numBuilder.toString()), null, i - numBuilder.length()));
                    numBuilder.setLength(0);
                }

                if (Operator.isOperator(c) && (i == 0 || tokens.isEmpty() || tokens.get(tokens.size() - 1).type == TokenType.OPERATOR || tokens.get(tokens.size() - 1).type == TokenType.LPAREN) && (isDigit(input.charAt(i + 1)) || input.charAt(i + 1) == '.')) {
                    tokens.add(new Token(TokenType.OPERATOR, BigDecimal.ZERO, isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), c), i));
                } else if (c == '(') {
                    tokens.add(new Token(TokenType.LPAREN, BigDecimal.ZERO, null, i));
                } else if (c == ')') {
                    tokens.add(new Token(TokenType.RPAREN, BigDecimal.ZERO, null, i));
                } else if (Operator.isOperator(c)) {
                    tokens.add(new Token(TokenType.OPERATOR, BigDecimal.ZERO, Operator.valueOfSymbol(c), i));
                } else {
                    throw new IllegalArgumentException("Invalid character '" + c + "' at position " + i);
                }
            } else {
                throw new IllegalArgumentException("Invalid character '" + c + "' at position " + i);
            }
        }
        if (numBuilder.length() > 0) {
            tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numBuilder.toString()), null, input.length() - numBuilder.length()));
        }
        return tokens;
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
                    while (!operators.isEmpty() && precedenceLevel(operators.peek()) >= precedenceLevel(token) && (associativityLevel(operators.peek()) == LEFT_ASSOCIATIVE || associativityLevel(operators.peek()) == RIGHT_ASSOCIATIVE && precedenceLevel(operators.peek()) == precedenceLevel(token))) {
                        rpn.add(operators.pop());
                    }
                    operators.push(token);
                    break;
                case LPAREN:
                    operators.push(token);
                    break;
                case RPAREN:
                    boolean matchLParen = false;
                    while (!operators.empty()) {
                        Token poppedToken = operators.pop();
                        if (poppedToken.type == TokenType.LPAREN) {
                            matchLParen = true;
                            break;
                        } else {
                            rpn.add(poppedToken);
                        }
                    }
                    if (!matchLParen) {
                        throw new IllegalArgumentException("Mismatched parentheses: no matching '(' found for ')'", token.pos);
                    }
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token " + token);
            }
        }
        while (!operators.empty()) {
            Token poppedToken = operators.pop();
            if (poppedToken.type == TokenType.LPAREN || poppedToken.type == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses: no matching ')' found for '(", poppedToken.pos);
            }
            rpn.add(poppedToken);
        }
        return rpn;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Stack<BigDecimal> numbers = new Stack<>();
        for (Token token : rpn) {
            switch (token.type) {
                case NUMBER:
                    numbers.push(token.value);
                    break;
                case OPERATOR:
                    if (numbers.size() < 2) {
                        throw new IllegalArgumentException("Insufficient operands for operator " + token.op.symbol + " at position " + token.pos);
                    }

                    BigDecimal b = numbers.pop();
                    BigDecimal a = numbers.pop();
                    try {
                        switch (token.op) {
                            case PLUS:
                                numbers.push(a.add(b));
                                break;
                            case MINUS:
                                numbers.push(a.subtract(b));
                                break;
                            case MULTIPLY:
                                numbers.push(a.multiply(b));
                                break;
                            case DIVIDE:
                                if (b.compareTo(BigDecimal.ZERO) == 0) {
                                    throw new IllegalArgumentException("Division by zero", token.pos);
                                }
                                numbers.push(divide(a, b));
                                break;
                        }
                    } catch (ArithmeticException e) {
                        throw new IllegalArgumentException("Error processing operation at position " + token.pos + ": " + e.getMessage(), token.pos);
                    }

                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token " + token);
            }
        }
        if (numbers.size() != 1) {
            throw new IllegalArgumentException("Expression evaluated incorrectly: stack size is not 1");
        }
        return numbers.pop();
    }

    private static BigDecimal divide(BigDecimal dividend, BigDecimal divisor) {
        return dividend.divide(divisor, 10, RoundingMode.HALF_UP);
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return prev == null || (prev.type != TokenType.NUMBER && prev.type != TokenType.RPAREN);
    }

    private static int precedenceLevel(Token token) {
        return token.type != TokenType.OPERATOR ? Integer.MIN_VALUE : token.op.precedence;
    }

    private static int associativityLevel(Token token) {
        return token.type != TokenType.OPERATOR ? Integer.MIN_VALUE : token.op.leftAssociative ? LEFT_ASSOCIATIVE : RIGHT_ASSOCIATIVE;
    }

    private static final int LEFT_ASSOCIATIVE = 0;
    private static final int RIGHT_ASSOCIATIVE = 1;

    static class Token {
        TokenType type;
        BigDecimal value;
        Operator op;
        int pos;

        Token(TokenType type, BigDecimal value, Operator op, int pos) {
            if (type == null) {
                throw new IllegalArgumentException("Token type cannot be null");
            }
            if (type == TokenType.NUMBER && value == null) {
                throw new IllegalArgumentException("Token of type NUMBER must have a non-null value");
            }
            if (type == TokenType.OPERATOR && op == null) {
                throw new IllegalArgumentException("Token of type OPERATOR must have a non-null operator");
            }
            if (type != TokenType.NUMBER && value != null) {
                throw new IllegalArgumentException("Token of type " + type.name() + " should have a null value");
            }
            if (type != TokenType.OPERATOR && op != null) {
                throw new IllegalArgumentException("Token of type " + type.name() + " should have a null operator");
            }
            if (pos < 0) {
                throw new IllegalArgumentException("Token's position must be non-negative");
            }
            this.type = type;
            this.value = value;
            this.op = op;
            this.pos = pos;
        }
    }

    enum TokenType {
        NUMBER, OPERATOR, LPAREN, RPAREN;

        TokenType() {
            if (ordinal() < 0 || ordinal() >= 4) {
                throw new IllegalArgumentException("Invalid TokenType ordinal");
            }
        }
    }

    enum Operator {
        PLUS('+', 2, true),
        MINUS('-', 2, true),
        MULTIPLY('*', 3, true),
        DIVIDE('/', 3, true);

        private final char symbol;
        private final int precedence;
        private final boolean leftAssociative;

        Operator(char symbol, int precedence, boolean leftAssociative) {
            if (symbol == '\0') {
                throw new IllegalArgumentException("Operator symbol cannot be null or empty");
            }
            if (precedence <= 0) {
                throw new IllegalArgumentException("Precedence must be positive integer");
            }
            if (leftAssociative && precedence != 2 && precedence != 3) {
                throw new IllegalArgumentException("Invalid precedence for left associative operator " + this);
            }
            if (!leftAssociative && precedence != 2 && precedence != 3) {
                throw new IllegalArgumentException("Invalid precedence for right associative operator " + this);
            }
            if (leftAssociative && this != Operator.PLUS && this != Operator.MINUS && this != Operator.MULTIPLY && this != Operator.DIVIDE) {
                throw new IllegalArgumentException("Invalid operator for left association " + this);
            }
            if (!leftAssociative && this != Operator.PLUS && this != Operator.MINUS && this != Operator.MULTIPLY && this != Operator.DIVIDE) {
                throw new IllegalArgumentException("Invalid operator for right association " + this);
            }
            this.symbol = symbol;
            this.precedence = precedence;
            this.leftAssociative = leftAssociative;
        }

        static boolean isOperator(char symbol) {
            return symbol == '+' || symbol == '-' || symbol == '*' || symbol == '/';
        }

        static Operator valueOfSymbol(char symbol) {
            switch (symbol) {
                case '+':
                    return PLUS;
                case '-':
                    return MINUS;
                case '*':
                    return MULTIPLY;
                case '/':
                    return DIVIDE;
                default:
                    throw new IllegalArgumentException("Unknown operator symbol '" + symbol + "'");
            }
        }
    }
}