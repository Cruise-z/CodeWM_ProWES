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
            // We cannot directly test startGame() without user input, but we can verify
            // the object creation and basic structure works
        });
    }

    /**
     * Test one small core rule: validate that the win condition checking works correctly
     * for a simple horizontal win scenario.
     */
    @Test
    public void testWinConditionHorizontal() {
        // Create a game instance to access rules
        Game game = new Game();
        Rules rules = new Rules();
        
        // Create a board state that represents a horizontal win for player X
        char[][] board = new char[19][19];
        for (int i = 0; i < 19; i++) {
            for (int j = 0; j < 19; j++) {
                board[i][j] = ' ';
            }
        }
        
        // Place 5 consecutive X's horizontally at row 5, columns 2-6
        for (int i = 2; i <= 6; i++) {
            board[5][i] = 'X';
        }
        
        // Check if win condition is detected
        boolean win = rules.checkWinCondition(board, 5, 2, 'X');
        assertTrue(win, "Five consecutive X's in a horizontal line should be a win");
    }

    /**
     * Test that invalid moves are properly rejected.
     */
    @Test
    public void testInvalidMoveValidation() {
        Rules rules = new Rules();
        char[][] board = new char[19][19];
        
        // Initialize board with some moves
        board[0][0] = 'X';
        board[1][1] = 'O';
        
        // Test invalid move - out of bounds
        assertFalse(rules.isValidMove(board, -1, 0), "Move outside board boundaries should be invalid");
        assertFalse(rules.isValidMove(board, 0, -1), "Move outside board boundaries should be invalid");
        assertFalse(rules.isValidMove(board, 19, 0), "Move outside board boundaries should be invalid");
        assertFalse(rules.isValidMove(board, 0, 19), "Move outside board boundaries should be invalid");
        
        // Test invalid move - occupied cell
        assertFalse(rules.isValidMove(board, 0, 0), "Move on occupied cell should be invalid");
    }
}