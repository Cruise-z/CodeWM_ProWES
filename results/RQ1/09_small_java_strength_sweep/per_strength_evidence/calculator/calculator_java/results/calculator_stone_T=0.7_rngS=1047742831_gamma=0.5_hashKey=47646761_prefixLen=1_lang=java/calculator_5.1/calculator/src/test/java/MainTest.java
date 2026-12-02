import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

class MainTest {

    @BeforeEach
    @DisplayName("Setup: Clear history before each test")
    void setup() {
        Main.clearHistory();
    }

    @Test
    @DisplayName("Test basic operator precedence")
    void testOperatorPrecedence() {
        assertEquals(BigDecimal.valueOf(14L), Main.evaluate("2+3*4"));
        List<String> expectedHistory = Arrays.asList("2+3*4 = 14");
        assertEquals(expectedHistory, Main.getHistory());
    }

    @Test
    @DisplayName("Test parentheses and decimals handling")
    void testParenthesesAndDecimals() {
        assertEquals(BigDecimal.valueOf(22.5), Main.evaluate("(2+3)*4.5"));
        List<String> expectedHistory = Arrays.asList("(2+3)*4.5 = 22.5");
        assertEquals(expectedHistory, Main.getHistory());
    }

    @Test
    @DisplayName("Test division by zero error")
    void testDivisionByZeroError() {
        Exception exception = assertThrows(
            IllegalArgumentException.class,
            () -> Main.evaluate("1/0"),
            "Division by zero should throw an exception"
        );
        assertEquals("Division by zero", exception.getMessage());

        List<String> expectedHistory = Arrays.asList(); // History should be empty as the operation was invalid
        assertEquals(expectedHistory, Main.getHistory());
    }

    @Test
    @DisplayName("Test history recording of multiple valid evaluations")
    void testHistoryRecordingOfValidEvals() {
        assertEquals(BigDecimal.valueOf(6L), Main.evaluate("2*3"));
        assertEquals(BigDecimal.valueOf(4L), Main.evaluate("2+2"));

        List<String> expectedHistory = Arrays.asList(
            "2*3 = 6", 
            "2+2 = 4"
        );
        assertEquals(expectedHistory, Main.getHistory());
    }

    @Test
    @DisplayName("Test history after clearHistory method is called")
    void testHistoryAfterClearHistoryCalled() {
        assertEquals(BigDecimal.valueOf(6L), Main.evaluate("2*3"));
        assertEquals(BigDecimal.valueOf(4L), Main.evaluate("2+2"));

        Main.clearHistory();

        List<String> expectedHistory = Arrays.asList(); // History should be cleared
        assertEquals(expectedHistory, Main.getHistory());
    }
}