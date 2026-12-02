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

        exception = assertThrows(NumberFormatException.class, () -> {
            Main.evaluate("2+3a4");
        });
        assertEquals("Invalid number format: 3a4", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("-2+3-4");
        });
        assertEquals("Unary minus not supported in this position", exception.getMessage());

        assertEquals(0, Main.getHistory().size()); // Ensure no history is recorded for errors
    }

    @Test
    public void testHistoryRecording() {
        Main.evaluate("5+5");
        Main.evaluate("10*10");
        assertEquals("5+5 = 10", Main.getHistory().get(0));
        assertEquals("10*10 = 100", Main.getHistory().get(1));

        Main.clearHistory();
        assertEquals(0, Main.getHistory().size());
    }
}