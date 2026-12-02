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
        assertTrue(Main.getHistory().isEmpty(), "History should be empty after initial setup.");
    }

    @Test
    public void testOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result, "2+3*4 should equal 14");
        assertTrue(Main.getHistory().contains("2+3*4 = 14"), "History should contain '2+3*4 = 14'");
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result, "(2+3)*4.5 should equal 22.5");
        assertTrue(Main.getHistory().contains("(2+3)*4.5 = 22.5"), "History should contain '(2+3)*4.5 = 22.5'");
    }

    @Test
    public void testErrorHandlingAndHistory() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });
        assertEquals("Division by zero", exception.getMessage(), "Division by zero should throw IllegalArgumentException with message 'Division by zero'");
        assertFalse(Main.getHistory().contains("1/0 = "), "History should not contain '1/0 = ' after failed evaluation");

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1+*2");
        });
        assertTrue(exception.getMessage().startsWith("Invalid character at position"), "Invalid expression should throw IllegalArgumentException with appropriate message");
        assertFalse(Main.getHistory().contains("1+*2 = "), "History should not contain '1+*2 = ' after failed evaluation");
    }
}