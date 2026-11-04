import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Protocol-level test for the Caro game implementation.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Test basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started without exceptions.
     */
    @Test
    public void testRuntimeWiring() {
        // Verify that Main class can be instantiated and run without exceptions
        try {
            Main.main(new String[]{});
        } catch (Exception e) {
            fail("Main class should run without exceptions: " + e.getMessage());
        }
    }

    /**
     * Test one small core rule: validating that a move on an empty board is valid.
     */
    @Test
    public void testValidMoveOnEmptyBoard() {
        // Create a Rules instance
        Rules rules = new Rules();
        
        // Test that a move at position (7, 7) on an empty board is valid
        boolean isValid = rules.isValidMove(7, 7, 'X');
        
        assertTrue("Move at (7, 7) on empty board should be valid", isValid);
        
        // Verify that the board is still empty at that position
        char[][] board = rules.getBoard();
        assertEquals("Position (7, 7) should be empty before move", ' ', board[7][7]);
    }
}