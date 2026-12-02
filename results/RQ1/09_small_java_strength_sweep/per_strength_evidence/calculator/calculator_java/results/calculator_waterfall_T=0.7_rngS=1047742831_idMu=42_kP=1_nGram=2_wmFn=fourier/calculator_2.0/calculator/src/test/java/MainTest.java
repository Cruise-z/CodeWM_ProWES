import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testEvaluate_OperatorPrecedence() {
        // Given
        String expression = "2+3*4";
        
        // When
        BigDecimal result = Main.evaluate(expression);
        
        // Then
        assertEquals(new BigDecimal("14"), result);
        assertEquals("2+3*4 = 14", Main.getHistory().get(0));
    }

    @Test
    void testEvaluate_ParenthesesAndDecimals() {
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
    void testEvaluate_DivisionByZero() {
        // Given
        String expression = "1/0";
        
        // When & Then
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate(expression);
        });
        assertEquals("Division by zero", exception.getMessage());
        // History should not be updated for failed evaluations
        assertEquals(2, Main.getHistory().size());
    }

    @Test
    void testClearHistory() {
        // Given
        String expression1 = "2+2";
        String expression2 = "3*3";
        
        // When
        Main.evaluate(expression1);
        Main.evaluate(expression2);
        Main.clearHistory();
        
        // Then
        assertTrue(Main.getHistory().isEmpty());
    }
}