import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

class Main {
    private static final List<String> HISTORY = new ArrayList<>();
    private static final Map<Operator, Integer> PRECEDENCE = new EnumMap<>(Operator.class);

    static {
        PRECEDENCE.put(Operator.PLUS, 1);
        PRECEDENCE.put(Operator.MINUS, 1);
        PRECEDENCE.put(Operator.MULTIPLY, 2);
        PRECEDENCE.put(Operator.DIVIDE, 2);
    }

    public static BigDecimal evaluate(String expr) throws IllegalArgumentException {
        List<Token> tokens = tokenize(expr);
        List<Token> rpn = toRPN(tokens);
        return evalRPN(rpn);
    }

    public static List<String> getHistory() {
        return new ArrayList<>(HISTORY);
    }

    public static void clearHistory() {
        HISTORY.clear();
    }

    public static void main(String[] args) {
        try {
            // Deterministic demo
            HISTORY.add("2+3*4 = " + evaluate("2+3*4").toPlainString());
            HISTORY.add("(2+3)*4.5 = " + evaluate("(2+3)*4.5").toPlainString());
        } catch (IllegalArgumentException e) {
            HISTORY.add("Failed: " + e.getMessage());
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        int pos = 0;
        while (pos < input.length()) {
            char currentChar = input.charAt(pos);
            if (Character.isWhitespace(currentChar)) {
                pos++;
            } else if (Character.isDigit(currentChar) || currentChar == '.') {
                int start = pos;
                while (pos < input.length() && (Character.isDigit(input.charAt(pos)) || input.charAt(pos) == '.')) {
                    pos++;
                }
                try {
                    tokens.add(new Token(TokenType.NUMBER, new BigDecimal(input.substring(start, pos)), null, start));
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("Invalid number format: " + input.substring(start, pos));
                }
            } else if (isOperatorChar(currentChar)) {
                Operator op = findOpBySymbol(currentChar).orElseThrow(() -> new IllegalArgumentException("Invalid operator: " + currentChar));
                Token previousToken = tokens.isEmpty() ? null : tokens.get(tokens.size() - 1);
                boolean unary = isUnaryMinus(previousToken, input.charAt(pos));
                if (!unary) {
                    tokens.add(new Token(TokenType.OPERATOR, null, op, pos));
                }
                pos++;
            } else if (currentChar == '(') {
                tokens.add(new Token(TokenType.LPAREN, null, null, pos));
                pos++;
            } else if (currentChar == ')') {
                tokens.add(new Token(TokenType.RPAREN, null, null, pos));
                pos++;
            } else {
                throw new IllegalArgumentException("Invalid character: " + currentChar + ", at position: " + pos);
            }
        }
        return validateTokens(tokens);
    }

    private static boolean isOperatorChar(char c) {
        for (Operator operator : Operator.values()) {
            if (c == operator.symbol) {
                return true;
            }
        }
        return false;
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        if (currentChar != '-') {
            return false;
        }
        return prev == null || prev.type == TokenType.OPERATOR || prev.type == TokenType.LPAREN;
    }

    private static Optional<Operator> findOpBySymbol(char symbol) {
        for (Operator operator : Operator.values()) {
            if (symbol == operator.symbol) {
                return Optional.of(operator);
            }
        }
        return Optional.empty();
    }

    private static List<Token> toRPN(List<Token> infix) throws IllegalArgumentException {
        List<Token> outputQueue = new ArrayList<>();
        List<Token> opStack = new ArrayList<>();

        for (int i = 0; i < infix.size(); ++i) {
            Token token = infix.get(i);

            switch (token.getType()) {
                case NUMBER:
                    outputQueue.add(token);
                    break;
                case OPERATOR:
                    while (!opStack.isEmpty() && isOperator(opStack.get(opStack.size() - 1))
                           && ((i > 0 && isOperator(infix.get(i - 1)))
                                    || (isLeftAssociative(token.getOp()) && PRECEDENCE.get(getPreceedingOperator(opStack.get(opStack.size() - 1))) >= PRECEDENCE.get(getPreceedingOperator(token)))
                                    || PRECEDENCE.get(getPreceedingOperator(opStack.get(opStack.size() - 1))) > PRECEDENCE.get(getPreceedingOperator(token)))) {
                        Token stackOp = opStack.remove(opStack.size() - 1);
                        outputQueue.add(stackOp);
                    }
                    opStack.add(token);
                    break;
                case LPAREN:
                    opStack.add(token);
                    break;
                case RPAREN:
                    while (!opStack.isEmpty() && (opStack.get(opStack.size() - 1).getType() != TokenType.LPAREN)) {
                        Token stackOp = opStack.remove(opStack.size() - 1);
                        if (stackOp.getType() == TokenType.OPERATOR) {
                            outputQueue.add(stackOp);
                        } else {
                            throw new IllegalArgumentException("Mismatched Parentheses, at position: " + stackOp.getPosition());
                        }
                    }
                    if (opStack.size() == 0) {
                        throw new IllegalArgumentException("Mismatched Parentheses, at position: " + token.getPosition());
                    }
                    opStack.remove(opStack.size() - 1);
                    break;
                default:
                    throw new IllegalArgumentException("Invalid Token Type: " + token.getType());
            }
        }

        while (!opStack.isEmpty()) {
            if (opStack.get(opStack.size() - 1).getType() == TokenType.LPAREN) {
                throw new IllegalArgumentException("Mismatched Parentheses, at position: " + opStack.get(opStack.size() - 1).getPosition());
            }
            if (opStack.get(opStack.size() - 1).getType() == TokenType.OPERATOR) {
                outputQueue.add(opStack.remove(opStack.size() - 1));
            } else {
                throw new IllegalArgumentException("Mismatched Parentheses, at position: " + opStack.get(opStack.size() - 1).getPosition());
            }
        }

        return validateRPN(outputQueue);
    }

    private static boolean isOperator(Token token) {
        return token.getType() == TokenType.OPERATOR;
    }

    private static Operator getPreceedingOperator(Token token) {
        return isOperator(token) ? token.getOp() : null;
    }

    private static boolean isLeftAssociative(Operator operator) {
        return operator.leftAssociative;
    }

    private static BigDecimal divide(BigDecimal numerator, BigDecimal denominator) throws IllegalArgumentException {
        if (denominator.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by Zero");
        }
        return numerator.divide(denominator, 10, RoundingMode.HALF_UP);
    }

    private static BigDecimal applyOperator(Operator operator, List<BigDecimal> values) {
        assert values.size() == 2 : "Each operator should take two operands";

        Iterator<BigDecimal> it = values.iterator();
        BigDecimal right = Objects.requireNonNull(it.next());
        BigDecimal left = Objects.requireNonNull(it.next());
        switch (operator) {
            case PLUS:
                return left.add(right);
            case MINUS:
                return left.subtract(right);
            case MULTIPLY:
                return left.multiply(right);
            case DIVIDE:
                return divide(left, right);
        }
        throw new IllegalArgumentException("Unsupported operation: " + operator);
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        List<BigDecimal> values = new ArrayList<>();

        for (int i = 0; i < rpn.size(); ++i) {
            if (rpn.get(i).getType() == TokenType.NUMBER) {
                values.add(rpn.get(i).getValue());
            } else if (isOperator(rpn.get(i).getOp())) {
                if (values.size() < 2) {
                    throw new IllegalArgumentException("Malformed Expressions: missing operand(s)");
                }
                BigDecimal result = applyOperator(rpn.get(i).getOp(), new ArrayList<>(values.subList(values.size() - 2, values.size())));
                values.subList(values.size() - 2, values.size()).clear();
                values.add(result);
            }
            if (values.stream().filter(Objects::nonNull).count() > 1 && i == rpn.size() - 1) {
                throw new IllegalArgumentException("Malformed Expressions: missing operand(s)");
            }
        }
        return values.isEmpty() ? null : values.remove(values.size() - 1);
    }

    private static List<Token> validateTokens(List<Token> tokens) throws IllegalArgumentException {
        if (tokens.stream().noneMatch(t -> t.getType() == TokenType.NUMBER)) {
            throw new IllegalArgumentException("Expression has no valid numbers.");
        }
        return tokens;
    }

    private static List<Token> validateRPN(List<Token> rpn) throws IllegalArgumentException {
        int operandCounter = 0;
        for (int i = 0; i < rpn.size(); ++i) {
            Token token = rpn.get(i);
            switch (token.getType()) {
                case NUMBER:
                    operandCounter += 1;
                    break;
                case OPERATOR:
                    operandCounter -= 1;
                    if (operandCounter < 0) {
                        throw new IllegalArgumentException("Invalid RPN Expression: Missing Operand, at position: " + token.getPosition());
                    }
                    break;
                default:
                    throw new IllegalArgumentException("Invalid Token Type: " + token.getType());
            }
            if (operandsCountExceeded(operandCounter, i, rpn.size()) || operandsMissingAtEnd(operandCounter, i, rpn.size())) {
                throw new IllegalArgumentException("Malformed Expressions: Missing or Extra Operand.");
            }
        }
        return rpn;
    }

    private static boolean operandsMissingAtEnd(int operandCounter, int pos, int rpnSize) {
        return pos == (rpnSize - 1) && (operandCounter != 1 || operandCounter < 0);
    }

    private static boolean operandsCountExceeded(int operandCounter, int pos, int rpnSize) {
        return operandCounter > 1 && pos < rpnSize - 1;
    }

}

class Token {
    private final TokenType type;
    private final BigDecimal value;
    private final Operator op;
    private final int pos;

    public Token(TokenType type, BigDecimal value, Operator op, int pos) {
        this.type = Objects.requireNonNull(type);
        this.value = value;
        this.op = op;
        this.pos = pos;
    }

    public BigDecimal getValue() {
        return value;
    }

    public BigDecimal getValueOrException(String errorMessage) throws IllegalArgumentException {
        if (value == null) {
            throw new IllegalArgumentException(errorMessage + ", at position: " + getPosition());
        }
        return value;
    }

    public BigDecimal getValueOrExceptionWithPosition(int position) throws IllegalArgumentException {
        if (value == null) {
            throw new IllegalArgumentException("Missing value, at position: " + getPosition());
        }
        return value;
    }

    public boolean isValidOperatorToken(String errorMessage) throws IllegalArgumentException {
        if (op == null) {
            throw new IllegalArgumentException(errorMessage + ", at position: " + getPosition());
        }
        return true;
    }

    public boolean isValidOperatorTokenWithPosition(int position) throws IllegalArgumentException {
        if (op == null) {
            throw new IllegalArgumentException("Missing operator, at position: " + getPosition());
        }
        return true;
    }

    public boolean isValidValueToken(String errorMessage) throws IllegalArgumentException {
        if (type != TokenType.NUMBER) {
            throw new IllegalArgumentException(errorMessage + ", at position: " + getPosition());
        }
        return true;
    }

    public TokenType getType() {
        return type;
    }

    public Operator getOp() {
        return op;
    }

    public int getPosition() {
        return pos;
    }
}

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

    public int getPrecedence() {
        return precedence;
    }

    public boolean leftAssociative() {
        return leftAssociative;
    }
}