import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.util.List;

public class MainTest {

    @Test
    public void testMain() {
        // This test checks that Main.main does not throw exceptions and runs as expected.
        Main.main(new String[]{});
        List<String> history = Main.getHistory();
        assertEquals(3, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
        assertEquals("10/3 = 3.3333333333", history.get(2));
    }

    @Test
    public void testEvaluateOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(BigDecimal.valueOf(14), result);
        List<String> history = Main.getHistory();
        assertEquals("2+3*4 = 14", history.get(history.size() - 1));
    }

    @Test
    public void testEvaluateParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(BigDecimal.valueOf(22.5), result);
        List<String> history = Main.getHistory();
        assertEquals("(2+3)*4.5 = 22.5", history.get(history.size() - 1));
    }

    @Test
    public void testEvaluateErrorHandling() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("10/0");
        });
        assertEquals("Division by zero", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+*3");
        });
        assertTrue(exception.getMessage().startsWith("Invalid operator symbol"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(2+3*4");
        });
        assertEquals("Mismatched parentheses", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3*4)");
        });
        assertEquals("Mismatched parentheses", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2++3");
        });
        assertEquals("Invalid character '+' at position 2", exception.getMessage());

        List<String> history = Main.getHistory();
        assertFalse(history.contains("10/0 = "), "History should not contain failed evaluations");
        assertFalse(history.contains("2+*3 = "), "History should not contain failed evaluations");
        assertFalse(history.contains("(2+3*4 = "), "History should not contain failed evaluations");
        assertFalse(history.contains("2+3*4) = "), "History should not contain failed evaluations");
        assertFalse(history.contains("2++3 = "), "History should not contain failed evaluations");
    }

    @Test
    public void testHistoryManagement() {
        Main.clearHistory();
        assertEquals(0, Main.getHistory().size());

        Main.evaluate("1+2");
        Main.evaluate("3*4");
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("1+2 = 3", history.get(0));
        assertEquals("3*4 = 12", history.get(1));

        Main.clearHistory();
        assertEquals(0, Main.getHistory().size());
    }
}