import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    @BeforeEach
    public void setUp() {
        // Clear history before each test to ensure tests are independent
        Main.clearHistory();
    }

    @Test
    public void testOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(BigDecimal.valueOf(14), result);
        List<String> history = Main.getHistory();
        assertTrue(history.contains("2+3*4 = 14"));
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(BigDecimal.valueOf(22.5), result);
        List<String> history = Main.getHistory();
        assertTrue(history.contains("(2+3)*4.5 = 22.5"));
    }

    @Test
    public void testErrorHandling() {
        // Test division by zero
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("1/0"));

        // Test invalid character
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2+*3"));

        // Test mismatched parentheses
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(2+3"));

        // Ensure no history was recorded for these failed evaluations
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty());
    }

    @Test
    public void testHistoryRecording() {
        Main.evaluate("5-3");
        Main.evaluate("2+2");
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertTrue(history.contains("5-3 = 2"));
        assertTrue(history.contains("2+2 = 4"));
    }
}