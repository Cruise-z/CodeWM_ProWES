import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testEvaluate_OperatorPrecedence() throws Exception {
        // Given
        String expression = "2+3*4";
        
        // When
        BigDecimal result = Main.evaluate(expression);
        
        // Then
        assertEquals(new BigDecimal("14"), result);
        assertEquals(List.of("2+3*4 = 14"), Main.getHistory());
    }

    @Test
    void testEvaluate_ParenthesesAndDecimals() throws Exception {
        // Given
        String expression = "(2+3)*4.5";
        
        // When
        BigDecimal result = Main.evaluate(expression);
        
        // Then
        assertEquals(new BigDecimal("22.5"), result);
        assertEquals(List.of("2+3*4 = 14", "(2+3)*4.5 = 22.5"), Main.getHistory());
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
        // History should not record failed evaluations
        assertEquals(List.of("2+3*4 = 14", "(2+3)*4.5 = 22.5"), Main.getHistory());
    }

    @Test
    void testClearHistory() throws Exception {
        // Given
        String expression1 = "5+5";
        String expression2 = "10-3";
        
        // When
        Main.evaluate(expression1);
        Main.evaluate(expression2);
        Main.clearHistory();
        
        // Then
        assertTrue(Main.getHistory().isEmpty());
    }
}