import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MainTest {

    @BeforeEach
    void setUp() {
        // Clear history before each test
        Main.clearHistory();
    }

    @Test
    void testOperatorPrecedence() {
        BigDecimal result = Main.evaluate("2+3*4");
        assertEquals(new BigDecimal("14"), result);
        List<String> history = Main.getHistory();
        assertTrue(history.contains("2+3*4 = 14"));
    }

    @Test
    void testParenthesesAndDecimals() {
        BigDecimal result = Main.evaluate("(2+3)*4.5");
        assertEquals(new BigDecimal("22.5"), result);
        List<String> history = Main.getHistory();
        assertTrue(history.contains("(2+3)*4.5 = 22.5"));
    }

    @Test
    void testErrorHandlingDivisionByZero() {
        assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("10/0");
        });
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty()); // History should only contain successful evaluations
    }

    @Test
    void testUnsuccessfulEvaluationNotRecordedInHistory() {
        try {
            Main.evaluate("10/0");
        } catch (IllegalArgumentException e) {
            // Expected exception
        }
        try {
            Main.evaluate("2+3*4");
        } catch (IllegalArgumentException e) {
            // Unexpected exception
        }
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertTrue(history.contains("2+3*4 = 14"));
    }

    @Test
    void testClearHistory() {
        Main.evaluate("2+3*4");
        Main.evaluate("(2+3)*4.5");
        Main.clearHistory();
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty());
    }

    @Test
    void testUnaryMinus() {
        BigDecimal result = Main.evaluate("-2+3");
        assertEquals(new BigDecimal("1"), result);
        List<String> history = Main.getHistory();
        assertTrue(history.contains("-2+3 = 1"));
    }

    @Test
    void testMalformedExpression() {
        assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("2+3*");
        });
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty()); // History should only contain successful evaluations
    }

    @Test
    void testMismatchedParentheses() {
        assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("(2+3*4)");
        });
        List<String> history = Main.getHistory();
        assertTrue(history.isEmpty()); // History should only contain successful evaluations
    }

    @Test
    void testMultipleSuccessfulEvaluations() {
        Main.evaluate("2+3*4");
        Main.evaluate("(2+3)*4.5");
        List<String> history = Main.getHistory();
        assertEquals(2, history.size());
        assertTrue(history.contains("2+3*4 = 14"));
        assertTrue(history.contains("(2+3)*4.5 = 22.5"));
    }
}