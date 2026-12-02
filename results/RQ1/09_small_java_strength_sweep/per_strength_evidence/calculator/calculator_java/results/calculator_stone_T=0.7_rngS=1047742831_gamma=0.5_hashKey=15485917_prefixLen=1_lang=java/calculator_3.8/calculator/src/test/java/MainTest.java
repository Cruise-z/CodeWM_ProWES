import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.clearHistory(); // Ensures history is clean before each test
    }

    @AfterEach
    public void tearDown() {
        Main.clearHistory(); // Cleans up history after each test
    }

    @Test
    public void testBasicRuntimeWiring() {
        Main.main(new String[]{});
        List<String> history = Main.getHistory();
        assertNotNull(history);
        assertTrue(history.isEmpty(), "History should be empty after main() runs without input");
    }

    @Test
    public void testOperatorPrecedence() {
        BigDecimal expected = new BigDecimal("14");
        BigDecimal actual = Main.evaluate("2+3*4");
        assertEquals(expected, actual, "Operator precedence failed");

        List<String> history = Main.getHistory();
        assertFalse(history.isEmpty(), "History should contain evaluation of \"2+3*4\"");
        assertEquals(1, history.size(), "History size is incorrect");
        assertEquals("2+3*4 = 14", history.get(0), "History record incorrect");
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal expected = new BigDecimal("22.5");
        BigDecimal actual = Main.evaluate("(2+3)*4.5");
        assertEquals(expected, actual, "Parentheses and decimals handling failed");

        List<String> history = Main.getHistory();
        assertFalse(history.isEmpty(), "History should contain evaluation of \"(2+3)*4.5\"");
        assertEquals(1, history.size(), "History size is incorrect");
        assertEquals("(2+3)*4.5 = 22.5", history.get(0), "History record incorrect");
    }

    @Test
    public void testErrorAndHistory() {
        Exception e = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3/0");
        });
        assertNotNull(e, "Division by zero should throw IllegalArgumentException");
        assertEquals("Division by zero is not allowed", e.getMessage(), "Division by zero error message incorrect");

        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty(), "History should be empty after failed evaluation");
    }
}