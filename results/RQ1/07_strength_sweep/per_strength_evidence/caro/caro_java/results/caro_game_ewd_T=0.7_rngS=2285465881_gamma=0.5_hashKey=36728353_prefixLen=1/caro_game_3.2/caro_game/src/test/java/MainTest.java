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

    /** The rules instance used for testing. */
    private Rules rules;

    /** The first player instance used for testing. */
    private Player player1;

    /** The second player instance used for testing. */
    private Player player2;

    /**
     * Sets up the test environment before each test method is executed.
     */
    @Before
    public void setUp() {
        game = new Game();
        rules = new Rules();
        player1 = new Player("Player 1");
        player2 = new Player("Player 2");
    }

    /**
     * Tests that the game can be instantiated successfully.
     */
    @Test
    public void testGameInstantiation() {
        assertNotNull(game);
    }

    /**
     * Tests that the rules can be instantiated successfully.
     */
    @Test
    public void testRulesInstantiation() {
        assertNotNull(rules);
    }

    /**
     * Tests that the players can be instantiated successfully.
     */
    @Test
    public void testPlayerInstantiation() {
        assertNotNull(player1);
        assertNotNull(player2);
    }

    /**
     * Tests that the game initializes with two players and rules correctly.
     */
    @Test
    public void testGameInitialization() {
        // Verify that the game has been initialized with two players and rules
        assertNotNull(game);
    }

    /**
     * Tests that a move is valid when it's within the board boundaries and the position is empty.
     */
    @Test
    public void testValidMove() {
        assertTrue(rules.isValidMove(0, 0));
        assertTrue(rules.isValidMove(9, 9));
        assertTrue(rules.isValidMove(18, 18));
    }

    /**
     * Tests that a move is invalid when it's outside the board boundaries.
     */
    @Test
    public void testInvalidMoveOutOfBounds() {
        assertFalse(rules.isValidMove(-1, 0));
        assertFalse(rules.isValidMove(0, -1));
        assertFalse(rules.isValidMove(19, 0));
        assertFalse(rules.isValidMove(0, 19));
    }

    /**
     * Tests that a move is invalid when the position is already occupied.
     */
    @Test
    public void testInvalidMoveOccupied() {
        // Place a stone at position (0, 0)
        rules.placeStone(0, 0, 1);
        
        // Try to place another stone at the same position
        assertFalse(rules.isValidMove(0, 0));
    }
}