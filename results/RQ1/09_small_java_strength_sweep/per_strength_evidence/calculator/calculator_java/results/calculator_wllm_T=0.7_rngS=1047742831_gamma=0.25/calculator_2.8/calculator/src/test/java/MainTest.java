import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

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
        // Check history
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
        // Check history
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    void testErrorHandling() {
        // Testing division by zero
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("10/0");
        });
        assertEquals("Division by zero", exception.getMessage());

        // Testing invalid character
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+*3");
        });
        assertTrue(exception.getMessage().startsWith("Invalid operator symbol"));

        // Testing unexpected character
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+a");
        });
        assertTrue(exception.getMessage().startsWith("Unexpected character"));

        // Testing invalid number
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+.3");
        });
        assertTrue(exception.getMessage().startsWith("Invalid number"));

        // Testing mismatched parentheses
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(2+3)");
        });
        assertEquals("Mismatched parentheses", exception.getMessage());

        // Check that failed evaluations do not add to history
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());
    }

    @Test
    void testHistoryRecording() {
        // Testing multiple successful evaluations
        Main.evaluate("2+3");
        Main.evaluate("4/2");
        Main.evaluate("(1+1)*5");

        // Check history
        List<String> history = Main.getHistory();
        assertEquals(3, history.size());
        assertEquals("2+3 = 5", history.get(0));
        assertEquals("4/2 = 2", history.get(1));
        assertEquals("(1+1)*5 = 10", history.get(2));
    }
}