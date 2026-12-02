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
    public void testBasicPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result, "2+3*4 should evaluate to 14");
        assertHistoryContains("2+3*4 = 14");
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result, "(2+3)*4.5 should evaluate to 22.5");
        assertHistoryContains("(2+3)*4.5 = 22.5");
    }

    @Test
    public void testDivisionByZero() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });
        assertEquals("Division by zero", exception.getMessage(), "Division by zero should throw an IllegalArgumentException with message 'Division by zero'");
        assertHistoryIsEmpty();
    }

    @Test
    public void testUnaryMinus() {
        BigDecimal result = Main.evaluate("-2+3");
        assertEquals(new BigDecimal("1"), result, "-2+3 should evaluate to 1");
        assertHistoryContains("-2+3 = 1");
    }

    @Test
    public void testMultipleOperations() {
        BigDecimal result = Main.evaluate("3+5*2-(3*10)");
        assertEquals(new BigDecimal("-22"), result, "3+5*2-(3*10) should evaluate to -22");
        assertHistoryContains("3+5*2-(3*10) = -22");
    }

    private void assertHistoryContains(String expected) {
        List<String> history = Main.getHistory();
        assertTrue(history.contains(expected), "History should contain: " + expected);
    }

    private void assertHistoryIsEmpty() {
        assertTrue(Main.getHistory().isEmpty(), "History should be empty");
    }
}