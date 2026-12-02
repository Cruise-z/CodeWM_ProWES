import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {
    @BeforeEach
    public void setUp() {
        // Clear history before each test
        Main.clearHistory();
    }

    @Test
    public void testOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);
        List<String> history = Main.getHistory();
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        List<String> history = Main.getHistory();
        assertEquals("2+3 = 5", history.get(0));
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }

    @Test
    public void testErrorHandling() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2/0");
        });
        assertEquals("Division by zero", exception.getMessage());
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3*(4");
        });
        assertEquals("Mismatched parentheses", exception.getMessage());
        assertEquals(0, history.size());

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3*+");
        });
        assertEquals("Invalid character '+' at position 5", exception.getMessage());
        assertEquals(0, history.size());
    }

    @Test
    public void testClearHistory() {
        Main.evaluate("2+3*4");
        Main.evaluate("(2+3)*4.5");
        assertEquals(2, Main.getHistory().size());
        Main.clearHistory();
        assertEquals(0, Main.getHistory().size());
    }

    @Test
    public void testUnaryMinus() {
        BigDecimal result = Main.evaluate("-2+3");
        assertEquals(new BigDecimal("1"), result);
        List<String> history = Main.getHistory();
        assertEquals("-2+3 = 1", history.get(0));

        result = Main.evaluate("2+-3");
        assertEquals(new BigDecimal("-1"), result);
        history = Main.getHistory();
        assertEquals("-2+3 = 1", history.get(0));
        assertEquals("2+-3 = -1", history.get(1));

        result = Main.evaluate("-2*-3");
        assertEquals(new BigDecimal("6"), result);
        history = Main.getHistory();
        assertEquals("-2+3 = 1", history.get(0));
        assertEquals("2+-3 = -1", history.get(1));
        assertEquals("-2*-3 = 6", history.get(2));
    }
}