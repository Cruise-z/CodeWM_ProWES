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
    void testEvaluateDivisionByZero() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("10/0");
        });
        assertEquals("Division by zero", exception.getMessage());
        // Verify that the failed evaluation is not added to history
        List<String> history = Main.getHistory();
        assertFalse(history.contains("10/0"));
    }

    @Test
    void testEvaluateUnaryMinus() {
        BigDecimal result = Main.evaluate("3-(-2)");
        assertEquals(new BigDecimal("5"), result);
        List<String> history = Main.getHistory();
        assertEquals("3-(-2) = 5", history.get(history.size() - 1));
    }

    @Test
    void testClearHistory() {
        Main.evaluate("5+5");
        Main.clearHistory();
        assertTrue(Main.getHistory().isEmpty());
    }

    @Test
    void testGetHistory() {
        Main.evaluate("1+1");
        Main.evaluate("2+2");
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("1+1 = 2", history.get(0));
        assertEquals("2+2 = 4", history.get(1));
    }
}