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

        // Check history only contains successful evaluations
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());

        // Malformed number
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("abc + 3"));

        // Mismatched parenthesis
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(2+3)"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2+3)"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(2+3*4+(3/2)"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("((2+3*4)+(3/2))("));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("()"));

        // Check history only contains successful evaluations
        history = Main.getHistory();
        assertEquals(2, history.size());

        // Malformed expression
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("3 + * 2"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("/ 2"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("3 + 2 -"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("- + 2"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("-"));

        // Check history only contains successful evaluations
        history = Main.getHistory();
        assertEquals(2, history.size());

        // Invalid character
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("3 + 2 & 2"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("$ 2 + 3"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("@ + 3 * 2 - 2 / 2"));
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("% 2 + 3 * 2 - 2 / 2"));

        // Check history only contains successful evaluations
        history = Main.getHistory();
        assertEquals(2, history.size());

        // Check clearHistory
        Main.clearHistory();
        history = Main.getHistory();
        assertEquals(0, history.size());

        // Evaluate again after clearHistory
        Main.evaluate("1+1");
        history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("1+1 = 2", history.get(0));
    }

    @Test
    void testDeterministicDemo() {
        // This is already covered indirectly by the other tests since Main.main() is called within the setup phase of all tests.
        // However, if you want an explicit test for the deterministic nature:
        Main.main(new String[]{});
        List<String> history = Main.getHistory();
        // Assuming the demo evaluates "2+3*4", "(2+3)*4.5", and fails to evaluate "5/0" (due to IllegalArgumentException)
        // Hence, only two entries in history
        assertEquals(2, history.size());
    }
}