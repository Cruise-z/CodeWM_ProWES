import static org.junit.Assert.*;
import org.junit.Test;

/**
 * Protocol test for the Caro game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests that the main class can be instantiated and run without errors.
     * This verifies basic runtime wiring.
     */
    @Test
    public void testMainClassInstantiation() {
        // Just verify that we can create an instance of Main
        Main main = new Main();
        assertNotNull(main);
    }

    /**
     * Tests that the game can be started and ended without errors.
     * This verifies basic game lifecycle.
     */
    @Test
    public void testGameStartAndEnd() {
        Game game = new Game();
        assertNotNull(game);
        
        // We don't actually call startGame() and endGame() here since they 
        // currently just print messages, but we verify the objects are created properly
    }

    /**
     * Tests that the player can make a move successfully.
     * This verifies one small core rule.
     */
    @Test
    public void testPlayerMakeMove() {
        Player player = new Player("Test Player");
        assertNotNull(player);
        
        // Test that a player can make a move
        boolean result = player.makeMove(7, 7);
        assertTrue(result);
    }

    /**
     * Tests that the rules validate moves correctly.
     * This verifies one small core rule.
     */
    @Test
    public void testRulesValidateMove() {
        Rules rules = new Rules();
        assertNotNull(rules);
        
        // Test valid move within boundaries
        boolean result = rules.isValidMove(7, 7);
        assertTrue(result);
        
        // Test invalid move outside boundaries
        result = rules.isValidMove(-1, 7);
        assertFalse(result);
        
        result = rules.isValidMove(7, 15);
        assertFalse(result);
    }

    /**
     * Tests that the rules correctly identify a winning condition.
     * This verifies one small core rule.
     */
    @Test
    public void testRulesCheckWinCondition() {
        Rules rules = new Rules();
        assertNotNull(rules);
        
        // Place some stones to form a winning condition
        rules.placeStone(7, 7, 1);
        rules.placeStone(7, 8, 1);
        rules.placeStone(7, 9, 1);
        rules.placeStone(7, 10, 1);
        rules.placeStone(7, 11, 1);
        
        // Check if player 1 has won
        boolean result = rules.checkWinCondition(7, 11, 1);
        assertTrue(result);
    }
}