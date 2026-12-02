import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.clearHistory(); // Clear history before each test
    }

    @AfterEach
    public void tearDown() {
        Main.clearHistory(); // Ensure history is clean after each test
    }

    @Test
    public void testBasicRuntimeWiring() {
        Main.main(new String[]{}); // This should run without throwing any exceptions
        List<String> history = Main.getHistory();
        assertNotNull(history);
        assertTrue(history.isEmpty(), "History should be empty after main()");
    }

    @Test
    public void testOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result, "Expected result for '2+3*4' is 14");
        List<String> history = Main.getHistory();
        assertEquals(1, history.size(), "History should contain 1 entry after evaluation");
        assertEquals("2+3*4 = 14", history.get(0), "History entry should be '2+3*4 = 14'");
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result, "Expected result for '(2+3)*4.5' is 22.5");
        List<String> history = Main.getHistory();
        assertEquals(1, history.size(), "History should contain 1 entry after evaluation");
        assertEquals("(2+3)*4.5 = 22.5", history.get(0), "History entry should be '(2+3)*4.5 = 22.5'");
    }

    @Test
    public void testErrorHandling() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2/0"); // Division by zero
        });
        assertNotNull(exception.getMessage(), "Exception should have a message");
        assertTrue(exception.getMessage().contains("Division by zero"), "Message should contain 'Division by zero'");

        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty(), "History should be empty after error");
    }
}