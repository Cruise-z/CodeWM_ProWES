import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

## src/test/java/MainTest.java
class MainTest {

    @BeforeEach
    void setUp() {
        Main.clearHistory(); // Ensure clean history for each test
    }

    @Test
    void basicRuntimeWiring() {
        Main.main(new String[]{});
        List<String> history = Main.getHistory();
        assertEquals(2, history.size()); // Two valid expressions should be evaluated and added to history
    }

    @Test
    void operatorPrecedence() {
        BigDecimal result = Main.evaluate("2 + 3 * 4");
        assertEquals("14", result.toPlainString());
        List<String> history = Main.getHistory();
        assertEquals("2 + 3 * 4 = 14", history.get(history.size() - 1));
    }

    @Test
    void parenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2 + 3) * 4.5");
        assertEquals("22.5", result.toPlainString());
        List<String> history = Main.getHistory();
        assertEquals("(2 + 3) * 4.5 = 22.5", history.get(history.size() - 1));
    }

    @Test
    void errorHandlingDivisionByZero() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1 / 0");
        });

        String expectedMessage = "Cannot divide by zero at 4";
        String actualMessage = exception.getMessage();
        assertEquals(expectedMessage, actualMessage);
        
        List<String> history = Main.getHistory();
        assertEquals(2, history.size()); // No failed evaluations should be added to history
    }

    @Test
    void errorHandlingInvalidExpression() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("1 & 0");
        });

        String expectedMessage = "Unexpected character at 3";
        String actualMessage = exception.getMessage();
        assertEquals(expectedMessage, actualMessage);
        
        List<String> history = Main.getHistory();
        assertEquals(2, history.size()); // No failed evaluations should be added to history
    }

    @Test
    void errorHandlingMismaMatchParentheses() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(1 + 0");
        });

        String expectedMessage = "Mismatched parenthesis at 6";
        String actualMessage = exception.getMessage();
        assertEquals(expectedMessage, actualMessage);
        
        List<String> history = Main.getHistory();
        assertEquals(2, history.size()); // No failed evaluations should be added to history
    }

    @Test
    void errorHandlingEmptyExpression() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("");
        });

        String expectedMessage = "Expression cannot be null or empty.";
        String actualMessage = exception.getMessage();
        assertEquals(expectedMessage, actualMessage);
        
        List<String> history = Main.getHistory();
        assertEquals(2, history.size()); // No failed evaluations should be added to history
    }
}