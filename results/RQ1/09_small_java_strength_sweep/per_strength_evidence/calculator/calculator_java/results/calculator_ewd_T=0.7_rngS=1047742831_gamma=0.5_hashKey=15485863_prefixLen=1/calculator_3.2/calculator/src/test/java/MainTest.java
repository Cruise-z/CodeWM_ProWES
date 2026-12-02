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
        Main.clearHistory(); // Clear the history before each test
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
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2/0"), "Division by zero should throw an exception");

        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2+3*"), "Malformed expression should throw an exception");

        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(2+3)*4.5)"), "Mismatched parentheses should throw an exception");
    }

    @Test
    public void testHistoryRecording() {
        BigDecimal result1 = Main.evaluate("2+3");
        BigDecimal result2 = Main.evaluate("(4+5)*2");

        List<String> history = Main.getHistory();

        assertTrue(history.contains("2+3 = 5"));
        assertTrue(history.contains("(4+5)*2 = 18"));
        assertEquals(2, history.size());
    }

    @Test
    public void testClearHistory() {
        BigDecimal result1 = Main.evaluate("2+3");
        BigDecimal result2 = Main.evaluate("(4+5)*2");

        List<String> historyBeforeClear = Main.getHistory();
        assertEquals(2, historyBeforeClear.size());

        Main.clearHistory();

        List<String> historyAfterClear = Main.getHistory();
        assertTrue(historyAfterClear.isEmpty());
    }

    @Test
    public void testUnaryMinus() {
        BigDecimal result1 = Main.evaluate("-5+3");
        BigDecimal result2 = Main.evaluate("2+-3");
        BigDecimal result3 = Main.evaluate("-2*-3");
        BigDecimal result4 = Main.evaluate("-2/-3");
        
        assertEquals(new BigDecimal("-2"), result1);
        assertEquals(new BigDecimal("-1"), result2);
        assertEquals(new BigDecimal("6"), result3);
        assertEquals(new BigDecimal("0.6666666667"), result4);
    }

    @Test
    public void testMultipleOperations() {
        BigDecimal result = Main.evaluate("2+3*4-5/2");
        assertEquals(new BigDecimal("11.5"), result);

        List<String> history = Main.getHistory();
        assertTrue(history.contains("2+3*4-5/2 = 11.5"));
    }

    @Test
    public void testMainMethod() {
        Main.main(new String[]{});

        List<String> history = Main.getHistory();

        assertTrue(history.contains("2+3*4 = 14"));
        assertTrue(history.contains("(2+3)*4.5 = 22.5"));
        assertTrue(history.contains("7-3/2 = 5.5"));
        assertEquals(3, history.size());
    }
}