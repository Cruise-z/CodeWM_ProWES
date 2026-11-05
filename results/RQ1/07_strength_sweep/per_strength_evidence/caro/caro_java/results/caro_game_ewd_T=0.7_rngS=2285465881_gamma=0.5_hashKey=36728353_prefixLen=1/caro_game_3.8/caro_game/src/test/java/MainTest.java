import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

/**
 * Protocol test for the Caro game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /** The game instance used for testing. */
    private Game game;

    /** The player instance used for testing. */
    private Player player;

    /** The rules instance used for testing. */
    private Rules rules;

    /**
     * Sets up the test environment before each test method is run.
     */
    @Before
    public void setUp() {
        game = new Game();
        player = new Player("Test Player");
        rules = new Rules();
    }

    /**
     * Tests that the main application can be instantiated and started without errors.
     * This validates the basic runtime wiring.
     */
    @Test
    public void testMainApplicationStart() {
        // This test mainly ensures no exceptions occur during initialization
        // and basic object creation works as expected
        assertNotNull(game);
        assertNotNull(player);
        assertNotNull(rules);
    }

    /**
     * Tests the basic functionality of the Rules class.
     * Specifically checks that a valid move is correctly identified.
     */
    @Test
    public void testValidMove() {
        // Test a valid move at position (0, 0)
        assertTrue(rules.isValidMove(0, 0));
        
        // Test an invalid move outside the board boundaries
        assertFalse(rules.isValidMove(-1, 0));
        assertFalse(rules.isValidMove(0, -1));
        assertFalse(rules.isValidMove(15, 0));
        assertFalse(rules.isValidMove(0, 15));
    }
}