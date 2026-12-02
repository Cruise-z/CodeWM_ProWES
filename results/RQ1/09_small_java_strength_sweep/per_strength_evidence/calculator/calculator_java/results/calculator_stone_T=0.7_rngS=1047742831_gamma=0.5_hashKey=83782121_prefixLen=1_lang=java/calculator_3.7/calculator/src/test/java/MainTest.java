import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setup() {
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
        assertNoNewHistoryEntry("1/0"); // Division error does not add entry to history
    }

    @Test
    public void testInvalidCharacters() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3*a");
        });
        assertEquals("Invalid expression: Invalid character at position 5", exception.getMessage());
        assertNoNewHistoryEntry("2+3*a"); // Invalid character does not add entry to history
    }

    private void assertHistoryContains(String expected) {
        List<String> history = Main.getHistory();
        assertTrue(history.contains(expected), "History should contain: " + expected);
    }

    private void assertNoNewHistoryEntry(String expr) {
        List<String> historyBefore = Main.getHistory();
        try {
            Main.evaluate(expr);
        } catch (Exception ignored) {
        }
        List<String> historyAfter = Main.getHistory();
        assertEquals(historyBefore, historyAfter, "History should not contain new entry for invalid expression: " + expr);
    }
}