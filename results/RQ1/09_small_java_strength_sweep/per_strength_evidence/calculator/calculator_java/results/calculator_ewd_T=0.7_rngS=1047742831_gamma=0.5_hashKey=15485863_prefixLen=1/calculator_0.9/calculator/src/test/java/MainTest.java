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
        Main.clearHistory();
    }

    @Test
    public void testOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);
        List<String> history = Main.getHistory();
        assertTrue(history.contains("2+3*4 = 14"));
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        List<String> history = Main.getHistory();
        assertTrue(history.contains("(2+3)*4.5 = 22.5"));
    }

    @Test
    public void testDivisionByZero() {
        assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("10/0");
        });
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty()); // History should not contain failed evaluation
    }

    @Test
    public void testUnaryMinus() {
        BigDecimal result = Main.evaluate("-2+3");
        assertEquals(new BigDecimal("1"), result);
        List<String> history = Main.getHistory();
        assertTrue(history.contains("-2+3 = 1"));
    }

    @Test
    public void testMultipleEvaluations() {
        Main.evaluate("2+3");
        Main.evaluate("4*5");
        List<String> history = Main.getHistory();
        assertTrue(history.contains("2+3 = 5"));
        assertTrue(history.contains("4*5 = 20"));
        assertEquals(2, history.size());
    }

    @Test
    public void testClearHistory() {
        Main.evaluate("2+3");
        Main.clearHistory();
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty());
    }

    @Test
    public void testMalformedExpression() {
        assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+*3");
        });
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty()); // History should not contain failed evaluation
    }

    @Test
    public void testMismatchedParentheses() {
        assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(2+3");
        });
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty()); // History should not contain failed evaluation
    }

    @Test
    public void testEmptyExpression() {
        assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("");
        });
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty()); // History should not contain failed evaluation
    }
}