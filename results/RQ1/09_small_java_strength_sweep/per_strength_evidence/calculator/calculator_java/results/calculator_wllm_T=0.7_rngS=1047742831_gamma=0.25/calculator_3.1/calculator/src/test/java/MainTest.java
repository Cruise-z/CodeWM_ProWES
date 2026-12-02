import static org.junit.jupiter.api.Assertions.*;
import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    @BeforeEach
    void setUp() {
        // Clear history before each test to ensure tests are independent
        Main.clearHistory();
    }

    @Test
    void testOperatorPrecedence() {
        // Expression with operator precedence
        String expression = "2+3*4";
        BigDecimal expected = new BigDecimal("14");

        // Evaluate the expression
        BigDecimal result = Main.evaluate(expression);

        // Check the result
        assertEquals(expected, result);

        // Check the history
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals(expression + " = " + result.toPlainString(), history.get(0));
    }

    @Test
    void testParenthesesAndDecimals() {
        // Expression with parentheses and decimals
        String expression = "(2+3)*4.5";
        BigDecimal expected = new BigDecimal("22.5");

        // Evaluate the expression
        BigDecimal result = Main.evaluate(expression);

        // Check the result
        assertEquals(expected, result);

        // Check the history
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals(expression + " = " + result.toPlainString(), history.get(0));
    }

    @Test
    void testErrorAndHistory() {
        // Expression with division by zero
        String invalidExpression = "5/0";

        // Check that the evaluation throws an exception
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate(invalidExpression);
        });

        // Check the exception message
        assertNotNull(exception.getMessage());
        assertTrue(exception.getMessage().contains("Division by zero"));

        // Check the history to ensure it did not record the failed evaluation
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty());
    }
}