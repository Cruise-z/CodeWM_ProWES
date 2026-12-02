import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testBasicRuntimeWiring() {
        Main.main(new String[]{});
        // No assertion needed as main() is expected to execute without errors and not cause side effects
    }

    @Test
    public void testOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);
        List<String> history = Main.getHistory();
        assertTrue(history.contains("2+3*4 = 14"));
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        List<String> history = Main.getHistory();
        assertTrue(history.contains("(2+3)*4.5 = 22.5"));
    }

    @Test
    public void testErrorHandling() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2/0");
        });
        assertEquals("Division by zero at position 1", exception.getMessage());
        
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+*3");
        });
        assertEquals("Unexpected token type OPERATOR at position 2", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+(3");
        });
        assertEquals("Mismatched parentheses", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3)");
        });
        assertEquals("Mismatched parentheses", exception.getMessage());

        List<String> history = Main.getHistory();
        assertFalse(history.contains("2/0 = NaN"));
        assertFalse(history.contains("2+*3 = NaN"));
        assertFalse(history.contains("2+(3 = NaN"));
        assertFalse(history.contains("2+3) = NaN"));
    }

    @Test
    public void testHistoryClearing() {
        Main.clearHistory();
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty());

        Main.evaluate("2+3");
        Main.clearHistory();
        history = Main.getHistory();
        assertTrue(history.isEmpty());
    }

    @Test
    public void testUnaryMinus() {
        BigDecimal result = Main.evaluate("-2+3");
        assertEquals(new BigDecimal("1"), result);
        List<String> history = Main.getHistory();
        assertTrue(history.contains("-2+3 = 1"));
    }
}