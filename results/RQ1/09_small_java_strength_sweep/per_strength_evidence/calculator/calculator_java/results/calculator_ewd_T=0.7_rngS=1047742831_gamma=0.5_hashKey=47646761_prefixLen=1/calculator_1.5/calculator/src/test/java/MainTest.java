import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.clearHistory();
    }

    @Test
    public void testOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(BigDecimal.valueOf(14), result);
        assertHistoryContains("2+3*4 = 14");
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(BigDecimal.valueOf(22.5), result);
        assertHistoryContains("(2+3)*4.5 = 22.5");
    }

    @Test
    public void testDivisionByZero() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });
        assertEquals("Division by zero at position 2", exception.getMessage());
        assertHistoryIsEmpty();
    }

    @Test
    public void testMalformedExpression() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1++2");
        });
        assertEquals("Invalid character at position 1", exception.getMessage());
        assertHistoryIsEmpty();
    }

    @Test
    public void testMismatchedParentheses() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(1+2");
        });
        assertEquals("Mismatched parentheses at position 3", exception.getMessage());
        assertHistoryIsEmpty();

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1+2)");
        });
        assertEquals("Mismatched parentheses at position 3", exception.getMessage());
        assertHistoryIsEmpty();
    }

    @Test
    public void testUnaryMinus() {
        BigDecimal result = Main.evaluate("-2+3");
        assertEquals(BigDecimal.valueOf(1), result);
        assertHistoryContains("-2+3 = 1");

        result = Main.evaluate("1+-2");
        assertEquals(BigDecimal.valueOf(-1), result);
        assertHistoryContains("1+-2 = -1");

        result = Main.evaluate("-(2+3)");
        assertEquals(BigDecimal.valueOf(-5), result);
        assertHistoryContains("-(2+3) = -5");
    }

    @Test
    public void testHistoryClearing() {
        Main.evaluate("2+2");
        Main.clearHistory();
        assertHistoryIsEmpty();
    }

    private void assertHistoryContains(String expectedEntry) {
        assertTrue(Main.getHistory().contains(expectedEntry), "History should contain: " + expectedEntry);
    }

    private void assertHistoryIsEmpty() {
        assertTrue(Main.getHistory().isEmpty(), "History should be empty");
    }
}