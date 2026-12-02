import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }

    @Test
    public void testErrorAndHistory() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("10/0");
        });
        assertEquals("Division by zero", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("abc");
        });
        assertTrue(exception.getMessage().contains("Invalid character"));

        List<String> history = Main.getHistory();
        assertEquals(2, history.size()); // No failed evaluations should be recorded in history
    }

    @Test
    public void testUnaryMinus() {
        BigDecimal result = Main.evaluate("-5+3");
        assertEquals(new BigDecimal("-2"), result);
        historyContains("testUnaryMinus", "-5+3 = -2");

        result = Main.evaluate("3--2");
        assertEquals(new BigDecimal("5"), result);
        historyContains("testUnaryMinus", "3--2 = 5");
    }

    private void historyContains(String testCaseName, String expectedEntry) {
        List<String> history = Main.getHistory();
        boolean found = false;
        for (String entry : history) {
            if (entry.equals(expectedEntry)) {
                found = true;
                break;
            }
        }
        assertTrue(found, testCaseName + " did not find expected history entry: " + expectedEntry);
    }

    @Test
    public void testClearHistory() {
        Main.clearHistory();
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty(), "History should be empty after clearHistory()");
    }
}