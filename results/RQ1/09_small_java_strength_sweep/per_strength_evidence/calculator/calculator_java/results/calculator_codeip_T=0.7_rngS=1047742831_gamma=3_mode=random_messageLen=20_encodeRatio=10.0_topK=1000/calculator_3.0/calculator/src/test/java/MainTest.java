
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
        assertEquals(new BigDecimal("14"), result, "Expected result of 2+3*4 is 14");

        List<String> history = Main.getHistory();
        assertEquals("2+3*4 = 14", history.get(history.size() - 1), "History should contain '2+3*4 = 14'");
    }

    @Test
    void testParenthesesAndDecimals() throws Exception {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result, "Expected result of (2+3)*4.5 is 22.5");

        List<String> history = Main.getHistory();
        assertEquals("(2+3)*4.5 = 22.5", history.get(history.size() - 1), "History should contain '(2+3)*4.5 = 22.5'");
    }

    @Test
    void testErrorHandlingAndHistory() {
        assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("5/0");  // Division by zero should throw IllegalArgumentException
        }, "Expected division by zero to throw IllegalArgumentException");

        assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("5/");  // Malformed expression should throw IllegalArgumentException
        }, "Expected malformed expression to throw IllegalArgumentException");

        assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("5+(3"));  // Mismatched parentheses should throw IllegalArgumentException
        }, "Expected mismatched parentheses to throw IllegalArgumentException");

        // Check history only contains successful evaluations
        List<String> history = Main.getHistory();
        for (String record : history) {
            assertFalse(record.contains("/0"), "History should not contain failed division by zero");
            assertFalse(record.contains("/"), "History should not contain malformed expressions");
            assertFalse(record.contains("("), "History should not contain mismatched parentheses");
        }
    }

    @Test
    void testClearHistory() throws Exception {
        Main.evaluate("1+2");
        Main.clearHistory();

        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty(), "History should be empty after clearing");
    }

    @Test
    void testUnaryMinus() throws Exception {
        BigDecimal result = Main.evaluate("-5+3");
        assertEquals(new BigDecimal("-2"), result, "Expected result of -5+3 is -2");

        List<String> history = Main.getHistory();
        assertEquals("-5+3 = -2", history.get(history.size() - 1), "History should contain '-5+3 = -2'");
    }
}