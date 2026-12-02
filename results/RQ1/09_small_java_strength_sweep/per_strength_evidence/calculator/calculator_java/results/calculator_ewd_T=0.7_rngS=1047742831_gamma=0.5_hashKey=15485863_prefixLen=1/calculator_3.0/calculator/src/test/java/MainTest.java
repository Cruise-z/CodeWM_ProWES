import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.clearHistory(); // Ensure history is clean for each test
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
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2/0"), "Division by zero should throw IllegalArgumentException");
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2+*3"), "Malformed expression should throw IllegalArgumentException");
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(2+3"), "Mismatched parentheses should throw IllegalArgumentException");
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2+3)"), "Mismatched parentheses should throw IllegalArgumentException");
    }

    @Test
    public void testHistoryRecording() {
        Main.evaluate("7-3/2");
        List<String> history = Main.getHistory();
        assertTrue(history.contains("7-3/2 = 5.5"));
        assertEquals(1, history.size()); // Only the last valid evaluation should be in history
    }

    @Test
    public void testClearHistory() {
        Main.evaluate("2+3");
        Main.clearHistory();
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty(), "History should be cleared");
    }

    @Test
    public void testUnaryMinus() {
        BigDecimal result = Main.evaluate("-2+3");
        assertEquals(BigDecimal.ONE, result);
        List<String> history = Main.getHistory();
        assertTrue(history.contains("-2+3 = 1"));
    }

    @Test
    public void testMultipleExpressionsInHistory() {
        Main.evaluate("2+3");
        Main.evaluate("4*5");
        List<String> history = Main.getHistory();
        assertTrue(history.contains("2+3 = 5"));
        assertTrue(history.contains("4*5 = 20"));
        assertEquals(2, history.size());
    }
}