import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

class MainTest {

    @Test
    void testBasicOperatorPrecedence() {
        try {
            BigDecimal result = Main.evaluate("2+3*4");
            assertEquals(BigDecimal.valueOf(14), result, "Expected result of 2+3*4 is 14");
        } catch (IllegalArgumentException e) {
            fail("Unexpected exception: " + e.getMessage());
        }

        List<String> history = Main.getHistory();
        assertEquals(1, history.size(), "History should have 1 entry");
        assertEquals("2+3*4 = 14", history.get(0), "History entry is incorrect");
    }

    @Test
    void testParenthesesAndDecimals() {
        try {
            BigDecimal result = Main.evaluate("(2+3)*4.5");
            assertEquals(BigDecimal.valueOf(22.5), result, "Expected result of (2+3)*4.5 is 22.5");
        } catch (IllegalArgumentException e) {
            fail("Unexpected exception: " + e.getMessage());
        }

        List<String> history = Main.getHistory();
        assertEquals(2, history.size(), "History should have 2 entries");
        assertEquals("(2+3)*4.5 = 22.5", history.get(1), "History entry is incorrect");
    }

    @Test
    void testUnaryMinus() {
        try {
            BigDecimal result = Main.evaluate("-3+5");
            assertEquals(BigDecimal.valueOf(2), result, "Expected result of -3+5 is 2");
        } catch (IllegalArgumentException e) {
            fail("Unexpected exception: " + e.getMessage());
        }

        List<String> history = Main.getHistory();
        assertEquals(3, history.size(), "History should have 3 entries");
        assertEquals("-3+5 = 2", history.get(2), "History entry is incorrect");
    }

    @Test
    void testErrorReporting() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2/0");
        });
        assertEquals("Division by zero at position 1", exception.getMessage(), "Expected exception message mismatch");

        List<String> history = Main.getHistory();
        assertEquals(3, history.size(), "History should not contain failed evaluation");
    }

    @Test
    void testClearHistory() {
        try {
            Main.evaluate("1+1");
        } catch (IllegalArgumentException e) {
            fail("Unexpected exception: " + e.getMessage());
        }

        Main.clearHistory();

        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty(), "History should be cleared");
    }
}