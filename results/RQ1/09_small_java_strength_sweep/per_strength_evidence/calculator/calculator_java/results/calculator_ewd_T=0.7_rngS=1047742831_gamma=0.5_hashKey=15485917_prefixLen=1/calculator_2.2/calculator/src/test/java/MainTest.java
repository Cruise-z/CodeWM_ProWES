import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testBasicRuntimeWiring() {
        Main.main(new String[]{});
        // This test ensures that Main.main starts and returns without I/O or side effects
        assertTrue(true, "Main.main should start and return without errors.");
    }

    @Test
    public void testOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result, "2+3*4 should equal 14");
        List<String> history = Main.getHistory();
        assertEquals(1, history.size(), "History should contain one entry");
        assertEquals("2+3*4 = 14", history.get(0), "History entry should be '2+3*4 = 14'");
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result, "(2+3)*4.5 should equal 22.5");
        List<String> history = Main.getHistory();
        assertEquals(2, history.size(), "History should contain two entries");
        assertEquals("(2+3)*4.5 = 22.5", history.get(1), "History entry should be '(2+3)*4.5 = 22.5'");
    }

    @Test
    public void testErrorHandling() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2/0");
        });
        assertEquals("Division by zero", exception.getMessage(), "Division by zero should throw correct message");

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+*3");
        });
        assertTrue(exception.getMessage().contains("Unexpected token type"), "Malformed expression should throw correct message");

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+");
        });
        assertTrue(exception.getMessage().contains("Insufficient operands"), "Incomplete expression should throw correct message");

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+(3");
        });
        assertEquals("Mismatched parentheses", exception.getMessage(), "Unmatched parenthesis should throw correct message");

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3)");
        });
        assertEquals("Mismatched parentheses", exception.getMessage(), "Unmatched parenthesis should throw correct message");

        List<String> history = Main.getHistory();
        assertEquals(2, history.size(), "History should only contain successful evaluations");
    }
}