import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testMainStartup() {
        // Call the main method to ensure it starts and returns without side effects
        Main.main(new String[]{});
    }

    @Test
    void testEvaluateOperatorPrecedence() {
        // Test simple operation with correct precedence
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);
        // Verify history
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    void testEvaluateParenthesesAndDecimals() {
        // Test expression with parentheses and decimal
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        // Verify history
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }

    @Test
    void testErrorHandling() {
        // Test division by zero
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("1/0"));
        // Verify no addition to history on error
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());

        // Test invalid character
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2+*3"));
        // Verify no addition to history on error
        assertEquals(2, history.size());

        // Test malformed number
        assertThrows(NumberFormatException.class, () -> Main.evaluate("2+.3"));
        // Verify no addition to history on error
        assertEquals(2, history.size());

        // Test mismatched parentheses
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(2+3)*)"));
        // Verify no addition to history on error
        assertEquals(2, history.size());
    }

    @Test
    void testClearHistory() {
        // Evaluate some expressions to populate history
        Main.evaluate("2+3");
        Main.evaluate("3*5");
        // Clear history
        Main.clearHistory();
        // Verify history is empty
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty());
    }
}