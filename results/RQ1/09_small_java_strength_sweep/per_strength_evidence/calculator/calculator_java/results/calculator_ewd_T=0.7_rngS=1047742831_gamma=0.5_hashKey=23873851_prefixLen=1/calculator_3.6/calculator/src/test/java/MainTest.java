import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {
    @BeforeEach
    void setUp() {
        Main.clearHistory(); // Ensure history is cleared before each test
    }

    @Test
    void testOperatorPrecedence() {
        BigDecimal expected = new BigDecimal("14");
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(expected, result);

        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    void testParenthesesAndDecimals() {
        BigDecimal expected = new BigDecimal("22.5");
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(expected, result);

        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    void testErrorAndHistory() {
        // Division by zero
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });
        assertEquals("Division by zero", exception.getMessage());

        // Malformed number
        Exception malformedNumberException = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1.2.3");
        });
        assertEquals("Malformed number at position 2", malformedNumberException.getMessage());

        // Mismatched parenthesis
        Exception mismatchedParenthesisException = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(1+2*");
        });
        assertEquals("Mismatched parenthesis", mismatchedParenthesisException.getMessage());

        // Unexpected character
        Exception unexpectedCharacterException = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1$");
        });
        assertEquals("Unexpected character at position 1", unexpectedCharacterException.getMessage());

        // Check history only records successful evaluations
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());

        // Valid expression should be recorded in history
        Main.evaluate("3-2");
        history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("3-2 = 1", history.get(0));
    }

    @Test
    void testDeterministicDemo() {
        // This test ensures that Main.main() executes without errors and leaves history as expected
        Main.main(new String[]{});
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
        Main.clearHistory(); // Clean up after the deterministic demo
    }
}