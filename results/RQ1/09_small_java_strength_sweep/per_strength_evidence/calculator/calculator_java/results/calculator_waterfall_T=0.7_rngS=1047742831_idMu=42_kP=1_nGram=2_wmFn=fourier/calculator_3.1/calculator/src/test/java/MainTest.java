import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

import java.math.BigDecimal;
import java.util.List;

class MainTest {

    @Test
    void testBasicRuntimeWiring() {
        // This test ensures that Main.main runs without throwing exceptions and returns quickly.
        Main.main(new String[]{});
        // No assertions needed as the method should just run without I/O or side effects
    }

    @Test
    void testOperatorPrecedence() {
        // Testing the expression "2+3*4" which should return 14
        BigDecimal expected = new BigDecimal("14");
        BigDecimal result = Main.evaluate("2+3*4");
        Assertions.assertEquals(expected, result);
        
        // Verify history
        List<String> history = Main.getHistory();
        Assertions.assertEquals(1, history.size());
        Assertions.assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    void testParenthesesAndDecimals() {
        // Testing the expression "(2+3)*4.5" which should return 22.5
        BigDecimal expected = new BigDecimal("22.5");
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        Assertions.assertEquals(expected, result);
        
        // Verify history
        List<String> history = Main.getHistory();
        Assertions.assertEquals(2, history.size());
        Assertions.assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }

    @Test
    void testErrorAndHistory() {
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

        // Testing mismatched parentheses which should throw IllegalArgumentException
        exception = Assertions.assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(1+2)");
        });
        Assertions.assertEquals("Mismatched parentheses", exception.getMessage());

        // Verify history only contains successful evaluations
        List<String> history = Main.getHistory();
        Assertions.assertEquals(2, history.size()); // Only successful evaluations are recorded
    }
}