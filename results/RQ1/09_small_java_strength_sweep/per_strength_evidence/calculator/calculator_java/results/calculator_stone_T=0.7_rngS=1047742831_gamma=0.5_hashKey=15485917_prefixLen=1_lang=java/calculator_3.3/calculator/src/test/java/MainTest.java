import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    @BeforeEach
    public void setUp() {
        Main.clearHistory(); // Ensure history is clear before each test
    }

    @AfterEach
    public void tearDown() {
        Main.clearHistory(); // Ensure history is clear after each test
    }

    @Test
    public void testBasicRuntimeWiring() {
        Main.main(new String[]{}); // This should run without errors and not affect history
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty(), "History should be empty after running Main.main()");
    }

    @Test
    public void testOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result, "Expected result for '2+3*4' should be 14");
        List<String> history = Main.getHistory();
        assertEquals(1, history.size(), "History should contain exactly one entry");
        assertEquals("2+3*4 = 14", history.get(0), "History entry for '2+3*4' should be '2+3*4 = 14'");
    }

    @Test
    public void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result, "Expected result for '(2+3)*4.5' should be 22.5");
        List<String> history = Main.getHistory();
        assertEquals(1, history.size(), "History should contain exactly one entry");
        assertEquals("(2+3)*4.5 = 22.5", history.get(0), "History entry for '(2+3)*4.5' should be '(2+3)*4.5 = 22.5'");
    }

    @Test
    public void testErrorHandling() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> Main.evaluate("3/0"),
            "Expected IllegalArgumentException for '3/0'"
        );
        assertEquals("Division by zero", exception.getMessage(), "Exception message should be 'Division by zero'");
        
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty(), "History should be empty after failed evaluation");
    }

    @Test
    public void testUnaryMinus() {
        BigDecimal result = Main.evaluate("-1+2*-3");
        assertEquals(new BigDecimal("-7"), result, "Expected result for '-1+2*-3' should be -7");
        List<String> history = Main.getHistory();
        assertEquals(1, history.size(), "History should contain exactly one entry");
        assertEquals("-1+2*-3 = -7", history.get(0), "History entry for '-1+2*-3' should be '-1+2*-3 = -7'");
    }

    @Test
    public void testComplexExpression() {
        BigDecimal result = Main.evaluate("((-1+2)*3)/4");
        assertEquals(new BigDecimal("0.75"), result, "Expected result for '((-1+2)*3)/4' should be 0.75");
        List<String> history = Main.getHistory();
        assertEquals(1, history.size(), "History should contain exactly one entry");
        assertEquals("((-1+2)*3)/4 = 0.75", history.get(0), "History entry for '((-1+2)*3)/4' should be '((-1+2)*3)/4 = 0.75'");
    }
}