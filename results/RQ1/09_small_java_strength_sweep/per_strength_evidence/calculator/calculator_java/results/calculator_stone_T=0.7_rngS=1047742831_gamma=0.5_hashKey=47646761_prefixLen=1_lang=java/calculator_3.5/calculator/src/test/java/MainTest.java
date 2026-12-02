import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.clearHistory(); // Ensure history is cleared before each test
    }

    @Test
    public void testOperatorPrecedence() {
        assertEquals(BigDecimal.valueOf(14), Main.evaluate("2+3*4"));
        assertEquals("2+3*4 = 14", Main.getHistory().get(0));
    }

    @Test
    public void testParenthesesAndDecimals() {
        assertEquals(BigDecimal.valueOf(22.5), Main.evaluate("(2+3)*4.5"));
        assertEquals("2+3*4 = 14", Main.getHistory().get(0)); // From previous test
        assertEquals("(2+3)*4.5 = 22.5", Main.getHistory().get(1));
    }

    @Test
    public void testErrorHandling() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2/0");
        });
        assertEquals("Division by zero", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+*3");
        });
        assertEquals("Invalid operator symbol: *", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(2+3*4");
        });
        assertEquals("Mismatched parentheses", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3*4)");
        });
        assertEquals("Mismatched parentheses", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2++3");
        });
        assertEquals("Invalid operator symbol: +", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3*4 5");
        });
        assertEquals("Invalid character at position 9: 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3*4a");
        });
        assertEquals("Invalid number format: 4a", exception.getMessage());

        assertEquals("2+3*4 = 14", Main.getHistory().get(0)); // From previous tests
        assertEquals("(2+3)*4.5 = 22.5", Main.getHistory().get(1)); // From previous tests
    }

    @Test
    public void testHistoryRecordingOnlySuccessfulEvaluations() {
        try {
            Main.evaluate("2+3*4");
        } catch (IllegalArgumentException ignored) {}

        try {
            Main.evaluate("2/0");
        } catch (IllegalArgumentException ignored) {}

        assertEquals(1, Main.getHistory().size());
        assertEquals("2+3*4 = 14", Main.getHistory().get(0));

        try {
            Main.evaluate("(2+3)*4.5");
        } catch (IllegalArgumentException ignored) {}

        assertEquals(2, Main.getHistory().size());
        assertEquals("2+3*4 = 14", Main.getHistory().get(0));
        assertEquals("(2+3)*4.5 = 22.5", Main.getHistory().get(1));

        try {
            Main.evaluate("2+*3");
        } catch (IllegalArgumentException ignored) {}

        assertEquals(2, Main.getHistory().size()); // History should not grow
    }
}