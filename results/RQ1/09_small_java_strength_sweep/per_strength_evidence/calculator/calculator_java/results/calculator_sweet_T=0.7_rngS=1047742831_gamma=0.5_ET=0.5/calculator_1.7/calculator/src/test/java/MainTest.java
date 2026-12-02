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
        assertEquals(BigDecimal.valueOf(14), result);
        List<String> history = Main.getHistory();
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    void testEvaluate_ParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(BigDecimal.valueOf(22.5), result);
        List<String> history = Main.getHistory();
        assertEquals("2+3*4 = 14", history.get(0)); // From previous test
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }

    @Test
    void testEvaluate_ErrorHandling_DivisionByZero() {
        assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("5/0");
        });
        List<String> history = Main.getHistory();
        assertEquals("2+3*4 = 14", history.get(0)); // From previous test
        assertEquals("(2+3)*4.5 = 22.5", history.get(1)); // From previous test
    }

    @Test
    void testEvaluate_ErrorHandling_InvalidCharacter() {
        assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("5&3");
        });
        List<String> history = Main.getHistory();
        assertEquals("2+3*4 = 14", history.get(0)); // From previous test
        assertEquals("(2+3)*4.5 = 22.5", history.get(1)); // From previous test
    }

    @Test
    void testEvaluate_ErrorHandling_MismatchedParentheses() {
        assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(5+3");
        });
        List<String> history = Main.getHistory();
        assertEquals("2+3*4 = 14", history.get(0)); // From previous test
        assertEquals("(2+3)*4.5 = 22.5", history.get(1)); // From previous test
    }

    @Test
    void testEvaluate_UnaryMinus() {
        BigDecimal result = Main.evaluate("-5+3");
        assertEquals(BigDecimal.valueOf(-2), result);
        List<String> history = Main.getHistory();
        assertEquals("2+3*4 = 14", history.get(0)); // From previous test
        assertEquals("(2+3)*4.5 = 22.5", history.get(1)); // From previous test
        assertEquals("-5+3 = -2", history.get(2));
    }

    @Test
    void testEvaluate_ComplexExpression() {
        BigDecimal result = Main.evaluate("3*(4+5)-6/2");
        assertEquals(BigDecimal.valueOf(21), result);
        List<String> history = Main.getHistory();
        assertEquals("2+3*4 = 14", history.get(0)); // From previous test
        assertEquals("(2+3)*4.5 = 22.5", history.get(1)); // From previous test
        assertEquals("-5+3 = -2", history.get(2)); // From previous test
        assertEquals("3*(4+5)-6/2 = 21", history.get(3));
    }
}