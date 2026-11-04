import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Protocol-level test for the Caro game.
 * This test verifies basic runtime wiring and one small core rule.
 */
public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started and ended without exceptions.
     */
    @Test
    public void testBasicRuntimeWiring() {
        // Ensure Main can be instantiated
        Main main = new Main();
        assertNotNull(main);
        
        // Verify that game can be started and ended
        // Note: This test doesn't actually execute the game logic,
        // but ensures the basic structure works
        assertDoesNotThrow(() -> {
            main.game = new Game();
            main.game.startGame();
            main.game.endGame();
        });
    }

    /**
     * Tests one small core rule: the validity of moves on the board.
     * Specifically tests that moves within bounds and on empty cells are valid.
     */
    @Test
    public void testMoveValidityRule() {
        // Create a game instance to access rules
        Game game = new Game();
        Rules rules = game.rules;
        
        // Test valid move - within bounds and on empty cell
        assertTrue(rules.isValidMove(7, 7), "Center move should be valid");
        
        // Place a move to occupy a cell
        rules.placeMove(7, 7, "X");
        
        // Test invalid move - trying to place on an occupied cell
        assertFalse(rules.isValidMove(7, 7), "Move on occupied cell should be invalid");
        
        // Test invalid move - outside board boundaries
        assertFalse(rules.isValidMove(-1, 7), "Move with negative row should be invalid");
        assertFalse(rules.isValidMove(15, 7), "Move beyond board size should be invalid");
        assertFalse(rules.isValidMove(7, -1), "Move with negative column should be invalid");
        assertFalse(rules.isValidMove(7, 15), "Move beyond board column should be invalid");
    }
}