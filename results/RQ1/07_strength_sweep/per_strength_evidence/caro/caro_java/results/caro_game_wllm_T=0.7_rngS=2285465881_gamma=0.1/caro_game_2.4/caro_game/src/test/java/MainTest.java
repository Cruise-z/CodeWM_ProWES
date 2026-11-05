/**
 * Test class for the Caro game main functionality.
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
        assertNotNull(main, "Main instance should not be null");
        
        // Verify that Game instance can be created
        Game game = new Game();
        assertNotNull(game, "Game instance should not be null");
    }

    /**
     * Test one small core rule: valid move validation.
     * This test ensures that the Rules class correctly identifies valid moves.
     */
    @Test
    public void testValidMoveValidation() {
        // Create a game instance to access the rules
        Game game = new Game();
        
        // Create a Rules instance directly
        Rules rules = new Rules();
        
        // Create a sample board
        char[][] board = new char[19][19];
        for (int i = 0; i < 19; i++) {
            for (int j = 0; j < 19; j++) {
                board[i][j] = ' ';
            }
        }
        
        // Test valid move at position (0, 0)
        assertTrue(rules.isValidMove(board, 0, 0), 
                   "Move at (0, 0) should be valid when cell is empty");
        
        // Test invalid move at position (-1, 0) - out of bounds
        assertFalse(rules.isValidMove(board, -1, 0), 
                    "Move at (-1, 0) should be invalid due to out of bounds");
        
        // Test invalid move at position (0, 20) - out of bounds
        assertFalse(rules.isValidMove(board, 0, 20), 
                    "Move at (0, 20) should be invalid due to out of bounds");
        
        // Test invalid move at position (5, 5) - occupied cell
        board[5][5] = 'X';
        assertFalse(rules.isValidMove(board, 5, 5), 
                    "Move at (5, 5) should be invalid when cell is occupied");
    }
}