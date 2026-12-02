import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.clearHistory(); // Ensure history is clean before each test
    }

    @Test
    public void testOperatorPrecedence() throws Exception {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);

        List<String> history = Main.getHistory();
        assertTrue(history.contains("2+3*4 = 14"));
        assertEquals(1, history.size());
    }

    @Test
    public void testParenthesesAndDecimals() throws Exception {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);

        List<String> history = Main.getHistory();
        assertTrue(history.contains("(2+3)*4.5 = 22.5"));
        assertEquals(1, history.size());
    }

    @Test
    public void testErrorHandling() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2+3*"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(2+3)*4.5/0"));

        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty()); // No successful evaluations, history should be empty
    }

    @Test
    public void testUnaryMinus() throws Exception {
        BigDecimal result = Main.evaluate("-2+3");
        assertEquals(new BigDecimal("1"), result);

        result = Main.evaluate("2+-3");
        assertEquals(new BigDecimal("-1"), result);

        List<String> history = Main.getHistory();
        assertTrue(history.contains("-2+3 = 1"));
        assertTrue(history.contains("2+-3 = -1"));
        assertEquals(2, history.size());
    }

    @Test
    public void testMultipleEvaluations() throws Exception {
        BigDecimal result1 = Main.evaluate("1+1");
        BigDecimal result2 = Main.evaluate("2*3");
        BigDecimal result3 = Main.evaluate("4/2");

        assertEquals(new BigDecimal("2"), result1);
        assertEquals(new BigDecimal("6"), result2);
        assertEquals(new BigDecimal("2"), result3);

        List<String> history = Main.getHistory();
        assertTrue(history.contains("1+1 = 2"));
        assertTrue(history.contains("2*3 = 6"));
        assertTrue(history.contains("4/2 = 2"));
        assertEquals(3, history.size());
    }

    @Test
    public void testMismatchedParentheses() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(1+1"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("1+1)"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(1+1))"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("((1+1"));
    }
}