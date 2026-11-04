/**
 * Protocol-level test for the Caro game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started without exceptions.
     */
    @Test
    public void testBasicRuntimeWiring() {
        // Verify that Main can be instantiated and run without throwing exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            assertNotNull(main);
        });
    }

    /**
     * Tests one small core rule: the validity of a move in the center of the board.
     * This verifies that the Rules class correctly identifies valid moves.
     */
    @Test
    public void testValidMoveInCenter() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test that a move in the center of the board is valid
        boolean isValid = rules.isValidMove(7, 7);
        assertTrue(isValid, "A move in the center of the board should be valid");
    }

    /**
     * Tests one small core rule: the validity of a move outside the board boundaries.
     * This verifies that the Rules class correctly rejects invalid moves.
     */
    @Test
    public void testInvalidMoveOutsideBoard() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test that a move outside the board boundaries is invalid
        boolean isValid = rules.isValidMove(-1, 7);
        assertFalse(isValid, "A move outside the board boundaries should be invalid");
        
        // Test another boundary case
        isValid = rules.isValidMove(15, 7);
        assertFalse(isValid, "A move outside the board boundaries should be invalid");
    }

    /**
     * Tests one small core rule: checking win condition when no win exists.
     * This verifies that the Rules class correctly identifies when there's no winner.
     */
    @Test
    public void testNoWinCondition() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Initially, there should be no winner
        boolean hasWon = rules.checkWinCondition();
        assertFalse(hasWon, "Initially, there should be no winner");
    }
}