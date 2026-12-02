import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.clearHistory(); // Ensure history is clean for each test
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
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("1/0"));
        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // No successful evaluation should be recorded
    }

    @Test
    public void testErrorHandlingInvalidCharacter() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2+3*4$"));
        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // No successful evaluation should be recorded
    }

    @Test
    public void testErrorHandlingMalformedNumber() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2+3*.4"));
        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // No successful evaluation should be recorded
    }

    @Test
    public void testErrorHandlingMismatchedParentheses() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(2+3)*4)"));
        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // No successful evaluation should be recorded
    }

    @Test
    public void testUnaryMinus() {
        BigDecimal result = Main.evaluate("-2+3");
        assertEquals(new BigDecimal("1"), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("-2+3 = 1", history.get(0));
    }

    @Test
    public void testMultipleEvaluations() {
        BigDecimal result1 = Main.evaluate("2+3");
        BigDecimal result2 = Main.evaluate("4*5");
        assertEquals(new BigDecimal("5"), result1);
        assertEquals(new BigDecimal("20"), result2);
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("2+3 = 5", history.get(0));
        assertEquals("4*5 = 20", history.get(1));
    }

    @Test
    public void testClearHistory() {
        Main.evaluate("2+3");
        Main.clearHistory();
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());
    }
}