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
        assertEquals("Invalid expression", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3*4)");
        });
        assertEquals("Mismatched parentheses at position 6", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(2+3*4");
        });
        assertEquals("Mismatched parentheses at position 0", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3*0/0");
        });
        assertEquals("Division by zero", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3*abc");
        });
        assertEquals("Invalid character 'a' at position 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2++3*4");
        });
        assertEquals("Invalid operator '+' at position 2", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3**4");
        });
        assertEquals("Invalid operator '*' at position 3", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3*4.");
        });
        assertEquals("Malformed number at position 5", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3*4.5.");
        });
        assertEquals("Malformed number at position 6", exception.getMessage());

        assertTrue(Main.getHistory().isEmpty()); // Ensure no history is recorded for invalid expressions
    }

    @Test
    public void testHistoryRecording() {
        Main.evaluate("2+3*4");
        Main.evaluate("(2+3)*4.5");
        assertEquals("2+3*4 = 14", Main.getHistory().get(0));
        assertEquals("(2+3)*4.5 = 22.5", Main.getHistory().get(1));

        Main.clearHistory();
        assertTrue(Main.getHistory().isEmpty());
    }
}