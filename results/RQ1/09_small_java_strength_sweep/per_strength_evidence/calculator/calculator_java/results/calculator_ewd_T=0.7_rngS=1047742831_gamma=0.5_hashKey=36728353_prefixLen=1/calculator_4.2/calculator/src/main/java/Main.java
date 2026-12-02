import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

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

    char symbol() { return symbol; }
    int precedence() { return precedence; }
    boolean isLeftAssociative() { return leftAssociative; }

    static Operator fromSymbol(char symbol) {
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
                throw new IllegalArgumentException("Invalid operator");
        }
    }
}

enum TokenType {
    NUMBER,
    OPERATOR,
    LPAREN,
    RPAREN
}

class Token {
    private final TokenType type;
    private final BigDecimal value;
    private final Operator op;
    private final int pos;

    Token(TokenType type, BigDecimal value, int pos) {
        if (type != TokenType.NUMBER || value == null)
            throw new IllegalArgumentException("Value cannot be null for NUMBER token type");
        this.type = type;
        this.value = value;
        this.op = null;
        this.pos = pos;
    }

    Token(TokenType type, char symbol, int pos) {
        if (type == TokenType.NUMBER || type == TokenType.LPAREN || type == TokenType.RPAREN)
            throw new IllegalArgumentException("Unexpected arguments for token type: " + type);
        this.type = type;
        this.op = Operator.fromSymbol(symbol);
        this.pos = pos;
        this.value = null;
    }

    Token(TokenType type, int pos) {
        if (type != TokenType.LPAREN && type != TokenType.RPAREN)
            throw new IllegalArgumentException("Unexpected arguments for token type: " + type);
        this.type = type;
        this.op = null;
        this.pos = pos;
        this.value = null;
    }

    TokenType type() { return type; }
    BigDecimal value() { return value; }
    Operator op() { return op; }
    int pos() { return pos; }

    @Override
    public String toString() {
        switch (type) {
            case NUMBER:
                return value.toString();
            case OPERATOR:
                return String.valueOf(op.symbol());
            case LPAREN:
                return "(";
            case RPAREN:
                return ")";
            default:
                throw new IllegalStateException("Unexpected Token Type");
        }
    }
}

public class Main {
    private static final MathContext DIVISION_MATH_CONTEXT = new MathContext(10, RoundingMode.HALF_UP);
    private static final List<String> HISTORY = new ArrayList<>();

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        if (prev == null)
            return currentChar == '-';
        if (prev.type() == TokenType.LPAREN)
            return currentChar == '-';
        if (prev.type() == TokenType.OPERATOR && !isRightAssociative(prev.op))
            return currentChar == '-';
        return currentChar == '-';
    }

    private static boolean isRightAssociative(Operator op) {
        return op.precedence == 3 || op.precedence == 4;
    }

    private static boolean hasPrecedence(Token t1, Token t2) {
        if (!t1.type().equals(TokenType.OPERATOR) || !t2.type().equals(TokenType.OPERATOR))
            throw new IllegalArgumentException("Only Operators can have precedence");

        if (t1.op.precedence < t2.op.precedence)
            return true;
        else if (t1.op.precedence == t2.op.precedence)
            if (!t1.op.isLeftAssociative())
                return true;
            else
                return false;
        else
            return false;
    }

    private static List<Token> tokenize(final String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        int n = input.length();

        int idx = 0;
        while (idx < n) {
            if (Character.isWhitespace(input.charAt(idx))) {
                idx++;
                continue;
            } else if (Character.isDigit(input.charAt(idx)) || input.charAt(idx) == '.') {
                int start = idx++;
                while (idx < n && (Character.isDigit(input.charAt(idx)) || input.charAt(idx) == '.'))
                    idx++;

                String numStr = input.substring(start, idx);
                BigDecimal value = new BigDecimal(numStr);

                tokens.add(new Token(TokenType.NUMBER, value, start));
            } else if ("()+-*/".indexOf(input.charAt(idx)) >= 0) {
                char c = input.charAt(idx++);
                switch (c) {
                    case '(' -> tokens.add(new Token(TokenType.LPAREN, c, idx - 1));
                    case ')' -> tokens.add(new Token(TokenType.RPAREN, c, idx - 1));
                    case '+' -> tokens.add(new Token(TokenType.OPERATOR, c, idx - 1));
                    case '-' -> {
                        if (idx > 0 && isUnaryMinus(tokens.get(tokens.size() - 1), input.charAt(idx - 1))) {
                            // Handle unary minus by treating it like a special operator or negative number handling
                            int start = idx - 1;
                            int numberStartIdx = idx++;
                            // Move index until the whole negative number is parsed
                            while (idx < n && (Character.isDigit(input.charAt(idx)) || input.charAt(idx) == '.'))
                                idx++;

                            String numStr = input.substring(numberStartIdx, idx);
                            try {
                                tokens.add(new Token(TokenType.NUMBER,
                                        new BigDecimal('-').multiply(new BigDecimal(numStr)),
                                        start));
                            } catch (IllegalArgumentException e) {
                                throw new IllegalArgumentException("Malformed number at position " + numberStartIdx);
                            }
                        } else {
                            tokens.add(new Token(TokenType.OPERATOR, c, idx - 1));
                        }
                    }
                    case '*' -> tokens.add(new Token(TokenType.OPERATOR, c, idx - 1));
                    case '/' -> tokens.add(new Token(TokenType.OPERATOR, c, idx - 1));
                    default -> throw new IllegalArgumentException("Unexpected character at " + (idx - 1));
                }
            } else {
                throw new IllegalArgumentException("Unexpected character at " + idx);
            }
        }
        return tokens;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> outputQueue = new ArrayList<>();
        Stack<Token> operatorStack = new Stack<>();

        int n = tokens.size();
        int idx = 0;

        while (idx < n) {
            Token currentToken = tokens.get(idx);
            idx++;

            if (currentToken.type() == TokenType.NUMBER)
                outputQueue.add(currentToken);
            else if (currentToken.type() == TokenType.LPAREN)
                operatorStack.push(currentToken);
            else if (currentToken.type() == TokenType.OPAREN)
                while (!operatorStack.isEmpty() && operatorStack.peek().type() != TokenType.LPAREN)
                    outputQueue.add(operatorStack.pop());
            else if (currentToken.type() == TokenType.OPERATOR) {
                while (!operatorStack.isEmpty()
                        && operatorStack.peek().type() == TokenType.OPERATOR
                        && !((!hasPrecedence(currentToken, operatorStack.peek()) &&
                               currentToken.op.isLeftAssociative()))) {
                    Token popped = operatorStack.pop();
                    if (popped == null)
                        throw new IllegalStateException("Unexpected pop of null Token");
                    outputQueue.add(popped);
                }
                operatorStack.push(currentToken);
            } else if (currentToken.type() == TokenType.LPAREN)
                operatorStack.push(currentToken);
            else if (currentToken.type() == TokenType.RPAREN)
                while (!operatorStack.isEmpty() && operatorStack.peek().type() != TokenType.LPAREN)
                    outputQueue.add(operatorStack.pop());
            else
                throw new IllegalStateException("Unexpected Token Type");

            if (!operatorStack.isEmpty() && operatorStack.peek().type() == TokenType.LPAREN)
                operatorStack.pop(); // Remove '('
        }

        while (!operatorStack.isEmpty())
            outputQueue.add(operatorStack.pop());

        return outputQueue;
    }

    private static BigDecimal evalRPN(List<Token> rpnTokens) throws IllegalArgumentException {
        if (rpnTokens == null)
            throw new IllegalArgumentException("RPN tokens cannot be null");
        if (rpnTokens.size() <= 0)
            throw new IllegalArgumentException("RPN tokens cannot be empty");

        Stack<BigDecimal> valueStack = new Stack<>();

        int n = rpnTokens.size();
        int idx = 0;

        while (idx < n) {
            Token currentToken = rpnTokens.get(idx);
            idx++;

            if (currentToken.type() == TokenType.NUMBER)
                valueStack.push(currentToken.value());
            else if (currentToken.type() == TokenType.OPERATOR) {
                if (valueStack.isEmpty())
                    throw new IllegalStateException("Unexpected end of expression");

                BigDecimal operandTwo = valueStack.pop();
                if (valueStack.isEmpty())
                    throw new IllegalStateException("Unexpected end of expression");

                BigDecimal operandOne = valueStack.pop();

                BigDecimal result = null;

                switch (currentToken.op()) {
                    case PLUS: result = operandOne.add(operandTwo); break;
                    case MINUS: result = operandOne.subtract(operandTwo); break;
                    case MULTIPLY: result = operandOne.multiply(operandTwo); break;
                    case DIVIDE: result = divide(operandOne, operandTwo); break;
                    default:
                        throw new IllegalStateException("Unexpected operator");
                }

                valueStack.push(result);
            } else {
                throw new IllegalStateException("Unexpected Token Type in RPN: Expected number or operator");
            }
        }

        if (valueStack.size() != 1)
            throw new IllegalStateException("Unexpected end of expression");
        return valueStack.pop();
    }

    private static BigDecimal divide(BigDecimal dividend, BigDecimal divisor) {
        if (divisor.compareTo(BigDecimal.ZERO) == 0)
            throw new ArithmeticException("Cannot divide by zero");
        return dividend.divide(divisor, DIVISION_MATH_CONTEXT);
    }

    public static BigDecimal evaluate(String expr) throws IllegalArgumentException {
        if (expr == null)
            throw new IllegalArgumentException("Expression cannot be null");
        if (expr.isBlank())
            throw new IllegalArgumentException("Expression cannot be empty");

        List<Token> tokens = tokenize(expr);
        List<Token> rpnTokens = toRPN(tokens);
        BigDecimal result = evalRPN(rpnTokens);
        
        String resultString = result.toPlainString();
        String formattedResult = expr.trim() + " = " + resultString;

        synchronized (HISTORY) {
            HISTORY.add(formattedResult);
        }

        return result;
    }

    public static List<String> getHistory() {
        synchronized (HISTORY) {
            List<String> copyOfHistory = new ArrayList<>(HISTORY);
            return copyOfHistory;
        }
    }

    public static void clearHistory() {
        synchronized (HISTORY) {
            HISTORY.clear();
        }
    }

    public static void main(String[] args) {
        try {
            // Deterministic demo
            evaluate("2 + 3 * 4");
            evaluate("(2 + 3) * 4.5");
        } catch (IllegalArgumentException e) {
            System.err.println("Error evaluating expression: " + e.getMessage());
        }
    }
}