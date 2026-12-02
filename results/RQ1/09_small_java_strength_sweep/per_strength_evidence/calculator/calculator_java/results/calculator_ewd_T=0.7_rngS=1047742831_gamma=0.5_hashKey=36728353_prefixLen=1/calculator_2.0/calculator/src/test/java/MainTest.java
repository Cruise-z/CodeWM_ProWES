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
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    public void testErrorHandlingDivisionByZero() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("10/0");
        });
        assertEquals("Division by zero at position 3", exception.getMessage());
        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // No successful evaluation, so history should be empty
    }

    @Test
    public void testErrorHandlingInvalidExpression() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("10/0+");
        });
        assertEquals("Unexpected character at position 4", exception.getMessage());
        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // No successful evaluation, so history should be empty
    }

    @Test
    public void testUnaryMinus() {
        BigDecimal result = Main.evaluate("-2 + 3");
        assertEquals(new BigDecimal("1"), result);
        List<String> history = Main.getHistory();
        assertEquals("-2 + 3 = 1", history.get(0));
    }

    @Test
    public void testMultipleEvaluations() {
        Main.evaluate("5 + 5");
        Main.evaluate("10 * 2");
        List<String> history = Main.getHistory();
        assertEquals("5 + 5 = 10", history.get(0));
        assertEquals("10 * 2 = 20", history.get(1));
    }
}