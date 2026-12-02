import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

class MainTest {

    @Test
    void testMain() {
        // Call the main method to ensure it runs without exceptions
        Main.main(new String[]{});
        // Verify that the history is empty after the main method execution
        assertTrue(Main.getHistory().isEmpty(), "History should be empty after main method execution");
    }

    @Test
    void testEvaluateOperatorPrecedence() {
        // Test basic operator precedence
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result, "2+3*4 should equal 14");
        List<String> history = Main.getHistory();
        assertEquals(1, history.size(), "History should contain one entry");
        assertEquals("2+3*4 = 14", history.get(0), "History entry should match expected format");
    }

    @Test
    void testEvaluateParenthesesAndDecimals() {
        // Test parentheses and decimal handling
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result, "(2+3)*4.5 should equal 22.5");
        List<String> history = Main.getHistory();
        assertEquals(2, history.size(), "History should contain two entries");
        assertEquals("(2+3)*4.5 = 22.5", history.get(1), "History entry should match expected format");
    }

    @Test
    void testEvaluateDivisionByZero() {
        // Test division by zero error handling
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("10/0");
        });
        assertEquals("Division by zero", exception.getMessage(), "Division by zero should throw IllegalArgumentException with correct message");
        List<String> history = Main.getHistory();
        assertEquals(2, history.size(), "History should remain unchanged with two entries");
    }

    @Test
    void testClearHistory() {
        // Test clearing the history
        Main.evaluate("5+5");
        Main.clearHistory();
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty(), "History should be empty after clearing");
    }

    @Test
    void testInvalidCharacter() {
        // Test invalid character error handling
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+*3");
        });
        assertEquals("Invalid character '*' at position 2", exception.getMessage(), "Invalid character should throw IllegalArgumentException with correct message");
        List<String> history = Main.getHistory();
        assertEquals(2, history.size(), "History should remain unchanged with two entries");
    }

    @Test
    void testMalformedExpression() {
        // Test malformed expression error handling
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+");
        });
        assertEquals("Malformed expression", exception.getMessage(), "Malformed expression should throw IllegalArgumentException with correct message");
        List<String> history = Main.getHistory();
        assertEquals(2, history.size(), "History should remain unchanged with two entries");
    }

    @Test
    void testMismatchedParentheses() {
        // Test mismatched parentheses error handling
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(2+3)");
        });
        assertEquals("Mismatched parentheses", exception.getMessage(), "Mismatched parentheses should throw IllegalArgumentException with correct message");
        List<String> history = Main.getHistory();
        assertEquals(2, history.size(), "History should remain unchanged with two entries");
    }

    @Test
    void testUnaryMinus() {
        // Test unary minus handling
        BigDecimal result = Main.evaluate("-2+3");
        assertEquals(new BigDecimal("1"), result, "-2+3 should equal 1");
        List<String> history = Main.getHistory();
        assertEquals(3, history.size(), "History should contain three entries");
        assertEquals("-2+3 = 1", history.get(2), "History entry should match expected format");
    }
}