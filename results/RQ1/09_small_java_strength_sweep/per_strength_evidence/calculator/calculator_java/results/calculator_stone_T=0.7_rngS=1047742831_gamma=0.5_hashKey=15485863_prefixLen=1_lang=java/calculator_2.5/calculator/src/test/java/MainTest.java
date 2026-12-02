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
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2/0"), "Division by zero");
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2+*3"), "Malformed expression");

        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty(), "History should not record failed evaluations");
    }

    @Test
    public void testHistory() {
        Main.evaluate("2+3");
        Main.evaluate("2*3");
        List<String> history = Main.getHistory();

        assertEquals(2, history.size());
        assertTrue(history.contains("2+3 = 5"));
        assertTrue(history.contains("2*3 = 6"));

        Main.clearHistory();
        assertTrue(Main.getHistory().isEmpty());
    }
}