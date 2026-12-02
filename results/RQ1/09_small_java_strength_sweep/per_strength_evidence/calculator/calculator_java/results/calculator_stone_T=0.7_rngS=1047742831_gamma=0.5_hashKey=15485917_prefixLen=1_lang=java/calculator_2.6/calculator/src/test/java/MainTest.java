import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testBasicRuntimeWiring() {
        Main.main(new String[]{});
        // No assertion needed as main() is expected to execute without errors and not cause any side effects
    }

    @Test
    public void testOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);
        List<String> history = Main.getHistory();
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        List<String> history = Main.getHistory();
        assertEquals("2+3*4 = 14", history.get(0));
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }

    @Test
    public void testErrorHandlingAndHistory() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("5/0");
        });
        assertEquals("Division by zero at position 3", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3*(");
        });
        assertEquals("Mismatched parentheses", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3*5)");
        });
        assertEquals("Mismatched parentheses", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+*5");
        });
        assertEquals("Unexpected token type OPERATOR at position 3", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+5=");
        });
        assertEquals("Unexpected token type OPERATOR at position 3", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2++3");
        });
        assertEquals("Unexpected token type OPERATOR at position 2", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2-+");
        });
        assertEquals("Unexpected token type OPERATOR at position 2", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+5.");
        });
        assertEquals("Malformed number at position 3", exception.getMessage());

        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));

        Main.clearHistory();
        history = Main.getHistory();
        assertTrue(history.isEmpty());
    }
}