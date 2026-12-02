import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    @BeforeEach
    void setUp() {
        Main.clearHistory(); // Ensure history is cleared before each test
    }

    @Test
    void testOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);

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
        assertEquals(0, history.size()); // No successful evaluation should be recorded in history
    }

    @Test
    void testErrorHandlingMalformedNumber() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1.2.3+4");
        });

        assertEquals("Malformed number at position 3", exception.getMessage());

        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // No successful evaluation should be recorded in history
    }

    @Test
    void testErrorHandlingMismatchedParentheses() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(2+3*4");
        });

        assertEquals("Mismatched parentheses at position 6", exception.getMessage());

        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // No successful evaluation should be recorded in history
    }

    @Test
    void testErrorHandlingUnexpectedCharacter() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3$4");
        });

        assertEquals("Unexpected character at position 3: $", exception.getMessage());

        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // No successful evaluation should be recorded in history
    }
}