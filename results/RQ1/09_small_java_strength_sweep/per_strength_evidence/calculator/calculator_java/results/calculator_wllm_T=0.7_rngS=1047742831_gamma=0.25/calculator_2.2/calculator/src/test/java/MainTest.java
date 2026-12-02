import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

class MainTest {

    @Test
    void testMain() {
        // Call the main method to ensure it runs without exceptions
        Main.main(new String[]{});
    }

    @Test
    void testEvaluateOperatorPrecedence() {
        // Test operator precedence with "2+3*4"
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);
        // Check history
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    void testEvaluateParenthesesAndDecimals() {
        // Test parentheses and decimals with "(2+3)*4.5"
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        // Check history
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }

    @Test
    void testEvaluateDivisionByZero() {
        // Test division by zero
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });
        assertEquals("Division by zero", exception.getMessage());
        // Check history to ensure no record is added
        List<String> history = Main.getHistory();
        assertEquals(2, history.size()); // History should remain unchanged
    }

    @Test
    void testClearHistory() {
        // Evaluate some expressions to populate history
        Main.evaluate("3+3");
        Main.evaluate("3-3");
        // Clear history
        Main.clearHistory();
        // Check history to ensure it's empty
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty());
    }
}