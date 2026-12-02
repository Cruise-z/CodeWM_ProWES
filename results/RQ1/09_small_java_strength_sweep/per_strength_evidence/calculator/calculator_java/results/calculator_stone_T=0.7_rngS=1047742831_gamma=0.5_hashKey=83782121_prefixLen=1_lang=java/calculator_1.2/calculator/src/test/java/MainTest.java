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
        Main.main(new String[]{}); // Ensure main runs without errors
    }

    @Test
    public void testOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(BigDecimal.valueOf(14), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(BigDecimal.valueOf(22.5), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    public void testErrorHandlingDivisionByZero() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });
        assertTrue(exception.getMessage().contains("Division by zero"));
        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // History should not contain failed evaluation
    }

    @Test
    public void testUnaryMinus() {
        BigDecimal result = Main.evaluate("-2+3");
        assertEquals(BigDecimal.valueOf(1), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("-2+3 = 1", history.get(0));
    }

    @Test
    public void testMultipleOperations() {
        BigDecimal result = Main.evaluate("3*(4+5)-6/2");
        assertEquals(BigDecimal.valueOf(33), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("3*(4+5)-6/2 = 33", history.get(0));
    }

    @Test
    public void testClearHistory() {
        Main.evaluate("2+3");
        Main.evaluate("4*5");
        Main.clearHistory();
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());
    }
}