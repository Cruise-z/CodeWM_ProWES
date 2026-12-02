
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;

public class Main {

    private static final List<String> HISTORY = new ArrayList<>();
    private static final int DIVISION_SCALE = 10;

    /**
     * Evaluates an arithmetic expression represented by the string {@code expr}.
     *
     * @param expr the arithmetic expression to evaluate
     * @return the evaluated result as a {@code BigDecimal}
     * @throws IllegalArgumentException if the expression is invalid
     */
    public static BigDecimal evaluate(String expr) throws IllegalArgumentException {
        List<Token> tokens = tokenize(expr);
        List<Token> rpn = toRPN(tokens);
        BigDecimal result = evalRPN(rpn);
        HISTORY.add(expr + " = " + result.toPlainString());
        return result;
    }

    /**
     * Returns the history of evaluated expressions and their results.
     *
     * @return an immutable list of history entries
     */
    public static List<String> getHistory() {
        return Collections.unmodifiableList(HISTORY);
    }

    /**
     * Clears the history of evaluated expressions.
     */
    public static void clearHistory() {
        HISTORY.clear();
    }

    /**
     * Runs a deterministic demo of the calculator.
     */
    public static void main(String[] args) {
        try {
            evaluate("2+3*4");
            evaluate("(2+3)*4.5");
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
        }
    }

    /**
     * Converts an infix arithmetic expression into postfix notation (Reverse Polish Notation).
     *
     * @param tokens the list of tokens from the infix expression
     * @return the postfix tokens
     * @throws IllegalArgumentException if the expression is malformed
     */
    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> output = new ArrayList<>();
        Stack<Token> operators = new Stack<>();

        for (int i = 0; i < tokens.size(); i++) {
            Token token = tokens.get(i);

            if (token.getType() == TokenType.NUMBER) {
                output.add(token);
            } else if (token.getType() == TokenType.OPERATOR) {
                while (!operators.isEmpty()) {
                    Token topOp = operators.peek();
                    if ((topOp.getType() == TokenType.OPERATOR && topOp.getOp().getPrecedence() >= token.getOp().getPrecedence() && token.getOp().isLeftAssociative()) ||
                            (topOp.getType() == TokenType.OPERATOR && topOp.getOp().getPrecedence() > token.getOp().getPrecedence())) {
                        operators.pop();
                        output.add(topOp);
                    } else {
                        break;
                    }
                }
                operators.push(token);
            } else if (token.getType() == TokenType.LPAREN) {
                operators.push(token);
            } else if (token.getType() == TokenType.RPAREN) {
                while (!operators.isEmpty() && operators.peek().getType() != TokenType.LPAREN) {
                    output.add(operators.pop());
                }
                if (operators.isEmpty() || operators.pop().getType() != TokenType.LPAREN) {
                    throw new IllegalArgumentException("Mismatched parentheses.");
                }
            }
        }

        while (!operators.isEmpty()) {
            if (operators.peek().getType() == TokenType.LPAREN || operators.peek().getType() == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses.");
            }
            output.add(operators.pop());
        }

        return output;
    }

    /**
     * Evaluates a Reverse Polish Notation (RPN) expression.
     *
     * @param rpn the postfix tokens
     * @return the evaluated result as a {@code BigDecimal}
     * @throws IllegalArgumentException if the expression is malformed or division by zero occurs
     */
    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Stack<BigDecimal> stack = new Stack<>();

        for (Token token : rpn) {
            if (token.getType() == TokenType.NUMBER) {
                stack.push(token.getValue());
            } else if (token.getType() == TokenType.OPERATOR) {
                BigDecimal b = stack.pop();
                BigDecimal a = stack.pop();
                switch (token.getOp()) {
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
                        if (b.compareTo(BigDecimal.ZERO) == 0) {
                            throw new IllegalArgumentException("Division by zero.");
                        }
                        stack.push(divide(a, b));
                        break;
                }
            }
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Malformed expression.");
        }

        return stack.pop();
    }

    /**
     * Divides two BigDecimal numbers with specified scale and rounding mode.
     *
     * @param a the dividend
     * @param b the divisor
     * @return the result of the division
     */
    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        return a.divide(b, DIVISION_SCALE, RoundingMode.HALF_UP);
    }

    /**
     * Tokenizes an arithmetic expression into a list of tokens.
     *
     * @param input the arithmetic expression
     * @return the list of tokens
     * @throws IllegalArgumentException if the expression contains invalid characters
     */
    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder numberBuffer = null;
        int pos = 0;

        while (pos < input.length()) {
            char currentChar = input.charAt(pos);

            if (Character.isWhitespace(currentChar)) {
                pos++;
            } else if (Character.isDigit(currentChar) || currentChar == '.') {
                if (numberBuffer == null) {
                    numberBuffer = new StringBuilder();
                }
                numberBuffer.append(currentChar);
                pos++;
            } else {
                if (numberBuffer != null) {
                    tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuffer.toString()), null, pos));
                    numberBuffer = null;
                }

                switch (currentChar) {
                    case '+':
                    case '-':
                    case '*':
                    case '/':
                        Operator op = determineOperator(input, pos, tokens);
                        tokens.add(new Token(TokenType.OPERATOR, null, op, pos));
                        pos += op.getSymbol().length();
                        break;
                    case '(':
                        tokens.add(new Token(TokenType.LPAREN, null, null, pos));
                        pos++;
                        break;
                    case ')':
                        tokens.add(new Token(TokenType.RPAREN, null, null, pos));
                        pos++;
                        break;
                    default:
                        throw new IllegalArgumentException("Invalid character at position " + pos + ": " + currentChar);
                }
            }
        }

        if (numberBuffer != null) {
            tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuffer.toString()), null, pos));
        }

        return tokens;
    }

    /**
     * Determines the correct operator based on the input string and current position.
     *
     * @param input the input string
     * @param pos the current position in the string
     * @param tokens the list of tokens already parsed
     * @return the determined operator
     * @throws IllegalArgumentException if an unknown operator is encountered
     */
    private static Operator determineOperator(String input, int pos, List<Token> tokens) throws IllegalArgumentException {
        if (pos == 0 || isUnaryMinus(input, pos, tokens.get(tokens.size() - 1))) {
            if (input.startsWith("-", pos)) {
                return Operator.MINUS;
            }
            if (input.startsWith("+", pos)) {
                return Operator.PLUS;
            }
            // Fallback to prevent missing unary operators
            throw new IllegalArgumentException("Invalid operator or unary operand at position " + pos + ".");
        }

        for (Operator operator : Operator.values()) {
            if (input.startsWith(operator.getSymbol(), pos)) {
                return operator;
            }
        }

        throw new IllegalArgumentException("Invalid operator or operand at position " + pos + ": " + input.charAt(pos));
    }

    /**
     * Checks if the current character represents a unary minus.
     *
     * @param prev the previous token
     * @param currentChar the current character
     * @return true if the current character is a unary minus, false otherwise
     */
    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return (prev == null || prev.getType() == TokenType.OPERATOR || prev.getType() == TokenType.LPAREN)
                && currentChar == '-';
    }

    /**
     * Represents a single token in an arithmetic expression.
     */
    static class Token {
        private final TokenType type;
        private final BigDecimal value;
        private final Operator op;
        private final int pos;

        Token(TokenType type, BigDecimal value, Operator op, int pos) {
            if ((type == TokenType.NUMBER && value == null) || (type != TokenType.NUMBER && value != null)) {
                throw new IllegalArgumentException("Invalid Token state.");
            }
            if ((type == TokenType.OPERATOR && op == null) || (type != TokenType.OPERATOR && op != null)) {
                throw new IllegalArgumentException("Invalid Token state.");
            }
            this.type = type;
            this.value = value;
            this.op = op;
            this.pos = pos;
        }

        TokenType getType() {
            return type;
        }

        BigDecimal getValue() {
            if (type != TokenType.NUMBER) {
                throw new IllegalStateException("Attempt to get value from non-number token.");
            }
            return value;
        }

        Operator getOp() {
            if (type != TokenType.OPERATOR) {
                throw new IllegalStateException("Attempt to get operator from non-operator token.");
            }
            return op;
        }

        int getPos() {
            return pos;
        }
    }

    /**
     * Defines possible token types.
     */
    static enum TokenType {
        NUMBER,
        OPERATOR,
        LPAREN,
        RPAREN
    }

    /**
     * Defines possible operators and their properties.
     */
    static enum Operator {
        PLUS('+', 2, true),
        MINUS('-', 2, true),
        MULTIPLY('*', 3, true),
        DIVIDE('/', 3, true);

        private final char symbol;
        private final int precedence;
        private final boolean leftAssociative;

        private static final Map<Character, Operator> SYMBOL_MAP = new EnumMap<>(Operator.class);

        static {
            for (Operator operator : Operator.values()) {
                SYMBOL_MAP.put(operator.symbol, operator);
            }
        }

        Operator(char symbol, int precedence, boolean leftAssociative) {
            this.symbol = symbol;
            this.precedence = precedence;
            this.leftAssociative = leftAssociative;
        }

        char getSymbol() {
            return symbol;
        }

        int getPrecedence() {
            return precedence;
        }

        boolean isLeftAssociative() {
            return leftAssociative;
        }

        static Operator forSymbol(char symbol) {
            Operator operator = SYMBOL_MAP.get(symbol);
            if (operator == null) {
                throw new IllegalArgumentException("No operator for symbol: " + symbol);
            }
            return operator;
        }
    }
}