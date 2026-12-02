import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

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
        assertEquals(BigDecimal.valueOf(22.5), result.setScale(10, java.math.RoundingMode.HALF_UP));
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }

    @Test
    public void testErrorAndHistory() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });
        assertEquals("Invalid expression: Division by zero", exception.getMessage());
        Main.evaluate("5+3");
        List<String> history = Main.getHistory();
        assertEquals(3, history.size());
        assertEquals("5+3 = 8", history.get(2));

        Exception invalidCharException = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("5+3$");
        });
        assertEquals("Invalid expression: Invalid character at position 3", invalidCharException.getMessage());
        assertEquals(3, history.size()); // History should not contain invalid evaluation
    }
}