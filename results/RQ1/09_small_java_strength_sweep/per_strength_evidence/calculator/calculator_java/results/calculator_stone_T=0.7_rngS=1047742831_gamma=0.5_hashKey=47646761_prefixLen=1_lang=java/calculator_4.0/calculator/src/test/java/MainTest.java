import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

public class MainTest {

    @Test
    public void testMainDeterministicDemo() {
        // This test checks that Main.main does not throw any exceptions during its execution.
        assertDoesNotThrow(() -> Main.main(new String[0]));
    }

    @Test
    public void testEvaluateOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(BigDecimal.valueOf(14), result);
        List<String> history = Main.getHistory();
        assertEquals(Arrays.asList("2+3*4 = 14"), history);
        Main.clearHistory();
        assertEquals(Arrays.asList(), Main.getHistory());
    }

    @Test
    public void testEvaluateParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(BigDecimal.valueOf(22.5), result.setScale(1, java.math.RoundingMode.HALF_UP));
        List<String> history = Main.getHistory();
        assertEquals(Arrays.asList("(2+3)*4.5 = 22.5"), history);
        Main.clearHistory();
        assertEquals(Arrays.asList(), Main.getHistory());
    }

    @Test
    public void testEvaluateErrorHandling() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2/0");
        });
        assertEquals("Division by zero", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(2+3*4");
        });
        assertEquals("Mismatched parentheses", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3*4)");
        });
        assertEquals("Mismatched parentheses", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3*4a");
        });
        assertEquals("Invalid character: a at position 6", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("");
        });
        assertEquals("Malformed expression", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("-");
        });
        assertEquals("Malformed number: ", exception.getMessage());

        List<String> history = Main.getHistory();
        assertEquals(Arrays.asList(), history);
        Main.clearHistory();
        assertEquals(Arrays.asList(), Main.getHistory());
    }
}