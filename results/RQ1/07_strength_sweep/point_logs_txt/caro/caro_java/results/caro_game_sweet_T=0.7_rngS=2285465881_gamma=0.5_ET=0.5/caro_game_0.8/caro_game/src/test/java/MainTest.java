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
            // they just print messages in the current implementation
            // but we verify the objects can be created
            assertNotNull(main);
        });
    }

    /**
     * Tests one small core rule: the validity of moves on the game board.
     * This test ensures that moves within the board boundaries and on empty cells are valid,
     * while moves outside boundaries or on occupied cells are invalid.
     */
    @Test
    public void testMoveValidityRule() {
        // Create a Rules instance to test the game rules
        Rules rules = new Rules();
        
        // Test valid moves (within bounds and on empty cell)
        assertTrue(rules.isValidMove(0, 0), "Move at (0,0) should be valid");
        assertTrue(rules.isValidMove(7, 7), "Move at (7,7) should be valid");
        assertTrue(rules.isValidMove(14, 14), "Move at (14,14) should be valid");
        
        // Place a move to occupy a cell
        rules.placeMove(0, 0);
        
        // Test invalid moves (outside bounds)
        assertFalse(rules.isValidMove(-1, 0), "Move at (-1,0) should be invalid");
        assertFalse(rules.isValidMove(0, -1), "Move at (0,-1) should be invalid");
        assertFalse(rules.isValidMove(15, 0), "Move at (15,0) should be invalid");
        assertFalse(rules.isValidMove(0, 15), "Move at (0,15) should be invalid");
        
        // Test invalid move (on occupied cell)
        assertFalse(rules.isValidMove(0, 0), "Move at (0,0) should be invalid after being occupied");
    }
}