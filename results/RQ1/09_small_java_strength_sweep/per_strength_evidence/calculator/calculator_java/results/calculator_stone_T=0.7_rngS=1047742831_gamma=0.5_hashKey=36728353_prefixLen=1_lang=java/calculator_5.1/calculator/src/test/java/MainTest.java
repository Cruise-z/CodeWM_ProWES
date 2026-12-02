import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

class MainTest {

    @BeforeEach
    void setUp() {
        // Clear history before each test to maintain a deterministic test state
        Main.clearHistory();
    }

    @Test
    void basicRuntimeWiring() {
        // Ensure that the program starts without errors
        Main.main(new String[]{});
        assertTrue(true); // If we've reached here, it means the program started successfully
    }

    @Test
    void operatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals("14", result.toPlainString());
        List<String> history = Main.getHistory();
        assertTrue(history.contains("2+3*4 = 14"));
        assertFalse(history.stream().anyMatch(s -> s.equals("2+6 = 8")));
    }

    @Test
    void parenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals("22.5", result.toPlainString());
        List<String> history = Main.getHistory();
        assertTrue(history.contains("(2+3)*4.5 = 22.5"));
        assertFalse(history.stream().anyMatch(s -> s.equals("5*3 = 15")));
    }

    @Test
    void errorReporting() {
        Exception exception = assertThrows(
                IllegalArgumentException.class,
                () -> Main.evaluate("5/0")
        );

        String expectedMessage = "/: Division by zero at 3";
        String actualMessage = exception.getMessage();
        assertTrue(expectedMessage.equalsIgnoreCase(actualMessage));

        List<String> history = Main.getHistory();
        assertFalse(history.stream().anyMatch(s -> s.equals("5/0"))); // Ensure failed evaluation is not in history
    }
}