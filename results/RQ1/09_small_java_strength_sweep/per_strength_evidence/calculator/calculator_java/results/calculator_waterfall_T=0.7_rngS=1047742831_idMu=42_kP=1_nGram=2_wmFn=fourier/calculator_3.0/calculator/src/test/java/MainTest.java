import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

import java.math.BigDecimal;
import java.util.List;

class MainTest {

    @Test
    void testBasicRuntimeWiring() {
        // This test ensures that Main.main() can be called without throwing exceptions and returns quickly
        Main.main(new String[]{});
        // Since Main.main() doesn't do any I/O, we can only assert that it completes without errors
    }

    @Test
    void testOperatorPrecedence() {
        // Testing the expression "2+3*4" which should return 14
        BigDecimal expected = new BigDecimal("14");
        BigDecimal result = Main.evaluate("2+3*4");
        Assertions.assertEquals(expected, result);

        // Checking history
        List<String> history = Main.getHistory();
        Assertions.assertEquals("2+3*4 = 14", history.get(history.size() - 1));
    }

    @Test
    void testParenthesesAndDecimals() {
        // Testing the expression "(2+3)*4.5" which should return 22.5
        BigDecimal expected = new BigDecimal("22.5");
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        Assertions.assertEquals(expected, result);

        // Checking history
        List<String> history = Main.getHistory();
        Assertions.assertEquals("(2+3)*4.5 = 22.5", history.get(history.size() - 1));
    }

    @Test
    void testErrorHandlingAndHistory() {
        // Testing division by zero which should throw IllegalArgumentException
        IllegalArgumentException exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });
        Assertions.assertEquals("Division by zero", exception.getMessage());

        // Testing invalid character which should throw IllegalArgumentException
        exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1&2");
        });
        Assertions.assertEquals("Invalid character '&' at position 1", exception.getMessage());

        // Testing malformed number which should throw IllegalArgumentException
        exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1.2.3");
        });
        Assertions.assertEquals("Invalid character '.' at position 3", exception.getMessage());

        // Testing mismatched parentheses which should throw IllegalArgumentException
        exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(1+2)");
        });
        Assertions.assertNotEquals("Mismatched parentheses", exception.getMessage()); // This should succeed since it's balanced

        exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(1+2");
        });
        Assertions.assertEquals("Mismatched parentheses", exception.getMessage());

        // Checking history only contains successful evaluations
        List<String> history = Main.getHistory();
        for (String entry : history) {
            Assertions.assertFalse(entry.contains("/0"), "History should not contain failed evaluations");
            Assertions.assertFalse(entry.contains("&"), "History should not contain failed evaluations");
            Assertions.assertFalse(entry.contains("1.2.3"), "History should not contain failed evaluations");
            Assertions.assertFalse(entry.contains("(1+2"), "History should not contain failed evaluations");
        }
    }
}