import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Stack;
import java.util.regex.Pattern;

## src/main/java/Main.java
class Main {
    private static final MathContext DIVISION_MATH_CONTEXT = new MathContext(10, RoundingMode.HALF_UP);
    private static final Pattern DECIMAL_NUMBER_PATTERN = Pattern.compile("\\d*\\.\\d+|\\d+");
    
    private static final List<String> HISTORY = new ArrayList<>();

    public static BigDecimal evaluate(String expr) throws IllegalArgumentException {
        if (expr == null || expr.trim().isEmpty()) {
            throw new IllegalArgumentException("Expression cannot be null or empty.");
        }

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
        try {
            evaluate("2 + 3 * 4");
            evaluate("(2 + 3) * 4.5");
            evaluate("1 / 0");  // This will throw an IllegalArgumentException
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder currentNumber = new StringBuilder();
        int position = 0;

        while (position < input.length()) {
            char c = input.charAt(position);
            if (Character.isDigit(c) || (c == '.' && currentNumber.length() > 0 && !currentNumber.toString().contains("."))) {
                currentNumber.append(c);
            } else {
                if (currentNumber.length() > 0) {
                    try {
                        tokens.add(new Token(TokenType.NUMBER, new BigDecimal(currentNumber.toString()), null, position));
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException(String.format("Malformed number at %d", currentNumber));
                    }
                    currentNumber.setLength(0);
                }

                switch (c) {
                    case '+':
                    case '-':
                    case '*':
                    case '/':
                        tokens.add(new Token(TokenType.OPERATOR, BigDecimal.ZERO, Operator.forName(c), position));
                        break;
                    case '(':
                        tokens.add(new Token(TokenType.LPAREN, BigDecimal.ZERO, null, position));
                        break;
                    case ')':
                        tokens.add(new Token(TokenType.RPAREN, BigDecimal.ZERO, null, position));
                        break;
                    case ' ':
                        // ignore whitespaces
                        break;
                    default:
                        throw new IllegalArgumentException(String.format("Unexpected character at %d", position));
                }
            }
            position++;
        }

        if (currentNumber.length() > 0) {
            try {
                tokens.add(new Token(TokenType.NUMBER, new BigDecimal(currentNumber.toString()), null, position));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException(String.format("Malformed number at %d", currentNumber));
            }
        }

        return tokens;
    }

    private static boolean isUnaryMinus(Token prev, char currentChar) {
        return currentChar == '-' &&
                (prev == null ||
                prev.type == TokenType.LPAREN ||
                prev.type == TokenType.OPERATOR);
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        List<Token> outputQueue = new ArrayList<>();
        Stack<Token> operatorStack = new Stack<>();

        for (Token token : tokens) {
            if (token.type == TokenType.NUMBER) {
                outputQueue.add(token);
            } else if (token.type == TokenType.OPERATOR) {
                while (!operatorStack.isEmpty()) {
                    Token o2 = operatorStack.peek();
                    if (((Operator)o2.op).leftAssociative && 
                        ((Operator)o2.op).precedence >= token.op.precedence ||
                       (!((Operator)o2.op).leftAssociative && 
                        ((Operator)o2.op).precedence > token.op.precedence)) {
                        outputQueue.add(operatorStack.pop());
                    } else {
                        break;
                    }
                }
                operatorStack.push(token);
            } else if (token.type == TokenType.LPAREN) {
                operatorStack.push(token);
            } else if (token.type == TokenType.RPAREN) {
                while (!operatorStack.isEmpty() && operatorStack.peek().type != TokenType.LPAREN) {
                    outputQueue.add(operatorStack.pop());
                }
                if (!operatorStack.isEmpty() && operatorStack.peek().type == TokenType.LPAREN) {
                    operatorStack.pop(); // discard left parenthesis
                } else {
                    throw new IllegalArgumentException(String.format("Mismatched parenthesis at %d", token.pos));
                }
            } else {
                throw new UnsupportedOperationException("Unexpected token type: " + token.type);
            }
        }

        while (!operatorStack.isEmpty()) {
            if (operatorStack.peek().type == TokenType.LPAREN) {
                throw new IllegalArgumentException(String.format("Mismatched parenthesis at %d", tokens.get(tokens.size() - 1).pos));
            } else {
                outputQueue.add(operatorStack.pop());
            }
        }

        return outputQueue;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Stack<BigDecimal> evaluationStack = new Stack<>();

        for (Token token : rpn) {
            if (token.type == TokenType.NUMBER) {
                evaluationStack.push(token.value);
            } else if (token.type == TokenType.OPERATOR) {
                BigDecimal b;
                BigDecimal a = evaluationStack.empty() ? BigDecimal.ZERO : evaluationStack.pop(); 

                if (((Operator) token.op) != Operator.MINUS || a.compareTo(BigDecimal.ZERO) != 0) {  // Check for unary minus
                    if (evaluationStack.empty()) throw new IllegalStateException("Stack empty during evaluation, malformed tokens.");
                    
                    b = evaluationStack.pop(); 
                } else {  // Handle unary minus by pushing negative a
                    evaluationStack.push(a.multiply(BigDecimal.valueOf(-1)));
                    continue;  
                }

                switch ((Operator) token.op) {
                    case PLUS: 
                        evaluationStack.push(a.add(b)); 
                        break; 
                    case MINUS: 
                        evaluationStack.push(b.subtract(a)); 
                        break; 
                    case MULTIPLY: 
                        evaluationStack.push(a.multiply(b)); 
                        break; 
                    case DIVIDE: 
                        if (a.equals(BigDecimal.ZERO)) {
                            throw new IllegalArgumentException(String.format("Cannot divide by zero at %d", token.pos));
                        } 
                        evaluationStack.push(divide(b, a)); 
                        break; 
                    default:
                        throw new UnsupportedOperationException("Unexpected operator type: " + token.op.symbol);
                }
            } else {  // should only have operators, LP and RP aren't allowed here
                throw new UnsupportedOperationException("Unexpected token type: " + token.type);
            } 
        } 
         
        if (!evaluationStack.isEmpty()) {
           throw new IllegalStateException(
                String.format("Evaluation stack size too high: %d. Malformed tokens.", 
                                evaluationStack.size()));
         } else {  // Under normal execution stack should be size==1
           throw new IllegalStateException(
                String.format("Evaluation stack size too low: %d. Malformed tokens.", 
                                evaluationStack.size()));
         } 
         
        return !evaluationStack.isEmpty() ? evaluationStack.peek(): BigDecimal.ZERO;
    }  

    private static BigDecimal divide(BigDecimal numerator, BigDecimal denominator) {
        return numerator.divide(denominator, DIVISION_MATH_CONTEXT);
    }  

    private enum Token {
        public final TokenType type;
        public final BigDecimal value;
        public final Operator op;
        public final int pos;

        public Token(TokenType t, BigDecimal v, Operator o, int p) { type=t; value=v; op=o; pos=p;}
    }  

    private enum TokenType {
        NUMBER,
        OPERATOR,
        LPAREN,
        RPAREN,
    }  

    private enum Operator {
        PLUS('+', 0),
        MINUS('-', 0),
        MULTIPLY('*', 1),
        DIVIDE('/', 1);  

        public final char symbol;
        public final int precedence;
        public final boolean leftAssociative = true; 

        private Operator(char symbol, int precedence) { this.symbol=symbol; this.precedence = precedence;}

        public static Operator forName(char symbol) {            
            for (Operator o: Arrays.asList(VALUES())) {
                if (symbol==o.symbol)
                    return o;
            } 
            throw new UnsupportedOperationException("Unexpected operator character: "+symbol+" not in "+Arrays.asList(VALUES()));
         } 
     }  
}