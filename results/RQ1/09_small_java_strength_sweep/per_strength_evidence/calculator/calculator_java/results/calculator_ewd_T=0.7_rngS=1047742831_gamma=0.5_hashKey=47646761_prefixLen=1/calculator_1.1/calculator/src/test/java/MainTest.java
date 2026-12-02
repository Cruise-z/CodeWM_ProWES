import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.util.List;

public class MainTest {

    @Test
    public void testMain() {
        // This test checks that Main.main() runs without exceptions
        Main.main(new String[]{});
        assertTrue(true); // If we reach here, main() did not throw an exception
    }

    @Test
    public void testEvaluateOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);
        List<String> history = Main.getHistory();
        assertEquals("2+3*4 = 14", history.get(history.size() - 1));
    }

    @Test
    public void testEvaluateParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        List<String> history = Main.getHistory();
        assertEquals("(2+3)*4.5 = 22.5", history.get(history.size() - 1));
    }

    @Test
    public void testEvaluateErrorHandling() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("10/0");
        });
        assertEquals("Division by zero", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("10+*5");
        });
        assertTrue(exception.getMessage().contains("Invalid token"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(10+5");
        });
        assertEquals("Mismatched parentheses at position 4", exception.getMessage());

        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // History should only contain successful evaluations
    }
}