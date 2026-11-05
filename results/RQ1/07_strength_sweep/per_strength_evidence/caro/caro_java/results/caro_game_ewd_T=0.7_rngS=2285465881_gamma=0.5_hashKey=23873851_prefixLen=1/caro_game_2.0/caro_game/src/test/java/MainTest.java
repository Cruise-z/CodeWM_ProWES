import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Protocol test for the Caro game implementation.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test that the main method can be invoked without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainMethodRunsSuccessfully() {
        // This test ensures the main method can be called without throwing exceptions
        // It doesn't test game logic, but verifies the runtime setup works
        try {
            Main.main(new String[]{});
        } catch (Exception e) {
            fail("Main method should run successfully without exceptions: " + e.getMessage());
        }
    }

    /**
     * Test the basic functionality of the Rules class.
     * Specifically tests the isValidMove method with a valid move.
     */
    @Test
    public void testRulesIsValidMoveWithValidMove() {
        // Create a new rules instance
        Rules rules = new Rules();
        
        // Define a valid move within the board boundaries
        int[] validMove = {0, 0};
        
        // Verify the move is valid
        assertTrue("Valid move should be accepted", rules.isValidMove(validMove));
    }

    /**
     * Test the basic functionality of the Rules class.
     * Specifically tests the isValidMove method with an invalid move (out of bounds).
     */
    @Test
    public void testRulesIsValidMoveWithInvalidMoveOutOfBounds() {
        // Create a new rules instance
        Rules rules = new Rules();
        
        // Define an invalid move that is out of board boundaries
        int[] invalidMove = {-1, 0};
        
        // Verify the move is invalid
        assertFalse("Out of bounds move should be rejected", rules.isValidMove(invalidMove));
    }

    /**
     * Test the basic functionality of the Player class.
     * Verifies that a player can be created with a valid ID.
     */
    @Test
    public void testPlayerCreation() {
        // Create players with valid IDs
        Player player1 = new Player(1);
        Player player2 = new Player(2);
        
        // Verify player IDs
        assertEquals("Player 1 ID should be 1", 1, player1.getPlayerId());
        assertEquals("Player 2 ID should be 2", 2, player2.getPlayerId());
    }

    /**
     * Test the basic functionality of the Game class.
     * Verifies that a game can be instantiated.
     */
    @Test
    public void testGameCreation() {
        // Create a new game instance
        Game game = new Game();
        
        // Verify the game was created successfully
        assertNotNull("Game should be instantiated successfully", game);
    }
}