import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.clearHistory(); // Clear history before each test
    }

    @Test
    public void testBasicRuntimeWiring() {
        Main.main(new String[]{}); // Ensure it starts and returns without I/O or side effects
    }

    @Test
    public void testOperatorPrecedence() {
        BigDecimal expected = new BigDecimal("14");
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(expected, result);

        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal expected = new BigDecimal("22.5");
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(expected, result);

        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    public void testErrorHandlingAndHistory() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("5/0");
        });
        assertEquals("Division by zero", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3*(");
        });
        assertTrue(exception.getMessage().contains("Mismatched parentheses"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3a4");
        });
        assertTrue(exception.getMessage().contains("Invalid character"));

        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // History should only contain successful evaluations
    }
}