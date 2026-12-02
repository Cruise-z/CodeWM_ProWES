import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class MainTest {

    @BeforeEach
    void setUp() {
        Main.clearHistory(); // Ensure history is cleared before each test
    }

    @Test
    void basicRuntimeWiringTest() {
        Main.main(new String[]{}); // This should not throw any exception and run successfully
    }

    @Test
    void operatorPrecedenceTest() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(BigDecimal.valueOf(14), result);
        List<String> history = Main.getHistory();
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    void parenthesesAndDecimalsTest() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        List<String> history = Main.getHistory();
        assertEquals("2+3*4 = 14", history.get(0));
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
    }

    @Test
    void errorAndHistoryTest() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("7/0"));
        List<String> history = Main.getHistory();
        assertEquals("2+3*4 = 14", history.get(0));
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
        assertEquals(2, history.size()); // Division by zero should not add to history
    }

    @Test
    void unaryMinusTest() {
        BigDecimal result = Main.evaluate("-3 + 7");
        assertEquals(BigDecimal.valueOf(4), result);
        List<String> history = Main.getHistory();
        assertEquals("2+3*4 = 14", history.get(0));
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
        assertEquals("-3 + 7 = 4", history.get(2));
    }

    @Test
    void complexExpressionTest() {
        BigDecimal result = Main.evaluate("((1 + 2) * (3 + 4)) / 5 - 6");
        assertEquals(new BigDecimal("-3.4"), result);
        List<String> history = Main.getHistory();
        assertEquals("2+3*4 = 14", history.get(0));
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
        assertEquals("-3 + 7 = 4", history.get(2));
        assertEquals("((1 + 2) * (3 + 4)) / 5 - 6 = -3.4", history.get(3));
    }

    @Test
    void malformedExpressionTest() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("2 + * 3"));
        List<String> history = Main.getHistory();
        assertEquals("2+3*4 = 14", history.get(0));
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
        assertEquals("-3 + 7 = 4", history.get(2));
        assertEquals("((1 + 2) * (3 + 4)) / 5 - 6 = -3.4", history.get(3));
        assertEquals(4, history.size()); // Malformed expression should not add to history
    }

    @Test
    void mismatchedParenthesesTest() {
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(2 + 3 * (4 + 5"));
        List<String> history = Main.getHistory();
        assertEquals("2+3*4 = 14", history.get(0));
        assertEquals("(2+3)*4.5 = 22.5", history.get(1));
        assertEquals("-3 + 7 = 4", history.get(2));
        assertEquals("((1 + 2) * (3 + 4)) / 5 - 6 = -3.4", history.get(3));
        assertEquals(4, history.size()); // Mismatched parentheses should not add to history
    }

    @Test
    void clearHistoryTest() {
        Main.evaluate("2 + 3");
        Main.clearHistory();
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());
    }
}