
import static org.junit.jupiter.api.Assertions.*;
import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    @BeforeEach
    void setUp() {
        // Clear history before each test to ensure tests are independent
        Main.clearHistory();
    }

    @Test
    void testOperatorPrecedence() {
        // Testing 2 + 3 * 4, which should result in 14
        BigDecimal expected = new BigDecimal("14");
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(expected, result);
        
        // Check history to ensure it logs correctly
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    void testParenthesesAndDecimals() {
        // Testing (2 + 3) * 4.5, which should result in 22.5
        BigDecimal expected = new BigDecimal("22.5");
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(expected, result);
        
        // Check history to ensure it logs correctly
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    void testErrorAndHistory() {
        // Testing division by zero
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3/0");
        });
        String expectedMessage = "Division by zero";
        String actualMessage = exception.getMessage();
        assertTrue(actualMessage.contains(expectedMessage));
        
        // Check that the history was not updated because of the exception
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());

        // Testing a malformed expression
        Exception exception2 = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3++4");
        });
        String expectedMessage2 = "Invalid expression at position 1";
        String actualMessage2 = exception2.getMessage();
        assertTrue(actualMessage2.contains(expectedMessage2));
        
        // Check that the history was not updated because of the exception
        history = Main.getHistory();
        assertEquals(0, history.size());

        // Testing a malformed number
        Exception exception3 = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3+.4");
        });
        String expectedMessage3 = "Invalid number: ";
        String actualMessage3 = exception3.getMessage();
        assertTrue(actualMessage3.startsWith(expectedMessage3));

        // Check that the history was not updated because of the exception
        history = Main.getHistory();
        assertEquals(0, history.size());

        // Testing unmatched parenthesis
        Exception exception4 = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(3+4)");
        });
        String expectedMessage4 = "Mismatched parentheses";
        String actualMessage4 = exception4.getMessage();
        assertFalse(actualMessage4.startsWith(expectedMessage4), 
                      "Error messages starting with '" + expectedMessage4 + "' could confuse the test for malformed inputs.");
        
        // Check that the history was not updated because of the exception
        history = Main.getHistory();
        assertEquals(0, history.size());

        // Testing another valid expression after errors to ensure history resets cleanly
        BigDecimal expectedValid = new BigDecimal("3");
        BigDecimal resultValid = Main.evaluate("3");
        assertEquals(expectedValid, resultValid);
        
        // Check that the history was only added once
        history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("3 = 3", history.get(0));
    }
}