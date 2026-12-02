import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @BeforeEach
    void setUp() {
        // Clear history before each test to ensure tests are independent
        Main.clearHistory();
    }

    @Test
    void testOperatorPrecedence() {
        // Testing 2 + 3 * 4, which should result in 14
        BigDecimal expected = new BigDecimal("14");
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(expected, result);
        // Verify history
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    void testParenthesesAndDecimals() {
        // Testing (2 + 3) * 4.5, which should result in 22.5
        BigDecimal expected = new BigDecimal("22.5");
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(expected, result);
        // Verify history
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    void testErrorHandling() {
        // Testing division by zero
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("3/0"));
        // Verify no history was added for failed evaluation
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty());

        // Testing invalid character
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("3$4"));
        // Verify no history was added for failed evaluation
        assertTrue(history.isEmpty());

        // Testing mismatched parentheses
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(3+4"));
        // Verify no history was added for failed evaluation
        assertTrue(history.isEmpty());
    }

    @Test
    void testHistoryRecording() {
        // Testing multiple successful evaluations
        Main.evaluate("2+3");
        Main.evaluate("3*5");
        Main.evaluate("(4/2)+1");

        // Verify history
        List<String> history = Main.getHistory();
        assertEquals(3, history.size());
        assertEquals("2+3 = 5", history.get(0));
        assertEquals("3*5 = 15", history.get(1));
        assertEquals("(4/2)+1 = 3", history.get(2));

        // Testing clearing history
        Main.clearHistory();
        history = Main.getHistory();
        assertTrue(history.isEmpty());
    }
}