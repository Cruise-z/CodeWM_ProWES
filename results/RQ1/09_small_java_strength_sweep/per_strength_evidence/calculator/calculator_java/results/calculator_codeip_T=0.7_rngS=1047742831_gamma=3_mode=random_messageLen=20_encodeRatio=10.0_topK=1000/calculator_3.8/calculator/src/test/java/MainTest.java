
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

    private static final String[] EXPECTED_HISTORY_ENTRIES = {
        "2+3*4 = 14",
        "(2+3)*4.5 = 22.5",
        "-5+3 = -2"
    };

    private static final String DIVISION_BY_ZERO_MSG = "Division by zero";
    private static final String INVALID_CHAR_MSG = "Invalid character";
    private static final String MISMATCHED_PARENTHESIS_MSG = "Mismatched parentheses";

    private static final String[][] NEGATIVE_TEST_CASES = {
        {"1+2+", INVALID_CHAR_MSG}, // Trailing operator
        {"1+2(", MISMATCHED_PARENTHESIS_MSG}, // Missing right parenthesis
        {"1+2*3)", MISMATCHED_PARENTHESIS_MSG}, // Missing left parenthesis
        {"1+2*a", INVALID_CHAR_MSG}, // Non-digit character in number
        {"1+2 3", INVALID_CHAR_MSG}, // Space between numbers
        {"1+2*0/0", DIVISION_BY_ZERO_MSG} // Division by zero
    };

    @BeforeEach
    void setUp() {
        Main.clearHistory(); // Ensure clean state before each test
    }

    @Test
    void testEvaluateWithOperatorPrecedence() throws Exception {
        BigDecimal result = Main.evaluate(TEST_EXPRESSIONS[0]);
        assertEquals(EXPECTED_RESULTS[0], result, "Expected correct result for expression " + TEST_EXPRESSIONS[0]);

        result = Main.evaluate(TEST_EXPRESSIONS[1]);
        assertEquals(EXPECTED_RESULTS[1], result, "Expected correct result for expression " + TEST_EXPRESSIONS[1]);

        result = Main.evaluate(TEST_EXPRESSIONS[2]);
        assertEquals(EXPECTED_RESULTS[2], result, "Expected correct result for expression " + TEST_EXPRESSIONS[2]);
    }

    @Test
    void testGetHistoryAfterSuccessfulEvaluations() throws Exception {
        for (String expr : TEST_EXPRESSIONS) {
            Main.evaluate(expr);
        }

        List<String> history = Main.getHistory();
        assertEquals(EXPECTED_HISTORY_ENTRIES.length, history.size(), "Expected number of history entries to match");

        for (int i = 0; i < EXPECTED_HISTORY_ENTRIES.length; i++) {
            assertEquals(EXPECTED_HISTORY_ENTRIES[i], history.get(i), "Expected history entry " + EXPECTED_HISTORY_ENTRIES[i] + " to be correct");
        }
    }

    @Test
    void testClearHistoryResetsEntries() throws Exception {
        for (String expr : TEST_EXPRESSIONS) {
            Main.evaluate(expr);
        }

        Main.clearHistory();
        assertTrue(Main.getHistory().isEmpty(), "Expected history to be empty after clearing");
    }

    @Test
    void testEvaluateThrowsOnInvalidExpression() throws Exception {
        for (String[] testCase : NEGATIVE_TEST_CASES) {
            String expr = testCase[0];
            String expectedMsg = testCase[1];

            Exception exception = assertThrows(IllegalArgumentException.class, () -> {
                Main.evaluate(expr);
            }, "Expected exception for expression " + expr);

            assertTrue(exception.getMessage().contains(expectedMsg), "Expected exception message '" + expectedMsg + "', but got: '" + exception.getMessage() + "'");
        }
    }
}