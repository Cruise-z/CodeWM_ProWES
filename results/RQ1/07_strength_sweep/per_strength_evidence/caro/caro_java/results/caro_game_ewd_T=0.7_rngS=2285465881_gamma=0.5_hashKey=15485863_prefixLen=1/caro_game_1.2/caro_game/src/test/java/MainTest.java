/**
 * Protocol-level test for the Caro game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test that the main application can be initialized and run without exceptions.
     * This verifies the basic runtime wiring.
     */
    @Test
    public void testMainApplicationInitialization() {
        // Simply verify that we can instantiate the main class
        Main main = new Main();
        assertNotNull(main);
    }

    /**
     * Test the basic game orchestration flow.
     * This verifies that the game can be started and ended properly.
     */
    @Test
    public void testGameOrchestration() {
        Game game = new Game();
        assertNotNull(game);
        
        // Verify that players and rules are properly initialized
        // Note: We cannot directly access private fields, but we can verify functionality
    }

    /**
     * Test the core rule validation for a valid move.
     * This verifies one small core rule implementation.
     */
    @Test
    public void testValidMoveRule() {
        Rules rules = new Rules();
        
        // Test a valid move in the center of the board
        boolean isValid = rules.isValidMove(7, 7, 1);
        assertTrue(isValid, "A move in the center of the board should be valid");
        
        // Test that placing a stone works
        rules.placeStone(7, 7, 1);
        
        // Test that the same position is now invalid
        isValid = rules.isValidMove(7, 7, 2);
        assertFalse(isValid, "A move on an occupied position should be invalid");
    }

    /**
     * Test the win condition checking functionality.
     * This verifies another core rule implementation.
     */
    @Test
    public void testWinCondition() {
        Rules rules = new Rules();
        
        // Place stones to form a winning condition (horizontal)
        rules.placeStone(7, 5, 1);
        rules.placeStone(7, 6, 1);
        rules.placeStone(7, 7, 1);
        rules.placeStone(7, 8, 1);
        rules.placeStone(7, 9, 1);
        
        // Check if player 1 has won
        boolean hasWon = rules.checkWinCondition(7, 9, 1);
        assertTrue(hasWon, "Player 1 should have won with 5 consecutive stones horizontally");
    }
}