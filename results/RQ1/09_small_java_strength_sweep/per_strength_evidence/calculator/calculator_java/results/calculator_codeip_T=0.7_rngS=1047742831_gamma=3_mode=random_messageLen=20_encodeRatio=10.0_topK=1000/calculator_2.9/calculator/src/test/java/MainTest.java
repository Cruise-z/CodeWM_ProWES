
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
        assertEquals(new BigDecimal("14"), result);
        List<String> history = Main.getHistory();
        assertTrue(history.contains("2+3*4 = 14"));
    }

    @Test
    void testParenthesesAndDecimals() throws Exception {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        List<String> history = Main.getHistory();
        assertTrue(history.contains("(2+3)*4.5 = 22.5"));
    }

    @Test
    void testErrorHandlingAndHistory() {
        try {
            Main.evaluate("5/0");
            fail("Expected an IllegalArgumentException to be thrown");
        } catch (IllegalArgumentException e) {
            assertEquals("Division by zero", e.getMessage());
        }
        try {
            Main.evaluate("5+*3");
            fail("Expected an IllegalArgumentException to be thrown");
        } catch (IllegalArgumentException e) {
            assertTrue(e.getMessage().startsWith("Invalid operator"));
        }
        try {
            Main.evaluate("5+(3");
            fail("Expected an IllegalArgumentException to be thrown");
        } catch (IllegalArgumentException e) {
            assertEquals("Mismatched parentheses at position 3", e.getMessage());
        }
        try {
            Main.evaluate("5+3)");
            fail("Expected an IllegalArgumentException to be thrown");
        } catch (IllegalArgumentException e) {
            assertEquals("Mismatched parentheses at position 4", e.getMessage());
        }
        try {
            Main.evaluate("5+3a");
            fail("Expected an IllegalArgumentException to be thrown");
        } catch (IllegalArgumentException e) {
            assertEquals("Invalid character 'a' at position 3", e.getMessage());
        }
        try {
            Main.evaluate("5+3.4.");
            fail("Expected an IllegalArgumentException to be thrown");
        } catch (IllegalArgumentException e) {
            assertEquals("Malformed number at position 5", e.getMessage());
        }
        try {
            Main.evaluate("5++3");
            fail("Expected an IllegalArgumentException to be thrown");
        } catch (IllegalArgumentException e) {
            assertTrue(e.getMessage().contains("Invalid expression"));
        }
        // Check history only contains successful evaluations
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());
    }

    @Test
    void testClearHistory() throws Exception {
        Main.evaluate("1+2");
        Main.evaluate("3-1");
        Main.clearHistory();
        assertTrue(Main.getHistory().isEmpty());
    }

    @Test
    void testUnaryMinus() throws Exception {
        BigDecimal result = Main.evaluate("-5+3");
        assertEquals(new BigDecimal("-2"), result);
        List<String> history = Main.getHistory();
        assertTrue(history.contains("-5+3 = -2"));

        result = Main.evaluate("(-5)+3");
        assertEquals(new BigDecimal("-2"), result);
        history = Main.getHistory();
        assertTrue(history.contains("(-5)+3 = -2"));

        result = Main.evaluate("5+-3");
        assertEquals(new BigDecimal("2"), result);
        history = Main.getHistory();
        assertTrue(history.contains("5+-3 = 2"));
    }
}