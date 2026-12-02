
import static org.junit.jupiter.api.Assertions.*;
import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MainTest {

    @BeforeEach
    void setUp() {
        // Clear history before each test to ensure tests are independent
        Main.clearHistory();
    }

    @Test
    void testMainDemo() {
        // Call the main method and ensure it runs without exceptions
        Main.main(null);
        // Verify that the history was populated with the expected results
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertTrue(history.contains("2+3*4 = 14"));
        assertTrue(history.contains("(2+3)*4.5 = 22.5"));
    }

    @Test
    void testOperatorPrecedence() {
        // Test basic operator precedence
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);
        // Verify history was updated correctly
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    void testParenthesesAndDecimals() {
        // Test handling of parentheses and decimal numbers
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        // Verify history was updated correctly
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    void testErrorAndHistory() {
        // Test division by zero error handling
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3/0");
        });
        assertEquals("Division by zero.", exception.getMessage());
        // Verify no erroneous operations added to history
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty());
        
        // Test malformed expression error handling
        Exception exception2 = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3++4");
        });
        assertNotNull(exception2.getMessage());
        
        // Verify no erroneous operations added to history
        history = Main.getHistory();
        assertTrue(history.isEmpty());
        
        // Test mismatched parentheses error handling
        Exception exception3 = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(3+4))");
        });
        assertNotNull(exception3.getMessage());
        
        // Verify no erroneous operations added to history
        history = Main.getHistory();
        assertTrue(history.isEmpty());
        
        // Test malformed number error handling
        Exception exception4 = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3+.4");
        });
        assertNotNull(exception4.getMessage());
        
        // Verify no erroneous operations added to history
        history = Main.getHistory();
        assertTrue(history.isEmpty());
        
        // Test invalid unary minus usage error handling
        Exception exception5 = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("-");
        });
        assertNotNull(exception5.getMessage());
        
        // Verify no erroneous operations added to history
        history = Main.getHistory();
        assertTrue(history.isEmpty());
        
        // Test invalid unary minus usage error handling
        Exception exception6 = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("-+");
        });
        assertNotNull(exception6.getMessage());
        
        // Verify no erroneous operations added to history
        history = Main.getHistory();
        assertTrue(history.isEmpty());
        
        // Test invalid unary minus usage error handling
        Exception exception7 = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(-+");
        });
        assertNotNull(exception7.getMessage());
        
        // Verify no erroneous operations added to history
        history = Main.getHistory();
        assertTrue(history.isEmpty());
        
        // Test invalid unary minus usage error handling
        Exception exception8 = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3-)");
        });
        assertNotNull(exception8.getMessage());
        
        // Verify no erroneous operations added to history
        history = Main.getHistory();
        assertTrue(history.isEmpty());
        
        // Test invalid unary minus usage error handling
        Exception exception9 = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3-(");
        });
        assertNotNull(exception9.getMessage());
        
        // Verify no erroneous operations added to history
        history = Main.getHistory();
        assertTrue(history.isEmpty());
        
        // Test invalid unary minus usage error handling
        Exception exception10 = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3-*/+");
        });
        assertNotNull(exception10.getMessage());
        
        // Verify no erroneous operations added to history
        history = Main.getHistory();
        assertTrue(history.isEmpty());
        
        // Test invalid unary minus usage error handling
        Exception exception11 = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3-3-*/+");
        });
        assertNotNull(exception11.getMessage());
        
        // Verify no erroneous operations added to history
        history = Main.getHistory();
        assertTrue(history.isEmpty());
        
        // Test invalid unary minus usage error handling
        Exception exception12 = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("-");
        });
        assertNotNull(exception12.getMessage());
        
        // Verify no erroneous operations added to history
        history = Main.getHistory();
        assertTrue(history.isEmpty());
        
        // Test invalid unary minus usage error handling
        Exception exception13 = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3-3-*/+");
        });
        assertNotNull(exception13.getMessage());
        
        // Verify no erroneous operations added to history
        history = Main.getHistory();
        assertTrue(history.isEmpty());
        
        // Test invalid unary minus usage error handling
        Exception exception14 = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3-3-*/+");
        });
        assertNotNull(exception14.getMessage());
        
        // Verify no erroneous operations added to history
        history = Main.getHistory();
        assertTrue(history.isEmpty());
        
    }
}