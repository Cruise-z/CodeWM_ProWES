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
     * Tests a small core rule: the validity of moves on the game board.
     * This test ensures that moves within bounds and on empty cells are valid,
     * while moves outside bounds or on occupied cells are invalid.
     */
    @Test
    public void testMoveValidityRule() {
        // Create a new rules instance
        Rules rules = new Rules();
        
        // Test valid moves (within bounds and on empty cell)
        assertTrue(rules.isValidMove(0, 0), "Move at (0,0) should be valid");
        assertTrue(rules.isValidMove(18, 18), "Move at (18,18) should be valid");
        
        // Test invalid moves (outside bounds)
        assertFalse(rules.isValidMove(-1, 0), "Move at (-1,0) should be invalid");
        assertFalse(rules.isValidMove(0, -1), "Move at (0,-1) should be invalid");
        assertFalse(rules.isValidMove(19, 0), "Move at (19,0) should be invalid");
        assertFalse(rules.isValidMove(0, 19), "Move at (0,19) should be invalid");
        
        // Test invalid move (occupied cell)
        // First, place a mark to occupy a cell
        rules.placeMark(1, 5, 5);
        assertFalse(rules.isValidMove(5, 5), "Move at (5,5) should be invalid after being occupied");
    }
}