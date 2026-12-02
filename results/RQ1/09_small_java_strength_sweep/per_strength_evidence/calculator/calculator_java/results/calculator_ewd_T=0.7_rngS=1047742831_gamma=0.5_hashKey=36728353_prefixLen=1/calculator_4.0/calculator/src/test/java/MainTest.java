import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    @BeforeEach
    void setUp() {
        Main.clearHistory(); // Ensure clean history before each test
    }

    @Test
    void testEvaluateOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2 + 3 * 4");
        assertEquals(new BigDecimal("14"), result);

        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2 + 3 * 4 = 14", history.get(0));
    }

    @Test
    void testEvaluateParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2 + 3) * 4.5");
        assertEquals(new BigDecimal("22.5"), result);

        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("(2 + 3) * 4.5 = 22.5", history.get(0));
    }

    @Test
    void testErrorDivisionByZero() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Main.evaluate("1 / 0")
        );

        String expectedMessage = "1 / 0: Cannot divide by zero at position 4";
        assertEquals(expectedMessage, exception.getMessage());

        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // No successful evaluation, history should be empty
    }

    @Test
    void testErrorMalformedNumber() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Main.evaluate("2 + .3")
        );

        String expectedMessage = "2 + .3: Invalid number at position 3";
        assertEquals(expectedMessage, exception.getMessage());

        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // No successful evaluation, history should be empty
    }

    @Test
    void testErrorMismatchedParentheses() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> Main.evaluate("(2 + 3) * 4.")
        );

        String expectedMessage = "(2 + 3) * 4.: Mismatched parentheses";
        assertEquals(expectedMessage, exception.getMessage());

        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // No successful evaluation, history should be empty
    }
}