import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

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
    public void testErrorHandling() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("10/0");
        });
        assertEquals("Division by zero", exception.getMessage());

        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // History should not record failed evaluations
    }

    @Test
    public void testHistoryRecording() {
        Main.evaluate("2+3");
        Main.evaluate("4*5");

        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("2+3 = 5", history.get(0));
        assertEquals("4*5 = 20", history.get(1));
    }

    @Test
    public void testClearHistory() {
        Main.evaluate("1+1");
        Main.clearHistory();

        List<String> history = Main.getHistory();
        assertEquals(0, history.size());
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
    public void testMalformedExpression() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1+");
        });
        assertEquals("Unexpected token type OPERATOR at position 1", exception.getMessage());

        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // History should not record failed evaluations
    }

    @Test
    public void testMismatchedParentheses() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(1+2");
        });
        assertEquals("Mismatched parentheses at position 4", exception.getMessage());

        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // History should not record failed evaluations
    }
}