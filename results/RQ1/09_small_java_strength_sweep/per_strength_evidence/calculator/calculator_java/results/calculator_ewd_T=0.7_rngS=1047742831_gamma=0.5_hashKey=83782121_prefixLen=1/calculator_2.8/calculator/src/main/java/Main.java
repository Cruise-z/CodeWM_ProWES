import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

class Main {
    private static final List<String> HISTORY = new ArrayList<>();
    
    public static BigDecimal evaluate(String expr) throws IllegalArgumentException {
        if (expr == null || expr.isEmpty()) {
            throw new IllegalArgumentException("Expression is empty");
        }
        
        List<Token> tokens = tokenize(expr);
        List<Token> rpn = toRPN(tokens);
        BigDecimal result = evalRPN(rpn);
        
        String historyEntry = expr + " = " + result.toPlainString();
        HISTORY.add(historyEntry);
        
        return result;
    }
    
    public static List<String> getHistory() {
        return new ArrayList<>(HISTORY);
    }
    
    public static void clearHistory() {
        HISTORY.clear();
    }
    
    public static void main(String[] args) {
        // Deterministic demo without I/O or side effects
        try {
            evaluate("2+3*4");
            evaluate("(2+3)*4.5");
        } catch (IllegalArgumentException e) {
            // Ignore exceptions for demonstration purposes
        }
    }
    
    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder numberBuffer = new StringBuilder();
        int position = 0;
        
        while (position < input.length()) {
            char ch = input.charAt(position);
            
            if (ch == ' ') {
                position++;
                continue;
            }
            
            if (Character.isDigit(ch) || ch == '.') {
                numberBuffer.append(ch);
            } else {
                if (numberBuffer.length() > 0) {
                    tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuffer.toString()), position));
                    numberBuffer.setLength(0); // Clear buffer
                }
                
                switch (ch) {
                    case '+':
                        tokens.add(new Token(TokenType.OPERATOR, Operator.PLUS, position));
                        break;
                    case '-':
                        if (isUnaryMinus(tokens.isEmpty() ? null : tokens.get(tokens.size() - 1), ch)) {
                            numberBuffer.append(ch); // Treat '-' as part of number in unary case
                        } else {
                            tokens.add(new Token(TokenType.OPERATOR, Operator.MINUS, position));
                        }
                        break;
                    case '*':
                        tokens.add(new Token(TokenType.OPERATOR, Operator.MULTIPLY, position));
                        break;
                    case '/':
                        tokens.add(new Token(TokenType.OPERATOR, Operator.DIVIDE, position));
                        break;
                    case '(':
                        tokens.add(new Token(TokenType.LPAREN, null, position));
                        break;
                    case ')':
                        tokens.add(new Token(TokenType.RPAREN, null, position));
                        break;
                    default:
                        throw new IllegalArgumentException("Invalid character at position " + position + ": '" + ch + "'");
                }
            }
            position++;
        }
        
        if (numberBuffer.length() > 0) {
            tokens.add(new Token(TokenType.NUMBER, new BigDecimal(numberBuffer.toString()), position));
        }
        
        return tokens;
    }
    
    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return (prev == null || prev.type == TokenType.LPAREN || prev.type == TokenType.OPERATOR);
    }
    
    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        Stack<Token> stack = new Stack<>();
        List<Token> output = new ArrayList<>();
        
        for (Token token : tokens) {
            switch (token.type) {
                case NUMBER:
                    output.add(token);
                    break;
                case OPERATOR:
                    while (!stack.isEmpty() && stack.peek().type == TokenType.OPERATOR &&
                           ((token.op.precedence < stack.peek().op.precedence) ||
                            (token.op.precedence == stack.peek().op.precedence && token.op.leftAssociative))) {
                        output.add(stack.pop());
                    }
                    stack.push(token);
                    break;
                case LPAREN:
                    stack.push(token);
                    break;
                case RPAREN:
                    while (!stack.isEmpty() && stack.peek().type != TokenType.LPAREN) {
                        output.add(stack.pop());
                    }
                    
                    if (stack.isEmpty()) {
                        throw new IllegalArgumentException("Mismatched parentheses");
                    }
                    
                    stack.pop(); // Pop '(' from stack
                    
                    // Optionally handle functions here if needed
                    break;
                default:
                    throw new IllegalArgumentException("Unexpected token type at position " + token.pos);
            }
        }
        
        while (!stack.isEmpty()) {
            Token top = stack.pop();
            if (top.type == TokenType.LPAREN || top.type == TokenType.RPAREN) {
                throw new IllegalArgumentException("Mismatched parentheses");
            }
            output.add(top);
        }
        
        return output;
    }
    
    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Stack<BigDecimal> stack = new Stack<>();
        
        for (Token token : rpn) {
            if (token.type == TokenType.NUMBER) {
                stack.push(token.value);
            } else if (token.type == TokenType.OPERATOR) {
                if (stack.size() < 2) {
                    throw new IllegalArgumentException("Insufficient operands for operation at position " + token.pos);
                }
                
                BigDecimal b = stack.pop();
                BigDecimal a = stack.pop();
                BigDecimal result;
                
                switch (token.op) {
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
                        result = divide(a, b);
                        break;
                    default:
                        throw new IllegalArgumentException("Unexpected operator at position " + token.pos);
                }
                
                stack.push(result);
            } else {
                throw new IllegalArgumentException("Unexpected token type in RPN: " + token.type);
            }
        }
        
        if (stack.size() != 1) {
            throw new IllegalArgumentException("Invalid expression");
        }
        
        return stack.pop();
    }
    
    private static BigDecimal divide(BigDecimal a, BigDecimal b) {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("Division by zero");
        }
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }
}

enum TokenType {
    NUMBER, OPERATOR, LPAREN, RPAREN
}

enum Operator {
    PLUS('+', 1, true),
    MINUS('-', 1, true),
    MULTIPLY('*', 2, true),
    DIVIDE('/', 2, true);

    public final char symbol;
    public final int precedence;
    public final boolean leftAssociative;

    Operator(char symbol, int precedence, boolean leftAssociative) {
        this.symbol = symbol;
        this.precedence = precedence;
        this.leftAssociative = leftAssociative;
    }
}

class Token {
    public final TokenType type;
    public final BigDecimal value; // null for operators, LPAREN, RPAREN
    public final Operator op;   // null for numbers, LPAREN, RPAREN
    public final int pos;     // position in original expression
    
    Token(TokenType type, Operator op, int pos) {
        this(type, null, op, pos);
    }

    Token(TokenType type, BigDecimal value, int pos) {
        this(type, value, null, pos);
    }
    
    Token(TokenType type, BigDecimal value, Operator op, int pos) {
        if (type == null) {
            throw new IllegalArgumentException("Token type cannot be null");
        }
        if (pos < 0) {
            throw new IllegalArgumentException("Token position cannot be negative");
        }
        
        if (type == TokenType.NUMBER && value == null) {
            throw new IllegalArgumentException("Token of type NUMBER must have a non-null value");
        }
        if ((type == TokenType.OPERATOR || type == TokenType.LPAREN || type == TokenType.RPAREN) && value != null) {
            throw new IllegalArgumentException("Token of type OPERATOR, LPAREN, RPAREN must have a null value");
        }
        if (type == TokenType.OPERATOR && op == null) {
            throw new IllegalArgumentException("Token of type OPERATOR must have an non-null operator");
        }
        if ((type == TokenType.NUMBER || type == TokenType.LPAREN || type == TokenType.RPAREN) && op != null) {
            throw new IllegalArgumentException("Token of type NUMBER, LPAREN, RPAREN must have a null operator");
        }
        
        this.type = type;
        this.value = value;
        this.op = op;
        this.pos = pos;
    }
}