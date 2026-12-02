import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import java.math.BigDecimal;

class MainTest {
    @BeforeEach
    void setUp() {
        Main.clearHistory(); // Ensure history is cleared before each test
    }

    @Test
    void testBasicRuntimeWiring() {
        Main.main(new String[]{}); // Should execute without exceptions
    }

    @Test
    void testOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(BigDecimal.valueOf(14), result, "2+3*4 should evaluate to 14");

        List<String> history = Main.getHistory();
        assertEquals(1, history.size(), "History should have one entry");
        assertEquals("2+3*4 = 14", history.get(0), "History entry should be correct");
    }

    @Test
    void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(BigDecimal.valueOf(22.5), result, "(2+3)*4.5 should evaluate to 22.5");

        List<String> history = Main.getHistory();
        assertEquals(1, history.size(), "History should have one entry");
        assertEquals("(2+3)*4.5 = 22.5", history.get(0), "History entry should be correct");
    }

    @Test
    void testErrorAndHistory() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2/0"); // Division by zero should throw an exception
        });
        assertTrue(exception.getMessage().contains("Division by zero"), "Exception message should contain 'Division by zero'");

        List<String> history = Main.getHistory();
        assertEquals(0, history.size(), "History should not contain failed evaluations");
    }
}