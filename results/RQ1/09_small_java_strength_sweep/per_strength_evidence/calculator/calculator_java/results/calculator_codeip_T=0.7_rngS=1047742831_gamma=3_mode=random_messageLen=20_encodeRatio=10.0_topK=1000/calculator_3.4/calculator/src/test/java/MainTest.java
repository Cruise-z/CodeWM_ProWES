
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
        assertEquals(result.toPlainString(), "14");
        List<String> history = Main.getHistory();
        assertEquals(history, List.of("2+3*4 = 14"));
    }

    @Test
    void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(result.toPlainString(), "22.5");
        List<String> history = Main.getHistory();
        assertEquals(history, List.of("2+3*4 = 14", "(2+3)*4.5 = 22.5"));
    }

    @Test
    void testErrorHandlingAndHistory() {
        try {
            Main.evaluate("10/0");
            fail("Expected an IllegalArgumentException to be thrown for division by zero.");
        } catch (IllegalArgumentException e) {
            assertEquals(e.getMessage(), "Invalid expression: 10/0", "Expected clear error message for division by zero.");
        }

        // Check history only contains successful evaluations
        List<String> history = Main.getHistory();
        assertEquals(history, List.of("2+3*4 = 14", "(2+3)*4.5 = 22.5"));
    }

    @Test
    void testClearHistory() {
        Main.clearHistory();
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty(), "History should be empty after clearing.");
    }

    @Test
    void testUnaryMinus() {
        BigDecimal result = Main.evaluate("-3.5+4");
        assertEquals(result.toPlainString(), "0.5");
        List<String> history = Main.getHistory();
        assertEquals(history, List.of("2+3*4 = 14", "(2+3)*4.5 = 22.5", "-3.5+4 = 0.5"));
    }
}