
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private static final String[] TEST_EXPRESSIONS = {
        "2+3*4",
        "(2+3)*4.5",
        "-5+3"
    };

    private static final BigDecimal[] EXPECTED_RESULTS = {
        new BigDecimal("14"),
        new BigDecimal("22.5"),
        new BigDecimal("-2")
    };

    @BeforeEach
    void setUp() {
        Main.clearHistory(); // Ensure clean state between tests
    }

    @Test
    void testBasicRuntimeWiring() {
        // This test ensures that Main.main runs without throwing exceptions.
        Main.main(new String[0]);
    }

    @Test
    void testOperatorPrecedence() throws Exception {
        // Verify that 2 + 3 * 4 evaluates to 14.
        BigDecimal result = Main.evaluate(TEST_EXPRESSIONS[0]);
        assertEquals(EXPECTED_RESULTS[0], result, "Operator precedence failed for expression: " + TEST_EXPRESSIONS[0]);

        // Verify that history is updated correctly.
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("2+3*4 = 14", history.get(0));
    }

    @Test
    void testParenthesesAndDecimals() throws Exception {
        // Verify that (2 + 3) * 4.5 evaluates to 22.5.
        BigDecimal result = Main.evaluate(TEST_EXPRESSIONS[1]);
        assertEquals(EXPECTED_RESULTS[1], result, "Parentheses and decimals failed for expression: " + TEST_EXPRESSIONS[1]);

        // Verify that history is updated correctly.
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("(2+3)*4.5 = 22.5", history.get(0));
    }

    @Test
    void testErrorHandlingAndHistory() throws Exception {
        // Verify that an invalid expression throws an IllegalArgumentException.
        assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("5/0"); // Division by zero should throw
        });

        // Verify that valid history is only recorded for successful evaluations.
        BigDecimal result = Main.evaluate(TEST_EXPRESSIONS[2]);
        assertEquals(EXPECTED_RESULTS[2], result, "Evaluation failed for expression: " + TEST_EXPRESSIONS[2]);

        // Verify that history is updated correctly after error.
        List<String> history = Main.getHistory();
        assertEquals(1, history.size());
        assertEquals("-5+3 = -2", history.get(0));
    }
}