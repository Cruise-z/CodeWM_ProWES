import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

class MainTest {

    @Test
    void testBasicRuntimeWiring() {
        // This test ensures that Main.main() runs without throwing exceptions
        Main.main(new String[]{});
    }

    @Test
    void testOperatorPrecedence() {
        BigDecimal expected = new BigDecimal("14");
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(expected, result);
        List<String> history = Main.getHistory();
        assertTrue(history.contains("2+3*4 = 14"));
    }

    @Test
    void testParenthesesAndDecimals() {
        BigDecimal expected = new BigDecimal("22.5");
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(expected, result);
        List<String> history = Main.getHistory();
        assertTrue(history.contains("(2+3)*4.5 = 22.5"));
    }

    @Test
    void testErrorAndHistory() {
        // Test division by zero error
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });
        assertEquals("Division by zero", exception.getMessage());

        // Test malformed number error
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1.2.3");
        });
        assertTrue(exception.getMessage().startsWith("Invalid character"));

        // Test mismatched parentheses error
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(1+2)");
        });
        assertEquals("Mismatched parentheses", exception.getMessage());

        // Test unexpected token error
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1+2*3$");
        });
        assertTrue(exception.getMessage().startsWith("Invalid character"));

        // History should only contain successful evaluations
        List<String> history = Main.getHistory();
        assertFalse(history.contains("1/0"));
        assertFalse(history.contains("1.2.3"));
        assertFalse(history.contains("(1+2)"));
        assertFalse(history.contains("1+2*3$"));
    }
}