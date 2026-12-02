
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
        String expectedMessage = "Division by zero.";
        String actualMessage = exception.getMessage();
        assertTrue(actualMessage.contains(expectedMessage));
        
        // Check that the history was not updated because of the exception
        List<String> history = Main.getHistory();
        assertEquals(0, history.size());

        // Testing a malformed expression
        Exception exception2 = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3++4");
        });
        String expectedMessage2 = "Invalid operator '+' at position: 1";
        String actualMessage2 = exception2.getMessage();
        assertTrue(actualMessage2.contains(expectedMessage2));

        // Check that the history was not updated because of the exception
        List<String> history2 = Main.getHistory();
        assertEquals(0, history2.size());

        // Testing a valid expression after an invalid one
        BigDecimal expected3 = new BigDecimal("7");
        BigDecimal result3 = Main.evaluate("3+4");
        assertEquals(expected3, result3);
        
        // Check that the history was updated correctly after the valid evaluation
        List<String> history3 = Main.getHistory();
        assertEquals(1, history3.size());
        assertEquals("3+4 = 7", history3.get(0));
    }
}