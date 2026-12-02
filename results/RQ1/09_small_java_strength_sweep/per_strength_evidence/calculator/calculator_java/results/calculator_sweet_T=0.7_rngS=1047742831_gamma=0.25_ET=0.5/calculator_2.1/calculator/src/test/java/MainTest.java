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
        assertEquals("2+3*4 = 14", history.get(history.size() - 1));
    }

    @Test
    void testEvaluateParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        List<String> history = Main.getHistory();
        assertEquals("(2+3)*4.5 = 22.5", history.get(history.size() - 1));
    }

    @Test
    void testErrorHandling() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2/0");
        });
        assertTrue(exception.getMessage().contains("Division by zero"));
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+a");
        });
        assertTrue(exception.getMessage().contains("Invalid character"));
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(2+3");
        });
        assertTrue(exception.getMessage().contains("Mismatched parentheses"));
        List<String> history = Main.getHistory();
        // History should only contain successful evaluations
        assertFalse(history.contains("2/0"));
        assertFalse(history.contains("2+a"));
        assertFalse(history.contains("(2+3"));
    }

    @Test
    void testHistoryManagement() {
        Main.clearHistory();
        Main.evaluate("3+3");
        Main.evaluate("3-3");
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("3+3 = 6", history.get(0));
        assertEquals("3-3 = 0", history.get(1));
        Main.clearHistory();
        history = Main.getHistory();
        assertTrue(history.isEmpty());
    }
}