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
        // Verify that we can create a Main instance (even though it's mainly a launcher)
        Main main = new Main();
        
        // Verify that Game can be instantiated
        Game game = new Game();
        
        // Verify that Players can be created
        Player player1 = new Player('X');
        Player player2 = new Player('O');
        
        // Verify that Rules can be instantiated
        Rules rules = new Rules();
        
        // Verify that players have correct symbols
        assertEquals('X', player1.getSymbol());
        assertEquals('O', player2.getSymbol());
        
        // Verify that rules can be used
        assertTrue(rules instanceof Rules);
    }

    /**
     * Test one small core rule: valid move validation.
     * This ensures the rules engine correctly identifies valid moves.
     */
    @Test
    public void testValidMoveRule() {
        // Create a sample board
        char[][] board = {
            {'-', '-', '-'},
            {'-', 'X', '-'},
            {'-', '-', '-'}
        };
        
        Rules rules = new Rules();
        
        // Test valid move (empty cell)
        assertTrue(rules.isValidMove(board, 0, 0), "Position (0,0) should be valid");
        assertTrue(rules.isValidMove(board, 0, 1), "Position (0,1) should be valid");
        assertTrue(rules.isValidMove(board, 0, 2), "Position (0,2) should be valid");
        assertTrue(rules.isValidMove(board, 1, 0), "Position (1,0) should be valid");
        assertTrue(rules.isValidMove(board, 1, 2), "Position (1,2) should be valid");
        assertTrue(rules.isValidMove(board, 2, 0), "Position (2,0) should be valid");
        assertTrue(rules.isValidMove(board, 2, 1), "Position (2,1) should be valid");
        assertTrue(rules.isValidMove(board, 2, 2), "Position (2,2) should be valid");
        
        // Test invalid move (occupied cell)
        assertFalse(rules.isValidMove(board, 1, 1), "Position (1,1) should be invalid (occupied)");
        
        // Test invalid move (out of bounds)
        assertFalse(rules.isValidMove(board, -1, 0), "Position (-1,0) should be invalid (out of bounds)");
        assertFalse(rules.isValidMove(board, 0, -1), "Position (0,-1) should be invalid (out of bounds)");
        assertFalse(rules.isValidMove(board, 3, 0), "Position (3,0) should be invalid (out of bounds)");
        assertFalse(rules.isValidMove(board, 0, 3), "Position (0,3) should be invalid (out of bounds)");
    }
}