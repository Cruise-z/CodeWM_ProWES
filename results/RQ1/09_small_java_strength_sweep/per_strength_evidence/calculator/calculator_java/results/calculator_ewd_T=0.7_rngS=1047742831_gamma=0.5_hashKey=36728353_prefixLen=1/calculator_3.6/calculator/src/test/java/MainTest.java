import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.clearHistory(); // Ensure history is clear for each test
    }

    @Test
    public void testEvaluateOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2 + 3 * 4");
        assertEquals(new BigDecimal("14"), result);

        List<String> history = Main.getHistory();
        assertTrue(history.contains("2 + 3 * 4 = 14"));
        assertEquals(1, history.size());
    }

    @Test
    public void testEvaluateParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2 + 3) * 4.5");
        assertEquals(new BigDecimal("22.5"), result);

        List<String> history = Main.getHistory();
        assertTrue(history.contains("(2 + 3) * 4.5 = 22.5"));
        assertEquals(1, history.size());
    }

    @Test
    public void testErrorDivisionByZero() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("5 - 3 / 0");
        });

        assertTrue(exception.getMessage().contains("Division by zero"));

        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty()); // No successful evaluation should be recorded in history
    }

    @Test
    public void testErrorInvalidExpression() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("5 + (3 * / 0");
        });

        assertTrue(exception.getMessage().contains("Unexpected character: '/' at position 7"));

        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty()); // No successful evaluation should be recorded in history
    }
}