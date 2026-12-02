import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MainTest {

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
    public void testErrorHandling() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2/0"), "Division by zero should throw IllegalArgumentException");

        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty(), "History should be empty after failed evaluation");
    }

    @Test
    public void testHistoryRecording() {
        Main.evaluate("2+3");
        Main.evaluate("(4+5)*2");

        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertTrue(history.contains("2+3 = 5"));
        assertTrue(history.contains("(4+5)*2 = 18"));
    }

    @Test
    public void testClearHistory() {
        Main.evaluate("2+3");
        Main.clearHistory();

        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty(), "History should be cleared");
    }

    @Test
    public void testUnaryMinus() {
        BigDecimal result = Main.evaluate("-5+3");
        assertEquals(new BigDecimal("-2"), result);

        List<String> history = Main.getHistory();
        assertTrue(history.contains("-5+3 = -2"));
    }

    @Test
    public void testNegativeMultiplication() {
        BigDecimal result = Main.evaluate("2*(-3)+5");
        assertEquals(new BigDecimal('-1'), result);

        List<String> history = Main.getHistory();
        assertTrue(history.contains("2*(-3)+5 = -1"));
    }

    @Test
    public void testMalformedExpression() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2++3"), "Malformed expression should throw IllegalArgumentException");

        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty(), "History should be empty after failed evaluation");
    }

    @Test
    public void testMismatchedParentheses() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(2+3"), "Mismatched parentheses should throw IllegalArgumentException");

        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty(), "History should be empty after failed evaluation");
    }

    @Test
    public void testEmptyExpression() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate(""), "Empty expression should throw IllegalArgumentException");

        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty(), "History should be empty after failed evaluation");
    }
}