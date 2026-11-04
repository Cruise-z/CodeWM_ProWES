/**
 * Test class for the Caro game protocol.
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
    public void testRuntimeWiring() {
        // Ensure that the Main class can be instantiated and run without exceptions
        assertDoesNotThrow(() -> {
            Main.main(new String[]{});
        });
    }

    /**
     * Tests one small core rule: valid move validation.
     * This test verifies that the Rules class correctly identifies valid moves
     * on an empty board.
     */
    @Test
    public void testValidMoveRule() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test a valid move at position (7, 7) on an empty board
        assertTrue(rules.isValidMove(7, 7), "Move at (7, 7) should be valid on an empty board");
        
        // Test another valid move at position (0, 0)
        assertTrue(rules.isValidMove(0, 0), "Move at (0, 0) should be valid on an empty board");
        
        // Test a valid move at the maximum board position
        assertTrue(rules.isValidMove(14, 14), "Move at (14, 14) should be valid on an empty board");
        
        // Test an invalid move - coordinates outside the board
        assertFalse(rules.isValidMove(-1, 5), "Move at (-1, 5) should be invalid");
        assertFalse(rules.isValidMove(5, 15), "Move at (5, 15) should be invalid");
        assertFalse(rules.isValidMove(15, 5), "Move at (15, 5) should be invalid");
        assertFalse(rules.isValidMove(5, -1), "Move at (5, -1) should be invalid");
        
        // Test an invalid move - position already occupied
        // First, place a stone at (7, 7)
        rules.placeStone(7, 7, 1);
        // Then try to place another stone at the same position
        assertFalse(rules.isValidMove(7, 7), "Move at (7, 7) should be invalid after being occupied");
    }
}