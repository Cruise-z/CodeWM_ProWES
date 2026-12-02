import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        // Clear history before each test
        Main.clearHistory();
    }

    @Test
    public void testEvaluateOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(BigDecimal.valueOf(14), result);
        assertEquals("2+3*4 = 14", Main.getHistory().get(0));
    }

    @Test
    public void testEvaluateParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(BigDecimal.valueOf(22.5), result);
        assertEquals("(2+3)*4.5 = 22.5", Main.getHistory().get(0));
    }

    @Test
    public void testEvaluateErrorHandling() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3*4/0");
        });
        assertEquals("Division by zero at position 7", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3*4a");
        });
        assertEquals("Invalid character at position 5: a", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(2+3*4");
        });
        assertEquals("Mismatched parentheses", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3*4)");
        });
        assertEquals("Mismatched parentheses", exception.getMessage());

        assertEquals(0, Main.getHistory().size()); // Ensure no history is recorded for failed evaluations
    }

    @Test
    public void testHistoryRecording() {
        Main.evaluate("2+3*4");
        Main.evaluate("(2+3)*4.5");
        assertEquals(2, Main.getHistory().size());
        assertEquals("2+3*4 = 14", Main.getHistory().get(0));
        assertEquals("(2+3)*4.5 = 22.5", Main.getHistory().get(1));

        Main.clearHistory();
        assertEquals(0, Main.getHistory().size());
    }
}