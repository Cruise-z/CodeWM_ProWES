import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    @BeforeEach
    void setUp() {
        Main.clearHistory(); // Ensure history is cleared before each test
    }

    @Test
    void testEvaluate_OperatorPrecedence() {
        BigDecimal expectedResult = new BigDecimal("14");
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(expectedResult, result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    void testEvaluate_ParenthesesAndDecimals() {
        BigDecimal expectedResult = new BigDecimal("22.5");
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(expectedResult, result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    void testEvaluate_DivisionByZero() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("1/0"));
        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // No entry on history due to error
    }

    @Test
    void testEvaluate_ErrorReporting() {
        // Testing invalid character
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2+*3"));
        // Testing unmatched parentheses
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(2+3*)4"));
        // Testing malformed number
        assertThrows(NumberFormatException.class, () -> Main.evaluate("2+.34a"));
        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // No entry on history due to errors
    }

    @Test
    void testGetHistory_AfterEvaluations() {
        Main.evaluate("5+5");
        Main.evaluate("10+10");
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("5+5 = 10", history.get(0));
        assertEquals("10+10 = 20", history.get(1));
    }

    @Test
    void testClearHistory() {
        Main.evaluate("5+5");
        Main.clearHistory();
        List<String> history = Main.getHistory();
        assertEquals(0, history.size(), "History should be empty after clearing");
    }
}