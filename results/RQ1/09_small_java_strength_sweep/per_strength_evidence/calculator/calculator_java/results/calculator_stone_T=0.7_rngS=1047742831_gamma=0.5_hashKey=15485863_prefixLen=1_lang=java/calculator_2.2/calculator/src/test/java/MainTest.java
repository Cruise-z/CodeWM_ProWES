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
        Main.clearHistory(); // Ensure history is clean for each test
    }

    @Test
    public void testOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(BigDecimal.valueOf(14), result);
        List<String> history = Main.getHistory();
        assertTrue(history.contains("2+3*4 = 14"));
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(BigDecimal.valueOf(22.5), result);
        List<String> history = Main.getHistory();
        assertTrue(history.contains("(2+3)*4.5 = 22.5"));
    }

    @Test
    public void testErrorHandling() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2/0"), "Division by zero should throw exception");
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2+*3"), "Malformed expression should throw exception");
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(2+3"), "Mismatched parentheses should throw exception");
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2+3)"), "Mismatched parentheses should throw exception");
    }

    @Test
    public void testHistoryRecording() {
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
        Main.evaluate("4*5");
        Main.clearHistory();
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty());
    }

    @Test
    public void testUnaryMinus() {
        BigDecimal result1 = Main.evaluate("-2+3");
        assertEquals(BigDecimal.ONE, result1);
        BigDecimal result2 = Main.evaluate("2+-3");
        assertEquals(BigDecimal.valueOf(-1), result2);
        BigDecimal result3 = Main.evaluate("2+3*(-4)");
        assertEquals(BigDecimal.valueOf(-10), result3);
        BigDecimal result4 = Main.evaluate("2+(3*-4)");
        assertEquals(BigDecimal.valueOf(-10), result4);
    }

    @Test
    public void testMainBootstrap() {
        Main.main(new String[]{}); // Just ensure it runs without errors
        List<String> history = Main.getHistory();
        assertTrue(history.contains("2+3*4 = 14"));
        assertTrue(history.contains("(2+3)*4.5 = 22.5"));
        assertTrue(history.contains("10/3 = 3.3333333333"));
        assertTrue(history.contains("5-3 = 2"));
        assertTrue(history.contains("7*8 = 56"));
        assertTrue(history.contains("2+(3*4) = 14"));
        assertTrue(history.contains("2+3*(4-1) = 17"));
        assertTrue(history.contains("2+3*(-4) = -10"));
        assertTrue(history.contains("2+-3 = -1"));
        assertTrue(history.contains("-2+3 = 1"));
        assertTrue(history.contains("2/-3 = -0.6666666667"));
    }
}