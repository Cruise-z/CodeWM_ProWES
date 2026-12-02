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
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2/0"), "Division by zero should throw IllegalArgumentException");
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(2+3"), "Mismatched parentheses should throw IllegalArgumentException");
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2+3*"), "Unexpected end of expression should throw IllegalArgumentException");
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2+3a"), "Illegal character should throw IllegalArgumentException");

        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty(), "Errorful expression should not add to history");
    }

    @Test
    public void testClearHistory() {
        Main.evaluate("2+3*4");
        Main.clearHistory();
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty(), "History should be cleared after calling clearHistory");
    }
}