
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.clearHistory(); // Clear history before each test to ensure determinism
    }

    @Test
    public void testBasicRuntimeWiring() {
        Main.main(new String[]{}); // Verify that main does not throw exceptions and returns quickly
    }

    @Test
    public void testOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    public void testErrorAndHistory() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3/(3-3)");
        });
        assertTrue(exception.getMessage().contains("Division by zero"));
        
        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3/(3-3)+5");
        });
        assertTrue(exception.getMessage().contains("Division by zero"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3/(3-3)*5");
        });
        assertTrue(exception.getMessage().contains("Division by zero"));

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3/(3-3)/5");
        });
        assertTrue(exception.getMessage().contains("Division by zero"));

        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // History should only contain successful evaluations
    }
}