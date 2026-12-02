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
        // Testing 2 + 3 * 4; expected result is 14
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(BigDecimal.valueOf(14), result);
        // Check history to ensure evaluation recorded correctly
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    void testParenthesesAndDecimals() {
        // Testing (2 + 3) * 4.5; expected result is 22.5
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        // Check history to ensure evaluation recorded correctly
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    void testErrorHandling() {
        // Testing division by zero
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3/0");
        });
        assertNotNull(exception.getMessage());
        assertTrue(exception.getMessage().contains("Division by zero"));
        // Check history to ensure error evaluations are not recorded
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());

        // Testing invalid character
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3$");
        });
        assertNotNull(exception.getMessage());
        assertTrue(exception.getMessage().contains("Invalid character"));

        // Testing unmatched parentheses
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(3+4))");
        });
        assertNotNull(exception.getMessage());
        assertTrue(exception.getMessage().contains("Mismatched parentheses found"));

        // Testing empty expression
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("");
        });
        assertNotNull(exception.getMessage());
        assertTrue(exception.getMessage().contains("Invalid expression"));

        // Testing unexpected end of expression
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3+");
        });
        assertNotNull(exception.getMessage());
        assertTrue(exception.getMessage().contains("Invalid expression"));

        // Testing unexpected operator
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3++4");
        });
        assertNotNull(exception.getMessage());
        assertTrue(exception.getMessage().contains("Invalid expression at position"));
    }

    @Test
    void testCalculationHistory() {
        // Testing multiple calculations to check history tracking
        Main.evaluate("3+4");
        Main.evaluate("3-4");
        Main.evaluate("3*4");

        List<String> history = Main.getHistory();
        assertEquals(3, history.size());
        assertEquals("3+4 = 7", history.get(0));
        assertEquals("3-4 = -1", history.get(1));
        assertEquals("3*4 = 12", history.get(2));

        // Testing clearing history
        Main.clearHistory();
        history = Main.getHistory();
        assertEquals(0, history.size());
    }
}