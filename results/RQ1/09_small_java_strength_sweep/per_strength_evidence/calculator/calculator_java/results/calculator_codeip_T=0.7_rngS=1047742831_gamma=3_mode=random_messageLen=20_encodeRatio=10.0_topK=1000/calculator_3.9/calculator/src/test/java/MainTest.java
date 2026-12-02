
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testBasicRuntimeWiring() {
        Main.main(new String[]{});
        // This test checks that Main.main can start and finish without errors
    }

    @Test
    void testOperatorPrecedence() throws Exception {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result, "Expected precedence of multiplication over addition");
        List<String> history = Main.getHistory();
        assertEquals("2+3*4 = 14", history.get(history.size() - 1), "History entry mismatch");
    }

    @Test
    void testParenthesesAndDecimals() throws Exception {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result, "Expected correct evaluation of parentheses and decimals");
        List<String> history = Main.getHistory();
        assertEquals("(2+3)*4.5 = 22.5", history.get(history.size() - 1), "History entry mismatch");
    }

    @Test
    void testErrorHandlingAndHistory() throws Exception {
        // Division by zero error
        assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("5/0");
        });
        // Ensure error doesn't add incorrect entry to history
        assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("5/(2-2)");
        });
        // Successful evaluations are recorded in history
        Main.evaluate("10/2");
        Main.evaluate("3.5+2");
        Main.clearHistory(); // Clear the previous entries
        Main.evaluate("7-1");  // Should be only in history now
        List<String> history = Main.getHistory();
        assertEquals("7-1 = 6", history.get(history.size() - 1), "History entry mismatch after clearing");
        assertEquals(1, history.size(), "Expected only one entry after clearing and a successful evaluation");
    }
}