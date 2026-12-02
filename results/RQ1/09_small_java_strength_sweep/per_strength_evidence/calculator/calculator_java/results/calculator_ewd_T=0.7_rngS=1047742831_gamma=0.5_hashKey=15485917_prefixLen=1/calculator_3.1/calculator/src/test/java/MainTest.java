import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.clearHistory(); // Ensure history is clear before each test
    }

    @AfterEach
    public void tearDown() {
        Main.clearHistory(); // Ensure history is clear after each test
    }

    @Test
    public void testOperatorPrecedence() {
        BigDecimal expected = new BigDecimal("14");
        BigDecimal actual = Main.evaluate("2+3*4");
        assertEquals(expected, actual);
        List<String> history = Main.getHistory();
        assertFalse(history.isEmpty());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal expected = new BigDecimal("22.5");
        BigDecimal actual = Main.evaluate("(2+3)*4.5");
        assertEquals(expected, actual);
        List<String> history = Main.getHistory();
        assertFalse(history.isEmpty());
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    public void testErrorHandlingDivisionByZero() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2/0");
        });
        assertNotNull(exception);
        assertTrue(exception.getMessage().contains("Division by zero"));

        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty()); // Division by zero should not add to history
    }

    @Test
    public void testErrorHandlingInvalidCharacter() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+*3");
        });
        assertNotNull(exception);
        assertTrue(exception.getMessage().contains("Invalid character"));

        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty()); // Invalid character should not add to history
    }

    @Test
    public void testHistoryClearing() {
        Main.evaluate("2+2");
        Main.clearHistory();
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty()); // History should be cleared
    }
}