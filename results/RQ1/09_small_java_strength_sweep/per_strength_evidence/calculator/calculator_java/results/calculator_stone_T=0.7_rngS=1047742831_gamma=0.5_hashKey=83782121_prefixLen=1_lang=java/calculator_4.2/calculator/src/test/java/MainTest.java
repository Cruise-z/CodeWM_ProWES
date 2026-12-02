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
    public void testUnaryMinus() {
        BigDecimal result = Main.evaluate("-3+5");
        assertEquals(BigDecimal.valueOf(2), result, "-3+5 should evaluate to 2");
        assertHistoryContains("-3+5 = 2");

        result = Main.evaluate("-3*-5");
        assertEquals(BigDecimal.valueOf(15), result, "-3*-5 should evaluate to 15");
        assertHistoryContains("-3*-5 = 15");
    }

    @Test
    public void testDivisionByZero() {
        Exception exception = assertThrows(
            IllegalArgumentException.class,
            () -> Main.evaluate("1/0"),
            "1/0 should throw an IllegalArgumentException"
        );
        assertTrue(exception.getMessage().contains("division by zero"), "Exception message should contain 'division by zero'");
        assertEmptyHistory(); // No success history should be recorded
    }

    @Test
    public void testInvalidCharacters() {
        Exception exception = assertThrows(
            IllegalArgumentException.class,
            () -> Main.evaluate("2+3a"),
            "2+3a should throw an IllegalArgumentException"
        );
        assertTrue(exception.getMessage().contains("Unexpected token"), "Exception message should contain 'Unexpected token'");
        assertEmptyHistory(); // No success history should be recorded
    }

    @Test
    public void testMismatchedParentheses() {
        Exception exception = assertThrows(
            IllegalArgumentException.class,
            () -> Main.evaluate("(2+3*4"),
            "(2+3*4 should throw an IllegalArgumentException"
        );
        assertTrue(exception.getMessage().contains("Mismatched parentheses"), "Exception message should contain 'Mismatched parentheses'");
        assertEmptyHistory(); // No success history should be recorded
    }

    private void assertHistoryContains(String expected) {
        List<String> history = Main.getHistory();
        assertTrue(history.stream().anyMatch(entry -> entry.equals(expected)), "History should contain: " + expected);
    }

    private void assertEmptyHistory() {
        assertTrue(Main.getHistory().isEmpty(), "History should be empty");
    }
}