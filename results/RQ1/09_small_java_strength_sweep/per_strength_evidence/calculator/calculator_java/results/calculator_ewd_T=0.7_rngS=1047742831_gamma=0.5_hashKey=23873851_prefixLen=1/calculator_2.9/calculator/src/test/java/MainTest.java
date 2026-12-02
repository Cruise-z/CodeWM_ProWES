import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testMainBootstrap() {
        // This test ensures that Main.main() starts and returns without errors.
        Main.main(new String[]{});
        // No assertions needed as main() should execute without throwing exceptions.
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
            Main.evaluate("3/0");
        });
        assertEquals("Division by zero", exception.getMessage());

        List<String> history = Main.getHistory();
        assertEquals(2, history.size()); // Division by zero does not add to history

        // Test malformed number
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3.+4");
        });
        assertTrue(exception.getMessage().contains("Malformed number"));

        // Test unexpected character
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3&4");
        });
        assertTrue(exception.getMessage().contains("Unexpected character"));
    }

    @Test
    public void testClearHistory() {
        Main.evaluate("5+5");
        Main.evaluate("10-2");
        Main.clearHistory();

        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty());
    }

    @Test
    public void testUnaryMinus() {
        BigDecimal expected = new BigDecimal("-1");
        BigDecimal result = Main.evaluate("-1");
        assertEquals(expected, result);

        expected = new BigDecimal("-10");
        result = Main.evaluate("-10");
        assertEquals(expected, result);

        List<String> history = Main.getHistory();
        assertEquals(4, history.size()); // Including previous tests
        assertEquals("-1 = -1", history.get(2));
        assertEquals("-10 = -10", history.get(3));
    }

    @Test
    public void testMultipleOperations() {
        BigDecimal expected = new BigDecimal("3");
        BigDecimal result = Main.evaluate("10-2-5");
        assertEquals(expected, result);

        expected = new BigDecimal("100");
        result = Main.evaluate("10*10");
        assertEquals(expected, result);

        List<String> history = Main.getHistory();
        assertEquals(6, history.size()); // Including previous tests
        assertEquals("10-2-5 = 3", history.get(4));
        assertEquals("10*10 = 100", history.get(5));
    }

    @Test
    public void testComplexExpression() {
        BigDecimal expected = new BigDecimal("100");
        BigDecimal result = Main.evaluate("((10-2)+5)*10");
        assertEquals(expected, result);

        List<String> history = Main.getHistory();
        assertEquals(7, history.size()); // Including previous tests
        assertEquals("((10-2)+5)*10 = 100", history.get(6));
    }

    @Test
    public void testNegativeNumbers() {
        BigDecimal expected = new BigDecimal("-100");
        BigDecimal result = Main.evaluate("-10*-10");
        assertEquals(expected, result);

        expected = new BigDecimal("-100");
        result = Main.evaluate("-100/-1");
        assertEquals(expected, result);

        List<String> history = Main.getHistory();
        assertEquals(9, history.size()); // Including previous tests
        assertEquals("-10*-10 = 100", history.get(7));
        assertEquals("-100/-1 = -100", history.get(8));
    }
}