import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

import java.math.BigDecimal;
import java.util.List;

public class MainTest {

    @Test
    public void testBasicEvaluation() {
        // Test simple expression evaluation
        BigDecimal result = Main.evaluate("2+3*4");
        Assertions.assertEquals(BigDecimal.valueOf(14), result);
        
        // Verify history
        List<String> history = Main.getHistory();
        Assertions.assertEquals(1, history.size());
        Assertions.assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    public void testParenthesesAndDecimals() {
        // Test expression with parentheses and decimals
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        Assertions.assertEquals(BigDecimal.valueOf(22.5), result);
        
        // Verify history
        List<String> history = Main.getHistory();
        Assertions.assertEquals(2, history.size());
        Assertions.assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }

    @Test
    public void testDivisionByZero() {
        // Test division by zero error
        IllegalArgumentException exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });
        Assertions.assertEquals("Division by zero", exception.getMessage());
        
        // Verify history (no record for failed evaluation)
        List<String> history = Main.getHistory();
        Assertions.assertEquals(2, history.size()); // History should remain unchanged
    }

    @Test
    public void testClearHistory() {
        // Initial history
        List<String> initialHistory = Main.getHistory();
        Assertions.assertEquals(2, initialHistory.size());

        // Clear history
        Main.clearHistory();
        List<String> clearedHistory = Main.getHistory();
        Assertions.assertEquals(0, clearedHistory.size());

        // Re-evaluate and check new history
        Main.evaluate("5+5");
        List<String> newHistory = Main.getHistory();
        Assertions.assertEquals(1, newHistory.size());
        Assertions.assertEquals("5+5 = 10", newHistory.get(0));
    }
}