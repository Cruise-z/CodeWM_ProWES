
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
        Throwable exception = assertThrows(IllegalArgumentException.class, () -> Main.evaluate(expression));
        // And the exception message should be clear
        assertEquals("Division by zero", exception.getMessage());
        // And the history should NOT contain this failed evaluation
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty());

        // Given an arithmetic expression with an invalid character
        String invalidExpression = "5@2";
        // When evaluated
        // Then it should throw an IllegalArgumentException
        Throwable invalidCharException = assertThrows(IllegalArgumentException.class, () -> Main.evaluate(invalidExpression));
        // And the exception message should be clear
        assertEquals("Invalid character: @", invalidCharException.getMessage());

        // Given an arithmetic expression with mismatched parentheses
        String mismatchExpression = "(2+3)";
        // When evaluated (the closing parentheses are correct here, so we modify to mismatch them)
        String modifiedMismatchExpression = mismatchExpression + ")";
        // Then it should throw an IllegalArgumentException
        Throwable mismatchParenException = assertThrows(IllegalArgumentException.class, () -> Main.evaluate(modifiedMismatchExpression));
        // And the exception message should be clear
        assertEquals("Mismatched parentheses: no matching right parenthesis for left parenthesis at position 6", mismatchParenException.getMessage());
    }
}