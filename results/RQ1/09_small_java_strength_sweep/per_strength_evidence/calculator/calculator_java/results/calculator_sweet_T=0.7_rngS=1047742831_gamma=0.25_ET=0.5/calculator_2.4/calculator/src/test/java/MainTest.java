import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

class MainTest {

    @Test
    void testMainStartup() {
        // Call the main method to ensure it starts and returns without I/O or side effects
        Main.main(new String[]{});
    }

    @Test
    void testEvaluateOperatorPrecedence() {
        BigDecimal expected = new BigDecimal("14");
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(expected, result);
        List<String> history = Main.getHistory();
        assertEquals("2+3*4 = 14", history.get(history.size() - 1));
    }

    @Test
    void testEvaluateParenthesesAndDecimals() {
        BigDecimal expected = new BigDecimal("22.5");
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(expected, result);
        List<String> history = Main.getHistory();
        assertEquals("(2+3)*4.5 = 22.5", history.get(history.size() - 1));
    }

    @Test
    void testEvaluateDivisionByZero() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });
        assertTrue(exception.getMessage().contains("Division by zero"));
        List<String> history = Main.getHistory();
        // Ensure the failed evaluation is not recorded in history
        for (String entry : history) {
            assertFalse(entry.contains("1/0"));
        }
    }

    @Test
    void testClearHistory() {
        Main.evaluate("2+3");
        Main.evaluate("4*5");
        Main.clearHistory();
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty());
    }

    @Test
    void testGetHistory() {
        Main.evaluate("3-1");
        Main.evaluate("10/2");
        List<String> history = Main.getHistory();
        assertEquals("3-1 = 2", history.get(0));
        assertEquals("10/2 = 5", history.get(1));
    }
}