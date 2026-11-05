import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;

/**
 * Protocol test for the Caro game implementation.
 * This test verifies the basic runtime wiring and one small core rule.
 */
public class MainTest {

    /** The game instance used for testing. */
    private Game game;

    /**
     * Sets up the test environment before each test method is run.
     */
    @Before
    public void setUp() {
        game = new Game();
    }

    /**
     * Tests the basic runtime wiring by ensuring the game can be instantiated
     * and its startGame method can be called without throwing exceptions.
     */
    @Test
    public void testGameInstantiationAndStart() {
        // Verify that the game can be instantiated
        assertNotNull(game);
        
        // Verify that startGame can be called without throwing exceptions
        game.startGame();
    }

    /**
     * Tests one small core rule: valid move validation.
     * Ensures that the rules engine correctly identifies valid moves.
     */
    @Test
    public void testValidMoveValidation() {
        Rules rules = new Rules();
        
        // Test a valid move at position (0, 0) with player 'X'
        assertTrue(rules.isValidMove(0, 0, 'X'));
        
        // Test another valid move at position (5, 5) with player 'O'
        assertTrue(rules.isValidMove(5, 5, 'O'));
        
        // Test invalid move due to out of bounds
        assertFalse(rules.isValidMove(-1, 0, 'X'));
        assertFalse(rules.isValidMove(0, -1, 'X'));
        assertFalse(rules.isValidMove(20, 0, 'X'));
        assertFalse(rules.isValidMove(0, 20, 'X'));
        
        // Test invalid move due to occupied position
        rules.updateBoard(0, 0, 'X');
        assertFalse(rules.isValidMove(0, 0, 'O'));
        
        // Test invalid player symbol
        assertFalse(rules.isValidMove(0, 0, 'Z'));
    }

    /**
     * Helper method to check that an object is not null.
     * 
     * @param obj The object to check
     */
    private void assertNotNull(Object obj) {
        assertTrue("Object should not be null", obj != null);
    }

    /**
     * Helper method to check that a condition is false.
     * 
     * @param condition The condition to check
     */
    private void assertFalse(boolean condition) {
        assertTrue("Expected false but got true", !condition);
    }
}