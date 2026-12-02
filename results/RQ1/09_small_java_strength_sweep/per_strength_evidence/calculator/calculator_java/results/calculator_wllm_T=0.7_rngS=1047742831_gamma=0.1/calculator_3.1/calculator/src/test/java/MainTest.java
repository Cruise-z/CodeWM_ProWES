import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

class MainTest {

    @BeforeEach
    void setUp() {
        // Clear history before each test to ensure tests are independent
        Main.clearHistory();
    }

    @Test
    void testOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(BigDecimal.valueOf(14), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    void testErrorHandlingDivisionByZero() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });
        assertEquals("Division by zero", exception.getMessage());
        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // History should only contain successful evaluations
    }

    @Test
    void testErrorHandlingInvalidCharacter() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+*3");
        });
        assertTrue(exception.getMessage().startsWith("Invalid character at position"));
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());
    }

    @Test
    void testErrorHandlingMismatchedParentheses() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(2+3*4");
        });
        assertEquals("Mismatched parentheses", exception.getMessage());
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());
    }

    @Test
    void testErrorHandlingMalformedExpression() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2++3");
        });
        assertTrue(exception.getMessage().startsWith("Invalid character at position"));
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());
    }

    @Test
    void testUnaryMinusHandling() {
        BigDecimal result = Main.evaluate("-5+3");
        assertEquals(BigDecimal.valueOf(-2), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("-5+3 = -2", history.get(0));

        result = Main.evaluate("(-5)+3");
        assertEquals(BigDecimal.valueOf(-2), result);
        assertEquals(2, history.size());
        assertEquals("(-5)+3 = -2", history.get(1));

        result = Main.evaluate("3-(-5)");
        assertEquals(BigDecimal.valueOf(8), result);
        assertEquals(3, history.size());
        assertEquals("3-(-5) = 8", history.get(2));
    }
}