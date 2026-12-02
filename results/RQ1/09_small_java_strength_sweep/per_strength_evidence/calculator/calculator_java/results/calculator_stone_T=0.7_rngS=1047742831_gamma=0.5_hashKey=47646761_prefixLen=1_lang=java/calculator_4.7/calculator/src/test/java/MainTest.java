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
            () -> { Main.evaluate("1/0"); },
            "Division by zero should throw an exception"
        );
        assertEquals("Division by zero error at position 2", exception.getMessage());

        List<String> expectedHistory = Collections.emptyList();
        assertEquals(expectedHistory, Main.getHistory());
    }

    @Test
    @DisplayName("Test history recording successful evaluations only")
    void testHistoryRecordingSuccessfulEvalsOnly() {
        try {
            Main.evaluate("10/5");
        } catch (IllegalArgumentException ignored) {}

        Exception exception = assertThrows(
            IllegalArgumentException.class,
            () -> { Main.evaluate("10/0"); },
            "Division by zero should throw an exception"
        );
        assertEquals("Division by zero error at position 5", exception.getMessage());

        List<String> expectedHistory = Arrays.asList("10/5 = 2");
        assertEquals(expectedHistory, Main.getHistory());
    }
}