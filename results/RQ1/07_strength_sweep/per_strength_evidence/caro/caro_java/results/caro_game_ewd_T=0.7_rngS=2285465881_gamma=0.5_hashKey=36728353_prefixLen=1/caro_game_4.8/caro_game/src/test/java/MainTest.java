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
        // The actual game logic is tested elsewhere
        assertNotNull(game);
    }

    /**
     * Tests that a player can be created with a valid name.
     */
    @Test
    public void testPlayerCreation() {
        assertEquals("Test Player", player.getName());
    }

    /**
     * Tests that a player can make a move successfully.
     */
    @Test
    public void testPlayerMakeMove() {
        assertTrue(player.makeMove(7, 7));
    }

    /**
     * Tests that the game rules can validate a move at a valid position.
     */
    @Test
    public void testRulesValidateValidMove() {
        assertTrue(rules.isValidMove(7, 7));
    }

    /**
     * Tests that the game rules correctly reject a move at an invalid position.
     */
    @Test
    public void testRulesValidateInvalidMove() {
        assertFalse(rules.isValidMove(-1, 7));
        assertFalse(rules.isValidMove(7, 15));
    }

    /**
     * Tests that the game rules correctly identify a win condition when five stones
     * are placed consecutively in a row.
     */
    @Test
    public void testRulesCheckWinConditionHorizontal() {
        // Setup a winning scenario horizontally
        rules.placeStone(7, 5, 1);
        rules.placeStone(7, 6, 1);
        rules.placeStone(7, 7, 1);
        rules.placeStone(7, 8, 1);
        rules.placeStone(7, 9, 1);
        
        assertTrue(rules.checkWinCondition(7, 9, 1));
    }

    /**
     * Tests that the game rules correctly identify a win condition when five stones
     * are placed consecutively in a column.
     */
    @Test
    public void testRulesCheckWinConditionVertical() {
        // Setup a winning scenario vertically
        rules.placeStone(5, 7, 2);
        rules.placeStone(6, 7, 2);
        rules.placeStone(7, 7, 2);
        rules.placeStone(8, 7, 2);
        rules.placeStone(9, 7, 2);
        
        assertTrue(rules.checkWinCondition(9, 7, 2));
    }

    /**
     * Tests that the game rules correctly identify a win condition when five stones
     * are placed consecutively in a diagonal (top-left to bottom-right).
     */
    @Test
    public void testRulesCheckWinConditionDiagonal1() {
        // Setup a winning scenario diagonally
        rules.placeStone(5, 5, 1);
        rules.placeStone(6, 6, 1);
        rules.placeStone(7, 7, 1);
        rules.placeStone(8, 8, 1);
        rules.placeStone(9, 9, 1);
        
        assertTrue(rules.checkWinCondition(9, 9, 1));
    }

    /**
     * Tests that the game rules correctly identify a win condition when five stones
     * are placed consecutively in a diagonal (bottom-left to top-right).
     */
    @Test
    public void testRulesCheckWinConditionDiagonal2() {
        // Setup a winning scenario diagonally
        rules.placeStone(9, 5, 2);
        rules.placeStone(8, 6, 2);
        rules.placeStone(7, 7, 2);
        rules.placeStone(6, 8, 2);
        rules.placeStone(5, 9, 2);
        
        assertTrue(rules.checkWinCondition(5, 9, 2));
    }
}