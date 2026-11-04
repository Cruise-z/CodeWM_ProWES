/**
 * Test class for the Caro game main entry point.
 * This test verifies the basic runtime wiring and a small core rule.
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
        // Test that the main class can be instantiated
        Main main = new Main();
        assertNotNull(main, "Main instance should not be null");
        
        // Test that game can be started and ended
        // We cannot directly test the full game flow without mocking,
        // but we can verify the objects are properly initialized
        Game game = main.game;
        assertNotNull(game, "Game instance should not be null after instantiation");
    }

    /**
     * Tests a small core rule: the validity of moves on the game board.
     * Specifically tests that moves within bounds and on empty positions are valid.
     */
    @Test
    public void testCoreRuleMoveValidity() {
        // Create a rules instance
        Rules rules = new Rules();
        
        // Test valid moves (within bounds and on empty position)
        assertTrue(rules.isValidMove(0, 0), "Move at (0,0) should be valid");
        assertTrue(rules.isValidMove(9, 9), "Move at (9,9) should be valid");
        assertTrue(rules.isValidMove(18, 18), "Move at (18,18) should be valid");
        
        // Place a move to make a position occupied
        rules.placeMove(0, 0, 'X');
        
        // Test invalid moves (occupied position)
        assertFalse(rules.isValidMove(0, 0), "Move at (0,0) should be invalid after being occupied");
        
        // Test invalid moves (out of bounds)
        assertFalse(rules.isValidMove(-1, 0), "Move at (-1,0) should be invalid");
        assertFalse(rules.isValidMove(0, -1), "Move at (0,-1) should be invalid");
        assertFalse(rules.isValidMove(19, 0), "Move at (19,0) should be invalid");
        assertFalse(rules.isValidMove(0, 19), "Move at (0,19) should be invalid");
    }
}