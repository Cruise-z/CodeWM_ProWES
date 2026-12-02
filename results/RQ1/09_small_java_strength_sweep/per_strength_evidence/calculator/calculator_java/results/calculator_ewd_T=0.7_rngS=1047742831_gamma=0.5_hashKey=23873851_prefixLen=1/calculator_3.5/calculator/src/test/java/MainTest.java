import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainBootstrap() {
        // This test ensures that Main.main() starts and returns without errors.
        Main.main(new String[]{});
        // No assertions needed as main() should execute without throwing exceptions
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
        assertEquals(2, history.size()); // Previous test should have added one entry
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }

    @Test
    public void testErrorAndHistory() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });
        assertTrue(exception.getMessage().contains("Division by zero"));

        // Check history only has successful evaluations
        List<String> history = Main.getHistory();
        assertEquals(2, history.size()); // Previous tests should have added two entries
    }

    @Test
    public void testClearHistory() {
        Main.evaluate("10-2*5");
        Main.evaluate("3/2");

        List<String> initialHistory = Main.getHistory();
        assertEquals(4, initialHistory.size());

        Main.clearHistory();
        List<String> clearedHistory = Main.getHistory();
        assertTrue(clearedHistory.isEmpty());
    }

    @Test
    public void testUnaryMinus() {
        BigDecimal expected = new BigDecimal("-5");
        BigDecimal result = Main.evaluate("-5");
        assertEquals(expected, result);

        List<String> history = Main.getHistory();
        assertEquals(5, history.size()); // Previous tests should have added four entries
        assertEquals("-5 = -5", history.get(4));

        expected = new BigDecimal("-1");
        result = Main.evaluate("-1");
        assertEquals(expected, result);

        history = Main.getHistory();
        assertEquals(6, history.size()); // Previous tests should have added five entries
        assertEquals("-1 = -1", history.get(5));
    }

    @Test
    public void testComplexExpression() {
        BigDecimal expected = new BigDecimal("7.5");
        BigDecimal result = Main.evaluate("3 + 2*(5 - 3)/2");
        assertEquals(expected, result);

        List<String> history = Main.getHistory();
        assertEquals(7, history.size()); // Previous tests should have added six entries
        assertEquals("3 + 2*(5 - 3)/2 = 7.5", history.get(6));
    }

    @Test
    public void testInvalidExpression() {
        Exception illegalCharacterException = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3 + 2*#");
        });
        assertTrue(illegalCharacterException.getMessage().contains("Unexpected character at position 6"));

        Exception malformedNumberException = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3 + 2*5.");
        });
        assertTrue(malformedNumberException.getMessage().contains("Malformed number at position 6"));
    }

    @Test
    public void testMismatchedParentheses() {
        Exception mismatchedParenthesesException = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3 + 2*(5 - 3");
        });
        assertTrue(mismatchedParenthesesException.getMessage().contains("Mismatched parenthesis"));

        mismatchedParenthesesException = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3 + 2*(5 - 3)))");
        });
        assertTrue(mismatchedParenthesesException.getMessage().contains("Mismatched parenthesis"));
    }
}