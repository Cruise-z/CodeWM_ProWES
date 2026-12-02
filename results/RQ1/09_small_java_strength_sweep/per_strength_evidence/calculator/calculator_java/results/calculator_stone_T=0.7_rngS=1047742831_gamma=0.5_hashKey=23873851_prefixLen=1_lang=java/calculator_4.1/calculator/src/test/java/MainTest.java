import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void basicRuntimeWiring() {
        Main.main(new String[]{});
        // This just ensures the main method runs without errors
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
        assertEquals(2, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }

    @Test
    public void testErrorAndHistory() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("5/0");
        });
        assertNotNull(exception);
        assertTrue(exception.getMessage().contains("Division by zero at position"));

        List<String> history = Main.getHistory();
        // Division by zero shouldn't be added to history
        assertEquals(2, history.size());

        // Additional checks to ensure no side effects in tests
        Main.clearHistory();
        history = Main.getHistory();
        assertEquals(0, history.size());

        // Valid evaluation should be added to history
        Main.evaluate("10/2");
        history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("10/2 = 5", history.get(0));
    }
}