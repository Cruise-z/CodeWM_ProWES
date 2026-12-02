import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

class MainTest {

    @Test
    void testMain() {
        // This test ensures that Main.main runs without errors
        Main.main(new String[]{});
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertTrue(history.contains("2+3*4 = 14"));
        assertTrue(history.contains("(2+3)*4.5 = 22.5"));
        Main.clearHistory();
        assertTrue(Main.getHistory().isEmpty());
    }

    @Test
    void testEvaluateOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertTrue(history.contains("2+3*4 = 14"));
        Main.clearHistory();
        assertTrue(Main.getHistory().isEmpty());
    }

    @Test
    void testEvaluateParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertTrue(history.contains("(2+3)*4.5 = 22.5"));
        Main.clearHistory();
        assertTrue(Main.getHistory().isEmpty());
    }

    @Test
    void testEvaluateErrorHandling() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2/0");
        });
        assertEquals("Division by zero", exception.getMessage());
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+*3");
        });
        assertEquals("Invalid character '*' at position 2", exception.getMessage());
        assertTrue(history.isEmpty());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+(3");
        });
        assertEquals("Mismatched parentheses at position 3", exception.getMessage());
        assertTrue(history.isEmpty());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3)");
        });
        assertEquals("Mismatched parentheses at position 3", exception.getMessage());
        assertTrue(history.isEmpty());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2++3");
        });
        assertEquals("Invalid operator '+' at position 2", exception.getMessage());
        assertTrue(history.isEmpty());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("-+2");
        });
        assertEquals("Malformed number at position 0", exception.getMessage());
        assertTrue(history.isEmpty());
    }
}