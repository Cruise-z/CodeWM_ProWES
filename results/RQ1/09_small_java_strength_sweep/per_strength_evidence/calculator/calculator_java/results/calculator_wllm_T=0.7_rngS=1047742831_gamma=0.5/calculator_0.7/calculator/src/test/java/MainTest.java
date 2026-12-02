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
        // Test simple expression with operator precedence
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    void testParenthesesAndDecimals() {
        // Test expression with parentheses and decimals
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
            Main.evaluate("5/0");
        });
        assertEquals("Division by zero", exception.getMessage());
        // Ensure no history is added for failed evaluations
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());

        // Test invalid character
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("5&3");
        });
        assertTrue(exception.getMessage().startsWith("Invalid character at position"));

        // Test mismatched parentheses
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(5+3");
        });
        assertEquals("Mismatched parentheses", exception.getMessage());

        // Test malformed number
        exception = assertThrows(NumberFormatException.class, () -> {
            Main.evaluate("5..3");
        });
        assertTrue(exception.getMessage().startsWith("Unparseable number"));
    }

    @Test
    void testHistoryRecording() {
        // Evaluate multiple expressions
        Main.evaluate("2+3");
        Main.evaluate("4*5");
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("2+3 = 5", history.get(0));
        assertEquals("4*5 = 20", history.get(1));

        // Clear history and check
        Main.clearHistory();
        history = Main.getHistory();
        assertEquals(0, history.size());
    }
}