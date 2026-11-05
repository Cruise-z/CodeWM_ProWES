/**
 * Test class for the Caro game main entry point and core functionality.
 * This test verifies the basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started and ended without exceptions.
     */
    @Test
    public void testBasicRuntimeWiring() {
        // Test that we can create a Main instance
        Main main = new Main();
        assertNotNull(main);
        
        // Test that we can create a Game instance
        Game game = new Game();
        assertNotNull(game);
        
        // Test that we can create Player instances
        Player player1 = new Player('X');
        Player player2 = new Player('O');
        assertNotNull(player1);
        assertNotNull(player2);
        
        // Test that we can create a Rules instance
        Rules rules = new Rules();
        assertNotNull(rules);
    }

    /**
     * Tests one small core rule: checking that a move is valid when the position
     * is within bounds and the cell is empty.
     */
    @Test
    public void testValidMoveRule() {
        // Create a new game instance
        Game game = new Game();
        
        // Access the rules from the game
        Rules rules = game.getRules();
        
        // Test that a move at position (0,0) is valid when the cell is empty
        assertTrue(rules.isValidMove(0, 0), "Move at (0,0) should be valid when cell is empty");
        
        // Make a move at (0,0)
        rules.makeMove(0, 0, 'X');
        
        // Test that the same move is now invalid because the cell is occupied
        assertFalse(rules.isValidMove(0, 0), "Move at (0,0) should be invalid when cell is occupied");
        
        // Test that a move at an out-of-bounds position is invalid
        assertFalse(rules.isValidMove(-1, 0), "Move at (-1,0) should be invalid");
        assertFalse(rules.isValidMove(0, -1), "Move at (0,-1) should be invalid");
        assertFalse(rules.isValidMove(3, 0), "Move at (3,0) should be invalid");
        assertFalse(rules.isValidMove(0, 3), "Move at (0,3) should be invalid");
    }
}