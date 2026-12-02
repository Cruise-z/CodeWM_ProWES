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
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(expected, result);

        // Verify history
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    void testParenthesesAndDecimals() {
        // Test expression: (2 + 3) * 4.5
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
        // Test division by zero
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("10/0");
        });
        assertEquals("Division by zero", exception.getMessage());

        // Verify history is not affected by errors
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty());

        // Test invalid character
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("10&5");
        });
        assertEquals("Invalid character at position 2: &", exception.getMessage());

        // Test malformed number
        exception = assertThrows(NumberFormatException.class, () -> {
            Main.evaluate("10.5.2");
        });
        assertEquals("Multiple points in a number", exception.getMessage());
    }

    @Test
    void testHistoryRecording() {
        // Evaluate multiple expressions
        Main.evaluate("2+3*4");
        Main.evaluate("(2+3)*4.5");

        // Verify history
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));

        // Clear history
        Main.clearHistory();
        history = Main.getHistory();
        assertTrue(history.isEmpty());
    }
}