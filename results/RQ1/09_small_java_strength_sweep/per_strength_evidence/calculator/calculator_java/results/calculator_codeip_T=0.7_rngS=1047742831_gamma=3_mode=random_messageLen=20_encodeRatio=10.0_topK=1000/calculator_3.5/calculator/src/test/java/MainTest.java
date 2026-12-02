
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testBasicRuntimeWiring() {
        Main.main(new String[]{});
        // This test checks that Main.main can start and finish without exceptions.
        // Since the method is deterministic and does not perform I/O, we assert nothing specific here.
        assertTrue(true, "Main.main should execute without throwing an exception.");
    }

    @Test
    void testOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result, "Operator precedence failed for expression \"2+3*4\".");

        // Check history for the expression
        List<String> history = Main.getHistory();
        assertTrue(history.contains("2+3*4 = 14"), "History does not contain the record for expression \"2+3*4\".");
    }

    @Test
    void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result, "Parentheses and decimals failed for expression \"(2+3)*4.5\".");

        // Check history for the expression
        List<String> history = Main.getHistory();
        assertTrue(history.contains("(2+3)*4.5 = 22.5"), "History does not contain the record for expression \"(2+3)*4.5\".");
    }

    @Test
    void testErrorHandlingAndHistory() {
        // Division by zero should throw IllegalArgumentException
        assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("10/0");
        }, "Division by zero did not throw IllegalArgumentException.");

        // Check history does not contain the failed division
        List<String> history = Main.getHistory();
        assertFalse(history.contains("10/0"), "History incorrectly contains record for division by zero.");

        // Negative number test
        BigDecimal resultNegative = Main.evaluate("-3.5+4");
        assertEquals(new BigDecimal("0.5"), resultNegative, "Failed handling negative literals in expression \"-3.5+4\".");

        // Check history for the negative expression
        assertTrue(history.contains("-3.5+4 = 0.5"), "History does not contain the record for expression \"-3.5+4\".");

        // Clear history and verify empty
        Main.clearHistory();
        assertTrue(Main.getHistory().isEmpty(), "History was not cleared correctly.");
    }
}