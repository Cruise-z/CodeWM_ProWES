import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.clearHistory(); // Clear the history before each test
    }

    @AfterEach
    public void tearDown() {
        Main.clearHistory(); // Ensure the history is clean after each test
    }

    @Test
    public void testBasicEvaluation() {
        BigDecimal expected = new BigDecimal("14");
        BigDecimal actual = Main.evaluate("2+3*4");
        assertEquals(expected.toPlainString(), actual.toPlainString());
        
        List<String> history = Main.getHistory();
        assertFalse(history.isEmpty());
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal expected = new BigDecimal("22.5");
        BigDecimal actual = Main.evaluate("(2+3)*4.5");
        assertEquals(expected.toPlainString(), actual.toPlainString());

        List<String> history = Main.getHistory();
        assertFalse(history.isEmpty());
        assertEquals(1, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    public void testDivisionByZero() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class, 
            () -> Main.evaluate("2/0")
        );
        
        assertNotNull(exception.getMessage());
        assertTrue(exception.getMessage().contains("Division by zero"));

        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty()); // No history entry for failed evaluation
    }
    
    @Test
    public void testHistoryClearing() {
        Main.evaluate("2+2");
        Main.clearHistory();

        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty());
    }
    
    @Test
    public void testUnaryMinus() {
        BigDecimal expected = new BigDecimal("-15");
        BigDecimal actual = Main.evaluate("-15");
        assertEquals(expected.toPlainString(), actual.toPlainString());

        List<String> history = Main.getHistory();
        assertFalse(history.isEmpty());
        assertEquals(1, history.size());
        assertEquals("-15 = -15", history.get(0));
    }
    
    @Test
    public void testComplexExpression() {
        BigDecimal expected = new BigDecimal("25");
        BigDecimal actual = Main.evaluate("3*(-2+7)+5");
        assertEquals(expected.toPlainString(), actual.toPlainString());

        List<String> history = Main.getHistory();
        assertFalse(history.isEmpty());
        assertEquals(1, history.size());
        assertEquals("3*(-2+7)+5 = 25", history.get(0));
    }
    
    @Test
    public void testConsecutiveOperations() {
        BigDecimal expected = new BigDecimal("21");
        BigDecimal actual = Main.evaluate("3+4*5/2");
        assertEquals(expected.toPlainString(), actual.toPlainString());

        List<String> history = Main.getHistory();
        assertFalse(history.isEmpty());
        assertEquals(1, history.size());
        assertEquals("3+4*5/2 = 21", history.get(0));
    }
    
    @Test
    public void testEmptyEvaluation() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class, 
            () -> Main.evaluate("")
        );
        
        assertNotNull(exception.getMessage());
        assertTrue(exception.getMessage().contains("Unexpected character"));
    }
    
    @Test
    public void testUnexpectedCharacters() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class, 
            () -> Main.evaluate("2+2a")
        );
        
        assertNotNull(exception.getMessage());
        assertTrue(exception.getMessage().contains("Unexpected character"));
    }
    
    @Test
    public void testMismathedParentheses() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class, 
            () -> Main.evaluate("2*(2+2")
        );
        
        assertNotNull(exception.getMessage());
        assertTrue(exception.getMessage().contains("Mismatched parenthesis"));
    }
    
    @Test
    public void testSuccessiveOperationsWithoutNumbers() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class, 
            () -> Main.evaluate("2+-+2")
        );
        
        assertNotNull(exception.getMessage());
        assertTrue(exception.getMessage().contains("Unrecognized operator '-' as unary plus."));
    }
}