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
        assertEquals("Division by zero", exception.getMessage());

        // Test invalid character
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3$4");
        });
        assertEquals("Invalid character '$' at position 3", exception.getMessage());

        // Test mismatched parentheses
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(2+3*4");
        });
        assertEquals("Mismatched parentheses", exception.getMessage());

        // Ensure history is not affected by errors
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());
    }

    @Test
    void testHistoryRecording() {
        // Evaluate multiple expressions
        Main.evaluate("5+5");
        Main.evaluate("10-2");
        Main.evaluate("3*3");

        // Check history
        List<String> history = Main.getHistory();
        assertEquals(3, history.size());
        assertEquals("5+5 = 10", history.get(0));
        assertEquals("10-2 = 8", history.get(1));
        assertEquals("3*3 = 9", history.get(2));
    }
}