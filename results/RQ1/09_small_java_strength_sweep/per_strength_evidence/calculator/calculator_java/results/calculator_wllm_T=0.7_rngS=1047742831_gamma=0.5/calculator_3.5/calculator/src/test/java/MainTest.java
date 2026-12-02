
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
        // And the history should contain the expression with the calculated result
        List<String> history = Main.getHistory();
        assertTrue(history.contains(expression + " = " + result.toPlainString()));
    }

    @Test
    public void testParenthesesAndDecimals() {
        // Given an arithmetic expression with parentheses and decimals
        String expression = "(2+3)*4.5";
        // When evaluated
        BigDecimal result = Main.evaluate(expression);
        // Then the result should be calculated correctly (2+(3)*4.5=5*4.5=22.5)
        assertEquals(BigDecimal.valueOf(22.5).setScale(1, BigDecimal.ROUND_HALF_UP), result);
        // And the history should contain the expression with the calculated result
        List<String> history = Main.getHistory();
        assertTrue(history.contains(expression + " = " + result.toPlainString()));
    }

    @Test
    public void testErrorHandling() {
        // Given an arithmetic expression with an invalid operation (division by zero)
        String expression = "5/0";
        // When evaluated
        // Then an IllegalArgumentException should be thrown with an appropriate error message
        Exception exception = assertThrows(IllegalArgumentException.class, () -> Main.evaluate(expression));
        assertEquals("Division by zero", exception.getMessage());
        // And the history should NOT contain this failed evaluation
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty());

        // Given another arithmetic expression with an invalid syntax (invalid character 'a')
        String invalidExpression = "5+a*3";
        // When evaluated
        // Then an IllegalArgumentException should be thrown with an appropriate error message
        Exception syntaxException = assertThrows(IllegalArgumentException.class, () -> Main.evaluate(invalidExpression));
        assertEquals("Invalid character 'a' at position 2", syntaxException.getMessage());
        // And the history should NOT contain this failed evaluation
        assertTrue(Main.getHistory().isEmpty());
    }

    @Test
    public void testHistoryRecording() {
        // Given several valid arithmetic expressions
        String expression1 = "3+5";
        String expression2 = "6-2";
        // When evaluated
        Main.evaluate(expression1); // 8
        Main.evaluate(expression2); // 4
        // Then the history should contain each expression with the calculated result
        List<String> history = Main.getHistory();
        assertTrue(history.contains(expression1 + " = " + new BigDecimal("8").toPlainString()));
        assertTrue(history.contains(expression2 + " = " + new BigDecimal("4").toPlainString()));

        // Given an invalid arithmetic expression
        String invalidExpression = "3/0";
        // When evaluated
        // Then an IllegalArgumentException should be thrown
        assertThrows(IllegalArgumentException.class, () -> Main.evaluate(invalidExpression));
        // And the history should NOT contain this failed evaluation
        assertEquals(2, Main.getHistory().size());
    }
}