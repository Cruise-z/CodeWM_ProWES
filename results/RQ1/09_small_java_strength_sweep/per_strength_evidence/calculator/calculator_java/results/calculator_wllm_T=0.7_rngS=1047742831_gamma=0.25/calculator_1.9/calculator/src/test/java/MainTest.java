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
        // Verify history
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    void testEvaluateParenthesesAndDecimals() {
        // Test parentheses and decimals with "(2+3)*4.5"
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        // Verify history
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }

    @Test
    void testEvaluateErrorAndHistory() {
        // Test division by zero
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });
        assertEquals("Division by zero", exception.getMessage());

        // Test invalid character
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+*3");
        });
        assertEquals("Invalid character '*' at position 2", exception.getMessage());

        // Test malformed number
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+.3");
        });
        assertEquals("Invalid number format", exception.getMessage());

        // Verify history only contains successful evaluations
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
    }

    @Test
    void testClearHistory() {
        // Add an entry to history
        Main.evaluate("3-(-2)");

        // Clear history
        Main.clearHistory();

        // Verify history is empty
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty());
    }
}