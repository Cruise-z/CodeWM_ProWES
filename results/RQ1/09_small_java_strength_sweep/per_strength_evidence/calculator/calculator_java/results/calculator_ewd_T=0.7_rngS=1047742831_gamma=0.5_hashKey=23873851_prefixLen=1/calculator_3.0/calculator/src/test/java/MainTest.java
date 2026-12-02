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
        assertEquals("Division by zero", exception.getMessage());

        List<String> history = Main.getHistory();
        assertEquals(2, history.size()); // Division by zero does not add to history

        // Test malformed expression error handling
        Exception malformedException = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3+");
        });
        assertTrue(malformedException.getMessage().contains("Malformed"));

        // Test unexpected character error handling
        Exception unexpectedCharException = assertThrows(IllegalArgumentException.class, -> {
            Main.evaluate("3a");
        });
        assertTrue(unexpectedCharException.getMessage().contains("Unexpected character"));
    }

    @Test
    public void testClearHistory() {
        Main.evaluate("1+1");
        Main.evaluate("2+2");

        Main.clearHistory();
        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // History should be empty after clear
    }

    @Test
    public void testUnmatchedParentheses() {
        Exception unmatchedParenthesesException = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(1+2*3");
        });
        assertEquals("Mismatched parentheses", unmatchedParenthesesException.getMessage());

        Exception unmatchedParenthesesException2 = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1+2*3)");
        });
        assertEquals("Mismatched parentheses", unmatchedParenthesesException2.getMessage());
    }

    @Test
    public void testNegativeNumberHandling() {
        BigDecimal expected = new BigDecimal("-5");
        BigDecimal result = Main.evaluate("-5");
        assertEquals(expected, result);

        List<String> history = Main.getHistory();
        assertEquals(4, history.size()); // Previous tests added entries, this adds one more
        assertEquals("-5 = -5", history.get(3));
    }

    @Test
    public void testMultipleOperators() {
        BigDecimal expected = new BigDecimal("-1");
        BigDecimal result = Main.evaluate("1-2-(-3-2)+4*(-5)/10");
        assertEquals(expected, result);

        List<String> history = Main.getHistory();
        assertEquals(5, history.size()); // Previous tests added entries, this adds one more
        assertEquals("1-2-(-3-2)+4*(-5)/10 = -1", history.get(4));
    }
}