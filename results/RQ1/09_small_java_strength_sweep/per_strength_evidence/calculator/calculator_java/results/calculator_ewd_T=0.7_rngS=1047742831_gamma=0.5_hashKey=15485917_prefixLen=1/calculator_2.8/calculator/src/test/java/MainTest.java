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
        List<String> history = Main.getHistory();
        assertEquals(2, history.size(), "Expected two entries in history after main runs");
        assertTrue(history.contains("2+3*4 = 14"), "Expected '2+3*4 = 14' in history");
        assertTrue(history.contains("(2+3)*4.5 = 22.5"), "Expected '(2+3)*4.5 = 22.5' in history");
    }

    @Test
    public void testOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14").toPlainString(), result.toPlainString(), "Expected result to be 14");
        List<String> history = Main.getHistory();
        assertEquals(1, history.size(), "Expected one entry in history after evaluation");
        assertTrue(history.contains("2+3*4 = 14"), "Expected '2+3*4 = 14' in history");
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5").toPlainString(), result.toPlainString(), "Expected result to be 22.5");
        List<String> history = Main.getHistory();
        assertEquals(1, history.size(), "Expected one entry in history after evaluation");
        assertTrue(history.contains("(2+3)*4.5 = 22.5"), "Expected '(2+3)*4.5 = 22.5' in history");
    }

    @Test
    public void testErrorHandlingDivisionByZero() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> Main.evaluate("1/0"),
            "Expected IllegalArgumentException to be thrown for division by zero"
        );
        assertEquals("Division by zero at position 3", exception.getMessage(), "Expected specific error message");
        List<String> history = Main.getHistory();
        assertEquals(0, history.size(), "Expected no entries in history after failed evaluation");
    }
}