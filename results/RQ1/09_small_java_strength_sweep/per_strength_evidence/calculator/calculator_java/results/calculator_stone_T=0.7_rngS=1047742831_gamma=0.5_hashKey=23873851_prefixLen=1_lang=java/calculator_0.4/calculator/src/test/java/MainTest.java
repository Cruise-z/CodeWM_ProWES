import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

class MainTest {

    @BeforeEach
    void setUp() {
        // Clear history before each test
        Main.clearHistory();
    }

    @Test
    void testOperatorPrecedence() {
        // Test expression: 2 + 3 * 4
        BigDecimal expected = new BigDecimal("14");
        BigDecimal result = Main.evaluate("2 + 3 * 4");
        assertEquals(expected, result);

        // Verify history
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2 + 3 * 4 = 14", history.get(0));
    }

    @Test
    void testParenthesesAndDecimals() {
        // Test expression: (2 + 3) * 4.5
        BigDecimal expected = new BigDecimal("22.5");
        BigDecimal result = Main.evaluate("(2 + 3) * 4.5");
        assertEquals(expected, result);

        // Verify history
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("(2 + 3) * 4.5 = 22.5", history.get(0));
    }

    @Test
    void testErrorHandling() {
        // Test division by zero
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("10 / 0");
        });
        assertEquals("Division by zero", exception.getMessage());

        // Verify history only contains successful evaluations
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());

        // Test invalid character
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2 + 3 * a");
        });
        assertTrue(exception.getMessage().startsWith("Invalid character"));

        // Test malformed expression
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2 + 3 *");
        });
        assertTrue(exception.getMessage().startsWith("Malformed expression"));
    }

    @Test
    void testHistory() {
        // Evaluate multiple expressions
        Main.evaluate("5 + 5");
        Main.evaluate("10 - 2");

        // Verify history
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("5 + 5 = 10", history.get(0));
        assertEquals("10 - 2 = 8", history.get(1));

        // Clear history
        Main.clearHistory();
        history = Main.getHistory();
        assertEquals(0, history.size());
    }
}