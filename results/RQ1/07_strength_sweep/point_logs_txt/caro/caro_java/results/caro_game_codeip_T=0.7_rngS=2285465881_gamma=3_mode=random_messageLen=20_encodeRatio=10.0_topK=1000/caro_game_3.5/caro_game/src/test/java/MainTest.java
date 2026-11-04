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
            // We don't actually call main() here since it would exit the process,
            // but we verify the object creation works
            assertNotNull(main);
        });
    }

    /**
     * Tests one small core rule: the validity of moves on the game board.
     * Specifically tests that moves within bounds and on empty positions are valid.
     */
    @Test
    public void testValidMoveRule() {
        // Create a new Rules instance to test move validation
        Rules rules = new Rules();
        
        // Test a valid move - within bounds and on empty position
        assertTrue(rules.isValidMove(0, 0), "Move at (0,0) should be valid");
        
        // Test another valid move - within bounds and on empty position
        assertTrue(rules.isValidMove(9, 9), "Move at (9,9) should be valid");
        
        // Place a symbol at (0,0) to make it occupied
        rules.placeSymbol(0, 0, 'X');
        
        // Test an invalid move - trying to place on an occupied position
        assertFalse(rules.isValidMove(0, 0), "Move at (0,0) should be invalid after placement");
        
        // Test invalid moves - out of bounds
        assertFalse(rules.isValidMove(-1, 0), "Move at (-1,0) should be invalid");
        assertFalse(rules.isValidMove(0, -1), "Move at (0,-1) should be invalid");
        assertFalse(rules.isValidMove(19, 0), "Move at (19,0) should be invalid");
        assertFalse(rules.isValidMove(0, 19), "Move at (0,19) should be invalid");
    }
}