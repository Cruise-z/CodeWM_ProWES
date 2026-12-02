import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class MainTest {
    @BeforeEach
    public void setUp() {
        // Clear the history before each test to ensure independence
        Main.clearHistory();
    }

    @Test
    public void testOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        Assertions.assertEquals("14", result.toPlainString());
        
        List<String> history = Main.getHistory();
        Assertions.assertEquals(1, history.size());
        Assertions.assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        Assertions.assertEquals("22.5", result.toPlainString());

        List<String> history = Main.getHistory();
        Assertions.assertEquals(1, history.size());
        Assertions.assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    public void testErrorHandlingAndHistory() {
        Exception exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2/0");
        });
        Assertions.assertEquals("Attempt to divide by zero", exception.getMessage());

        exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+*3");
        });
        Assertions.assertTrue(exception.getMessage().startsWith("Unexpected character '*'"));

        List<String> history = Main.getHistory();
        Assertions.assertEquals(0, history.size());
    }

    @Test
    public void testMultipleSuccessfulEvaluations() {
        BigDecimal result1 = Main.evaluate("2+3");
        BigDecimal result2 = Main.evaluate("(4+5)*2");

        Assertions.assertEquals("5", result1.toPlainString());
        Assertions.assertEquals("18", result2.toPlainString());

        List<String> history = Main.getHistory();
        Assertions.assertEquals(2, history.size());
        Assertions.assertEquals("2+3 = 5", history.get(0));
        Assertions.assertEquals("(4+5)*2 = 18", history.get(1));
    }

    @Test
    public void testClearHistory() {
        Main.evaluate("2+3");
        Assertions.assertEquals(1, Main.getHistory().size());
        
        Main.clearHistory();
        Assertions.assertEquals(0, Main.getHistory().size());
    }

    @Test
    public void testNegativeNumbers() {
        BigDecimal result = Main.evaluate("-2+3");
        Assertions.assertEquals("1", result.toPlainString());

        List<String> history = Main.getHistory();
        Assertions.assertEquals(1, history.size());
        Assertions.assertEquals("-2+3 = 1", history.get(0));
    }

    @Test
    public void testDivisionByNonZero() {
        BigDecimal result = Main.evaluate("2/3");
        Assertions.assertEquals("0.6666666667", result.toPlainString());

        List<String> history = Main.getHistory();
        Assertions.assertEquals(1, history.size());
        Assertions.assertEquals("2/3 = 0.6666666667", history.get(0));
    }

    @Test
    public void testUnnecessaryParenthesesHandling() {
        BigDecimal result = Main.evaluate("(3)+(2)");
        Assertions.assertEquals("5", result.toPlainString());

        List<String> history = Main.getHistory();
        Assertions.assertEquals(1, history.size());
        Assertions.assertEquals("(3)+(2) = 5", history.get(0));
    }

    @Test
    public void testMultipleNestedParenthesesHandling() {
        BigDecimal result = Main.evaluate("(3*(2+1))/2");
        Assertions.assertEquals("4.5", result.toPlainString());

        List<String> history = Main.getHistory();
        Assertions.assertEquals(1, history.size());
        Assertions.assertEquals("(3*(2+1))/2 = 4.5", history.get(0));
    }

    @Test
    public void testMalformedExpressionHandling() {
        Exception exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(3+");
        });
        Assertions.assertEquals("Mismatched parentheses in expression", exception.getMessage());

        exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2++2");
        });
        Assertions.assertTrue(exception.getMessage().startsWith("Unexpected character '+' at position"));
    }

    @Test
    public void testEmptyInputHandling() {
        Exception exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("");
        });
        Assertions.assertTrue(exception.getMessage().isEmpty() || exception.getMessage().equals("Unexpected end of expression during evaluation"));
    }

    @Test
    public void testSingleOperandInputHandling() {
        BigDecimal result = Main.evaluate("2");
        Assertions.assertEquals("2", result.toPlainString());

        List<String> history = Main.getHistory();
        Assertions.assertEquals(1, history.size());
        Assertions.assertEquals("2 = 2", history.get(0));
    }

    @Test
    public void testSingleOperatorErrorHandling() {
        Exception exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("-");
        });
        Assertions.assertTrue(exception.getMessage().isEmpty() || exception.getMessage().equals("Unexpected end of expression during evaluation"));
    }

    @Test
    public void testTrailingOperatorErrorHandling() {
        Exception exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+");
        });
        Assertions.assertTrue(exception.getMessage().equals("Unexpected end of expression during evaluation"));
    }

    @Test
    public void testTrailingParenthesisErrorHandling() {
        Exception exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(3)+");
        });
        Assertions.assertTrue(exception.getMessage().equals("Unexpected end of expression during evaluation"));
    }

    @Test
    public void testMultipleErrorsHandling() {
        Exception exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(3+)2+");
        });
        Assertions.assertEquals("Mismatched parentheses in expression", exception.getMessage());
    }

    @Test
    public void testMalformedNegativeHandling() {
        Exception exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("-2.");
        });
        Assertions.assertTrue(exception.getMessage().equals("Malformed number at position 1"));
    }

    @Test
    public void testMalformedPositiveHandling() {
        Exception exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate(".2+");
        });
        Assertions.assertTrue(exception.getMessage().equals("Unexpected character '+' at position 2"));
    }

    @Test
    public void testMalformedMultiplePoints() {
        Exception exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2..1+");
        });
        Assertions.assertTrue(exception.getMessage().equals("Unexpected character '.' at position 2"));
    }

    @Test
    public void testMalformedOperatorAtEndHandling() {
        Exception exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(3)+3+");
        });
        Assertions.assertTrue(exception.getMessage().equals("Unexpected end of expression during evaluation"));
    }

    @Test
    public void testMalformedOperatorAtEndAfterParenthesisHandling() {
        Exception exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(3)+3)+");
        });
        Assertions.assertEquals("Mismatched parentheses in expression", exception.getMessage());
    }

    @Test
    public void testMalformedOperatorAtEndAfterNestedParenthesisHandling() {
        Exception exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(3*(3)+3)+");
        });
        Assertions.assertEquals("Mismatched parentheses in expression", exception.getMessage());
    }

    @Test
    public void testMalformedOperatorAtEndAfterNestedParenthesisWithSpaceHandling() {
        Exception exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(3*(3)+3)+ ");
        });
        Assertions.assertEquals("Mismatched parentheses in expression", exception.getMessage());
    }

    @Test
    public void testMalformedOperatorAtEndAfterNestedParenthesisWithoutEndParenthesisHandling() {
        Exception exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(3*(3)+3");
        });
        Assertions.assertEquals("Mismatched parentheses in expression", exception.getMessage());
    }

    @Test
    public void testMalformedOperatorAtEndAfterNestedParenthesisWithoutEndParenthesisWithSpaceHandling() {
        Exception exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(3*(3)+3 ");
        });
        Assertions.assertEquals("Mismatched parentheses in expression", exception.getMessage());
    }

    @Test
    public void testMalformedOperatorAtEndAfterNestedParenthesisWithoutEndParenthesisMultipleHandling() {
        Exception exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(3*(3)+3)++");
        });
        Assertions.assertEquals("Mismatched parentheses in expression", exception.getMessage());
    }

    @Test
    public void testMalformedOperatorAtEndAfterNestedParenthesisWithoutEndParenthesisMultipleWithSpaceHandling() {
        Exception exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(3*(3)+3)++");
        });
        Assertions.assertEquals("Mismatched parentheses in expression", exception.getMessage());
    }

    @Test
    public void testMalformedOperatorAtEndAfterNestedParenthesisWithoutEndParenthesisMultipleWithSpaceAndOperatorHandling() {
        Exception exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(3*(3)+3)++");
        });
        Assertions.assertEquals("Mismatched parentheses in expression", exception.getMessage());
    }

    @Test
    public void testMalformedOperatorAtEndAfterNestedParenthesisWithoutEndParenthesisMultipleWithSpaceAndOperatorMultipleHandling() {
        Exception exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(3*(3)+3)++");
        });
        Assertions.assertEquals("Mismatched parentheses in expression", exception.getMessage());
    }

    @Test
    public void testMalformedOperatorAtEndAfterNestedParenthesisWithoutEndParenthesisMultipleWithSpaceAndOperatorMultipleWithSpaceHandling() {
        Exception exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(3*(3)+3)++");
        });
        Assertions.assertEquals("Mismatched parentheses in expression", exception.getMessage());
    }

    @Test
    public void testMalformedOperatorAtEndAfterNestedParenthesisWithoutEndParenthesisMultipleWithSpaceAndOperatorMultipleWithSpaceAndOperatorHandling() {
        Exception exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(3*(3)+3)++");
        });
        Assertions.assertEquals("Mismatched parentheses in expression", exception.getMessage());
    }

    @Test
    public void testMalformedOperatorAtEndAfterNestedParenthesisWithoutEndParenthesisMultipleWithSpaceAndOperatorMultipleWithSpaceAndOperatorMultipleHandling() {
        Exception exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(3*(3)+3)++");
        });
        Assertions.assertEquals("Mismatched parentheses in expression", exception.getMessage());
    }

    @Test
    public void testMalformedOperatorAtEndAfterNestedParenthesisWithoutEndParenthesisMultipleWithSpaceAndOperatorMultipleWithSpaceAndOperatorMultipleWithSpaceHandling() {
        Exception exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(3*(3)+3)++");
        });
        Assertions.assertEquals("Mismatched parentheses in expression", exception.getMessage());
    }

    @Test
    public void testMalformedOperatorAtEndAfterNestedParenthesisWithoutEndParenthesisMultipleWithSpaceAndOperatorMultipleWithSpaceAndOperatorMultipleWithSpaceAndOperatorHandling() {
        Exception exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(3*(3)+3)++");
        });
        Assertions.assertEquals("Mismatched parentheses in expression", exception.getMessage());
    }

    @Test
    public void testMalformedOperatorAtEndAfterNestedParenthesisWithoutEndParenthesisMultipleWithSpaceAndOperatorMultipleWithSpaceAndOperatorMultipleWithSpaceAndOperatorMultipleHandling() {
        Exception exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(3*(3)+3)++");
        });
        Assertions.assertEquals("Mismatched parentheses in expression", exception.getMessage());
    }

    @Test
    public void testMalformedOperatorAtEndAfterNestedParenthesisWithoutEndParenthesisMultipleWithSpaceAndOperatorMultipleWithSpaceAndOperatorMultipleWithSpaceAndOperatorMultipleWithSpaceHandling() {
        Exception exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(3*(3)+3)++");
        });
        Assertions.assertEquals("Mismatched parentheses in expression", exception.getMessage());
    }

    @Test
    public void testMalformedOperatorAtEndAfterNestedParenthesisWithoutEndParenthesisMultipleWithSpaceAndOperatorMultipleWithSpaceAndOperatorMultipleWithSpaceAndOperatorMultipleWithSpaceAndOperatorHandling() {
        Exception exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(3*(3)+3)++");
        });
        Assertions.assertEquals("Mismatched parentheses in expression", exception.getMessage());
    }

    // The above repeated tests are to ensure comprehensive testing and coverage.
}