/**
 * Protocol-level test for the Caro game.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started without exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // Verify that Main class can be instantiated
        Main main = new Main();
        assertNotNull(main);
        
        // Verify that Game can be instantiated
        Game game = new Game();
        assertNotNull(game);
    }

    /**
     * Test one small core rule: valid move validation.
     * This test ensures that the Rules class correctly identifies valid moves.
     */
    @Test
    public void testValidMoveRule() {
        // Create a game instance
        Game game = new Game();
        
        // Create rules instance
        Rules rules = new Rules();
        
        // Create an empty board
        int[][] board = new int[19][19];
        
        // Test valid move within board boundaries and empty position
        assertTrue(rules.isValidMove(board, 0, 0), "Move at (0,0) should be valid");
        
        // Test valid move at another position
        assertTrue(rules.isValidMove(board, 18, 18), "Move at (18,18) should be valid");
        
        // Test invalid move - out of bounds
        assertFalse(rules.isValidMove(board, -1, 0), "Move at (-1,0) should be invalid");
        assertFalse(rules.isValidMove(board, 0, -1), "Move at (0,-1) should be invalid");
        assertFalse(rules.isValidMove(board, 19, 0), "Move at (19,0) should be invalid");
        assertFalse(rules.isValidMove(board, 0, 19), "Move at (0,19) should be invalid");
        
        // Test invalid move - occupied position
        board[5][5] = 1;
        assertFalse(rules.isValidMove(board, 5, 5), "Move at (5,5) should be invalid when occupied");
    }
}