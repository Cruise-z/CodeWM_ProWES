import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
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

    char getSymbol() {
        return symbol;
    }

    int getPrecedence() {
        return precedence;
    }

    boolean isLeftAssociative() {
        return leftAssociative;
    }

    private static final Map<Character, Operator> symbolToOperator = new EnumMap<>(Operator.class);

    static {
        for (Operator op : Operator.values()) {
            symbolToOperator.put(op.symbol, op);
        }
    }

    static Operator getOperatorBySymbol(char symbol) {
        return symbolToOperator.get(symbol);
    }
}

enum TokenType {
    NUMBER, OPERATOR, LPAREN, RPAREN
}

class Token {
    final TokenType type;
    final BigDecimal value;
    final Operator op;
    final int pos;

    Token(TokenType type, int pos) {
        this.type = type;
        this.value = null;
        this.op = null;
        this.pos = pos;
    }

    Token(TokenType type, BigDecimal value, int pos) {
        this.type = type;
        this.value = value;
        this.op = null;
        this.pos = pos;
    }

    Token(TokenType type, Operator op, int pos) {
        this.type = type;
        this.value = null;
        this.op = op;
        this.pos = pos;
    }
}

public class Main {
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
        // Deterministic demo
        try {
            evaluate("2+3*4");
            evaluate("(2+3)*4.5");
            evaluate("3/0"); // This will throw an exception
        } catch (IllegalArgumentException e) {
            // Handle exception for demonstration purposes
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder number = new StringBuilder();
        int i = 0;

        while (i < input.length()) {
            char c = input.charAt(i);
            if (c == ' ') {
                i++;
                continue;
            }
            if (c >= '0' && c <= '9' || c == '.') {
                number.append(c);
            } else {
                if (number.length() > 0) {
                    try {
                        BigDecimal numValue = new BigDecimal(number.toString());
                        tokens.add(new Token(TokenType.NUMBER, numValue, i - number.length()));
                        number.setLength(0);
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("Invalid number at position " + (i - number.length()), e);
                    }
                }
                switch (c) {
                    case '+':
                    case '-':
                    case '*':
                    case '/':
                        Token prevToken = tokens.isEmpty() ? null : tokens.get(tokens.size() - 1);
                        if (c == '-' && (prevToken == null || !isUnaryMinus(prevToken, c))) {
                            throw new IllegalArgumentException("Unexpected token '-' at position " + i);
                        }
                        tokens.add(new Token(TokenType.OPERATOR, Operator.getOperatorBySymbol(c), i));
                        break;
                    case '(':
                        tokens.add(new Token(TokenType.LPAREN, i));
                        break;
                    case ')':
                        tokens.add(new Token(TokenType.RPAREN, i));
                        break;
                    default:
                        throw new IllegalArgumentException("Unexpected character '" + c + "' at position " + i);
                }
            }
            i++;
        }
        if (number.length() > 0) {
            try {
                BigDecimal numValue = new BigDecimal(number.toString());
                tokens.add(new Token(TokenType.NUMBER, numValue, i - number.length()));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Invalid number at position " + (i - number.length()), e);
            }
        }
        return tokens;
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> outputQueue = new ArrayList<>();
        Stack<Token> operatorStack = new Stack<>();
        for (Token token : tokens) {
            if (token.type == TokenType.NUMBER) {
                outputQueue.add(token);
            } else if (token.type == TokenType.OPERATOR) {
                while (!operatorStack.isEmpty() && operatorStack.peek().type == TokenType.OPERATOR) {
                    Token o1 = operatorStack.peek();
                    Operator op1 = o1.op;
                    Operator op2 = token.op;
                    if ((op2.isLeftAssociative() && op2.getPrecedence() <= op1.getPrecedence()) ||
                            (!op2.isLeftAssociative() && op2.getPrecedence() < op1.getPrecedence())) {
                        outputQueue.add(operatorStack.pop());
                    } else {
                        break;
                    }
                }
                operatorStack.push(token);
            } else if (token.type == TokenType.LPAREN) {
                operatorStack.push(token);
            } else if (token.type == TokenType.RPAREN) {
                boolean foundLeftParen = false;
                while (!operatorStack.isEmpty() && !foundLeftParen) {
                    if (operatorStack.peek().type == TokenType.LPAREN) {
                        foundLeftParen = true;
                    } else {
                        outputQueue.add(operatorStack.pop());
                    }
                }
                if (!foundLeftParen) {
                    throw new IllegalArgumentException("Mismatched parenthesis");
                }
                operatorStack.pop(); // Discard the matching left parenthesis
            }
        }
        while (!operatorStack.isEmpty()) {
            if (operatorStack.peek().type == TokenType.LPAREN) {
                throw new IllegalArgumentException("Mismatched parenthesis");
            }
            outputQueue.add(operatorStack.pop());
        }
        return outputQueue;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Stack<BigDecimal> stack = new Stack<>();
        for (Token token : rpn) {
            if (token.type == TokenType.NUMBER) {
                stack.push(token.value);
            } else if (token.type == TokenType.OPERATOR) {
                BigDecimal rhs = stack.pop();
                BigDecimal lhs = stack.pop();
                switch (token.op) {
                    case PLUS:
                        stack.push(lhs.add(rhs));
                        break;
                    case MINUS:
                        stack.push(lhs.subtract(rhs));
                        break;
                    case MULTIPLY:
                        stack.push(lhs.multiply(rhs));
                        break;
                    case DIVIDE:
                        stack.push(divide(lhs, rhs));
                        break;
                }
            }
        }
        if (stack.size() != 1) {
            throw new IllegalArgumentException("Unexpected error during calculation");
        }
        return stack.pop();
    }

    private static boolean isUnaryMinus(Token previousToken, char currentChar) {
        return previousToken == null || previousToken.type == TokenType.LPAREN || previousToken.type == TokenType.OPERATOR;
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero is not allowed");
        }
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }
}