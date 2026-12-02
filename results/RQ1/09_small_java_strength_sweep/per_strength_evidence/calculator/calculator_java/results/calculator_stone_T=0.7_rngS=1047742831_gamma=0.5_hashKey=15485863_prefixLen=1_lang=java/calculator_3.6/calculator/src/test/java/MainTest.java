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
    public void testErrorHandlingDivisionByZero() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });
        assertEquals("Attempt to divide by zero at position 3", exception.getMessage());
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty()); // History should only record successful evaluations
    }

    @Test
    public void testHistoryRecording() {
        BigDecimal result1 = Main.evaluate("2+3");
        BigDecimal result2 = Main.evaluate("(4/2)");
        assertEquals(BigDecimal.valueOf(5), result1);
        assertEquals(BigDecimal.valueOf(2), result2);
        List<String> history = Main.getHistory();
        assertTrue(history.contains("2+3 = 5"));
        assertTrue(history.contains("(4/2) = 2"));
        assertEquals(2, history.size());
    }
}