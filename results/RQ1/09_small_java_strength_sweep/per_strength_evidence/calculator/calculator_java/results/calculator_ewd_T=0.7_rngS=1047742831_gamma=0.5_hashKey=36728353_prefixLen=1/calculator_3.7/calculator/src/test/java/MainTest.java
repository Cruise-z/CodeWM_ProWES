import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

public class MainTest {

    private static final BigDecimal SCALE_10_HALF_UP = new BigDecimal(1).setScale(10, BigDecimal.ROUND_HALF_UP);

    @BeforeEach
    void setUp() {
        Main.clearHistory(); // Ensure history is cleared before each test
    }

    @Test
    void testEvaluateOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2 + 3 * 4");
        assertEquals(new BigDecimal(14), result);

        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2 + 3 * 4 = 14", history.get(0));
    }

    @Test
    void testEvaluateParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2 + 3) * 4.5");
        assertEquals(new BigDecimal(22.5).setScale(10, BigDecimal.ROUND_HALF_UP), result);

        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("(2 + 3) * 4.5 = 22.5", history.get(0));
    }

    @Test
    void testErrorHandlingDivisionByZero() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1 / 0");
        });

        assertTrue(exception.getMessage().contains("Division by zero"));
        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // No record of failed evaluation in history
    }

    @Test
    void testErrorHandlingMalformedNumber() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1.5 + .5"); // Malformed number due to missing digit before decimal point
        });

        assertTrue(exception.getMessage().contains("Malformed number at position"));
        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // No record of failed evaluation in history
    }

    @Test
    void testErrorHandlingUnexpectedCharacter() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1 $ 5"); // Unexpected character '$'
        });

        assertTrue(exception.getMessage().contains("Unexpected character at position"));
        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // No record of failed evaluation in history
    }

    @Test
    void testErrorHandlingMismatchedParentheses() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(1 + 5"); // Missing closing parenthesis
        });

        assertTrue(exception.getMessage().contains("Mismatched parenthesis at position"));
        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // No record of failed evaluation in history
    }

    @Test
    void testUnaryMinusHandling() {
        BigDecimal result = Main.evaluate("-1 + (-2) * -3");
        assertEquals(new BigDecimal(7), result);

        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("-1 + (-2) * -3 = 7", history.get(0));
    }
}