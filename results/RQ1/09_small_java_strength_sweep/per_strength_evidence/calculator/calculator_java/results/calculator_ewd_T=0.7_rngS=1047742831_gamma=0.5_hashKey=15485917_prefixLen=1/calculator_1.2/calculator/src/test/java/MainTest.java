import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.clearHistory();
    }

    @Test
    public void testBasicRuntimeWiring() {
        Main.main(new String[]{});
        List<String> history = Main.getHistory();
        assertFalse(history.isEmpty(), "History should contain entries after running Main.main()");
    }

    @Test
    public void testOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result, "Expected result for '2+3*4' is 14");
        List<String> history = Main.getHistory();
        assertTrue(history.contains("2+3*4 = 14"), "History should contain '2+3*4 = 14'");
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result, "Expected result for '(2+3)*4.5' is 22.5");
        List<String> history = Main.getHistory();
        assertTrue(history.contains("(2+3)*4.5 = 22.5"), "History should contain '(2+3)*4.5 = 22.5'");
    }

    @Test
    public void testErrorHandling() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("5/0");
        });
        assertEquals("Division by zero", exception.getMessage(), "Expected division by zero error message");

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("5+*3");
        });
        assertTrue(exception.getMessage().contains("Unexpected token '*'"), "Expected unexpected token error message");

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("5+");
        });
        assertTrue(exception.getMessage().contains("Unexpected end of expression"), "Expected unexpected end of expression error message");

        List<String> history = Main.getHistory();
        assertFalse(history.contains("5/0 = "), "History should not contain '5/0 = ' due to division by zero error");
    }
}