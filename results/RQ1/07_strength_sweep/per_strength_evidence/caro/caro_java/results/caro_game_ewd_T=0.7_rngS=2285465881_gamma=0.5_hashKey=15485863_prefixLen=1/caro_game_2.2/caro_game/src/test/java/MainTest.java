/**
 * Protocol-level test for the Caro game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test the basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started without exceptions.
     */
    @Test
    public void testBasicRuntimeWiring() {
        // Verify that we can instantiate the main class
        Main main = new Main();
        assertNotNull(main);
        
        // Verify that the game field is properly initialized
        assertNotNull(main.game);
    }

    /**
     * Test one small core rule: the validity of a move in the center of the board.
     * This test ensures that the Rules class correctly identifies valid moves.
     */
    @Test
    public void testValidMoveInCenter() {
        // Create a new game to access the rules
        Game game = new Game();
        
        // Create an empty board
        int[][] board = new int[19][19];
        
        // Test a move in the center of the board (9,9)
        // This should be valid since the position is empty
        assertTrue(game.rules.isValidMove(board, 9, 9));
        
        // Place a stone at (9,9)
        board[9][9] = 1;
        
        // Now the same position should be invalid since it's occupied
        assertFalse(game.rules.isValidMove(board, 9, 9));
        
        // Test a move outside the board boundaries (should be invalid)
        assertFalse(game.rules.isValidMove(board, -1, 0));
        assertFalse(game.rules.isValidMove(board, 0, -1));
        assertFalse(game.rules.isValidMove(board, 19, 0));
        assertFalse(game.rules.isValidMove(board, 0, 19));
    }
}