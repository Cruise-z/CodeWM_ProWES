
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testBasicRuntimeWiring() {
        Main.main(new String[]{});
        // This test checks that Main.main can start and finish without errors
    }

    @Test
    void testOperatorPrecedence() throws Exception {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result, "Expected precedence of multiplication over addition");

        // Verify history record is correct
        List<String> history = Main.getHistory();
        assertEquals("2+3*4 = 14", history.get(history.size() - 1));

        // Additional checks
        result = Main.evaluate("3+5/2");
        assertEquals(new BigDecimal("5.5"), result, "Expected precedence of division over addition");
    }

    @Test
    void testParenthesesAndDecimals() throws Exception {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result, "Expected correct evaluation with parentheses and decimals");

        // Verify history record is correct
        List<String> history = Main.getHistory();
        assertEquals("(2+3)*4.5 = 22.5", history.get(history.size() - 1));

        // Additional checks
        result = Main.evaluate("1.5+(3.0/4)");
        assertEquals(new BigDecimal("2.25"), result, "Expected correct evaluation with mixed operations and decimals");
    }

    @Test
    void testErrorHandlingAndHistory() throws Exception {
        // Division by zero should raise an IllegalArgumentException
        assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("10/0");
        }, "Expected an IllegalArgumentException when dividing by zero");

        // Verify no history record is added due to the error
        List<String> history = Main.getHistory();
        assertEquals("10/0", history.get(history.size() - 1)); // This should contain the expression that raised error

        // Ensure that subsequent valid calculations are recorded in history
        BigDecimal result = Main.evaluate("5+5");
        assertEquals(new BigDecimal("10"), result, "Expected correct evaluation after error");

        history = Main.getHistory();
        assertEquals("5+5 = 10", history.get(history.size() - 1));

        // Verify that clearing history works
        Main.clearHistory();
        assertTrue(Main.getHistory().isEmpty(), "Expected history to be empty after clearing");
    }
}