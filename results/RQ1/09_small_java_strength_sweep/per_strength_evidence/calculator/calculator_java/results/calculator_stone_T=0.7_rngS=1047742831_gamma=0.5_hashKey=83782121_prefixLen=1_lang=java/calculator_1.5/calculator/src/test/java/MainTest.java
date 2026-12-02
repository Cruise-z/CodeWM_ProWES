import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

public class MainTest {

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
        assertEquals(2, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }

    @Test
    public void testErrorHandling() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("5-2/0");
        });
        assertTrue(exception.getMessage().contains("Division by zero"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("5-2/3+");
        });
        assertTrue(exception.getMessage().contains("Unexpected token type"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("5-2/3(");
        });
        assertTrue(exception.getMessage().contains("Mismatched parentheses"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("5-2/3a");
        });
        assertTrue(exception.getMessage().contains("Invalid character"));
    }

    @Test
    public void testHistory() {
        Main.evaluate("5-2/3");
        Main.evaluate("(1+2)*3");
        List<String> history = Main.getHistory();
        assertEquals(4, history.size());
        assertEquals("5-2/3 = 4.3333333333", history.get(2));
        assertEquals("(1+2)*3 = 9", history.get(3));

        Main.clearHistory();
        history = Main.getHistory();
        assertEquals(0, history.size());
    }
}