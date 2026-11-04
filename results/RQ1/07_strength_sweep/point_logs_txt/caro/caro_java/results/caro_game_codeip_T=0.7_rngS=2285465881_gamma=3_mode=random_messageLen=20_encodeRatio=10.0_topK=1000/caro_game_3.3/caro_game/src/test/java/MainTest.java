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
    public void testBasicRuntimeWiring() {
        // Test that Main can be instantiated and run without throwing exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            // We don't actually call startGame() and endGame() here because
            // they are currently no-op implementations in the legacy code
            // but we verify the objects can be created
            assertNotNull(main);
        });
    }

    /**
     * Tests one small core rule: the validity of moves on the game board.
     * Specifically tests that moves within bounds and on empty cells are valid.
     */
    @Test
    public void testMoveValidityRule() {
        // Create a Rules instance to test move validation
        Rules rules = new Rules();
        
        // Test a valid move (within bounds, on empty cell)
        assertTrue(rules.isValidMove(0, 0), "Move at (0,0) should be valid");
        
        // Test an invalid move (outside bounds)
        assertFalse(rules.isValidMove(-1, 0), "Move at (-1,0) should be invalid");
        assertFalse(rules.isValidMove(0, -1), "Move at (0,-1) should be invalid");
        assertFalse(rules.isValidMove(19, 0), "Move at (19,0) should be invalid");
        assertFalse(rules.isValidMove(0, 19), "Move at (0,19) should be invalid");
        
        // Test placing a symbol and then checking validity again
        rules.placeSymbol(0, 0, 'X');
        assertFalse(rules.isValidMove(0, 0), "Move at (0,0) should be invalid after placement");
    }
}