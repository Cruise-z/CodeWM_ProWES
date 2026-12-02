
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.util.List;

public class MainTest {

    @Test
    public void testMain() {
        // This method calls the main method to ensure it runs without errors
        Main.main(new String[]{});
    }

    @Test
    public void testEvaluateOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(BigDecimal.valueOf(14), result);
        List<String> history = Main.getHistory();
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    public void testEvaluateParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(BigDecimal.valueOf(22.5), result.setScale(10, BigDecimal.ROUND_HALF_UP));
        List<String> history = Main.getHistory();
        assertEquals("2+3*4 = 14", history.get(0)); // From the previous test
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }

    @Test
    public void testEvaluateErrorHandling() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });
        assertEquals("Division by zero at position 3", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1+2)(");
        });
        assertEquals("Mismatched parentheses at position 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1&2");
        });
        assertEquals("Invalid character at position 1: &", exception.getMessage());

        List<String> history = Main.getHistory();
        assertEquals("2+3*4 = 14", history.get(0)); // From the previous tests
        assertEquals("(2+3)*4.5 = 22.5", history.get(1)); // From the previous tests
    }

    @Test
    public void testHistoryOperations() {
        Main.clearHistory();
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty());

        Main.evaluate("10+20");
        history = Main.getHistory();
        assertEquals("10+20 = 30", history.get(0));

        Main.clearHistory();
        history = Main.getHistory();
        assertTrue(history.isEmpty());
    }
}