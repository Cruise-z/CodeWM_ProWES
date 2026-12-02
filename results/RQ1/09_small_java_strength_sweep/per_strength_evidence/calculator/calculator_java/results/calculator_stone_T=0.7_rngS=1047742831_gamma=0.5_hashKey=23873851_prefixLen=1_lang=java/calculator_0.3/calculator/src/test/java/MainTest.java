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
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    void testParenthesesAndDecimals() {
        // Test expression: (2 + 3) * 4.5
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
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
        assertTrue(exception.getMessage().contains("Division by zero"));

        // Test invalid character
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("10$5");
        });
        assertTrue(exception.getMessage().contains("Invalid character"));

        // Test malformed expression
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("10+");
        });
        assertTrue(exception.getMessage().contains("Malformed expression"));

        // Test mismatched parentheses
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(10+5");
        });
        assertTrue(exception.getMessage().contains("Mismatched parentheses"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("10)");
        });
        assertTrue(exception.getMessage().contains("Mismatched parentheses"));

        // Ensure history is not affected by errors
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());
    }

    @Test
    void testHistoryRecording() {
        // Test multiple evaluations
        Main.evaluate("10+5");
        Main.evaluate("20*3");
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("10+5 = 15", history.get(0));
        assertEquals("20*3 = 60", history.get(1));

        // Clear history and check again
        Main.clearHistory();
        history = Main.getHistory();
        assertEquals(0, history.size());
    }
}