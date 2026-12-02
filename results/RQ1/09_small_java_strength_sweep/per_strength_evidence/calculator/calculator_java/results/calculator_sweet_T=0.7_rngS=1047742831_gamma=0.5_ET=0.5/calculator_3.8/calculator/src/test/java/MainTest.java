import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testMain() {
        // Call the main method to ensure it runs without errors
        Main.main(new String[]{});
        // Verify that the history is empty after the main method execution
        assertTrue(Main.getHistory().isEmpty());
    }

    @Test
    void testEvaluateOperatorPrecedence() {
        // Test basic operator precedence: 2 + 3 * 4 = 14
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(BigDecimal.valueOf(14), result);
        // Verify history was updated correctly
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    void testEvaluateParenthesesAndDecimals() {
        // Test parentheses and decimals: (2 + 3) * 4.5 = 22.5
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(BigDecimal.valueOf(22.5), result);
        // Verify history was updated correctly
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }

    @Test
    void testEvaluateErrorHandlingAndHistory() {
        // Test division by zero error reporting
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });
        assertEquals("Division by zero", exception.getMessage());
        // Verify history only contains successful evaluations
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());

        // Clear history to isolate tests
        Main.clearHistory();
        assertTrue(Main.getHistory().isEmpty());

        // Test malformed expression
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2++3");
        });
        assertEquals("Invalid character at position 2: +", exception.getMessage());
        // Verify history remains empty after failed evaluation
        assertTrue(Main.getHistory().isEmpty());
    }
}