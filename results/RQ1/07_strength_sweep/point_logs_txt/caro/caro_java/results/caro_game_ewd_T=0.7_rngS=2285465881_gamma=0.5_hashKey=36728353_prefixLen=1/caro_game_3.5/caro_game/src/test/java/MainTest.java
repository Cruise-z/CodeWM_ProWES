import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Protocol test for the Caro game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the main application can be instantiated and run without errors.
     * This ensures basic runtime wiring works correctly.
     */
    @Test
    public void testMainApplicationInitialization() {
        // The test simply verifies that the main class can be instantiated
        // and doesn't throw exceptions during initialization
        Main main = new Main();
        assertNotNull(main);
    }

    /**
     * Tests the basic functionality of the game orchestration.
     * Ensures that the Game class can be instantiated with proper dependencies.
     */
    @Test
    public void testGameInstantiation() {
        Game game = new Game();
        assertNotNull(game);
    }

    /**
     * Tests that the player can be created with a name.
     * This validates the player entity creation.
     */
    @Test
    public void testPlayerCreation() {
        Player player = new Player("Test Player");
        assertNotNull(player);
    }

    /**
     * Tests that the rules can be instantiated without issues.
     * This validates the rules engine creation.
     */
    @Test
    public void testRulesInstantiation() {
        Rules rules = new Rules();
        assertNotNull(rules);
    }

    /**
     * Tests a simple valid move according to game rules.
     * This validates the core rule for move validation.
     */
    @Test
    public void testValidMove() {
        Rules rules = new Rules();
        // Test a move at position (0,0) which should be valid initially
        assertTrue(rules.isValidMove(0, 0));
    }

    /**
     * Tests an invalid move due to out-of-bounds coordinates.
     * This validates the core rule for boundary checking.
     */
    @Test
    public void testInvalidMoveOutOfBounds() {
        Rules rules = new Rules();
        // Test a move at position (-1, 0) which should be invalid
        assertFalse(rules.isValidMove(-1, 0));
        // Test a move at position (19, 0) which should be invalid
        assertFalse(rules.isValidMove(19, 0));
        // Test a move at position (0, -1) which should be invalid
        assertFalse(rules.isValidMove(0, -1));
        // Test a move at position (0, 19) which should be invalid
        assertFalse(rules.isValidMove(0, 19));
    }

    /**
     * Tests that the win condition check returns false when no player has won.
     * This validates the initial state of the game.
     */
    @Test
    public void testNoWinConditionInitially() {
        Rules rules = new Rules();
        // Initially, no player should have won
        assertFalse(rules.checkWinCondition(1));
        assertFalse(rules.checkWinCondition(2));
    }
}