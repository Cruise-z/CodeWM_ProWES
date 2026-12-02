import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    @BeforeEach
    public void setUp() {
        // Clear history before each test to ensure tests are independent
        Main.clearHistory();
    }

    @Test
    public void testOperatorPrecedence() {
        BigDecimal expectedResult = new BigDecimal("14");
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(expectedResult, result);
        List<String> history = Main.getHistory();
        assertTrue(history.contains("2+3*4 = 14"));
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal expectedResult = new BigDecimal("22.5");
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(expectedResult, result);
        List<String> history = Main.getHistory();
        assertTrue(history.contains("(2+3)*4.5 = 22.5"));
    }

    @Test
    public void testErrorHandling() {
        // Testing division by zero
        Throwable exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });
        assertEquals("Division by zero", exception.getMessage());
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty());

        // Testing invalid character
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3&4");
        });
        assertTrue(exception.getMessage().endsWith("Invalid character '&' at position 3"));

        // Testing mismatched parentheses
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(2+3)");
        });
        assertTrue(exception.getMessage().endsWith("Mismatched parentheses: ')' at position 4"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+(3");
        });
        assertTrue(exception.getMessage().endsWith("Mismatched parentheses: '(' at position 2"));
    }

    @Test
    public void testHistoryRecording() {
        Main.evaluate("2+3");
        Main.evaluate("4*5");
        List<String> history = Main.getHistory();
        assertTrue(history.contains("2+3 = 5"));
        assertTrue(history.contains("4*5 = 20"));
        assertEquals(2, history.size());
    }
}