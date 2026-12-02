import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

class MainTest {

    @Test
    void testMain() {
        // Call the main method to ensure it runs without exceptions
        Main.main(new String[]{});
        // Verify that the history is empty after the main method call
        assertTrue(Main.getHistory().isEmpty(), "History should be empty after main method call");
    }

    @Test
    void testEvaluateOperatorPrecedence() {
        // Test simple expression with operator precedence
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result, "2+3*4 should equal 14");
        // Verify history
        List<String> history = Main.getHistory();
        assertEquals(1, history.size(), "History should contain one entry");
        assertEquals("2+3*4 = 14", history.get(0), "History entry should match '2+3*4 = 14'");
    }

    @Test
    void testEvaluateParenthesesAndDecimals() {
        // Test expression with parentheses and decimals
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result, "(2+3)*4.5 should equal 22.5");
        // Verify history
        List<String> history = Main.getHistory();
        assertEquals(2, history.size(), "History should contain two entries");
        assertEquals("(2+3)*4.5 = 22.5", history.get(1), "History entry should match '(2+3)*4.5 = 22.5'");
    }

    @Test
    void testEvaluateDivisionByZero() {
        // Test division by zero
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("10/0");
        });
        assertEquals("Division by zero", exception.getMessage(), "Exception message should be 'Division by zero'");
        // Verify history - no new entry should be added for failed evaluation
        List<String> history = Main.getHistory();
        assertEquals(2, history.size(), "History should still contain two entries");
    }

    @Test
    void testClearHistory() {
        // Evaluate some expressions to populate history
        Main.evaluate("2+3*4");
        Main.evaluate("(2+3)*4.5");
        // Clear history
        Main.clearHistory();
        // Verify history is empty
        assertTrue(Main.getHistory().isEmpty(), "History should be empty after clearing");
    }
}