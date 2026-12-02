
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testBasicRuntimeWiring() {
        // This test checks that Main.main can execute without throwing an exception
        Main.main(new String[]{});
        assertTrue(Main.getHistory().size() > 0, "Expected at least one entry in history.");
    }

    @Test
    void testOperatorPrecedence() throws Exception {
        // This test checks operator precedence with simple expression
        BigDecimal expected1 = new BigDecimal("14");
        BigDecimal result1 = Main.evaluate("2 + 3 * 4");
        assertEquals(expected1, result1, "Expected precedence of operations to be respected.");

        // Verify that history is updated correctly after each evaluate() invocation
        assertHistoryContains("2 + 3 * 4 = 14");
    }

    @Test
    void testParenthesesAndDecimals() throws Exception {
        // This test checks parentheses and handling of decimals
        BigDecimal expected1 = new BigDecimal("22.5");
        BigDecimal result1 = Main.evaluate("(2 + 3) * 4.5");
        assertEquals(expected1, result1, "Expected parentheses and decimals to be handled correctly.");

        // Verify that history is updated correctly after each evaluate() invocation
        assertHistoryContains("(2 + 3) * 4.5 = 22.5");
    }

    @Test
    void testErrorHandlingAndHistory() throws Exception {
        // This test checks for division by zero error
        try {
            Main.evaluate("10 / 0");
            fail("Division by zero should have thrown IllegalArgumentException.");
        } catch (IllegalArgumentException e) {
            assertEquals("Division by zero detected at position []", e.getMessage());
        }

        // This test checks for invalid characters error
        try {
            Main.evaluate("10 + @ 5");
            fail("Invalid character '@' should have thrown IllegalArgumentException.");
        } catch (IllegalArgumentException e) {
            assertTrue(e.getMessage().matches("Invalid character '@' at position \\d+"), 
                        "Expected message for invalid character '@' at correct position.");
        }

        // This test checks for malformed number error
        try {
            Main.evaluate("10 +. + 5");
            fail("Malformed number should have thrown IllegalArgumentException.");
        } catch (IllegalArgumentException e) {
            assertTrue(e.getMessage().matches("Invalid character '\\.' at position \\d+"), 
                        "Expected message for malformed number at correct position.");
        }

        // This test checks for mismatched parentheses error
        try {
            Main.evaluate("(10 + 5)");
            // Should not throw since valid, check for incorrect example next
            Main.evaluate("(10 + 5"));
            fail("Mismatched parentheses '(' should have thrown IllegalArgumentException.");
        } catch (IllegalArgumentException e) {
            assertTrue(e.getMessage().matches("Mismatched parentheses at position \\d+"), 
                        "Expected message for unmatched left parenthesis at correct position.");
        }

        try {
            Main.evaluate("10 + )");
            fail("Mismatched parentheses ')' should have thrown IllegalArgumentException.");
        } catch (IllegalArgumentException e) {
            assertTrue(e.getMessage().matches("Mismatched parentheses at position \\d+"), 
                        "Expected message for unmatched right parenthesis at correct position.");
        }

        // Verify that history only contains successful evaluations
        assertDoesNotContainHistory("10 / 0 =", "(10 + @ 5 =", "10 +. + 5 =", "(10 + =", "10 + )=");
    }

    private void assertHistoryContains(String... entries) {
        for (String expectedEntry : entries) {
            assertTrue(Main.getHistory().contains(expectedEntry), "Expected entry '" + expectedEntry + "' not found in history.");
        }
    }

    private void assertDoesNotContainHistory(String... entries) {
        for (String unexpectedEntry : entries) {
            assertFalse(Main.getHistory().toString().contains(unexpectedEntry), "Unexpected entry '" + unexpectedEntry + "' found in history.");
        }
    }
}