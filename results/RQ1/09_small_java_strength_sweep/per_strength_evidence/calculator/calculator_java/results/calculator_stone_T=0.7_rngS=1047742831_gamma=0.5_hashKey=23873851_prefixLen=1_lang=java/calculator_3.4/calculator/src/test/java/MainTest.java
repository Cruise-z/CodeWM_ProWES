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
        assertEquals("Division by zero", exception.getMessage());

        List<String> history = Main.getHistory();
        // Division by zero should not add anything to history
        assertEquals(2, history.size());

        // Clear history and test another expression
        Main.clearHistory();
        BigDecimal expected = new BigDecimal("4.5");
        BigDecimal result = Main.evaluate("9/2");
        assertEquals(expected, result);

        history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("9/2 = 4.5", history.get(0));
    }
}