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
        // Verify that we can create a Main instance (this tests basic class loading)
        Main main = new Main();
        
        // Since main() is static, we can't easily test its execution without 
        // modifying the Main class to be more testable. However, we can verify
        // that the Game class can be instantiated and that the basic structure works.
        Game game = new Game();
        assertNotNull(game);
    }

    /**
     * Test one small core rule: the validity of a move in the Rules class.
     * This ensures that the basic rule validation works correctly.
     */
    @Test
    public void testMoveValidation() {
        Rules rules = new Rules();
        
        // Create a simple 3x3 board
        char[][] board = {
            {'-', '-', '-'},
            {'-', '-', '-'},
            {'-', '-', '-'}
        };
        
        // Test valid move
        assertTrue(rules.isValidMove(board, 0, 0), "Move at (0,0) should be valid");
        
        // Test invalid move - out of bounds
        assertFalse(rules.isValidMove(board, 3, 0), "Move at (3,0) should be invalid (out of bounds)");
        assertFalse(rules.isValidMove(board, 0, 3), "Move at (0,3) should be invalid (out of bounds)");
        assertFalse(rules.isValidMove(board, -1, 0), "Move at (-1,0) should be invalid (out of bounds)");
        assertFalse(rules.isValidMove(board, 0, -1), "Move at (0,-1) should be invalid (out of bounds)");
        
        // Test invalid move - occupied position
        board[0][0] = 'X';
        assertFalse(rules.isValidMove(board, 0, 0), "Move at (0,0) should be invalid (occupied)");
    }
}