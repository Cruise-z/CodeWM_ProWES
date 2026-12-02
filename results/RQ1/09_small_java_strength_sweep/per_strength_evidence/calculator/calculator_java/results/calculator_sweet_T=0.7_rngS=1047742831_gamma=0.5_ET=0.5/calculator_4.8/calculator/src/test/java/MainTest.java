import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    @BeforeEach
    void setUp() {
        Main.clearHistory();
    }

    @Test
    void testOperatorPrecedence() {
        BigDecimal expectedResult = new BigDecimal("14");
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(expectedResult, result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    void testParenthesesAndDecimals() {
        BigDecimal expectedResult = new BigDecimal("22.5");
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(expectedResult, result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    void testErrorHandling() {
        // Test division by zero
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("1/0"));
        // Ensure no history was recorded for failed evaluation
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());

        // Test invalid character
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2+*3"));
        // Ensure no history was recorded for failed evaluation
        history = Main.getHistory();
        assertEquals(0, history.size());

        // Test malformed number
        assertThrows(NumberFormatException.class, () -> Main.evaluate("2+.3"));

        // Test mismatched parentheses
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(2+3)+4)"));
        // Ensure no history was recorded for failed evaluation
        history = Main.getHistory();
        assertEquals(0, history.size());

        // Test empty expression
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate(""));
        // Ensure no history was recorded for failed evaluation
        history = Main.getHistory();
        assertEquals(0, history.size());

        // Test unary minus handling
        BigDecimal expectedResult = new BigDecimal("-1");
        BigDecimal result = Main.evaluate("-1");
        assertEquals(expectedResult, result);
        history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("-1 = -1", history.get(0));

        // Test consecutive unary minuses
        expectedResult = new BigDecimal("1");
        result = Main.evaluate("--1");
        assertEquals(expectedResult, result);
        history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("--1 = 1", history.get(1));
    }
}