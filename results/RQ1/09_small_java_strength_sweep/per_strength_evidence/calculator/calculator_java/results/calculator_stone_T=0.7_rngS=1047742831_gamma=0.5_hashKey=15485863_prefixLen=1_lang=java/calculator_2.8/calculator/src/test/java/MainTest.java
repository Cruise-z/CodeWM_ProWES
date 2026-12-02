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
    public void testErrorHandling() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2/0"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(2+3"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2+3)"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2+3*"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2++3"));

        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // History should only record successful evaluations
    }

    @Test
    public void testUnaryMinus() {
        BigDecimal result1 = Main.evaluate("-2+3");
        assertEquals(new BigDecimal("1"), result1);
        BigDecimal result2 = Main.evaluate("2-(-3)");
        assertEquals(new BigDecimal("5"), result2);
        BigDecimal result3 = Main.evaluate("2*-(3)");
        assertEquals(new BigDecimal("-6"), result3);
        BigDecimal result4 = Main.evaluate("-2*3");
        assertEquals(new BigDecimal("-6"), result4);

        List<String> history = Main.getHistory();
        assertEquals("-2+3 = 1", history.get(0));
        assertEquals("2-(-3) = 5", history.get(1));
        assertEquals("2*-(3) = -6", history.get(2));
        assertEquals("-2*3 = -6", history.get(3));
    }

    @Test
    public void testComplexExpression() {
        BigDecimal result = Main.evaluate("2+3*(4-5/6)-7*8+(9-10)");
        assertEquals(new BigDecimal("-52.3333333333"), result);
        List<String> history = Main.getHistory();
        assertEquals("2+3*(4-5/6)-7*8+(9-10) = -52.3333333333", history.get(0));
    }
}