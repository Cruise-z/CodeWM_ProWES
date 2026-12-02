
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
        // This test ensures that Main.main can execute without throwing an exception
        Main.main(new String[0]);
        
        // Verify that history is still clean after main execution
        assertTrue(Main.getHistory().isEmpty(), "History should remain empty after main()");
    }

    @Test
    void testOperatorPrecedence() throws Exception {
        BigDecimal result = Main.evaluate(TEST_EXPRESSIONS[0]);
        assertEquals(EXPECTED_RESULTS[0], result, "Incorrect result for expression " + TEST_EXPRESSIONS[0]);
        
        // Verify that history is updated correctly
        assertHistoryContains(TEST_EXPRESSIONS[0], EXPECTED_RESULTS[0]);
    }

    @Test
    void testParenthesesAndDecimals() throws Exception {
        BigDecimal result = Main.evaluate(TEST_EXPRESSIONS[1]);
        assertEquals(EXPECTED_RESULTS[1], result, "Incorrect result for expression " + TEST_EXPRESSIONS[1]);
        
        // Verify that history is updated correctly
        assertHistoryContains(TEST_EXPRESSIONS[1], EXPECTED_RESULTS[1]);
    }

    @Test
    void testErrorHandlingAndHistory() throws Exception {
        // Verify that an invalid expression throws an IllegalArgumentException
        assertThrows(IllegalArgumentException.class, () -> {
            Main.evaluate("3 / 0");  // Division by zero case
        });
        
        // Verify that history does not record failed evaluations
        assertEquals(Main.getHistory().size(), 0, "Failed evaluations should not be recorded in history.");
    }

    private void assertHistoryContains(String expression, BigDecimal expectedResult) {
        // Construct the expected formatted history entry
        String expectedEntry = expression + " = " + expectedResult.toPlainString();
        
        // Get the actual history and verify its contents
        List<String> history = Main.getHistory();
        assertTrue(history.contains(expectedEntry), "Expected entry " + expectedEntry + " is missing from history.");
    }
}