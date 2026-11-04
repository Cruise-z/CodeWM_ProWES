/**
 * Test class for the Caro game protocol.
 * This test verifies the basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started without exceptions.
     */
    @Test
    public void testBasicRuntimeWiring() {
        // Verify that Main class can be instantiated and run without throwing exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // We cannot directly test startGame() without user input, 
            // but we can verify the object creation works
        });
    }

    /**
     * Test one small core rule: the validity of moves on the board.
     * This ensures the Rules class correctly identifies valid and invalid moves.
     */
    @Test
    public void testMoveValidationRule() {
        // Create a game instance to access the rules
        Game game = new Game();
        Rules rules = game.new Rules(); // Accessing inner class Rules
        
        // Create a sample board
        char[][] board = new char[19][19];
        for (int i = 0; i < 19; i++) {
            for (int j = 0; j < 19; j++) {
                board[i][j] = ' ';
            }
        }
        
        // Test valid move - empty cell
        assertTrue(rules.isValidMove(board, 0, 0), "Move to empty cell should be valid");
        
        // Test invalid move - out of bounds
        assertFalse(rules.isValidMove(board, -1, 0), "Move with negative row should be invalid");
        assertFalse(rules.isValidMove(board, 0, -1), "Move with negative column should be invalid");
        assertFalse(rules.isValidMove(board, 19, 0), "Move beyond row limit should be invalid");
        assertFalse(rules.isValidMove(board, 0, 19), "Move beyond column limit should be invalid");
        
        // Test invalid move - occupied cell
        board[5][5] = 'X';
        assertFalse(rules.isValidMove(board, 5, 5), "Move to occupied cell should be invalid");
        
        // Test valid move - another empty cell
        assertTrue(rules.isValidMove(board, 5, 6), "Move to another empty cell should be valid");
    }
}