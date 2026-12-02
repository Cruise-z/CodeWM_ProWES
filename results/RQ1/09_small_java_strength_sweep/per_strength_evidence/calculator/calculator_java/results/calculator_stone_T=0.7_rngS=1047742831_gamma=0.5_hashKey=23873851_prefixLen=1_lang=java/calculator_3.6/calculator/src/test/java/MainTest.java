import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testOperatorPrecedence() {
        BigDecimal expectedResult = new BigDecimal("14");
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(expectedResult, result);

        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal expectedResult = new BigDecimal("22.5");
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(expectedResult, result);

        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }

    @Test
    public void testErrorAndHistory() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3/0");
        });
        assertEquals("Division by zero", exception.getMessage());

        List<String> history = Main.getHistory();
        assertEquals(2, history.size()); // No record of "3/0" as it threw an exception
    }

    @Test
    public void testClearHistory() {
        Main.evaluate("10/2");
        Main.evaluate("5-3");

        List<String> initialHistory = Main.getHistory();
        assertEquals(4, initialHistory.size());

        Main.clearHistory();
        List<String> clearedHistory = Main.getHistory();
        assertTrue(clearedHistory.isEmpty());
    }

    @Test
    public void testDeterministicDemo() {
        Main.main(new String[0]);

        List<String> history = Main.getHistory();
        // Expecting 3 successful evaluations and 1 error (division by zero)
        // However, since the division by zero exception in main() is caught and printed,
        // only successful evaluations will be recorded in history.
        assertEquals(5, history.size());

        // Verify the recorded history entries
        assertEquals("2+3*4 = 14", history.get(0));
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
        assertEquals("10/2 = 5", history.get(2));
        assertEquals("5-3 = 2", history.get(3));
        assertEquals("7*7 = 49", history.get(4));

        // Division by zero will not appear in history
    }
}