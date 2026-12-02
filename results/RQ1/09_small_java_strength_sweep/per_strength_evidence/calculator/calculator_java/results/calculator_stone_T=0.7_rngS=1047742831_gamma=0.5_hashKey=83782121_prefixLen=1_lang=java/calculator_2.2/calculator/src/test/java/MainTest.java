import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.clearHistory(); // Ensure history is cleared before each test
    }

    @Test
    public void testOperatorPrecedence() {
        assertEquals(new BigDecimal("14"), Main.evaluate("2+3*4"));
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    public void testParenthesesAndDecimals() {
        assertEquals(new BigDecimal("22.5"), Main.evaluate("(2+3)*4.5"));
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    public void testErrorHandlingDivisionByZero() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });
        assertEquals("Division by zero", exception.getMessage());
        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // History should not contain failed evaluations
    }

    @Test
    public void testErrorHandlingInvalidCharacter() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3*4!");
        });
        assertTrue(exception.getMessage().startsWith("Invalid character at position"));
        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // History should not contain failed evaluations
    }

    @Test
    public void testUnaryMinus() {
        assertEquals(new BigDecimal("-3"), Main.evaluate("-3"));
        assertEquals(new BigDecimal("-3"), Main.evaluate("0-3"));
        assertEquals(new BigDecimal("3"), Main.evaluate("--3"));
        assertEquals(new BigDecimal("3"), Main.evaluate("-(-3)"));

        List<String> history = Main.getHistory();
        assertEquals(4, history.size());
        assertEquals("-3 = -3", history.get(0));
        assertEquals("0-3 = -3", history.get(1));
        assertEquals("--3 = 3", history.get(2));
        assertEquals("-(-3) = 3", history.get(3));
    }

    @Test
    public void testClearHistory() {
        Main.evaluate("2+3*4");
        Main.evaluate("(2+3)*4.5");
        assertEquals(2, Main.getHistory().size());

        Main.clearHistory();
        assertEquals(0, Main.getHistory().size());
    }
}