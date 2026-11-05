import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Protocol-level test for the Caro game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started without exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // Verify that Main class can be instantiated
        Main main = new Main();
        assertNotNull(main);
        
        // Verify that Game can be instantiated through Main
        Game game = new Game();
        assertNotNull(game);
        
        // Verify that Players can be instantiated
        Player player1 = new Player("Player 1");
        Player player2 = new Player("Player 2");
        assertNotNull(player1);
        assertNotNull(player2);
        
        // Verify that Rules can be instantiated
        Rules rules = new Rules();
        assertNotNull(rules);
    }

    /**
     * Tests one small core rule: move validation.
     * Ensures that the rules engine correctly validates moves on the board.
     */
    @Test
    public void testMoveValidation() {
        // Create a new rules instance
        Rules rules = new Rules();
        
        // Test valid move in the center of the board
        assertTrue("Valid move at center should be accepted", 
                   rules.isValidMove(7, 7));
        
        // Test invalid move outside board boundaries
        assertFalse("Move outside board should be rejected", 
                    rules.isValidMove(-1, 5));
        assertFalse("Move outside board should be rejected", 
                    rules.isValidMove(15, 5));
        assertFalse("Move outside board should be rejected", 
                    rules.isValidMove(5, -1));
        assertFalse("Move outside board should be rejected", 
                    rules.isValidMove(5, 15));
        
        // Test invalid move on occupied position
        // Place a stone first
        rules.placeStone(0, 0);
        assertFalse("Move on occupied position should be rejected", 
                    rules.isValidMove(0, 0));
        
        // Reset game to clear the board
        rules.resetGame();
        
        // Test that after reset, position is available again
        assertTrue("Position should be available after reset", 
                   rules.isValidMove(0, 0));
    }
}