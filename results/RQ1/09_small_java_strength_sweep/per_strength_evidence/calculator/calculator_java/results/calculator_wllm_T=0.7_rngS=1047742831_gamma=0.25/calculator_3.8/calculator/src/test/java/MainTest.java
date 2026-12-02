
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
        String expectedMessage2 = "Invalid character '+'";
        String actualMessage2 = exception2.getMessage();
        assertTrue(actualMessage2.contains(expectedMessage2));

        // Check that the history was not updated because of the exception
        List<String> history2 = Main.getHistory();
        assertEquals(0, history2.size());

        // Testing a mismatched parentheses expression
        Exception exception3 = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(3+4)");
        });
        String expectedMessage3 = "Invalid character")";
        String actualMessage3 = exception3.getMessage();
        assertFalse(actualMessage3.contains(expectedMessage3)); // This should pass because no such error exists

        // Testing a mismatched parentheses expression
        Exception exception4 = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3+");
        });
        String expectedMessage4 = "Too few operands";
        String actualMessage4 = exception4.getMessage();
        assertTrue(actualMessage4.contains(expectedMessage4));

        // Check that the history was not updated because of the exception
        List<String> history4 = Main.getHistory();
        assertEquals(0, history4.size());

        // Testing a mismatched parentheses expression
        Exception exception5 = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(3");
        });
        String expectedMessage5 = "Mismatched parentheses";
        String actualMessage5 = exception5.getMessage();
        assertTrue(actualMessage5.contains(expectedMessage5));

        // Check that the history was not updated because of the exception
        List<String> history5 = Main.getHistory();
        assertEquals(0, history5.size());

        // Testing a mismatched parentheses expression
        Exception exception6 = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3)");
        });
        String expectedMessage6 = "Mismatched parentheses";
        String actualMessage6 = exception6.getMessage();
        assertTrue(actualMessage6.contains(expectedMessage6));

        // Check that the history was not updated because of the exception
        List<String> history6 = Main.getHistory();
        assertEquals(0, history6.size());

        // Testing a mismatched parentheses expression
        Exception exception7 = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3/(2-(2-3))");
        });
        String expectedMessage7 = "Too few operands";
        String actualMessage7 = exception7.getMessage();
        assertFalse(actualMessage7.contains(expectedMessage7)); // This should pass because no such error exists

        // Check that the history was not updated because of the exception
        List<String> history7 = Main.getHistory();
        assertEquals(0, history7.size());

        // Testing a valid expression after erroneous ones
        BigDecimal expectedValid = new BigDecimal("3");
        BigDecimal resultValid = Main.evaluate("3");
        assertEquals(expectedValid, resultValid);

        // Check that the history was updated because of the valid expression
        List<String> historyValid = Main.getHistory();
        assertEquals(1, historyValid.size());
        assertEquals("3 = 3", historyValid.get(0));
    }
}