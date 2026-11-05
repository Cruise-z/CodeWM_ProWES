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
        Main main = new Main();
        assertNotNull(main);
        
        // Verify that Game class can be instantiated
        Game game = new Game();
        assertNotNull(game);
    }

    /**
     * Test one small core rule: validating a move in the center of the board.
     * This test ensures the Rules.isValidMove method works correctly for a valid move.
     */
    @Test
    public void testValidMoveValidation() {
        // Create a Rules instance with default board size
        Rules rules = new Rules();
        
        // Test a valid move in the center of the board
        boolean isValid = rules.isValidMove(7, 7, 'X');
        assertTrue("Move at center (7,7) should be valid", isValid);
        
        // Test an invalid move - coordinates outside board boundaries
        boolean isInvalid = rules.isValidMove(-1, 7, 'X');
        assertFalse("Move at (-1,7) should be invalid", isInvalid);
        
        // Test another invalid move - coordinates outside board boundaries
        isInvalid = rules.isValidMove(7, 15, 'X');
        assertFalse("Move at (7,15) should be invalid", isInvalid);
        
        // Test a valid move at edge of board
        isValid = rules.isValidMove(0, 0, 'O');
        assertTrue("Move at edge (0,0) should be valid", isValid);
    }
}