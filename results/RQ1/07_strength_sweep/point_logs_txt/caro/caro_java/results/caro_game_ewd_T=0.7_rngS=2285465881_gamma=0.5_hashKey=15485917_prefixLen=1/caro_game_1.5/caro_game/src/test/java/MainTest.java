/**
 * Protocol-level test for the Caro game.
 * This test verifies the basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the Main class can be instantiated
     * and the game can be started without exceptions.
     */
    @Test
    public void testBasicRuntimeWiring() {
        // Verify that Main can be instantiated and run without throwing exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // We cannot directly test startGame() without side effects,
            // but we can verify the object creation works
            assertNotNull(main);
        });
    }

    /**
     * Tests one small core rule: the validity of a move in the Rules class.
     * Specifically tests that a valid move returns true when the cell is empty.
     */
    @Test
    public void testValidMoveRule() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test that a move at an empty cell (0, 0) is valid
        assertTrue(rules.isValidMove(0, 0), 
            "A move at an empty cell should be valid");
        
        // Test that a move at a non-empty cell is invalid
        // First, place a stone at (0, 0) to make it non-empty
        rules.placeStone(0, 0, 1);
        
        // Now check that the same cell is no longer valid for a move
        assertFalse(rules.isValidMove(0, 0),
            "A move at a non-empty cell should be invalid");
        
        // Test boundary conditions
        assertFalse(rules.isValidMove(-1, 0), 
            "Coordinates outside the board should be invalid");
        assertFalse(rules.isValidMove(0, -1), 
            "Coordinates outside the board should be invalid");
        assertFalse(rules.isValidMove(15, 0), 
            "Coordinates outside the board should be invalid");
        assertFalse(rules.isValidMove(0, 15), 
            "Coordinates outside the board should be invalid");
    }
}