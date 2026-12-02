import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @BeforeEach
    void setUp() {
        // Clear history before each test to ensure tests are independent
        Main.clearHistory();
    }

    @Test
    void testOperatorPrecedence() {
        // Expression with explicit operator precedence
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);
        // Verify history
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    void testParenthesesAndDecimals() {
        // Expression with parentheses and decimal numbers
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        // Verify history
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    void testErrorHandling() {
        // Division by zero
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3/0");
        });
        assertEquals("Division by zero", exception.getMessage());

        // Invalid expression: MisMatched parentheses
        Exception exception2 = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(2+3)");
        });
        assertEquals("Invalid expression: MisMatched parentheses.", exception2.getMessage());

        // Verify history only contains successful evaluations
        Main.evaluate("3+2");
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("3+2 = 5", history.get(0));
    }
}