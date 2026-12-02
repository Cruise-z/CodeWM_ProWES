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
    public void testBasicPrecedence() {
        BigDecimal expected = new BigDecimal("14");
        BigDecimal actual = Main.evaluate("2+3*4");
        assertEquals(expected, actual);

        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal expected = new BigDecimal("22.5");
        BigDecimal actual = Main.evaluate("(2+3)*4.5");
        assertEquals(expected, actual);

        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    public void testErrorHandlingDivisionByZero() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class, 
                () -> Main.evaluate("2/0")
        );
        assertEquals("Division by zero is not allowed", exception.getMessage());

        List<String> history = Main.getHistory();
        assertEquals(0, history.size()); // No record of the failed evaluation
    }

    @Test
    public void testHistoryRecording() {
        Main.evaluate("2+2");
        Main.evaluate("3*3");

        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertEquals("2+2 = 4", history.get(0));
        assertEquals("3*3 = 9", history.get(1));

        Main.clearHistory();

        List<String> clearedHistory = Main.getHistory();
        assertEquals(0, clearedHistory.size()); // History should be cleared
    }
}