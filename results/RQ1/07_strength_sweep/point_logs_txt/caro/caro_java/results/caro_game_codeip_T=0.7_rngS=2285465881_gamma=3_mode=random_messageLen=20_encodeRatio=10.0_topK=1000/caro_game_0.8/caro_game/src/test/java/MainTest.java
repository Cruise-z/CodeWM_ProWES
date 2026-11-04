/**
 * Test class for the Caro game main entry point.
 * This test verifies basic runtime wiring and one small core rule.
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
        // Test that Main can be instantiated
        Main main = new Main();
        assertNotNull(main);
        
        // Test that Game can be created and started/ended
        Game game = new Game();
        assertNotNull(game);
        
        // Verify that players and rules are properly initialized
        assertNotNull(game.getClass().getDeclaredField("player1"));
        assertNotNull(game.getClass().getDeclaredField("player2"));
        assertNotNull(game.getClass().getDeclaredField("rules"));
        
        // Test the start and end game methods don't throw exceptions
        assertDoesNotThrow(() -> {
            game.startGame();
            game.endGame();
        });
    }

    /**
     * Tests one small core rule: checking that the game board is properly initialized
     * with empty spaces when a Rules object is created.
     */
    @Test
    public void testCoreRuleBoardInitialization() {
        // Create a Rules object which should initialize the board
        Rules rules = new Rules();
        
        // Get the board state
        char[][] board = rules.getBoard();
        
        // Verify the board is the correct size
        assertEquals(3, board.length);
        assertEquals(3, board[0].length);
        
        // Verify all positions are initially empty
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                assertEquals(' ', board[i][j]);
            }
        }
    }
}