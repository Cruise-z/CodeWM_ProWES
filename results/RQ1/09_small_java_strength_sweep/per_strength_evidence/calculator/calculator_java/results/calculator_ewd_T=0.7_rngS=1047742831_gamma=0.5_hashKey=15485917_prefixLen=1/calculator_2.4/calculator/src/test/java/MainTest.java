import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.clearHistory(); // Clear history before each test
    }

    @AfterEach
    public void tearDown() {
        Main.clearHistory(); // Ensure history is clean after each test
    }

    @Test
    public void testBasicRuntimeWiring() {
        Main.main(new String[]{}); // Call main with empty arguments to ensure it runs without errors
        assertTrue(Main.getHistory().isEmpty(), "History should be empty after main() call");
    }

    @Test
    public void testOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result, "2+3*4 should equal 14");
        List<String> history = Main.getHistory();
        assertEquals(1, history.size(), "History should contain one entry");
        assertEquals("2+3*4 = 14", history.get(0), "History entry should match expected format");
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result, "(2+3)*4.5 should equal 22.5");
        List<String> history = Main.getHistory();
        assertEquals(1, history.size(), "History should contain one entry");
        assertEquals("(2+3)*4.5 = 22.5", history.get(0), "History entry should match expected format");
    }

    @Test
    public void testErrorHandling() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2/0"); // This should throw an IllegalArgumentException
        });
        assertTrue(exception.getMessage().contains("Division by zero"), "Expected division by zero error message");

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+*3"); // This should throw an IllegalArgumentException
        });
        assertTrue(exception.getMessage().contains("Unexpected token type"), "Expected unexpected token type error message");

        exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+(3"); // This should throw an IllegalArgumentException
        });
        assertTrue(exception.getMessage().contains("Mismatched parentheses"), "Expected mismatched parentheses error message");

        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty(), "History should be empty after error evaluations");
    }
}