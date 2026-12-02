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
        assertEquals(BigDecimal.valueOf(14.0), result);

        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertTrue(history.contains("2+3*4 = 14"));
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(BigDecimal.valueOf(22.5), result);

        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertTrue(history.contains("(2+3)*4.5 = 22.5"));
    }

    @Test
    public void testErrorHandling() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2+3/0"), "Attempt to divide by zero");
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2+3*("), "Mismatched parentheses");

        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // History should only record successful evaluations
    }

    @Test
    public void testHistoryRecording() {
        BigDecimal result1 = Main.evaluate("7-3/2");
        BigDecimal result2 = Main.evaluate("(4+5)*3");
        assertEquals(BigDecimal.valueOf(5.5).setScale(10, java.math.RoundingMode.HALF_UP), result1);
        assertEquals(BigDecimal.valueOf(27.0), result2);

        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertTrue(history.contains("7-3/2 = 5.5"));
        assertTrue(history.contains("(4+5)*3 = 27"));
    }
}