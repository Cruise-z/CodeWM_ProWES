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
        // Verify that we can create instances of all required classes
        Main main = new Main();
        assertNotNull(main);
        
        // Verify that Game can be instantiated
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
        
        // Verify that the game can be started and ended without exceptions
        try {
            game.startGame();
            game.endGame();
        } catch (Exception e) {
            fail("Game start or end should not throw exception: " + e.getMessage());
        }
    }

    /**
     * Tests one small core rule: move validation.
     * Verifies that the Rules class correctly validates moves on an empty board.
     */
    @Test
    public void testMoveValidation() {
        // Create a game instance to access rules
        Game game = new Game();
        
        // Create a sample board (15x15)
        char[][] board = new char[15][15];
        for (int i = 0; i < 15; i++) {
            for (int j = 0; j < 15; j++) {
                board[i][j] = '\0'; // Empty board
            }
        }
        
        // Get the rules instance
        Rules rules = game.rules;
        
        // Test valid move in the center of the board
        assertTrue("Valid move in center should be accepted", 
                  rules.isValidMove(7, 7, board));
        
        // Test invalid move outside board boundaries
        assertFalse("Move outside board should be rejected", 
                   rules.isValidMove(-1, 7, board));
        assertFalse("Move outside board should be rejected", 
                   rules.isValidMove(15, 7, board));
        assertFalse("Move outside board should be rejected", 
                   rules.isValidMove(7, -1, board));
        assertFalse("Move outside board should be rejected", 
                   rules.isValidMove(7, 15, board));
        
        // Test invalid move on occupied position
        board[7][7] = 'X'; // Occupy position
        assertFalse("Move on occupied position should be rejected", 
                   rules.isValidMove(7, 7, board));
    }
}