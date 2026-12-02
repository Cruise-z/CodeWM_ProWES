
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
            Main.evaluate("1/0");
        }, "Expected IllegalArgumentException when dividing by zero.");

        // Check history should not contain failed evaluations
        List<String> history = Main.getHistory();
        assertFalse(history.contains("1/0"), "History incorrectly contains record for failed expression \"1/0\".");

        // Negative number test
        BigDecimal result = Main.evaluate("-3.5+4");
        assertEquals(new BigDecimal("0.5"), result, "Failed handling negative numbers in expression \"-3.5+4\".");

        // Check history for the expression
        assertTrue(history.contains("-3.5+4 = 0.5"), "History does not contain the record for expression \"-3.5+4\".");

        // Clear history and check if history is cleared
        Main.clearHistory();
        assertTrue(Main.getHistory().isEmpty(), "History was not cleared correctly.");
    }
}