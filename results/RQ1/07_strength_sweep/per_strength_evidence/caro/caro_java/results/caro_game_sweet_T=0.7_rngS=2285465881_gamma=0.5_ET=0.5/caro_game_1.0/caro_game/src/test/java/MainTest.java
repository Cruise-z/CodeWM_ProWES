/**
 * Test class for the Caro game main entry point and core functionality.
 * This test verifies the basic runtime wiring and one small core rule.
 */
import junit.framework.TestCase;

public class MainTest extends TestCase {

    /**
     * Tests the basic runtime wiring by ensuring the main method can be called
     * without exceptions and the game starts and ends properly.
     */
    public void testBasicRuntimeWiring() {
        // Test that the main method can be invoked without throwing exceptions
        try {
            Main.main(new String[]{});
        } catch (Exception e) {
            fail("Main method should not throw exceptions: " + e.getMessage());
        }
    }

    /**
     * Tests one small core rule: the validity of moves on the game board.
     * Specifically checks that moves within bounds and on empty cells are valid.
     */
    public void testMoveValidity() {
        // Create a new Rules instance to test move validity
        Rules rules = new Rules();
        
        // Test a valid move on an empty cell
        assertTrue("Move at (0,0) should be valid", rules.isValidMove(0, 0));
        
        // Place a move at (0,0)
        rules.placeMove(0, 0);
        
        // Test that the same cell is now invalid (occupied)
        assertFalse("Move at (0,0) should be invalid after being placed", 
                   rules.isValidMove(0, 0));
        
        // Test invalid moves outside board boundaries
        assertFalse("Move at (-1,0) should be invalid", rules.isValidMove(-1, 0));
        assertFalse("Move at (0,-1) should be invalid", rules.isValidMove(0, -1));
        assertFalse("Move at (15,0) should be invalid", rules.isValidMove(15, 0));
        assertFalse("Move at (0,15) should be invalid", rules.isValidMove(0, 15));
    }
}