import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Test class for the Caro game protocol.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests the basic runtime wiring of the game components.
     * Ensures that the Main class can instantiate and run the Game class properly.
     */
    @Test
    public void testRuntimeWiring() {
        // Verify that we can create instances of the main classes
        Game game = new Game();
        assertNotNull("Game instance should not be null", game);
        
        // Verify that the game has initialized players and rules
        assertNotNull("Player1 should not be null", game.getPlayer1());
        assertNotNull("Player2 should not be null", game.getPlayer2());
        assertNotNull("Rules should not be null", game.getRules());
    }

    /**
     * Tests one small core rule: move validation.
     * Ensures that the game rules correctly validate moves.
     */
    @Test
    public void testMoveValidation() {
        // Create a game instance to access rules
        Game game = new Game();
        Rules rules = game.getRules();
        
        // Test valid move in the center of the board
        assertTrue("Valid move should be accepted", 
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
        
        // Test invalid move on occupied cell
        rules.makeMove(7, 7); // Make a move to occupy the cell
        assertFalse("Move on occupied cell should be rejected", 
                   rules.isValidMove(7, 7));
    }
}