/**
 * Test class for the Caro game main entry point and core functionality.
 * This test verifies the basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started and ended without exceptions.
     */
    @Test
    public void testBasicRuntimeWiring() {
        // Create an instance of Main
        Main main = new Main();
        
        // Verify that the game field is properly initialized
        assertNotNull(main.game);
        
        // Verify that the game can be started and ended without throwing exceptions
        assertDoesNotThrow(() -> {
            main.game.startGame();
            main.game.endGame();
        });
    }

    /**
     * Tests one small core rule: the ability to make a valid move on the board.
     * This test ensures that the Rules class correctly validates moves.
     */
    @Test
    public void testOneSmallCoreRule() {
        // Create a Rules instance
        Rules rules = new Rules();
        
        // Test that a move at position (0, 0) is valid (should be empty initially)
        assertTrue(rules.isValidMove(0, 0), "Move at (0, 0) should be valid");
        
        // Make a move at position (0, 0)
        assertTrue(rules.placePiece(0, 0), "Should be able to place a piece at (0, 0)");
        
        // Test that the same move is no longer valid (cell should be occupied)
        assertFalse(rules.isValidMove(0, 0), "Move at (0, 0) should no longer be valid after placing a piece");
        
        // Test that a move outside the board is invalid
        assertFalse(rules.isValidMove(-1, 0), "Move at (-1, 0) should be invalid");
        assertFalse(rules.isValidMove(0, -1), "Move at (0, -1) should be invalid");
        assertFalse(rules.isValidMove(15, 0), "Move at (15, 0) should be invalid");
        assertFalse(rules.isValidMove(0, 15), "Move at (0, 15) should be invalid");
    }
}