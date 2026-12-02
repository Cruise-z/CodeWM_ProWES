import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainBootstrap() {
        // This test ensures that Main.main() starts and returns without errors.
        Main.main(new String[]{});
        // No assertions needed as main() should execute without throwing exceptions.
    }

    @Test
    public void testOperatorPrecedence() {
        BigDecimal expected = new BigDecimal("14");
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(expected, result);

        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal expected = new BigDecimal("22.5");
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(expected, result);

        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }

    @Test
    public void testErrorAndHistory() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3/0");
        });
        assertTrue(exception.getMessage().contains("Division by zero"));

        // Check that history only records successful evaluations
        List<String> history = Main.getHistory();
        assertEquals(2, history.size()); // No new entry for the failed evaluation

        // Clear history and verify it's empty
        Main.clearHistory();
        history = Main.getHistory();
        assertTrue(history.isEmpty());
    }

    @Test
    public void testUnaryMinus() {
        BigDecimal expected = new BigDecimal("-5");
        BigDecimal result = Main.evaluate("-5");
        assertEquals(expected, result);

        List<String> history = Main.getHistory();
        assertEquals(3, history.size());
        assertEquals("-5 = -5", history.get(2));
    }

    @Test
    public void testMultipleOperations() {
        BigDecimal expected = new BigDecimal("7");
        BigDecimal result = Main.evaluate("3 + 2 * 2");
        assertEquals(expected, result);

        expected = new BigDecimal("11");
        result = Main.evaluate("3 + 2 * 2 + 3");
        assertEquals(expected, result);

        List<String> history = Main.getHistory();
        assertEquals(5, history.size());
        assertEquals("3 + 2 * 2 = 7", history.get(3));
        assertEquals("3 + 2 * 2 + 3 = 11", history.get(4));
    }

    @Test
    public void testInvalidExpression() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3 + * 2");
        });
        assertTrue(exception.getMessage().contains("Unexpected operator"));

        List<String> history = Main.getHistory();
        assertEquals(5, history.size()); // No new entry for the failed evaluation

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3 + 2 ) 3");
        });
        assertTrue(exception.getMessage().contains("Mismatched parentheses"));

        history = Main.getHistory();
        assertEquals(5, history.size()); // No new entry for the failed evaluation

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3 + 2 3");
        });
        assertTrue(exception.getMessage().contains("Unexpected character"));
    }
}