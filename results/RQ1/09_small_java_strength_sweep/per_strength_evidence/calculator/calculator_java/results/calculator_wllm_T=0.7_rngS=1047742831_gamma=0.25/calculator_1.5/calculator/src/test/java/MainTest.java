import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

class MainTest {

    @Test
    void testMain() {
        // Call the main method to ensure it runs without exceptions
        Main.main(new String[]{});
    }

    @Test
    void testEvaluateOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);
        List<String> history = Main.getHistory();
        assertEquals("2+3*4 = 14", history.get(history.size() - 1));
    }

    @Test
    void testEvaluateParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        List<String> history = Main.getHistory();
        assertEquals("(2+3)*4.5 = 22.5", history.get(history.size() - 1));
    }

    @Test
    void testEvaluateUnaryMinus() {
        BigDecimal result = Main.evaluate("3-(-2)");
        assertEquals(new BigDecimal("5"), result);
        List<String> history = Main.getHistory();
        assertEquals("3-(-2) = 5", history.get(history.size() - 1));
    }

    @Test
    void testEvaluateDivisionByZero() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });
        assertEquals("Division by zero", exception.getMessage());
        // Ensure the history only contains successful evaluations
        List<String> history = Main.getHistory();
        assertFalse(history.contains("1/0"));
    }

    @Test
    void testGetHistory() {
        Main.clearHistory();
        Main.evaluate("5+5");
        Main.evaluate("10/2");
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("5+5 = 10", history.get(0));
        assertEquals("10/2 = 5", history.get(1));
    }

    @Test
    void testClearHistory() {
        Main.evaluate("5+5");
        Main.clearHistory();
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty());
    }

    @Test
    void testInvalidExpression() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("5+");
        });
        assertTrue(exception.getMessage().contains("Invalid character"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("5*(2+");
        });
        assertEquals("Mismatched parentheses", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("5*(2+(5-3)");
        });
        assertEquals("Mismatched parentheses", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("5*2+");
        });
        assertEquals("Insufficient operands for operation at position 4", exception.getMessage());
    }
}