import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Stack;

enum TokenType {
    NUMBER,
    OPERATOR,
    LPAREN,
    RPAREN
}

enum Operator {
    PLUS('+', 1, true),
    MINUS('-', 1, true),
    MULTIPLY('*', 2, true),
    DIVIDE('/', 2, true);

    private final char symbol;
    private final int precedence;
    private final boolean leftAssociative;

    Operator(char symbol, int precedence, boolean leftAssociative) {
        this.symbol = symbol;
        this.precedence = precedence;
        this.leftAssociative = leftAssociative;
    }

    public char symbol() {
        return symbol;
    }

    public int precedence() {
        return precedence;
    }

    public boolean isLeftAssociative() {
        return leftAssociative;
    }

    public static Operator fromSymbol(char symbol) {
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
                throw new IllegalArgumentException("Unexpected operator: " + symbol);
        }
    }
}

class Token {
    private final TokenType type;
    private final BigDecimal value;
    private final Operator op;
    private final int pos;

    Token(TokenType type, BigDecimal value, int pos) {
        this.type = type;
        this.value = value;
        this.op = null;
        this.pos = pos;
    }

    Token(TokenType type, char opSymbol, int pos) {
        this.type = type;
        this.value = null;
        this.op = Operator.fromSymbol(opSymbol);
        this.pos = pos;
    }

    Token(TokenType type, int pos) {
        this.type = type;
        this.value = null;
        this.op = null;
        this.pos = pos;
    }

    public TokenType type() {
        return type;
    }

    public BigDecimal value() {
        return value;
    }

    public Operator op() {
        return op;
    }

    public int pos() {
        return pos;
    }
}

public class Main {
    private static final int DIVISION_SCALE = 10;
    private static final List<String> HISTORY = new ArrayList<>();

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return (prev == null || prev.type() == TokenType.LPAREN || prev.type() == TokenType.OPERATOR) && currentChar == '-';
    }

    private static Token parseToken(int index, char c) {
        if (Character.isDigit(c) || (c == '.' && index > 0 && Character.isDigit(Main.getHistory().get(0).charAt(index - 1)))) {
            StringBuilder sb = new StringBuilder();
            sb.append(c);
            while (index < Main.getHistory().get(0).length() - 1) {
                char nextChar = Main.getHistory().get(0).charAt(++index);
                if (!Character.isDigit(nextChar) && nextChar != '.') {
                    break;
                }
                sb.append(nextChar);
            }
            try {
                BigDecimal value = new BigDecimal(sb.toString());
                return new Token(TokenType.NUMBER, value, index - sb.length() + 1);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Invalid number at position " + (index - sb.length() + 1));
            }
        } else if (c == '+') {
            return new Token(TokenType.OPERATOR, c, index);
        } else if (c == '-') {
            return new Token(TokenType.OPERATOR, c, index);
        } else if (c == '*') {
            return new Token(TokenType.OPERATOR, c, index);
        } else if (c == '/') {
            return new Token(TokenType.OPERATOR, c, index);
        } else if (c == '(') {
            return new Token(TokenType.LPAREN, index);
        } else if (c == ')') {
            return new Token(TokenType.RPAREN, index);
        } else {
            throw new IllegalArgumentException("Unexpected character at position " + index + ": " + c);
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        int index = 0;

        while (index < input.length()) {
            char c = input.charAt(index);

            if (Character.isWhitespace(c)) {
                index++;
                continue;
            } else if (Character.isDigit(c) || (c == '.' && index > 0 && Character.isDigit(input.charAt(index - 1)))) {
                Token num = parseToken(index, c);
                tokens.add(num);
                index += (num.value() != null ? num.value().toString().length() : 0);
            } else if (c == '+') {
                tokens.add(parseToken(index, c));
                index++;
            } else if (c == '-') {
                tokens.add(parseToken(index, c));
                index++;
            } else if (c == '*') {
                tokens.add(parseToken(index, c));
                index++;
            } else if (c == '/') {
                tokens.add(parseToken(index, c));
                index++;
            } else if (c == '(') {
                tokens.add(parseToken(index, c));
                index++;
            } else if (c == ')') {
                tokens.add(parseToken(index, c));
                index++;
            } else {
                throw new IllegalArgumentException("Unexpected character at position " + index + ": " + c);
            }
        }

        return tokens;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> outputQueue = new ArrayList<>();
        Stack<Token> operatorStack = new Stack<>();

        for (int i = 0; i < tokens.size(); i++) {
            Token token = tokens.get(i);

            if (token.type() == TokenType.NUMBER) {
                outputQueue.add(token);
            } else if (token.type() == TokenType.OPERATOR) {
                while (!operatorStack.isEmpty()) {
                    Token o2 = operatorStack.peek();
                    if ((o2.type() == TokenType.OPERATOR && o2.op().precedence() > token.op().precedence()) ||
                            (o2.type() == TokenType.OPERATOR && o2.op().precedence() == token.op().precedence()
                                    && o2.op().isLeftAssociative() && !isUnaryMinus(outputQueue.isEmpty() ? null : outputQueue.get(outputQueue.size() - 1), Main.getHistory().get(0).charAt(i))) {
                        outputQueue.add(operatorStack.pop());
                    } else {
                        break;
                    }
                }
                operatorStack.push(token);
            } else if (token.type() == TokenType.LPAREN) {
                operatorStack.push(token);
            } else if (token.type() == TokenType.RPAREN) {
                while (!operatorStack.isEmpty() && operatorStack.peek().type() != TokenType.LPAREN) {
                    Token o = operatorStack.pop();
                    if (o.type() == TokenType.LPAREN) {
                        throw new IllegalArgumentException("Mismatched parentheses");
                    }
                    outputQueue.add(o);
                }
                if (!operatorStack.isEmpty() && operatorStack.peek().type() == TokenType.LPAREN) {
                    operatorStack.pop(); // Remove '('
                } else {
                    throw new IllegalArgumentException("Mismatched parentheses");
                }
            } else {
                throw new IllegalStateException("Unexpected token type: " + token.type() + " at position " + token.pos());
            }
        }

        while (!operatorStack.isEmpty()) {
            Token o = operatorStack.pop();
            if (o.type() == TokenType.LPAREN || o.type() == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses");
            }
            outputQueue.add(o);
        }

        return outputQueue;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Stack<BigDecimal> valueStack = new Stack<>();

        for (Token token : rpn) {
            if (token.type() == TokenType.NUMBER) {
                valueStack.push(token.value());
            } else if (token.type() == TokenType.OPERATOR) {
                if (valueStack.size() < 2) {
                    throw new IllegalArgumentException("Operands for " + token.op().symbol() + " are insufficient");
                }
                BigDecimal b = valueStack.pop();
                BigDecimal a = valueStack.pop();
                BigDecimal result;

                switch (token.op()) {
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
                        if (b.compareTo(BigDecimal.ZERO) == 0) {
                            throw new IllegalArgumentException("Cannot divide by zero at position " + token.pos());
                        }
                        result = divide(a, b);
                        break;
                    default:
                        throw new IllegalStateException("Unexpected operator " + token.op());
                }
                valueStack.push(result);
            } else {
                throw new IllegalStateException("Unexpected token type: " + token.type() + " at position " + token.pos());
            }
        }

        if (valueStack.size() != 1) {
            throw new IllegalStateException("Unexpected size for value stack at the end of evaluation");
        }

        return valueStack.pop();
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        return a.divide(b, DIVISION_SCALE, RoundingMode.HALF_UP);
    }

    public static BigDecimal evaluate(String expr) throws IllegalArgumentException {
        if (expr == null || expr.trim().isEmpty()) {
            throw new IllegalArgumentException("Expression cannot be empty");
        }

        expr = expr.trim();

        try {
            List<Token> tokens = tokenize(expr);
            List<Token> rpn = toRPN(tokens);
            BigDecimal result = evalRPN(rpn);
            HISTORY.add(expr + " = " + result.toPlainString());
            return result;
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(expr + ": " + e.getMessage());
        } catch (Exception e) {
            throw new IllegalStateException(expr + ": An unexpected error occurred", e);
        }
    }

    public static List<String> getHistory() {
        return Collections.unmodifiableList(HISTORY);
    }

    public static void clearHistory() {
        HISTORY.clear();
    }

    public static void main(String[] args) {
        try {
            evaluate("2 + 3 * 4");
            evaluate("(2 + 3) * 4.5");
            evaluate("1 / 0");  // This will throw an exception, demonstrating error handling
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e.getMessage());
        } finally {
            System.out.println("Evaluation history:");
            for (String entry : getHistory()) {
                System.out.println(entry);
            }
        }
    }
}