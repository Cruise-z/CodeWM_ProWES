import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testBasicRuntimeWiring() {
        Main.main(new String[]{});
        // No assertions needed since main() should start and return without side effects
    }

    @Test
    public void testOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(BigDecimal.valueOf(14), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(BigDecimal.valueOf(22.5), result);
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }

    @Test
    public void testErrorAndHistory() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2/0");
        });
        assertEquals("Division by zero", exception.getMessage());
        List<String> history = Main.getHistory();
        assertEquals(2, history.size()); // History should only contain successful evaluations
    }

    @Test
    public void testUnaryMinus() {
        BigDecimal result = Main.evaluate("-2+3");
        assertEquals(BigDecimal.valueOf(1), result);
        result = Main.evaluate("2+-3");
        assertEquals(BigDecimal.valueOf(-1), result);
        result = Main.evaluate("-2*-3");
        assertEquals(BigDecimal.valueOf(6), result);
        result = Main.evaluate("-2/-3");
        assertEquals(new BigDecimal("-0.6666666667"), result);
    }

    @Test
    public void testClearHistory() {
        Main.evaluate("2+3*4");
        Main.evaluate("(2+3)*4.5");
        Main.clearHistory();
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty());
    }

    @Test
    public void testInvalidCharacters() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3*4$");
        });
        assertEquals("Invalid character '$' at position 7", exception.getMessage());
    }

    @Test
    public void testMismatchedParentheses() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(2+3*4");
        });
        assertEquals("Mismatched parentheses", exception.getMessage());
    }
}