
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
     * @throws IllegalArgumentException if an invalid character is encountered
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
     * @param tokens the list of tokens already processed
     * @return the determined operator
     * @throws IllegalArgumentException if an unknown symbol is encountered
     */
    private static Operator determineOperator(String input, int pos, List<Token> tokens) throws IllegalArgumentException {
        if (isUnaryMinus(pos, input.charAt(pos), tokens)) {
            if (input.charAt(pos) == '-') {
                return Operator.UNARY_MINUS;
            }
            // Handle other unary operators if needed
        }

        for (Map.Entry<String, Operator> entry : OperatorMap.getSymbolToOperatorMap().entrySet()) {
            if (input.startsWith(entry.getKey(), pos)) {
                return entry.getValue();
            }
        }

        throw new IllegalArgumentException("Unknown operator at position " + pos + ": " + input.charAt(pos));
    }

    /**
     * Checks if the current operator is a unary minus.
     *
     * @param pos the current position in the string
     * @param currentChar the current character
     * @param tokens the list of tokens already processed
     * @return true if the current operator is a unary minus, false otherwise
     */
    private static boolean isUnaryMinus(int pos, char currentChar, List<Token> tokens) {
        return currentChar == '-' &&
                (tokens.isEmpty() || tokens.get(tokens.size() - 1).getType() == TokenType.OPERATOR ||
                        tokens.get(tokens.size() - 1).getType() == TokenType.LPAREN);
    }

    /**
     * Represents a single token in the arithmetic expression.
     */
    static class Token {
        private final TokenType type;
        private final BigDecimal value;
        private final Operator op;
        private final int pos;

        Token(TokenType type, BigDecimal value, Operator op, int pos) {
            this.type = type;
            this.value = value;
            this.op = op;
            this.pos = pos;
        }

        TokenType getType() {
            return type;
        }

        BigDecimal getValue() {
            return value;
        }

        Operator getOp() {
            return op;
        }

        int getPos() {
            return pos;
        }
    }

    /**
     * Defines the type of tokens in the arithmetic expression.
     */
    static enum TokenType {
        NUMBER,
        OPERATOR,
        LPAREN,
        RPAREN
    }

    /**
     * Defines the available operators in the arithmetic expression along with their properties.
     */
    static enum Operator {
        PLUS("+", 2, true, null),
        MINUS("-", 2, true, null),
        MULTIPLY("*", 3, true, null),
        DIVIDE("/", 3, true, null),
        UNARY_MINUS("-", 4, false, null);

        private final String symbol;
        private final int precedence;
        private final boolean leftAssociative;

        private static final Map<String, Operator> SYMBOL_TO_OPERATOR_MAP = new EnumMap<>(Operator.class);

        static {
            for (Operator operator : Operator.values()) {
                SYMBOL_TO_OPERATOR_MAP.put(operator.symbol, operator);
            }
            // Adjust unary operators to not collide with existing symbols
            UNARY_MINUS.symbol = "-";
            UNARY_MINUS.precedence = 4;
            UNARY_MINUS.leftAssociative = true;
            UNARY_MINUS.symbol = "-";
        }

        private Operator(String symbol, int precedence, boolean leftAssociative, Character alternativeSymbol) {
            this.symbol = symbol;
            this.precedence = precedence;
            this.leftAssociative = leftAssociative;
        }

        String getSymbol() {
            return symbol;
        }

        int getPrecedence() {
            return precedence;
        }

        boolean isLeftAssociative() {
            return leftAssociative;
        }

        private static class OperatorMap {
            private static Map<String, Operator> symbolToOperatorMap = null;

            private static synchronized Map<String, Operator> getSymbolToOperatorMap() {
                if (symbolToOperatorMap == null) {
                    Map<String, Operator> newMap = new EnumMap<>(Operator.class);
                    newMap.put("+", Operator.PLUS);
                    newMap.put("-", Operator.MINUS);
                    newMap.put("*", Operator.MULTIPLY);
                    newMap.put("/", Operator.DIVIDE);
                    newMap.put("-", Operator.UNARY_MINUS);
                    symbolToOperatorMap = Collections.unmodifiableMap(newMap);
                }
                return symbolToOperatorMap;
            }
        }
    }
}