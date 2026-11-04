/**
 * Protocol-level test for the Caro game.
 * This test verifies basic runtime wiring and one small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests basic runtime wiring by ensuring the Main class can be instantiated
     * and the game can be started and ended without exceptions.
     */
    @Test
    public void testBasicRuntimeWiring() {
        // Verify that Main can be instantiated and run without throwing exceptions
        assertDoesNotThrow(() -> {
            Main main = new Main();
            assertNotNull(main);
        });
        
        // Verify that Game can be instantiated and methods can be called
        assertDoesNotThrow(() -> {
            Game game = new Game();
            assertNotNull(game);
            game.startGame();
            game.endGame();
        });
    }

    /**
     * Tests one small core rule: the validity of moves on the game board.
     * This ensures that the Rules class correctly identifies valid and invalid moves.
     */
    @Test
    public void testOneSmallCoreRule() {
        // Create a new game instance
        Game game = new Game();
        
        // Get the rules from the game
        Rules rules = game.getRules(); // This method needs to be added to Game class
        
        // Test valid move
        assertTrue(rules.isValidMove(0, 0), "Move at (0,0) should be valid");
        
        // Test invalid move - out of bounds
        assertFalse(rules.isValidMove(-1, 0), "Move at (-1,0) should be invalid");
        assertFalse(rules.isValidMove(0, 3), "Move at (0,3) should be invalid");
        
        // Test invalid move - occupied cell
        rules.makeMove(0, 0, game.getPlayer1()); // Make a move
        assertFalse(rules.isValidMove(0, 0), "Move at (0,0) should be invalid after being taken");
    }
}