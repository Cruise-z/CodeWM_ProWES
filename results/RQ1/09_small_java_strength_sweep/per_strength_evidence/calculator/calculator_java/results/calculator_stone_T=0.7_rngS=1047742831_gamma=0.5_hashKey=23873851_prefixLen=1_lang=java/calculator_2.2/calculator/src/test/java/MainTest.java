import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    @BeforeEach
    public void setUp() {
        // Clear history before each test
        Main.clearHistory();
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
        assertEquals(1, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    public void testErrorAndHistory() {
        // Division by zero
        assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("10/0");
        });

        // Check that history only records successful evaluations
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());

        // Valid evaluation after error
        BigDecimal expected = new BigDecimal("5");
        BigDecimal result = Main.evaluate("5");
        assertEquals(expected, result);

        history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("5 = 5", history.get(0));
    }

    @Test
    public void testUnaryMinus() {
        BigDecimal expected = new BigDecimal("-3");
        BigDecimal result = Main.evaluate("-3");
        assertEquals(expected, result);

        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("-3 = -3", history.get(0));

        // Unary minus in expression
        expected = new BigDecimal("8");
        result = Main.evaluate("5-(-3)");
        assertEquals(expected, result);

        history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("5-(-3) = 8", history.get(1));
    }
}