import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

class MainTest {

    @Test
    void testOperatorPrecedence() {
        BigDecimal expected = new BigDecimal("14");
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(expected, result);

        // Check history
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    void testParenthesesAndDecimals() {
        BigDecimal expected = new BigDecimal("22.5");
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(expected, result);

        // Check history
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }

    @Test
    void testErrorAndHistory() {
        // Division by zero
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("5/0"));

        // Check history only has successful evaluations
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());

        // Malformed number
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("abc + 3"));

        // Mismatched parenthesis
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(2+3)"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2+3)"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("("));

        // Check history still only has successful evaluations
        history = Main.getHistory();
        assertEquals(2, history.size());

        // Clear history
        Main.clearHistory();
        history = Main.getHistory();
        assertEquals(0, history.size());
    }
}