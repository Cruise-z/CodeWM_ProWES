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
        assertFalse(exception.getMessage().startsWith("Mismatched parentheses")); // This is valid

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("((2+3)");
        });
        assertEquals("Mismatched parentheses", exception.getMessage());

        // Check that history only contains successful evaluations
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());
    }

    @Test
    void testUnaryMinusHandling() {
        // Testing unary minus with negative literal
        BigDecimal expected = new BigDecimal("-2");
        BigDecimal result = Main.evaluate("-2");
        assertEquals(expected, result);
        // Check history
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("-2 = -2", history.get(0));

        // Testing unary minus with valid expression
        expected = new BigDecimal("3");
        result = Main.evaluate("-(-3)");
        assertEquals(expected, result);
        // Check history
        history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("-(-3) = 3", history.get(2 - 1));
    }
}