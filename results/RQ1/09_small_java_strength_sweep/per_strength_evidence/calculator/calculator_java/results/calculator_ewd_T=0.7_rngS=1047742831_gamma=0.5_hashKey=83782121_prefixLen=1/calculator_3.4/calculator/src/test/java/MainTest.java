import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testBasicRuntimeWiring() {
        Main.main(new String[]{});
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
        assertEquals(BigDecimal.valueOf(22.5), result.setScale(1, java.math.RoundingMode.HALF_UP));
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }

    @Test
    public void testErrorAndHistory() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2/0");
        });
        assertTrue(exception.getMessage().contains("Division by zero"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+(a*3)");
        });
        assertTrue(exception.getMessage().contains("Invalid operator symbol"));

        Main.clearHistory();
        Main.evaluate("3+4");
        assertEquals(BigDecimal.valueOf(7), Main.evaluate("3+4"));
        Main.evaluate("5*6");
        List<String> history = Main.getHistory();
        assertEquals(3, history.size());
        assertEquals("3+4 = 7", history.get(1));
        assertEquals("5*6 = 30", history.get(2));

        Main.clearHistory();
        assertTrue(Main.getHistory().isEmpty());
    }
}