import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {
    private Main main;

    @BeforeEach
    void setUp() {
        main = new Main();
        Main.clearHistory(); // Ensure history is cleared before each test
    }

    @Test
    void testOperatorPrecedence() {
        BigDecimal expected = new BigDecimal("14");
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(expected, result, "Incorrect operator precedence result");
        
        List<String> history = Main.getHistory();
        assertTrue(history.contains("2+3*4 = 14"), "History does not contain correct entry");
    }

    @Test
    void testParenthesesAndDecimals() {
        BigDecimal expected = new BigDecimal("22.5");
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(expected, result, "Incorrect parentheses and decimals handling");
        
        List<String> history = Main.getHistory();
        assertTrue(history.contains("(2+3)*4.5 = 22.5"), "History does not contain correct entry");
    }

    @Test
    void testErrorDivisionByZero() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1/0");
        });
        
        String expectedMessage = "Attempted division by zero";
        String actualMessage = exception.getMessage();
        assertTrue(actualMessage.contains(expectedMessage), "Incorrect error message for division by zero");

        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty(), "History should be empty due to error");
    }

    @Test
    void testErrorInvalidCharacter() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1$2");
        });
        
        String expectedMessage = "Unexpected character at position 1";
        String actualMessage = exception.getMessage();
        assertTrue(actualMessage.contains(expectedMessage), "Incorrect error message for invalid character");

        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty(), "History should be empty due to error");
    }

    @Test
    void testClearHistory() {
        Main.evaluate("10+20");
        Main.evaluate("30-10");

        Main.clearHistory();

        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty(), "History should be empty after clearHistory");
    }
}