import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.clearHistory(); // Ensure history is clear before each test
    }

    @Test
    public void testEvaluateOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    public void testEvaluateParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    public void testErrorReporting() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("10/0");
        });
        assertTrue(exception.getMessage().contains("Division by zero"));
        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // No record of failed evaluation
    }

    @Test
    public void testUnaryMinusHandling() {
        BigDecimal result = Main.evaluate("-5 + 3");
        assertEquals(new BigDecimal("-2"), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("-5 + 3 = -2", history.get(0));
    }

    @Test
    public void testMultipleEvaluations() {
        Main.evaluate("2 + 3");
        Main.evaluate("4 * 5");
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("2 + 3 = 5", history.get(0));
        assertEquals("4 * 5 = 20", history.get(1));
    }

    @Test
    public void testClearHistory() {
        Main.evaluate("1 + 1");
        Main.clearHistory();
        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // History should be empty after clearing
    }
}