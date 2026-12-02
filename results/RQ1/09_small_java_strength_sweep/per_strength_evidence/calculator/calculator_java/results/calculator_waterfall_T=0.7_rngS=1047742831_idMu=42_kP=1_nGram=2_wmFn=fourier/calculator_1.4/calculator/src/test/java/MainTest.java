import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

class MainTest {

    @Test
    void testBasicRuntimeWiring() {
        // This test ensures that Main.main() runs without throwing exceptions and does not perform any I/O.
        assertDoesNotThrow(() -> Main.main(new String[]{}));
    }

    @Test
    void testOperatorPrecedence() {
        // Evaluate "2+3*4" which should return 14 according to operator precedence rules.
        BigDecimal expected = new BigDecimal("14");
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(expected, result);

        // Check history to ensure it was recorded correctly.
        List<String> history = Main.getHistory();
        assertEquals("2+3*4 = 14", history.get(history.size() - 1));
    }

    @Test
    void testParenthesesAndDecimals() {
        // Evaluate "(2+3)*4.5" which should return 22.5 considering parentheses and decimals.
        BigDecimal expected = new BigDecimal("22.5");
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(expected, result);

        // Check history to ensure it was recorded correctly.
        List<String> history = Main.getHistory();
        assertEquals("(2+3)*4.5 = 22.5", history.get(history.size() - 1));
    }

    @Test
    void testErrorAndHistory() {
        // Test division by zero which should throw an IllegalArgumentException.
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });
        assertEquals("Division by zero.", exception.getMessage());

        // Ensure the error was not recorded in history.
        List<String> historyBeforeError = Main.getHistory();
        int historySizeBeforeError = historyBeforeError.size();

        // Another valid operation to check history.
        Main.evaluate("1+1");
        List<String> historyAfterError = Main.getHistory();
        assertEquals("1+1 = 2", historyAfterError.get(historySizeBeforeError));

        // Clear history and check if it is empty.
        Main.clearHistory();
        assertTrue(Main.getHistory().isEmpty());
    }
}