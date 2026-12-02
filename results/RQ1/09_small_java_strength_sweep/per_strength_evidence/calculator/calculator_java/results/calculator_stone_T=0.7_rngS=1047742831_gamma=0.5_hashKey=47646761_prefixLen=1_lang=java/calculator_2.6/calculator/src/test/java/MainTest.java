import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.util.List;

public class MainTest {

    @Test
    public void testMain() {
        // This method calls the main method to ensure it runs without exceptions
        Main.main(new String[]{});
    }

    @Test
    public void testEvaluateOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(BigDecimal.valueOf(14), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    public void testEvaluateParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(BigDecimal.valueOf(22.5), result.setScale(1, java.math.RoundingMode.HALF_UP));
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }

    @Test
    public void testEvaluateDivisionByZero() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });
        assertEquals("Division by zero", exception.getMessage());

        List<String> history = Main.getHistory();
        assertEquals(2, history.size()); // History should only include successful evaluations
    }

    @Test
    public void testClearHistory() {
        Main.evaluate("5+5");
        Main.clearHistory();
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());
    }

    @Test
    public void testMalformedNumber() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3.4.5");
        });
        assertEquals("Malformed number: 3.4.5", exception.getMessage());

        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // History should only include successful evaluations
    }

    @Test
    public void testMismatchedParentheses() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(2+3*4");
        });
        assertEquals("Mismatched parentheses", exception.getMessage());

        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // History should only include successful evaluations
    }
}