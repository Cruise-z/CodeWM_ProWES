import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testEvaluateOperatorPrecedence() {
        BigDecimal expected = new BigDecimal("14");
        BigDecimal actual = Main.evaluate("2+3*4");
        assertEquals(expected, actual);
        assertEquals("2+3*4 = 14", Main.getHistory().get(0));
    }

    @Test
    public void testEvaluateParenthesesAndDecimals() {
        BigDecimal expected = new BigDecimal("22.5");
        BigDecimal actual = Main.evaluate("(2+3)*4.5");
        assertEquals(expected, actual);
        assertEquals("2+3*4 = 14", Main.getHistory().get(0));
        assertEquals("(2+3)*4.5 = 22.5", Main.getHistory().get(1));
    }

    @Test
    public void testEvaluateErrorHandling() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2/0");
        });
        assertTrue(exception.getMessage().contains("Division by zero"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+(3*");
        });
        assertTrue(exception.getMessage().contains("Mismatched parentheses"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+*3");
        });
        assertTrue(exception.getMessage().contains("Unexpected character '*'"));

        Main.clearHistory();
        assertTrue(Main.getHistory().isEmpty());
    }

    @Test
    public void testHistoryManagement() {
        Main.evaluate("3+4");
        Main.evaluate("5*6");
        assertEquals("3+4 = 7", Main.getHistory().get(0));
        assertEquals("5*6 = 30", Main.getHistory().get(1));

        Main.clearHistory();
        assertTrue(Main.getHistory().isEmpty());
    }
}