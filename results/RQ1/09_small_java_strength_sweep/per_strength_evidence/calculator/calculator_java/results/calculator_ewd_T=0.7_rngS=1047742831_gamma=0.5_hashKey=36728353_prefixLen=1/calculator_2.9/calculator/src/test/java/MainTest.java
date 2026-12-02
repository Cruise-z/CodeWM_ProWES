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
        BigDecimal result = Main.evaluate("2 + 3 * 4");
        assertEquals(new BigDecimal("14"), result);

        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2 + 3 * 4 = 14", history.get(0));
    }

    @Test
    public void testEvaluateParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2 + 3) * 4.5");
        assertEquals(new BigDecimal("22.5"), result);

        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("(2 + 3) * 4.5 = 22.5", history.get(0));
    }

    @Test
    public void testErrorHandlingDivisionByZero() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1 / 0");
        });

        assertTrue(exception.getMessage().contains("Division by zero"));
        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // No record of failed evaluation in history
    }

    @Test
    public void testErrorHandlingInvalidExpression() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2 + 3 * / 4");
        });

        assertTrue(exception.getMessage().contains("Unexpected character at position 6"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(2 + 3) * 4.");
        });

        assertTrue(exception.getMessage().contains("Malformed number at position 9"));

        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // No record of failed evaluation in history
    }

    @Test
    public void testHistoryManagement() {
        Main.evaluate("2 + 3 * 4");
        Main.evaluate("(2 + 3) * 4.5");
        Main.evaluate("10 - 5");

        List<String> history = Main.getHistory();
        assertEquals(3, history.size());
        assertEquals("2 + 3 * 4 = 14", history.get(0));
        assertEquals("(2 + 3) * 4.5 = 22.5", history.get(1));
        assertEquals("10 - 5 = 5", history.get(2));

        Main.clearHistory();
        history = Main.getHistory();
        assertEquals(0, history.size()); // History cleared correctly
    }
}