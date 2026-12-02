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
    void testCalculationHistory() {
        // Testing multiple successful evaluations
        Main.evaluate("3+3");
        Main.evaluate("3*3");
        Main.evaluate("(3+3)*3");

        // Verify history
        List<String> history = Main.getHistory();
        assertEquals(3, history.size());
        assertEquals("3+3 = 6", history.get(0));
        assertEquals("3*3 = 9", history.get(1));
        assertEquals("(3+3)*3 = 18", history.get(2));

        // Clearing history
        Main.clearHistory();
        // Verify history is empty after clearing
        assertTrue(Main.getHistory().isEmpty());
    }
}