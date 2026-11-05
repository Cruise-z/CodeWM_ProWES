/**
 * Protocol-level test for the Caro game implementation.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test that the main class can be instantiated and the game can be started.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Create an instance of Main
        Main main = new Main();
        
        // Verify that the game field is properly initialized
        assertNotNull(main.game);
        
        // Verify that the game object is of the correct type
        assertTrue(main.game instanceof Game);
    }

    /**
     * Test the core rule validation for a valid move.
     * This verifies one small core rule.
     */
    @Test
    public void testValidMoveValidation() {
        // Create a game instance
        Game game = new Game();
        
        // Create a Rules instance
        Rules rules = new Rules();
        
        // Create a sample board (19x19)
        int[][] board = new int[19][19];
        
        // Test a valid move at position (9,9)
        boolean isValid = rules.isValidMove(board, 9, 9);
        
        // Assert that the move is valid
        assertTrue(isValid, "A move at an empty position should be valid");
    }

    /**
     * Test the core rule validation for an invalid move.
     * This verifies one small core rule.
     */
    @Test
    public void testInvalidMoveValidation() {
        // Create a Rules instance
        Rules rules = new Rules();
        
        // Create a sample board (19x19)
        int[][] board = new int[19][19];
        
        // Place a stone at position (9,9)
        board[9][9] = 1;
        
        // Test an invalid move at the same position (9,9)
        boolean isValid = rules.isValidMove(board, 9, 9);
        
        // Assert that the move is invalid
        assertFalse(isValid, "A move at an occupied position should be invalid");
    }

    /**
     * Test the core rule validation for a move outside board boundaries.
     * This verifies one small core rule.
     */
    @Test
    public void testMoveOutsideBoardValidation() {
        // Create a Rules instance
        Rules rules = new Rules();
        
        // Create a sample board (19x19)
        int[][] board = new int[19][19];
        
        // Test an invalid move outside the board (negative row)
        boolean isValid = rules.isValidMove(board, -1, 9);
        
        // Assert that the move is invalid
        assertFalse(isValid, "A move with negative row coordinate should be invalid");
        
        // Test an invalid move outside the board (beyond max row)
        isValid = rules.isValidMove(board, 19, 9);
        
        // Assert that the move is invalid
        assertFalse(isValid, "A move beyond maximum row coordinate should be invalid");
        
        // Test an invalid move outside the board (negative column)
        isValid = rules.isValidMove(board, 9, -1);
        
        // Assert that the move is invalid
        assertFalse(isValid, "A move with negative column coordinate should be invalid");
        
        // Test an invalid move outside the board (beyond max column)
        isValid = rules.isValidMove(board, 9, 19);
        
        // Assert that the move is invalid
        assertFalse(isValid, "A move beyond maximum column coordinate should be invalid");
    }
}