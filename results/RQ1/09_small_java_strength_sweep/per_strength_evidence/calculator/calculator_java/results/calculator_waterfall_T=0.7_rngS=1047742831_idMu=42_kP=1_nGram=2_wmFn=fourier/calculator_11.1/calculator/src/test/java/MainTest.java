import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.math.BigDecimal;
import java.util.List;

class MainTest {

    @Test
    void testBasicRuntimeWiring() {
        // This test ensures that Main.main() can be called without throwing exceptions and returns quickly.
        Main.main(new String[]{});
        // No assertion needed for basic runtime check, absence of exceptions indicates success.
    }

    @Test
    void testOperatorPrecedence() {
        // Testing the evaluation of an expression with correct operator precedence.
        BigDecimal expected = new BigDecimal("14");
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(expected, result);
        
        // Checking history after evaluation
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    void testParenthesesAndDecimals() {
        // Testing the evaluation of an expression with parentheses and decimals.
        BigDecimal expected = new BigDecimal("22.5");
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(expected, result);
        
        // Checking history after evaluation
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }

    @Test
    void testErrorHandlingAndHistory() {
        // Testing division by zero which should throw an exception.
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });
        assertEquals("Division by zero.", exception.getMessage());

        // Testing invalid character in expression which should throw an exception.
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1&2");
        });
        assertEquals("Invalid character '&' at position 1.", exception.getMessage());

        // Testing malformed expression which should throw an exception.
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(1+2*3");
        });
        assertEquals("Mismatched parentheses.", exception.getMessage());

        // Testing history after failed evaluations, it should remain unchanged.
        List<String> history = Main.getHistory();
        assertEquals(2, history.size()); // History should not include failed evaluations.
    }
}