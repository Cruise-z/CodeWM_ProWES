import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @Test
    public void testEvaluate_OperatorPrecedence() {
        // Given
        String expression = "2+3*4";
        
        // When
        BigDecimal result = Main.evaluate(expression);
        
        // Then
        assertEquals(new BigDecimal("14"), result);
        assertEquals("2+3*4 = 14", Main.getHistory().get(0));
    }

    @Test
    public void testEvaluate_ParenthesesAndDecimals() {
        // Given
        String expression = "(2+3)*4.5";
        
        // When
        BigDecimal result = Main.evaluate(expression);
        
        // Then
        assertEquals(new BigDecimal("22.5"), result);
        assertEquals("2+3*4 = 14", Main.getHistory().get(0));
        assertEquals("(2+3)*4.5 = 22.5", Main.getHistory().get(1));
    }

    @Test
    public void testEvaluate_DivisionByZero() {
        // Given
        String expression = "1/0";
        
        // When & Then
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate(expression);
        });
        assertEquals("Division by zero", exception.getMessage());
        // History should not be affected
        assertFalse(Main.getHistory().contains("1/0 = NaN"));
    }

    @Test
    public void testEvaluate_UnaryMinus() {
        // Given
        String expression = "-5+3";
        
        // When
        BigDecimal result = Main.evaluate(expression);
        
        // Then
        assertEquals(new BigDecimal("-2"), result);
        assertEquals("2+3*4 = 14", Main.getHistory().get(0));
        assertEquals("(2+3)*4.5 = 22.5", Main.getHistory().get(1));
        assertEquals("-5+3 = -2", Main.getHistory().get(2));
    }

    @Test
    public void testClearHistory() {
        // Given
        String expression1 = "2+3*4";
        String expression2 = "(2+3)*4.5";
        
        // When
        Main.evaluate(expression1);
        Main.evaluate(expression2);
        
        // Then
        assertEquals(2, Main.getHistory().size());
        
        // When
        Main.clearHistory();
        
        // Then
        assertTrue(Main.getHistory().isEmpty());
    }
}