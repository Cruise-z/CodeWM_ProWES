import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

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
            Main.evaluate("10/0");
        });
        assertEquals("Division by zero at position 3", exception.getMessage());

        List<String> history = Main.getHistory();
        assertEquals(2, history.size()); // No new entry for invalid expression

        // Test division by zero again
        Exception secondException = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("5/0");
        });
        assertEquals("Division by zero at position 2", secondException.getMessage());

        history = Main.getHistory();
        assertEquals(2, history.size()); // Still no new entry

        // Valid expression should be recorded
        BigDecimal validExpected = new BigDecimal("5");
        BigDecimal validResult = Main.evaluate("5");
        assertEquals(validExpected, validResult);

        history = Main.getHistory();
        assertEquals(3, history.size());
        assertEquals("5 = 5", history.get(2));
    }

    @Test
    public void testClearHistory() {
        Main.evaluate("3+4");
        Main.evaluate("5*5");
        
        List<String> history = Main.getHistory();
        assertEquals(5, history.size()); // Previous tests plus new ones

        Main.clearHistory();
        history = Main.getHistory();
        assertEquals(0, history.size()); // History should be cleared
    }

    @Test
    public void testUnaryMinus() {
        BigDecimal expected = new BigDecimal("-1");
        BigDecimal result = Main.evaluate("-1");
        assertEquals(expected, result);

        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("-1 = -1", history.get(0));

        Main.evaluate("-5+3");
        expected = new BigDecimal("-2");
        result = Main.evaluate("-5+3");
        assertEquals(expected, result);

        history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("-5+3 = -2", history.get(1));
    }
}