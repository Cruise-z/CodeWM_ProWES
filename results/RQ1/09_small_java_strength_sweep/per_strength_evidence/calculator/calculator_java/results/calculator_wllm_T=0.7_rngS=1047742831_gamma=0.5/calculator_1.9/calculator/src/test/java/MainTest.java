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
        // Test simple operator precedence
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(BigDecimal.valueOf(14), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    void testEvaluate_ParenthesesAndDecimals() {
        // Test handling of parentheses and decimals
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(BigDecimal.valueOf(22.5), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    void testEvaluate_DivisionByZero() {
        // Test division by zero error
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("5/0"));
        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // No entry in history for failed evaluation
    }

    @Test
    void testEvaluate_ErrorReporting() {
        // Test error reporting with invalid character
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("5&3"));
        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // No entry in history for failed evaluation
    }

    @Test
    void testEvaluate_UnaryMinusHandling() {
        // Test unary minus handling
        BigDecimal result = Main.evaluate("-3+5");
        assertEquals(BigDecimal.valueOf(2), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("-3+5 = 2", history.get(0));
    }

    @Test
    void testEvaluate_MultipleEvaluations() {
        // Test multiple evaluations and history tracking
        Main.evaluate("2+3");
        Main.evaluate("(4/2)");
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("2+3 = 5", history.get(0));
        assertEquals("(4/2) = 2", history.get(1));
    }
}