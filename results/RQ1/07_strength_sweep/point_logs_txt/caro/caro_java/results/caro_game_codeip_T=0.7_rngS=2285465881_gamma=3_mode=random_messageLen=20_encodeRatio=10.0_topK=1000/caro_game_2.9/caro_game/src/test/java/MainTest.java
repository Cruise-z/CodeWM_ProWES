/**
 * Test class for the Caro game main entry point.
 * This test verifies basic runtime wiring and a small core rule.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MainTest {

    /**
     * Tests the basic runtime wiring by ensuring the main class can be instantiated
     * and the game can be started and ended without exceptions.
     */
    @Test
    public void testBasicRuntimeWiring() {
        // Test that we can create a Main instance and call its methods
        Main main = new Main();
        assertNotNull(main);
        
        // Since startGame and endGame just print messages in current implementation,
        // we mainly verify they don't throw exceptions
        assertDoesNotThrow(() -> {
            main.game = new Game();
            main.game.startGame();
            main.game.endGame();
        });
    }

    /**
     * Tests a small core rule: the validity of moves on the game board.
     * Specifically tests that moves within bounds and on empty cells are valid.
     */
    @Test
    public void testCoreRuleMoveValidation() {
        // Create a game instance to access the rules
        Game game = new Game();
        
        // Test valid moves (within bounds and on empty cell)
        assertTrue(game.rules.isValidMove(0, 0), "Move at (0,0) should be valid");
        assertTrue(game.rules.isValidMove(9, 9), "Move at (9,9) should be valid");
        assertTrue(game.rules.isValidMove(18, 18), "Move at (18,18) should be valid");
        
        // Test invalid moves (out of bounds)
        assertFalse(game.rules.isValidMove(-1, 0), "Move at (-1,0) should be invalid");
        assertFalse(game.rules.isValidMove(0, -1), "Move at (0,-1) should be invalid");
        assertFalse(game.rules.isValidMove(19, 0), "Move at (19,0) should be invalid");
        assertFalse(game.rules.isValidMove(0, 19), "Move at (0,19) should be invalid");
        
        // Test that after making a move, the position becomes invalid
        game.rules.makeMove(0, 0, 'X');
        assertFalse(game.rules.isValidMove(0, 0), "Move at (0,0) should be invalid after being taken");
    }
}