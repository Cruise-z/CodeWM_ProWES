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
        assertEquals("(2+3)*4.5 = 22.5", Main.getHistory().get(0));
    }

    @Test
    public void testErrorHandling() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2/0");
        });
        assertEquals("Division by zero", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+");
        });
        assertEquals("Invalid character at position 2: ", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(2+3*4");
        });
        assertEquals("Mismatched parentheses: missing right parenthesis", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(2+3)4");
        });
        assertEquals("Invalid RPN expression", exception.getMessage());

        assertEquals(0, Main.getHistory().size(), "History should not contain failed evaluations");
    }

    @Test
    public void testHistoryRecording() {
        assertEquals(BigDecimal.valueOf(6), Main.evaluate("2+3*1"));
        assertEquals(BigDecimal.valueOf(9), Main.evaluate("(2+3)*1.5"));
        assertEquals("2+3*1 = 6", Main.getHistory().get(0));
        assertEquals("(2+3)*1.5 = 9", Main.getHistory().get(1));

        Main.clearHistory();
        assertEquals(0, Main.getHistory().size(), "History should be empty after clearing");
    }
}