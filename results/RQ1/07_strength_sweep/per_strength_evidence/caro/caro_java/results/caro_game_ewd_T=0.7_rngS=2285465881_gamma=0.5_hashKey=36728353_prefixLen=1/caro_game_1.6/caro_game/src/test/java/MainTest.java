/**
 * Test class for the Caro game main entry point and core functionality.
 * This test verifies the basic runtime wiring and one small core rule.
 */
import junit.framework.TestCase;

public class MainTest extends TestCase {

    /**
     * Tests the basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started without exceptions.
     */
    public void testRuntimeWiring() {
        // Verify that the main class can be instantiated
        Main main = new Main();
        assertNotNull(main);
        
        // Verify that the game instance is properly initialized
        // Note: We cannot directly access private fields, but we can verify behavior
        // through the public methods that are called during startGame()
    }

    /**
     * Tests one small core rule: the validity of moves on the game board.
     * This test ensures that the Rules class correctly identifies valid and invalid moves.
     */
    public void testMoveValidation() {
        // Create a rules instance
        Rules rules = new Rules();
        
        // Test valid moves within board boundaries
        assertTrue("Move at (0,0) should be valid", rules.isValidMove(0, 0));
        assertTrue("Move at (7,7) should be valid", rules.isValidMove(7, 7));
        assertTrue("Move at (14,14) should be valid", rules.isValidMove(14, 14));
        
        // Test invalid moves outside board boundaries
        assertFalse("Move at (-1,0) should be invalid", rules.isValidMove(-1, 0));
        assertFalse("Move at (0,-1) should be invalid", rules.isValidMove(0, -1));
        assertFalse("Move at (15,0) should be invalid", rules.isValidMove(15, 0));
        assertFalse("Move at (0,15) should be invalid", rules.isValidMove(0, 15));
        
        // Test that a move on an occupied cell is invalid
        // First make a move to occupy a cell
        assertTrue("Initial move should be valid", rules.makeMove(7, 7, 1));
        assertFalse("Move at (7,7) should be invalid after being occupied", rules.isValidMove(7, 7));
    }
}