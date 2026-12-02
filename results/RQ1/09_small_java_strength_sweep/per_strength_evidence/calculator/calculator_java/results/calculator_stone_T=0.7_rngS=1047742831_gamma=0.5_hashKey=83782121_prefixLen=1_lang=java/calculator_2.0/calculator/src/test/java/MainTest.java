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
    public void testOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    public void testDivisionByZero() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });
        assertEquals("Division by zero", exception.getMessage());
        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // History should not contain failed evaluations
    }

    @Test
    public void testUnaryMinus() {
        BigDecimal result = Main.evaluate("-2+3");
        assertEquals(new BigDecimal("1"), result);
        result = Main.evaluate("2+-3");
        assertEquals(new BigDecimal("-1"), result);
        result = Main.evaluate("-(-2)");
        assertEquals(new BigDecimal("2"), result);
        result = Main.evaluate("--2");
        assertEquals(new BigDecimal("-2"), result); // Double negative is a positive
        List<String> history = Main.getHistory();
        assertEquals(4, history.size());
        assertEquals("-2+3 = 1", history.get(0));
        assertEquals("2+-3 = -1", history.get(1));
        assertEquals("-(-2) = 2", history.get(2));
        assertEquals("--2 = -2", history.get(3));
    }
}