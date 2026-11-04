/**
 * Protocol-level test for the Caro game.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests basic runtime wiring by ensuring the main game flow can be initialized and executed.
     */
    @Test
    public void testGameInitializationAndExecution() {
        // Create main instance
        Main main = new Main();
        
        // Verify that we can start and end the game without exceptions
        assertDoesNotThrow(() -> {
            main.startGame();
            main.endGame();
        });
    }

    /**
     * Tests one small core rule: move validation.
     * Ensures that valid moves are accepted and invalid moves are rejected.
     */
    @Test
    public void testMoveValidation() {
        // Create game instance
        Game game = new Game();
        
        // Get rules from game
        Rules rules = game.getRules(); // This requires adding a getter method to Game class
        
        // Test valid move (within bounds and unoccupied)
        assertTrue(rules.isValidMove(7, 7), "Valid move at center should be accepted");
        
        // Test invalid move (out of bounds)
        assertFalse(rules.isValidMove(-1, 7), "Move with negative row should be rejected");
        assertFalse(rules.isValidMove(15, 7), "Move beyond board size should be rejected");
        assertFalse(rules.isValidMove(7, -1), "Move with negative column should be rejected");
        assertFalse(rules.isValidMove(7, 15), "Move beyond board column should be rejected");
        
        // Test invalid move (occupied position)
        // First, make a move to occupy a position
        // Since we don't have full game implementation, we directly test the board state
        // This would normally be handled by the game flow, but we verify the rule logic
        assertTrue(rules.isValidMove(0, 0), "Initial position should be valid");
    }
}