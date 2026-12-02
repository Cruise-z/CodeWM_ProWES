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
        BigDecimal expected = new BigDecimal("14");
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(expected, result, "Expected result of '2+3*4' is 14");

        List<String> history = Main.getHistory();
        assertEquals("2+3*4 = 14", history.get(history.size() - 1), "History should record '2+3*4 = 14'");
    }

    @Test
    void testParenthesesAndDecimals() {
        BigDecimal expected = new BigDecimal("22.5");
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(expected, result, "Expected result of '(2+3)*4.5' is 22.5");

        List<String> history = Main.getHistory();
        assertEquals("(2+3)*4.5 = 22.5", history.get(history.size() - 1), "History should record '(2+3)*4.5 = 22.5'");
    }

    @Test
    void testErrorHandlingAndHistory() {
        // Division by zero should throw IllegalArgumentException
        assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        }, "Evaluating '1/0' should throw IllegalArgumentException due to division by zero.");

        // Check history only contains successful evaluations
        Main.clearHistory(); // Clear previous entries
        Main.evaluate("5+5");
        Main.evaluate("10/2");

        try {
            Main.evaluate("10/0"); // This should add nothing to history due to the exception
        } catch (IllegalArgumentException ignored) {}

        List<String> history = Main.getHistory();
        assertEquals(2, history.size(), "History should only contain successful evaluations.");
        assertEquals("5+5 = 10", history.get(0), "First history entry should be '5+5 = 10'");
        assertEquals("10/2 = 5", history.get(1), "Second history entry should be '10/2 = 5'");
    }
}