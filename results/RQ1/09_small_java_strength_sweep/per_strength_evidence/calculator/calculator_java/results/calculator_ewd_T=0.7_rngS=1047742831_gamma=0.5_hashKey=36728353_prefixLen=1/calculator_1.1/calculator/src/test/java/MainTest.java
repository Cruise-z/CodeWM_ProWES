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
    public void testErrorHandlingDivisionByZero() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });
        assertEquals("Division by zero", exception.getMessage());
        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // No record of failed evaluation
    }

    @Test
    public void testUnaryMinus() {
        BigDecimal result = Main.evaluate("-5+3");
        assertEquals(new BigDecimal("-2"), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("-5+3 = -2", history.get(0));
    }

    @Test
    public void testMultipleEvaluations() {
        Main.evaluate("2+2");
        Main.evaluate("3*3");
        Main.evaluate("4/2");

        List<String> history = Main.getHistory();
        assertEquals(3, history.size());
        assertEquals("2+2 = 4", history.get(0));
        assertEquals("3*3 = 9", history.get(1));
        assertEquals("4/2 = 2", history.get(2));
    }
}