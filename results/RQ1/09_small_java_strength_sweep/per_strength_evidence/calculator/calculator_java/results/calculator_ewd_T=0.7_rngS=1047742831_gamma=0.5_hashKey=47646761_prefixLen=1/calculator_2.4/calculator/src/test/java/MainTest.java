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
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(BigDecimal.valueOf(14), result);
        assertEquals("2+3*4 = 14", Main.getHistory().get(0));
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(BigDecimal.valueOf(22.5), result);
        assertEquals("(2+3)*4.5 = 22.5", Main.getHistory().get(0));
    }

    @Test
    public void testErrorHandling() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3*4/");
        });
        assertEquals("Invalid RPN expression", exception.getMessage());

        Exception divisionByZeroException = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });
        assertEquals("Division by zero", divisionByZeroException.getMessage());

        Exception invalidCharacterException = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3*4a");
        });
        assertEquals("Invalid character at position 5: a", invalidCharacterException.getMessage());

        Exception mismatchedParenthesesException = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(2+3*4");
        });
        assertEquals("Mismatched parentheses", mismatchedParenthesesException.getMessage());

        assertEquals(0, Main.getHistory().size()); // Ensure no successful evaluations are recorded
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