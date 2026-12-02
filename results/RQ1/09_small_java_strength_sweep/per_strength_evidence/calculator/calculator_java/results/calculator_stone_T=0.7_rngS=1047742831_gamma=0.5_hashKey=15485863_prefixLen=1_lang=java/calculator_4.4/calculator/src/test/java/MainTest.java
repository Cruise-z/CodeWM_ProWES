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
        assertEquals(BigDecimal.valueOf(14).setScale(10, java.math.RoundingMode.HALF_UP).stripTrailingZeros(), result);

        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertTrue(history.contains("2+3*4 = 14"));
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(BigDecimal.valueOf(22.5).setScale(10, java.math.RoundingMode.HALF_UP).stripTrailingZeros(), result);

        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertTrue(history.contains("(2+3)*4.5 = 22.5"));
    }

    @Test
    public void testErrorHandlingAndHistory() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2/0"));
        assertEquals("Division by zero", exception.getMessage());

        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // History should only record successful evaluations

        exception = assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2+*3"));
        assertEquals("Unexpected token type OPERATOR at position 2", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(3+5"));
        assertEquals("Mismatched parentheses at position 0", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> Main.evaluate("3+5)"));
        assertEquals("Mismatched parentheses at position 0", exception.getMessage());

        exception = assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2+3a4"));
        assertEquals("Invalid character 'a' at position 3", exception.getMessage());
    }
}