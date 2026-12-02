import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @BeforeEach
    void setUp() {
        // Clear history before each test to ensure tests are independent
        Main.clearHistory();
    }

    @Test
    void testOperatorPrecedence() {
        // Given an expression with mixed operators
        String expression = "2+3*4";
        // When evaluated
        BigDecimal result = Main.evaluate(expression);
        // Then the result should be correctly computed according to operator precedence
        assertEquals(BigDecimal.valueOf(14), result);
        // And the history should contain the expression and the result
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    void testParenthesesAndDecimals() {
        // Given an expression with parentheses and decimals
        String expression = "(2+3)*4.5";
        // When evaluated
        BigDecimal result = Main.evaluate(expression);
        // Then the result should be correctly computed considering parentheses and decimals
        assertEquals(BigDecimal.valueOf(22.5), result);
        // And the history should contain the expression and the result
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    void testErrorHandling() {
        // Given an expression with division by zero
        String expression = "1/0";
        // When evaluated
        // Then it should throw an IllegalArgumentException with a clear message
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.evaluate(expression));
        assertEquals("Division by zero", exception.getMessage());
        // And the history should be empty since the evaluation failed
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty());

        // Given an expression with mismatched parentheses
        String invalidExpression = "(2+3)";
        // When evaluated
        // Then it should throw an IllegalArgumentException with a clear message
        Exception exception2 = assertThrows(IllegalArgumentException.class, () -> Main.evaluate(invalidExpression + ")"));
        assertEquals("Mismatched parentheses", exception2.getMessage());
        // And the history should be empty since the evaluation failed
        List<String> history2 = Main.getHistory();
        assertTrue(history2.isEmpty());
    }

    @Test
    void testHistoryRecording() {
        // Given a sequence of valid expressions
        String expression1 = "3+5";
        String expression2 = "6*7";
        // When evaluated
        Main.evaluate(expression1);
        Main.evaluate(expression2);
        // Then the history should contain both expressions and their results
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("3+5 = 8", history.get(0));
        assertEquals("6*7 = 42", history.get(1));

        // When history is cleared
        Main.clearHistory();
        // Then the history should be empty
        List<String> historyAfterClear = Main.getHistory();
        assertTrue(historyAfterClear.isEmpty());
    }
}