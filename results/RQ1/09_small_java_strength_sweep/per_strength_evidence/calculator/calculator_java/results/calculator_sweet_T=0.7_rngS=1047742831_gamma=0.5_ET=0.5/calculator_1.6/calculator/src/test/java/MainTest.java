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
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);
        List<String> history = Main.getHistory();
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    void testEvaluate_ParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        List<String> history = Main.getHistory();
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    void testEvaluate_ErrorHandling_DivisionByZero() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("1/0"));
        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // Ensure no record in history for failed evaluation
    }

    @Test
    void testEvaluate_ErrorHandling_InvalidCharacter() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2+3*4a"));
        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // Ensure no record in history for failed evaluation
    }

    @Test
    void testEvaluate_ErrorHandling_MismatchedParentheses() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(2+3*4"));
        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // Ensure no record in history for failed evaluation
    }

    @Test
    void testEvaluate_UnaryMinus() {
        BigDecimal result = Main.evaluate("-1+2");
        assertEquals(new BigDecimal("1"), result);
        List<String> history = Main.getHistory();
        assertEquals("-1+2 = 1", history.get(0));
    }

    @Test
    void testGetHistory_AfterClearHistory() {
        Main.evaluate("3+4");
        Main.clearHistory();
        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // History should be empty after clearing
    }
}