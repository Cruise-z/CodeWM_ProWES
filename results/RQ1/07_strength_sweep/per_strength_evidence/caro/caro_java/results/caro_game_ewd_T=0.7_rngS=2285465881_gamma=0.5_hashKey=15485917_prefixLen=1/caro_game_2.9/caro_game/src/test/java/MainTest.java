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
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test that initial board state allows moves to empty positions
        assertTrue(rules.isValidMove(0, 0), "Move to empty position should be valid");
        assertTrue(rules.isValidMove(1, 1), "Move to empty position should be valid");
        assertTrue(rules.isValidMove(2, 2), "Move to empty position should be valid");
        
        // Make a move to occupy a position
        rules.makeMove(1, 1, 'X');
        
        // Test that occupied positions are now invalid
        assertFalse(rules.isValidMove(1, 1), "Move to occupied position should be invalid");
        
        // Test boundary conditions
        assertFalse(rules.isValidMove(-1, 0), "Move outside board should be invalid");
        assertFalse(rules.isValidMove(0, -1), "Move outside board should be invalid");
        assertFalse(rules.isValidMove(3, 0), "Move outside board should be invalid");
        assertFalse(rules.isValidMove(0, 3), "Move outside board should be invalid");
    }
}