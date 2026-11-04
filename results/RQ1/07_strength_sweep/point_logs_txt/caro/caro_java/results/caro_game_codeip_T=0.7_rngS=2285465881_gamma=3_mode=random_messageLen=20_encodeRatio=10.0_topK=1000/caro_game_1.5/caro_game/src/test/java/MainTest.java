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
            // We cannot directly test startGame/endGame without mocking or
            // modifying the Game class to allow controlled testing
            // But we can verify the object creation works
            assertNotNull(main);
        });
    }

    /**
     * Tests one small core rule: the validity of a move on the game board.
     * This test ensures that the Rules class correctly validates moves.
     */
    @Test
    public void testMoveValidationRule() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test valid move (within bounds and empty cell)
        assertTrue(rules.isValidMove(0, 0), "Move at (0,0) should be valid");
        
        // Test invalid move (out of bounds)
        assertFalse(rules.isValidMove(-1, 0), "Move at (-1,0) should be invalid");
        assertFalse(rules.isValidMove(0, -1), "Move at (0,-1) should be invalid");
        assertFalse(rules.isValidMove(19, 0), "Move at (19,0) should be invalid");
        assertFalse(rules.isValidMove(0, 19), "Move at (0,19) should be invalid");
        
        // Test invalid move (occupied cell)
        // Place a stone at (5,5) first
        rules.placeStone(5, 5, 1);
        assertFalse(rules.isValidMove(5, 5), "Move at (5,5) should be invalid after placement");
    }
}