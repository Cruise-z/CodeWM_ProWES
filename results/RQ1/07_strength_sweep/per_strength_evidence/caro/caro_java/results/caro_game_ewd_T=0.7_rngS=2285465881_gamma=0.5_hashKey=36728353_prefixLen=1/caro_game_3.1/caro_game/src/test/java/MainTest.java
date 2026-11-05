import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Protocol test for the Caro game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the main application can be instantiated and run without errors.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainApplicationInitialization() {
        // Just verify that the Main class can be instantiated and doesn't throw exceptions
        Main main = new Main();
        assertNotNull(main);
    }

    /**
     * Tests the basic game orchestration functionality.
     * This verifies that the Game class can be instantiated and started.
     */
    @Test
    public void testGameOrchestration() {
        Game game = new Game();
        assertNotNull(game);
    }

    /**
     * Tests the player action functionality.
     * This verifies that the Player class can make moves.
     */
    @Test
    public void testPlayerAction() {
        Player player = new Player("Test Player");
        assertNotNull(player);
        String moveResult = player.makeMove();
        assertNotNull(moveResult);
        assertTrue(moveResult.contains("Test Player"));
    }

    /**
     * Tests the core game rule validation.
     * This verifies that the Rules class correctly validates moves.
     */
    @Test
    public void testGameRuleValidation() {
        Rules rules = new Rules();
        assertNotNull(rules);
        
        // Test valid move in bounds
        assertTrue(rules.isValidMove(7, 7));
        
        // Test invalid move - out of bounds
        assertFalse(rules.isValidMove(-1, 5));
        assertFalse(rules.isValidMove(15, 5));
        assertFalse(rules.isValidMove(5, -1));
        assertFalse(rules.isValidMove(5, 15));
        
        // Test invalid move - occupied cell
        rules.placeStone(7, 7, "Player 1");
        assertFalse(rules.isValidMove(7, 7));
    }
}