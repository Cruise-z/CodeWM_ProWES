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
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);
        List<String> history = Main.getHistory();
        assertTrue(history.contains("2+3*4 = 14"));
    }

    @Test
    void testEvaluateParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        List<String> history = Main.getHistory();
        assertTrue(history.contains("(2+3)*4.5 = 22.5"));
    }

    @Test
    void testErrorAndHistory() {
        // Test division by zero
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });
        assertEquals("Division by zero", exception.getMessage());
        // Ensure the failed evaluation is not recorded in history
        List<String> history = Main.getHistory();
        assertFalse(history.contains("1/0"));

        // Test invalid character
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3&4");
        });
        assertEquals("Invalid character '&' at position 3", exception.getMessage());
        // Ensure the failed evaluation is not recorded in history
        assertFalse(history.contains("2+3&4"));

        // Test malformed number
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3a");
        });
        assertEquals("Invalid number at position 3", exception.getMessage());
        // Ensure the failed evaluation is not recorded in history
        assertFalse(history.contains("2+3a"));

        // Test mismatched parentheses
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(2+3");
        });
        assertEquals("Mismatched parentheses", exception.getMessage());
        // Ensure the failed evaluation is not recorded in history
        assertFalse(history.contains("(2+3"));
    }

    @Test
    void testClearHistory() {
        Main.evaluate("3-(-2)");
        List<String> history = Main.getHistory();
        assertFalse(history.isEmpty());
        Main.clearHistory();
        history = Main.getHistory();
        assertTrue(history.isEmpty());
    }
}