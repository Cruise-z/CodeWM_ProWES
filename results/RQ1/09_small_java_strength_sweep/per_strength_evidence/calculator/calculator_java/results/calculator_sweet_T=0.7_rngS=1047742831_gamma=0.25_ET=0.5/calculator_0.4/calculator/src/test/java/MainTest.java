import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

class MainTest {

    @Test
    void testBasicRuntimeWiring() {
        Main.main(new String[]{});
        // This test ensures that Main.main() starts and returns without I/O or side effects.
    }

    @Test
    void testOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);
        List<String> history = Main.getHistory();
        assertEquals("2+3*4 = 14", history.get(history.size() - 1));
    }

    @Test
    void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        List<String> history = Main.getHistory();
        assertEquals("(2+3)*4.5 = 22.5", history.get(history.size() - 1));
    }

    @Test
    void testErrorAndHistory() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("10/0");
        });
        assertEquals("Division by zero", exception.getMessage());
        
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("5+");
        });
        assertEquals("Invalid expression: Insufficient operands", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("5*(2+3");
        });
        assertEquals("Mismatched parentheses", exception.getMessage());

        List<String> history = Main.getHistory();
        assertFalse(history.contains("10/0"));
        assertFalse(history.contains("5+"));
        assertFalse(history.contains("5*(2+3"));

        Main.clearHistory();
        assertTrue(Main.getHistory().isEmpty());
    }
}