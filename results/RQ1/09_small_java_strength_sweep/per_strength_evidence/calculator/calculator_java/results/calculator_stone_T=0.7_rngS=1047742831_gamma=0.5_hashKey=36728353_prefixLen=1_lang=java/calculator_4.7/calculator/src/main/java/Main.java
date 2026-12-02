import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Stack;

enum TokenType {
    NUMBER, OPERATOR, LPAREN, RPAREN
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
        for (Operator op : Operator.values()) {
            if (op.symbol == symbol) {
                return op;
            }
        }
        throw new IllegalArgumentException("Invalid operator: " + symbol);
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

    Token(TokenType type, Operator op, int pos) {
        this.type = type;
        this.op = op;
        this.value = null;
        this.pos = pos;
    }

    public TokenType type() {
        return type;
    }

    public BigDecimal value() {
        if (this.type != TokenType.NUMBER) {
            throw new IllegalStateException("Token type is not a number: " + this.type);
        }
        return value;
    }

    public Operator op() {
        if (this.type != TokenType.OPERATOR) {
            throw new IllegalStateException("Token type is not an operator: " + this.type);
        }
        return op;
    }

    public int pos() {
        return pos;
    }

    @Override
    public String toString() {
        if (this.type == TokenType.NUMBER) {
            return String.valueOf(value());
        } else if (this.type == TokenType.OPERATOR) {
            return String.valueOf(op().symbol());
        } else {
            return String.valueOf(type());
        }
    }
}

public class Main {
    private static final MathContext DIVISION_MATH_CONTEXT = new MathContext(10, RoundingMode.HALF_UP);
    private static final List<String> HISTORY = new ArrayList<>();

    public static BigDecimal evaluate(String expr) throws IllegalArgumentException {
        try {
            List<Token> tokens = tokenize(expr);
            List<Token> rpn = toRPN(tokens);
            BigDecimal result = evalRPN(rpn);
            HISTORY.add(expr + " = " + result.toPlainString());
            return result;
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(expr + ": " + e.getMessage());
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
            evaluate("2+3*4");
            evaluate("(2+3)*4.5");
            evaluate("5/2");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        int index = 0;

        while (index < input.length()) {
            char c = input.charAt(index);

            if (Character.isDigit(c) || (c == '.' && sb.length() > 0)) {
                sb.append(c);
            } else {
                if (sb.length() > 0) {
                    try {
                        tokens.add(new Token(TokenType.NUMBER, new BigDecimal(sb.toString()), index - sb.length()));
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("Invalid number: " + sb.toString() + " at position " + (index - sb.length()));
                    }
                    sb.setLength(0);
                }

                switch (c) {
                    case '+':
                    case '-':
                    case '*':
                    case '/':
                        if (c == '-' && isUnaryMinus(tokens, input, index)) {
                            sb.append(c); // Handle unary minus
                        } else {
                            tokens.add(new Token(TokenType.OPERATOR, Operator.fromSymbol(c), index));
                        }
                        break;
                    case '(':
                        tokens.add(new Token(TokenType.LPAREN, null, index));
                        break;
                    case ')':
                        tokens.add(new Token(TokenType.RPAREN, null, index));
                        break;
                    case ' ':
                        // Ignore whitespace
                        break;
                    default:
                        throw new IllegalArgumentException("Unexpected character: " + c + " at position " + index);
                }
            }
            ++index;
        }

        if (sb.length() > 0) {
            try {
                tokens.add(new Token(TokenType.NUMBER, new BigDecimal(sb.toString()), input.length() - sb.length()));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Invalid number: " + sb.toString() + " at position " + (input.length() - sb.length()));
            }
        }

        return tokens;
    }

    private static boolean isUnaryMinus(List<Token> tokens, String input, int index) {
        if (tokens.isEmpty() || tokens.get(tokens.size() - 1).type() == TokenType.LPAREN) {
            return true;
        }
        return false;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> outputQueue = new ArrayList<>();
        Stack<Token> operatorStack = new Stack<>();

        for (Token token : tokens) {
            switch (token.type()) {
                case NUMBER:
                    outputQueue.add(token);
                    break;
                case OPERATOR:
                    while (!operatorStack.isEmpty()) {
                        Token o2 = operatorStack.peek();
                        if (o2.type() == TokenType.OPERATOR &&
                            ((o2.op().precedence() > token.op().precedence()) ||
                            (o2.op().precedence() == token.op().precedence() && o2.op().isLeftAssociative()))) {
                            outputQueue.add(operatorStack.pop());
                        } else {
                            break;
                        }
                    }
                    operatorStack.push(token);
                    break;
                case LPAREN:
                    operatorStack.push(token);
                    break;
                case RPAREN:
                    while (!operatorStack.isEmpty() && operatorStack.peek().type() != TokenType.LPAREN) {
                        outputQueue.add(operatorStack.pop());
                    }
                    if (operatorStack.isEmpty()) {
                        throw new IllegalArgumentException("Mismatched parenthesis at position " + token.pos());
                    }
                    if (operatorStack.peek().type() == TokenType.LPAREN) {
                        operatorStack.pop(); // Remove '('
                    }
                    break;
            }
        }

        while (!operatorStack.isEmpty()) {
            Token stackToken = operatorStack.pop();
            if (stackToken.type() == TokenType.LPAREN) {
                throw new IllegalArgumentException("Mismatched parenthesis at position " + stackToken.pos());
            }
            outputQueue.add(stackToken);
        }

        return outputQueue;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Stack<BigDecimal> valueStack = new Stack<>();

        for (Token token : rpn) {
            if (token.type() == TokenType.NUMBER) {
                valueStack.push(token.value());
            } else if (token.type() == TokenType.OPERATOR) {
                BigDecimal b = valueStack.pop();
                BigDecimal a = valueStack.isEmpty() ? BigDecimal.ZERO : valueStack.pop(); // Handle unary minus
                switch (token.op()) {
                    case PLUS:
                        valueStack.push(a.add(b));
                        break;
                    case MINUS:
                        valueStack.push(a.subtract(b));
                        break;
                    case MULTIPLY:
                        valueStack.push(a.multiply(b));
                        break;
                    case DIVIDE:
                        if (b.compareTo(BigDecimal.ZERO) == 0) {
                            throw new IllegalArgumentException("Division by zero at position " + token.pos());
                        }
                        valueStack.push(divide(a, b));
                        break;
                }
            }
        }

        if (valueStack.size() != 1) {
            throw new IllegalStateException("Evaluation stack size should be 1 but got: " + valueStack.size());
        }

        return valueStack.pop();
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        return a.divide(b, DIVISION_MATH_CONTEXT);
    }
}