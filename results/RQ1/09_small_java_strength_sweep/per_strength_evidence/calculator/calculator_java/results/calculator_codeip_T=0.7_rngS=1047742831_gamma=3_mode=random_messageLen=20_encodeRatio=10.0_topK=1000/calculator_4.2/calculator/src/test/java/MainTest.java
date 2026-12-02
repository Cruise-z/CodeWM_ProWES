
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private static final double EPSILON = 1e-10; // Precision for floating-point comparisons

    @BeforeEach
    void setUp() {
        Main.clearHistory(); // Ensure each test has a clean history
    }

    @Test
    void testEvaluateBasicOperatorPrecedence() throws Exception {
        BigDecimal result = Main.evaluate("2 + 3 * 4");
        assertEquals(result.toPlainString(), BigDecimal.valueOf(14).toPlainString());
        assertHistoryContains("2 + 3 * 4 = 14");
    }

    @Test
    void testEvaluateWithParenthesesAndDecimals() throws Exception {
        BigDecimal result = Main.evaluate("(2 + 3) * 4.5");
        assertEquals(result.toPlainString(), BigDecimal.valueOf(22.5).toPlainString());
        assertHistoryContains("(2 + 3) * 4.5 = 22.5");
    }

    @Test
    void testEvaluateDivisionByZero() throws Exception {
        assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("10 / 0");
        });
        assertHistoryDoesNotContain("10 / 0"); // Ensure failed evaluations are not recorded in history
    }

    private void assertHistoryContains(String entry) {
        assertTrue(Main.getHistory().contains(entry));
    }

    private void assertHistoryDoesNotContain(String entry) {
        assertFalse(Main.getHistory().contains(entry));
    }
}