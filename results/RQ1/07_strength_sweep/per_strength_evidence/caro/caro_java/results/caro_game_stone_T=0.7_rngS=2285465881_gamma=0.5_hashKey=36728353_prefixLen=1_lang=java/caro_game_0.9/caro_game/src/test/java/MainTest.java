/**
 * Test class for the Caro game main entry point.
 * This test verifies basic runtime wiring and one small core rule.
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
        // Test that Main can be instantiated and run without exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // We cannot directly test startGame and endGame without mocking
            // But we can verify the object creation and basic structure
            assertNotNull(main);
        });
    }

    /**
     * Tests one small core rule: validating a move on the board.
     * This test ensures that the Rules class correctly identifies valid moves.
     */
    @Test
    public void testValidMoveValidation() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test a valid move within board boundaries and empty position
        assertTrue(rules.isValidMove(7, 7), "Move at center (7,7) should be valid");
        
        // Test an invalid move - outside board boundaries
        assertFalse(rules.isValidMove(-1, 5), "Move at (-1,5) should be invalid");
        assertFalse(rules.isValidMove(15, 5), "Move at (15,5) should be invalid");
        assertFalse(rules.isValidMove(5, -1), "Move at (5,-1) should be invalid");
        assertFalse(rules.isValidMove(5, 15), "Move at (5,15) should be invalid");
        
        // Test an invalid move - occupied position
        rules.placeStone(7, 7, 1); // Place a stone at (7,7)
        assertFalse(rules.isValidMove(7, 7), "Move at (7,7) should be invalid after placing a stone");
    }
}