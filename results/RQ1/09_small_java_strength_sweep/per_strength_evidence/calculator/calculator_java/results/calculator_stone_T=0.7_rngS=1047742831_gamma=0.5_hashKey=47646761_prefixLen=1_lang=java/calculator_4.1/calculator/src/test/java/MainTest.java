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
        assertEquals(BigDecimal.valueOf(14).toPlainString(), result.toPlainString());
        List<String> history = Main.getHistory();
        assertEquals(Arrays.asList("2+3*4 = 14"), history);
        Main.clearHistory();
    }

    @Test
    public void testEvaluateParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(BigDecimal.valueOf(22.5).toPlainString(), result.toPlainString());
        List<String> history = Main.getHistory();
        assertEquals(Arrays.asList("2+3*4 = 14", "(2+3)*4.5 = 22.5"), history);
        Main.clearHistory();
    }

    @Test
    public void testEvaluateDivisionByZeroError() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });
        assertEquals("Division by zero", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("5 / (2 - 2)");
        });
        assertEquals("Division by zero", exception.getMessage());

        List<String> history = Main.getHistory();
        assertEquals(Arrays.asList("2+3*4 = 14", "(2+3)*4.5 = 22.5"), history);
        Main.clearHistory();
    }

    @Test
    public void testHistoryRecordsSuccessfulEvaluationsOnly() {
        try {
            Main.evaluate("10+20");
        } catch (IllegalArgumentException ignored) {}

        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });
        assertEquals("Division by zero", exception.getMessage());

        List<String> history = Main.getHistory();
        assertEquals(Arrays.asList("2+3*4 = 14", "(2+3)*4.5 = 22.5", "10+20 = 30"), history);
        Main.clearHistory();

        history = Main.getHistory();
        assertTrue(history.isEmpty());
    }
}