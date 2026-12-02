
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {
    @BeforeEach
    public void setUp() {
        // Ensure the history is clear before each test.
        Main.clearHistory();
    }

    @Test
    public void testOperatorPrecedence() {
        // Testing 2+3*4 = 2+(3*4)
        BigDecimal expectedResult = new BigDecimal("14");
        assertEquals(expectedResult, Main.evaluate("2+3*4"));
        List<String> history = Main.getHistory();
        assertEquals(1, history.size(), "History size is incorrect.");
        assertTrue(history.contains("2+3*4 = 14"), "History record is incorrect.");
    }

    @Test
    public void testParenthesesAndDecimals() {
        // Testing (2+3)*4.5
        BigDecimal expectedResult = new BigDecimal("22.5");
        assertEquals(expectedResult, Main.evaluate("(2+3)*4.5"));
        List<String> history = Main.getHistory();
        assertEquals(1, history.size(), "History size is incorrect.");
        assertTrue(history.contains("(2+3)*4.5 = 22.5"), "History record is incorrect.");
    }

    @Test
    public void testErrorHandling() {
        // Testing division by zero
        Throwable exception = assertThrows(IllegalArgumentException.class, () -> Main.evaluate("5/0"));
        assertEquals("Division by zero", exception.getMessage(), "Incorrect error message for division by zero.");

        // Testing mismatched parentheses
        Throwable exceptionMismatched = assertThrows(IllegalArgumentException.class, () -> Main.evaluate("(1+2)*3/4))"));
        assertTrue(exceptionMismatched.getMessage().contains("Mismatched parentheses"), "Incorrect error message for mismatched parentheses.");
        
        // Testing invalid input
        Throwable exceptionInvalidInput = assertThrows(IllegalArgumentException.class, () -> Main.evaluate("5&3"));
        assertTrue(exceptionInvalidInput.getMessage().contains("Invalid character at position 2: &"), "Incorrect error message for invalid input.");
        
        // Testing empty expression
        Throwable exceptionEmptyExpr = assertThrows(IllegalArgumentException.class, () -> Main.evaluate(""));
        assertTrue(exceptionEmptyExpr.getMessage().isEmpty() || "Invalid arithmetic expression: insufficient number of operands".equals(exceptionEmptyExpr.getMessage()), "Incorrect error message for empty expression.");

        // Ensure no history was recorded for errors
        List<String> history = Main.getHistory();
        assertEquals(0, history.size(), "History size is incorrect for errors.");
    }
}