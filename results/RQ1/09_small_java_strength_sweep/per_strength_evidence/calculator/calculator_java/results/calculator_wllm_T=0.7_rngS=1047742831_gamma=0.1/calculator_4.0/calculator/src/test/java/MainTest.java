
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.clearHistory(); // Clear history before each test to ensure determinism
    }

    @Test
    public void testBasicArithmeticOperations() {
        // Test simple addition, multiplication
        assertEquals(new BigDecimal("14"), Main.evaluate("2+3*4"));
        assertEquals(new BigDecimal("22.5"), Main.evaluate("(2+3)*4.5"));
        
        // Verify history is correctly recorded
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertTrue(history.contains("2+3*4 = 14"));
        assertTrue(history.contains("(2+3)*4.5 = 22.5"));
    }

    @Test
    public void testUnaryMinusHandling() {
        // Test unary minus
        assertEquals(new BigDecimal("5"), Main.evaluate("3-(-2)"));

        // Verify history is correctly recorded
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertTrue(history.contains("3-(-2) = 5"));
    }

    @Test
    public void testDivisionByZero() {
        // Test division by zero
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3/(3-3)");
        });
        assertEquals("Division by zero", exception.getMessage());

        // Verify history does not contain the failed evaluation
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());
    }

    @Test
    public void testErrorReporting() {
        // Test invalid character
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3&5");
        });
        assertEquals("Invalid character at position: 1", exception.getMessage());

        // Verify history does not contain the failed evaluation
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());

        // Test malformed number
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3.5.");
        });
        assertEquals("Malformed number at position: 1", exception.getMessage());

        // Verify history does not contain the failed evaluation
        history = Main.getHistory();
        assertEquals(0, history.size());

        // Test mismatched parentheses
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(3+5");
        });
        assertEquals("Mismatched parentheses", exception.getMessage());

        // Verify history does not contain the failed evaluation
        history = Main.getHistory();
        assertEquals(0, history.size());
    }
}