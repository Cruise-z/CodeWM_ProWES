/**
 * Protocol-level test for the Caro game.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started without exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // Verify that we can instantiate the main class
        Main main = new Main();
        assertNotNull(main);
        
        // Verify that the game can be initialized
        assertNotNull(main.game);
    }

    /**
     * Tests one small core rule: the validity of moves on the board.
     * This test ensures that moves within the board boundaries and on empty positions are valid.
     */
    @Test
    public void testMoveValidity() {
        // Create a game instance
        Game game = new Game();
        
        // Create a mock board (19x19)
        int[][] board = new int[19][19];
        
        // Test valid move within boundaries and on empty position
        assertTrue(game.new Rules().isValidMove(board, 0, 0));
        
        // Test valid move at another position
        assertTrue(game.new Rules().isValidMove(board, 9, 9));
        
        // Test invalid move - out of bounds
        assertFalse(game.new Rules().isValidMove(board, -1, 0));
        assertFalse(game.new Rules().isValidMove(board, 0, -1));
        assertFalse(game.new Rules().isValidMove(board, 19, 0));
        assertFalse(game.new Rules().isValidMove(board, 0, 19));
        
        // Test invalid move - occupied position
        board[5][5] = 1;
        assertFalse(game.new Rules().isValidMove(board, 5, 5));
    }
}