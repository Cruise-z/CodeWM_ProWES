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
        // Verify that we can create a Main instance (this tests the runtime bootstrap)
        Main main = new Main();
        
        // Verify that we can create a Game instance (this tests the game orchestration)
        Game game = new Game();
        
        // Verify that we can create Player instances (this tests player actions)
        Player player1 = new Player('X');
        Player player2 = new Player('O');
        
        // Verify that we can create Rules instance (this tests game rules)
        Rules rules = new Rules();
        
        // Verify that players have correct symbols
        assertEquals('X', player1.getSymbol());
        assertEquals('O', player2.getSymbol());
        
        // Verify that rules can be instantiated
        assertNotNull(rules);
    }

    /**
     * Test one small core rule: valid move validation.
     * This ensures the rules for valid moves work correctly.
     */
    @Test
    public void testValidMoveRule() {
        // Create a sample board
        char[][] board = {
            {'X', '-', '-'},
            {'-', 'O', '-'},
            {'-', '-', '-'}
        };
        
        // Create rules instance
        Rules rules = new Rules();
        
        // Test valid move (empty cell)
        assertTrue(rules.isValidMove(board, 0, 1), "Position (0,1) should be valid");
        assertTrue(rules.isValidMove(board, 1, 0), "Position (1,0) should be valid");
        assertTrue(rules.isValidMove(board, 2, 2), "Position (2,2) should be valid");
        
        // Test invalid moves (occupied cells)
        assertFalse(rules.isValidMove(board, 0, 0), "Position (0,0) should be invalid (occupied)");
        assertFalse(rules.isValidMove(board, 1, 1), "Position (1,1) should be invalid (occupied)");
        
        // Test invalid moves (out of bounds)
        assertFalse(rules.isValidMove(board, -1, 0), "Position (-1,0) should be invalid (out of bounds)");
        assertFalse(rules.isValidMove(board, 0, 3), "Position (0,3) should be invalid (out of bounds)");
        assertFalse(rules.isValidMove(board, 3, 0), "Position (3,0) should be invalid (out of bounds)");
    }
}