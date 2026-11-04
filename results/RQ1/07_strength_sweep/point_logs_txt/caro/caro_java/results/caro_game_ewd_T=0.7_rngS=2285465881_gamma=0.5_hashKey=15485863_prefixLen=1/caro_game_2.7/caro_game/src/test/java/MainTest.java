/**
 * Protocol-level test for the Caro game implementation.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test that the main class can be instantiated and run without exceptions.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainRuntimeWiring() {
        // Simply verify that we can instantiate and call main without exceptions
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Test the core rule validation for a valid move.
     * This verifies one small core rule functionality.
     */
    @Test
    public void testValidMoveRule() {
        // Create instances of the classes under test
        Rules rules = new Rules();
        int[][] board = new int[19][19];
        
        // Test a valid move at position (0, 0)
        assertTrue(rules.isValidMove(board, 0, 0), 
            "A move at an empty position should be valid");
        
        // Test an invalid move at position (20, 20) - out of bounds
        assertFalse(rules.isValidMove(board, 20, 20), 
            "A move outside the board should be invalid");
        
        // Test an invalid move at position (0, 0) when already occupied
        board[0][0] = 1;
        assertFalse(rules.isValidMove(board, 0, 0), 
            "A move at an occupied position should be invalid");
    }

    /**
     * Test the core rule validation for win condition checking.
     * This verifies another small core rule functionality.
     */
    @Test
    public void testWinConditionRule() {
        Rules rules = new Rules();
        
        // Create a board and place 5 stones in a row horizontally for player 1
        int[][] board = new int[19][19];
        for (int i = 0; i < 5; i++) {
            board[0][i] = 1;
        }
        
        // Check win condition at position (0, 4) - last stone placed
        assertTrue(rules.checkWinCondition(board, 0, 4, 1),
            "Player 1 should win with 5 horizontal stones");
        
        // Create a board and place 5 stones in a row vertically for player 2
        int[][] board2 = new int[19][19];
        for (int i = 0; i < 5; i++) {
            board2[i][0] = 2;
        }
        
        // Check win condition at position (4, 0) - last stone placed
        assertTrue(rules.checkWinCondition(board2, 4, 0, 2),
            "Player 2 should win with 5 vertical stones");
    }
}