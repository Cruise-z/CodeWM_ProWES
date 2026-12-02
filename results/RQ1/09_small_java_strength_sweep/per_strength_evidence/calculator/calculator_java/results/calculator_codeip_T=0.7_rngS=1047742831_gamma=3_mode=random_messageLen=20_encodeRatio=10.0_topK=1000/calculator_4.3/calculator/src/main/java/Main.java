
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

class Main {
    private static final List<String> HISTORY = new ArrayList<>();

    // Public API methods
    public static BigDecimal evaluate(String expr) throws IllegalArgumentException {
        List<Token> tokens = tokenize(expr);
        List<Token> rpn = toRPN(tokens);
        BigDecimal result = evalRPN(rpn);
        HISTORY.add(expr + " = " + result.toPlainString());
        return result;
    }

    public static List<String> getHistory() {
        return new ArrayList<>(HISTORY);
    }

    public static void clearHistory() {
        HISTORY.clear();
    }

    // Runtime entry point
    public static void main(String[] args) {
        try {
            evaluate("2 + 3 * 4");
            evaluate("(2 + 3) * 4.5");
        } catch (IllegalArgumentException e) {
            // Handle potential illegal argument exception
            e.printStackTrace();
        }
    }

    // Helper methods for tokenization, shunting-yard parser, RPN evaluation
    private static List<Token> tokenize(String input) throws IllegalArgumentException {
        List<Token> tokens = new ArrayList<>();
        StringBuilder number = new StringBuilder();
        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);

            if (Character.isDigit(ch) || ch == '.') {
                number.append(ch);
                continue;
            }

            if (number.length() > 0) {
                tokens.add(new Token(TokenType.NUMBER, new BigDecimal(number.toString())));
                number.setLength(0);
            }

            if (ch == '+' || ch == '-' || ch == '*' || ch == '/') {
                tokens.add(createOperatorToken(ch, i));
            } else if (ch == '(') {
                tokens.add(new Token(TokenType.LPAREN, null));
            } else if (ch == ')') {
                tokens.add(new Token(TokenType.RPAREN, null));
            } else if (!Character.isWhitespace(ch)) {
                throw new IllegalArgumentException(
                        String.format("Invalid character '%c' at position %d", ch, i));
            }
        }

        if (number.length() > 0) {
            tokens.add(new Token(TokenType.NUMBER, new BigDecimal(number.toString())));
        }

        return tokens;
    }

    private static Operator createOperatorToken(char op, int pos) {
        switch (op) {
            case '+':
                return new Operator(Operator.PLUS, op, 1, true);
            case '-':
                return new Operator(Operator.MINUS, op, 1, true);
            case '*':
                return new Operator(Operator.MULTIPLY, op, 2, true);
            case '/':
                return new Operator(Operator.DIVIDE, op, 2, true);
            default:
                throw new IllegalArgumentException(
                        String.format("Invalid operator '%c' at position %d", op, pos));
        }
    }

    private static List<Token> toRPN(List<Token> tokens) throws IllegalArgumentException {
        Deque<Token> stack = new ArrayDeque<>();
        List<Token> output = new ArrayList<>();

        for (Token token : tokens) {
            if (token.type == TokenType.NUMBER) {
                output.add(token);
            } else if (token.type == TokenType.LPAREN) {
                stack.push(token);
            } else if (token.type == TokenType.RPAREN) {
                while (!stack.isEmpty() && stack.peek().type != TokenType.LPAREN) {
                    output.add(stack.pop());
                }
                stack.pop();
            } else if (token.type == TokenType.OPERATOR) {
                while (!stack.isEmpty() && precedenceOf(stack.peek()) >= precedenceOf(token.op)) {
                    output.add(stack.pop());
                }
                stack.push(token);
            }
        }

        while (!stack.isEmpty()) {
            Token t = stack.pop();
            if (t.type == TokenType.LPAREN) {
                throw new IllegalArgumentException(
                        String.format("Mismatched parentheses at position %d", t.pos));
            }
            output.add(t);
        }

        return output;
    }

    private static BigDecimal evalRPN(List<Token> rpn) throws IllegalArgumentException {
        Deque<BigDecimal> stack = new ArrayDeque<>();

        for (Token token : rpn) {
            if (token.type == TokenType.NUMBER) {
                stack.push(token.value);
            } else {
                BigDecimal b = popOperand(stack, token);
                BigDecimal a = popOperand(stack, token);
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
                        throw new UnsupportedOperationException("Unsupported operator: " + token.op.symbol);
                }
                stack.push(result);
            }
        }

        return stack.pop();
    }

    private static BigDecimal popOperand(Deque<BigDecimal> stack, Token token) throws IllegalArgumentException {
        if (stack.isEmpty()) {
            throw new IllegalArgumentException(
                    String.format("Missing operand for operator '%c' at position %d", token.op.symbol, token.pos));
        }
        return stack.pop();
    }

    private static BigDecimal divide(BigDecimal a, BigDecimal b) throws IllegalArgumentException {
        if (b.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException(
                    "Division by zero detected at position " +
                    Arrays.toString(HISTORY.toArray(new String[0])));
        }
        return a.divide(b, 10, RoundingMode.HALF_UP);
    }

    // Helper inner class and enum definitions
    private static class Token {
        TokenType type;
        BigDecimal value;
        Operator op;
        int pos;

        Token(TokenType type, BigDecimal value) {
            this(type, null, null, -1);
            this.value = value;
        }

        Token(Token op, int pos) {
            this(op.type, null, op, pos);
        }

        Token(TokenType type, Operator op, int pos) {
            this(type, null, op, pos);
        }

        Token(TokenType type, BigDecimal value, Operator op, int pos) {
            if (type != TokenType.NUMBER && type != TokenType.LPAREN &&
                type != TokenType.RPAREN && type != TokenType.OPERATOR)
                throw new IllegalArgumentException("Invalid token type: " + type);
            
            if (type != TokenType.NUMBER && value != null)
                throw new IllegalArgumentException(
                        String.format("Value '%s' provided for non-NUMBER token", value));

            if ((type != TokenType.OPERATOR && type != TokenType.LPAREN &&
                 type != TokenType.RPAREN) && op != null)
                throw new IllegalArgumentException(
                        String.format("Operator '%s' provided for non-OPERATOR token", op));

            if ((type != TokenType.LPAREN &&
                 type != TokenType.RPAREN &&
                 type != TokenType.NUMBER &&
                 type != TokenType.OPERATOR && type.pos < 0))
                throw new IllegalArgumentException(
                        String.format("Invalid token position: %s, pos: %s", token.type, pos));

            this.type = type;
            this.value = value;
            this.op = op;
            this.pos = pos;
        }
        
        @Override
        public String toString() {
            if(type == TokenType.NUMBER) 
               return value != null? String.format("NUMBER (%s) at position: %s", value,pos): "UNDEFINED";
            else if(type == TokenType.LPAREN)
               return "(";
            else if(type == TokenType.RPAREN)
               return ")";
            else  
              return op != null? String.format("%s at position: %s", op,pos): "UNDEFINED";
                
        }
    }

    private static enum TokenType {
        NUMBER,
        OPERATOR,
        LPAREN,
        RPAREN
    }

    private static class Operator {
        public static Operator PLUS    = new Operator('+',  1, true);
        public static Operator MINUS   = new Operator('-',  1, true);
        public static Operator MULTIPLY= new Operator('*',  2, true);
        public static Operator DIVIDE  = new Operator('/',  2, true);

        public char symbol;
        public int precedence;
        public boolean leftAssociative;

        Operator(char symbol, int precedence, boolean leftAssociative){
           if(precedence <= 0) 
               throw new IllegalArgumentException(
                        String.format("Precedence '%d'", precedence));
           
          this.symbol=symbol;
          this.precedence=precedence;
          this.leftAssociative=leftAssociative;  
        }

       @Override
       public String toString() {
          return new String(Character.toString(symbol));
       }     
     }

    private static int precedenceOf(Operator op) {
        return op != null? op.precedence: Integer.MIN_VALUE;
    }

}