import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.util.List;

public class MainTest {

    @Test
    public void testMain() {
        // This test checks that Main.main does not throw any exceptions
        assertDoesNotThrow(() -> Main.main(new String[0]));
    }

    @Test
    public void testEvaluateOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(BigDecimal.valueOf(14), result);
        List<String> history = Main.getHistory();
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    public void testEvaluateParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(BigDecimal.valueOf(22.5), result);
        List<String> history = Main.getHistory();
        assertEquals("2+3*4 = 14", history.get(0)); // From previous test
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }

    @Test
    public void testEvaluateErrorHandling() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3*4/0");
        });
        assertEquals("Division by zero", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3*4/");
        });
        assertEquals("Invalid character at position 6: /", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(2+3*4");
        });
        assertEquals("Mismatched parentheses", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2++3*4");
        });
        assertEquals("Invalid character at position 1: +", exception.getMessage());

        List<String> history = Main.getHistory();
        assertEquals("2+3*4 = 14", history.get(0)); // From previous test
        assertEquals("(2+3)*4.5 = 22.5", history.get(1)); // From previous test
        assertEquals(2, history.size()); // Ensure no errors were logged to history
    }

    @Test
    public void testHistoryManagement() {
        Main.clearHistory();
        assertEquals(0, Main.getHistory().size());

        Main.evaluate("2+3*4");
        assertEquals(1, Main.getHistory().size());

        Main.clearHistory();
        assertEquals(0, Main.getHistory().size());
    }
}