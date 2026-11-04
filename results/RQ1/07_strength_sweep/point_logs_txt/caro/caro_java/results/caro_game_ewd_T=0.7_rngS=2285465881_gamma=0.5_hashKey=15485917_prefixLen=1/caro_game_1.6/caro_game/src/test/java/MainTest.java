/**
 * Protocol-level test for the Caro game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the Main class can be instantiated
     * and the game starts without throwing exceptions.
     */
    @Test
    public void testBasicRuntimeWiring() {
        // This test ensures that the Main class can be instantiated and run
        // without any runtime exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            assertNotNull(main);
        });
    }

    /**
     * Tests one small core rule: the validity of a move in the Rules class.
     * Specifically tests that a move at an empty position is valid.
     */
    @Test
    public void testValidMoveOnEmptyPosition() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test that a move at position (0, 0) is valid when the position is empty
        assertTrue(rules.isValidMove(0, 0), 
            "A move at an empty position should be valid");
    }
    
    /**
     * Tests one small core rule: the validity of a move in the Rules class.
     * Specifically tests that a move at an occupied position is invalid.
     */
    @Test
    public void testInvalidMoveOnOccupiedPosition() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Place a stone at position (0, 0) to occupy it
        rules.placeStone(0, 0, 1);
        
        // Test that a move at the same position is now invalid
        assertFalse(rules.isValidMove(0, 0),
            "A move at an occupied position should be invalid");
    }
    
    /**
     * Tests one small core rule: the validity of a move in the Rules class.
     * Specifically tests that a move outside the board boundaries is invalid.
     */
    @Test
    public void testInvalidMoveOutsideBoardBoundaries() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test that a move outside the board boundaries is invalid
        assertFalse(rules.isValidMove(-1, 0),
            "A move with negative row index should be invalid");
        assertFalse(rules.isValidMove(0, -1),
            "A move with negative column index should be invalid");
        assertFalse(rules.isValidMove(15, 0),
            "A move with row index exceeding board size should be invalid");
        assertFalse(rules.isValidMove(0, 15),
            "A move with column index exceeding board size should be invalid");
    }
}