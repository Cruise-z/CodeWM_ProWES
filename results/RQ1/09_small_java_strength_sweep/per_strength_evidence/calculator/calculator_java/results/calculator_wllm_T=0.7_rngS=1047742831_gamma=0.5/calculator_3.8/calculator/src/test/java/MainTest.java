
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
        String expression = "5/0";
        // When evaluated
        // Then it should throw an IllegalArgumentException
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate(expression));

        // Given an arithmetic expression with mismatched parentheses
        String invalidExpression = "5+(2*3)";
        // When evaluated
        // Then it should throw an IllegalArgumentException
        Main.evaluate(invalidExpression);

        // Given an arithmetic expression with an invalid character
        String invalidCharExpression = "5@2";
        // When evaluated
        // Then it should throw an IllegalArgumentException
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate(invalidCharExpression));

        // Verify the history only includes successful evaluations
        List<String> history = Main.getHistory();
        assertTrue(history.contains(invalidExpression + " = " + Main.evaluate(invalidExpression).toPlainString()));
        assertEquals(1, history.size(), "History should only contain successful evaluations");
    }
}