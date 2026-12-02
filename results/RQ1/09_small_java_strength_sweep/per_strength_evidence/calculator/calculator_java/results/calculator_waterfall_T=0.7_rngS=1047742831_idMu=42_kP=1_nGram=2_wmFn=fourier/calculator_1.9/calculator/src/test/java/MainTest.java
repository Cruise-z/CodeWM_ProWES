import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

class MainTest {

    @Test
    void testBasicRuntimeWiring() {
        // This test ensures that Main.main() runs without throwing exceptions and returns quickly.
        Main.main(new String[]{});
        // No assertions needed for this test as we are checking for normal execution.
    }

    @Test
    void testOperatorPrecedence() {
        // Testing the expression "2+3*4" which should evaluate to 14.
        BigDecimal expected = new BigDecimal("14");
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(expected, result);
        
        // Verify history
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    void testParenthesesAndDecimals() {
        // Testing the expression "(2+3)*4.5" which should evaluate to 22.5.
        BigDecimal expected = new BigDecimal("22.5");
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(expected, result);
        
        // Verify history
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }

    @Test
    void testErrorAndHistory() {
        // Testing division by zero which should throw an exception.
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });
        assertEquals("Division by zero", exception.getMessage());

        // Testing invalid character which should throw an exception.
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1&2");
        });
        assertTrue(exception.getMessage().startsWith("Invalid character"));

        // Testing malformed expression which should throw an exception.
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1+");
        });
        assertEquals("Insufficient operands for operator '+'", exception.getMessage());

        // Testing mismatched parentheses which should throw an exception.
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(1+2)");
        });
        // This should not throw an exception, so we clear the history manually.
        Main.clearHistory();

        // Verify history only contains successful evaluations
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }
}