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
    }

    @Test
    public void testEvaluateParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(BigDecimal.valueOf(22.5).toPlainString(), result.toPlainString());
        List<String> history = Main.getHistory();
        assertEquals(Arrays.asList("2+3*4 = 14", "(2+3)*4.5 = 22.5"), history);
    }

    @Test
    public void testEvaluateErrorHandlingAndHistory() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2/0"));
        assertEquals("Division by zero", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2+3*4)("));
        assertEquals("Mismatched parentheses", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2++3"));
        assertEquals("Invalid operator symbol: +", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2+3*4a"));
        assertEquals("Invalid character at position 5: a", exception.getMessage());

        List<String> history = Main.getHistory();
        assertEquals(Arrays.asList("2+3*4 = 14", "(2+3)*4.5 = 22.5"), history);
    }

    @Test
    public void testHistoryOperations() {
        Main.clearHistory();
        assertEquals(0, Main.getHistory().size());

        Main.evaluate("1+2");
        assertEquals(1, Main.getHistory().size());
        assertEquals("1+2 = 3", Main.getHistory().get(0));

        Main.clearHistory();
        assertEquals(0, Main.getHistory().size());
    }
}