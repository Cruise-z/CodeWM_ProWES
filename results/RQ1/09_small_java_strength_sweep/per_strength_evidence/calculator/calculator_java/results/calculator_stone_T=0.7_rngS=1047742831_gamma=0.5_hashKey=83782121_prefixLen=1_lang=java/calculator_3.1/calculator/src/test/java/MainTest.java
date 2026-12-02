import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.clearHistory(); // Clear history before each test
    }

    @Test
    public void testBasicOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(BigDecimal.valueOf(14), result, "2+3*4 should evaluate to 14");
        assertHistoryContains("2+3*4 = 14");
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(BigDecimal.valueOf(22.5), result, "(2+3)*4.5 should evaluate to 22.5");
        assertHistoryContains("(2+3)*4.5 = 22.5");
    }

    @Test
    public void testDivisionByZero() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });
        assertEquals("Invalid expression: Division by zero", exception.getMessage());
        assertHistoryIsEmpty();
    }

    @Test
    public void testGetHistory() {
        Main.evaluate("5+5");
        Main.evaluate("10-2");

        List<String> history = Main.getHistory();
        assertEquals(2, history.size(), "History should contain two entries");
        assertEquals("5+5 = 10", history.get(0));
        assertEquals("10-2 = 8", history.get(1));
    }

    @Test
    public void testClearHistory() {
        Main.evaluate("1+1");
        Main.clearHistory();

        assertTrue(Main.getHistory().isEmpty(), "History should be empty after clearing");
    }

    private void assertHistoryContains(String expectedEntry) {
        assertTrue(Main.getHistory().contains(expectedEntry), "History should contain the entry: " + expectedEntry);
    }

    private void assertHistoryIsEmpty() {
        assertTrue(Main.getHistory().isEmpty(), "History should be empty");
    }
}