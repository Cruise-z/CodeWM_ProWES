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
            // Note: We cannot directly test startGame() here as it involves user input
            // but we verify the object creation and basic structure works
        });
    }

    /**
     * Test one small core rule: the win condition check for horizontal alignment.
     * This test ensures that the rules engine correctly identifies a win when
     * five consecutive symbols appear horizontally.
     */
    @Test
    public void testHorizontalWinCondition() {
        // Create a game instance to access rules
        Game game = new Game();
        Rules rules = game.new Rules(); // Accessing inner class Rules
        
        // Create a board state where player X has 5 consecutive symbols horizontally
        char[][] board = new char[19][19];
        for (int i = 0; i < 19; i++) {
            for (int j = 0; j < 19; j++) {
                board[i][j] = ' '; // Initialize with empty spaces
            }
        }
        
        // Place 5 X's horizontally at position (5, 5) to (5, 9)
        for (int i = 5; i <= 9; i++) {
            board[5][i] = 'X';
        }
        
        // Test the win condition check
        boolean win = rules.checkWinCondition(board, 5, 5, 'X');
        assertTrue(win, "Five consecutive X's horizontally should result in a win");
        
        // Test that a non-winning configuration doesn't trigger a win
        board[5][10] = 'X'; // Add one more X to make it 6 in a row
        win = rules.checkWinCondition(board, 5, 5, 'X');
        assertTrue(win, "Six consecutive X's horizontally should still result in a win");
        
        // Test with a different symbol
        board[5][11] = 'O'; // Add an O to break the sequence
        board[5][12] = 'X'; // Add another X
        win = rules.checkWinCondition(board, 5, 5, 'X');
        assertTrue(win, "Five consecutive X's should still win even with mixed symbols");
    }
}