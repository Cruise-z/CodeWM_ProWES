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
    public void testRuntimeWiring() {
        // Test that Main can be instantiated and run without throwing exceptions
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests one small core rule: the validity of moves on the game board.
     * Specifically checks that moves within bounds and on empty positions are valid.
     */
    @Test
    public void testValidMoveRule() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test a valid move - position (7,7) on an empty board
        assertTrue(rules.isValidMove(7, 7), 
            "A move to an empty position should be valid");
        
        // Test an invalid move - position outside board boundaries
        assertFalse(rules.isValidMove(-1, 5), 
            "A move outside the board boundaries should be invalid");
        
        assertFalse(rules.isValidMove(15, 5), 
            "A move outside the board boundaries should be invalid");
        
        assertFalse(rules.isValidMove(5, -1), 
            "A move outside the board boundaries should be invalid");
        
        assertFalse(rules.isValidMove(5, 15), 
            "A move outside the board boundaries should be invalid");
        
        // Test an invalid move - position already occupied
        rules.placeStone(7, 7, 'X');
        assertFalse(rules.isValidMove(7, 7), 
            "A move to an occupied position should be invalid");
    }
}