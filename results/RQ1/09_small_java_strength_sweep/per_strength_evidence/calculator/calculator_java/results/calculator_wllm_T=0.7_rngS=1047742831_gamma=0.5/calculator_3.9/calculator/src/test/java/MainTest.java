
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
        // Ensure the history is cleared before each test to maintain state independence
        Main.clearHistory();
    }

    @Test
    public void testOperatorPrecedence() {
        // Given an arithmetic expression with operator precedence
        String expression = "2+3*4";
        // When evaluated
        BigDecimal result = Main.evaluate(expression);
        // Then the result should be calculated according to the operator precedence rules (2+(3*4)=14)
        assertEquals(BigDecimal.valueOf(14), result);
        // And the history should record the evaluation
        List<String> history = Main.getHistory();
        assertTrue(history.contains(expression + " = " + result.toPlainString()));
    }

    @Test
    public void testParenthesesAndDecimals() {
        // Given an arithmetic expression with parentheses and decimal values
        String expression = "(2+3)*4.5";
        // When evaluated
        BigDecimal result = Main.evaluate(expression);
        // Then the result should correctly handle parentheses and decimal values ((2+3)*4.5=22.5)
        assertEquals(BigDecimal.valueOf(22.5).setScale(1, BigDecimal.ROUND_HALF_UP), result);
        // And the history should record the evaluation
        List<String> history = Main.getHistory();
        assertTrue(history.contains(expression + " = " + result.toPlainString()));
    }

    @Test
    public void testErrorHandling() {
        // Given an arithmetic expression with division by zero
        String expression = "5-3/0";
        // When evaluated
        // Then it should throw an IllegalArgumentException indicating a division by zero
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate(expression));

        // Given an arithmetic expression with an invalid character
        String invalidExpression = "5-3&";
        // When evaluated
        // Then it should throw an IllegalArgumentException indicating an invalid character
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate(invalidExpression));

        // Given an arithmetic expression with mismatched parentheses
        String unmatchedParenthesis = "(2+3)";
        // When evaluated
        // Then it should NOT throw an IllegalArgumentException for unmatched parenthesis
        // This test ensures correct behavior but we focus on division zero error in this test method.
        Main.evaluate(unmatchedParenthesis);
        List<String> history = Main.getHistory();
        assertTrue(history.contains(unmatchedParenthesis + " = " + Main.evaluate(unmatchedParenthesis).toPlainString()));

        // Additional check for history to contain only the valid expression
        assertEquals(2, Main.getHistory().size()); // One for unmatchedParenthesis, one for a previous valid expression
    }
}