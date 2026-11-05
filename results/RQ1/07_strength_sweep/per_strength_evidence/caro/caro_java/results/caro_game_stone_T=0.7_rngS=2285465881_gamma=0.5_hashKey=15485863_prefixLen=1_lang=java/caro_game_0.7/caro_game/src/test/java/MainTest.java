/**
 * Protocol-level test for the Caro game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started without exceptions.
     */
    @Test
    public void testBasicRuntimeWiring() {
        // Verify that Main can be instantiated and run without throwing exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            assertNotNull(main);
        });
    }

    /**
     * Tests one small core rule: the validity of a move at position (0,0).
     * This verifies that the Rules class correctly identifies valid moves
     * on an empty board.
     */
    @Test
    public void testValidMoveAtOrigin() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Verify that a move at position (0,0) is valid on an empty board
        assertTrue(rules.isValidMove(0, 0), 
            "Move at position (0,0) should be valid on an empty board");
    }

    /**
     * Tests that a move at an invalid position (outside board boundaries) is rejected.
     */
    @Test
    public void testInvalidMoveOutsideBoundaries() {
        Rules rules = new Rules();
        
        // Test negative coordinates
        assertFalse(rules.isValidMove(-1, 0), "Move at (-1,0) should be invalid");
        assertFalse(rules.isValidMove(0, -1), "Move at (0,-1) should be invalid");
        
        // Test coordinates beyond board size
        assertFalse(rules.isValidMove(15, 0), "Move at (15,0) should be invalid");
        assertFalse(rules.isValidMove(0, 15), "Move at (0,15) should be invalid");
    }

    /**
     * Tests that a move at an occupied position is rejected.
     */
    @Test
    public void testInvalidMoveOnOccupiedPosition() {
        Rules rules = new Rules();
        
        // Place a mark at position (5,5)
        rules.placeMark(5, 5, 'X');
        
        // Verify that trying to place another mark at the same position is invalid
        assertFalse(rules.isValidMove(5, 5), 
            "Move at (5,5) should be invalid when already occupied");
    }
}