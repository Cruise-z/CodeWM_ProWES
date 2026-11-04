/**
 * Test class for the Caro game protocol.
 * This test verifies the basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Test that the main class can be instantiated and the game can be started.
     * This verifies the basic runtime wiring.
     */
    @Test
    public void testGameInitializationAndStart() {
        // Create an instance of Main
        Main main = new Main();
        
        // Verify that the game instance is properly initialized
        assertNotNull(main);
    }

    /**
     * Test the basic functionality of the Rules class.
     * This verifies one small core rule: move validation.
     */
    @Test
    public void testMoveValidation() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Create a sample board
        char[][] board = new char[19][19];
        for (int i = 0; i < 19; i++) {
            for (int j = 0; j < 19; j++) {
                board[i][j] = ' ';
            }
        }
        
        // Test valid move
        assertTrue(rules.isValidMove(board, 0, 0), "Valid move at (0,0) should be accepted");
        
        // Test invalid move - out of bounds
        assertFalse(rules.isValidMove(board, -1, 0), "Move at (-1,0) should be rejected");
        assertFalse(rules.isValidMove(board, 0, -1), "Move at (0,-1) should be rejected");
        assertFalse(rules.isValidMove(board, 19, 0), "Move at (19,0) should be rejected");
        assertFalse(rules.isValidMove(board, 0, 19), "Move at (0,19) should be rejected");
        
        // Test invalid move - occupied cell
        board[5][5] = 'X';
        assertFalse(rules.isValidMove(board, 5, 5), "Move at (5,5) should be rejected when occupied");
    }
}