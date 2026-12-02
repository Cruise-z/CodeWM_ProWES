
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.util.List;

public class MainTest {

    @Test
    public void testMain() {
        // This method calls the main method to ensure it runs without exceptions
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
        assertEquals("2+3*4 = 14", history.get(0)); // From previous test
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }

    @Test
    public void testEvaluateDivisionByZero() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });
        assertEquals("Division by zero", exception.getMessage());

        List<String> history = Main.getHistory();
        assertEquals("2+3*4 = 14", history.get(0)); // From previous tests
        assertEquals("(2+3)*4.5 = 22.5", history.get(1)); // From previous tests
        assertEquals(2, history.size()); // Ensure no history entry for failed operation
    }

    @Test
    public void testClearHistory() {
        Main.evaluate("5+5");
        List<String> initialHistory = Main.getHistory();
        assertEquals(1, initialHistory.size());
        assertEquals("5+5 = 10", initialHistory.get(0));

        Main.clearHistory();
        List<String> clearedHistory = Main.getHistory();
        assertTrue(clearedHistory.isEmpty());
    }
}