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
        assertEquals("2+3*4 = 14", Main.getHistory().get(Main.getHistory().size() - 1));
    }

    @Test
    public void testEvaluate_ParenthesesAndDecimals() {
        // Given
        String expression = "(2+3)*4.5";
        
        // When
        BigDecimal result = Main.evaluate(expression);
        
        // Then
        assertEquals(new BigDecimal("22.5"), result);
        assertEquals("(2+3)*4.5 = 22.5", Main.getHistory().get(Main.getHistory().size() - 1));
    }

    @Test
    public void testEvaluate_DivisionByZero() {
        // Given
        String expression = "10/0";
        
        // When
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate(expression);
        });
        
        // Then
        assertEquals("Division by zero", exception.getMessage());
        assertFalse(Main.getHistory().contains("10/0 = NaN"));
    }

    @Test
    public void testClearHistory() {
        // Given
        String expression1 = "2+3*4";
        String expression2 = "(2+3)*4.5";
        
        // When
        Main.evaluate(expression1);
        Main.evaluate(expression2);
        Main.clearHistory();
        
        // Then
        assertTrue(Main.getHistory().isEmpty());
    }
}