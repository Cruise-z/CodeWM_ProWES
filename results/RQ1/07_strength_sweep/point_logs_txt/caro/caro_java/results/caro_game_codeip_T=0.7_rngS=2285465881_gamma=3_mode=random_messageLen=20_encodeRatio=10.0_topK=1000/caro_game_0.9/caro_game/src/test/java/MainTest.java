/**
 * Test class for the Caro game main entry point.
 * This test verifies basic runtime wiring and one small core rule.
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
        // Test that Main can be instantiated
        Main main = new Main();
        assertNotNull(main);
        
        // Test that Game can be created and started/ended
        Game game = new Game();
        assertNotNull(game);
        
        // Verify that the game starts and ends without throwing exceptions
        assertDoesNotThrow(() -> {
            game.startGame();
            game.endGame();
        });
    }

    /**
     * Tests one small core rule: the validity of a move in the Rules class.
     * Specifically tests that a valid move returns true.
     */
    @Test
    public void testValidMoveRule() {
        // Create a new Rules instance
        Rules rules = new Rules();
        
        // Test a valid move at position (0,0) with player symbol "X"
        boolean result = rules.isValidMove(0, 0, "X");
        assertTrue(result, "A valid move at position (0,0) should return true");
        
        // Test another valid move at position (1,1) with player symbol "O"
        result = rules.isValidMove(1, 1, "O");
        assertTrue(result, "A valid move at position (1,1) should return true");
        
        // Test invalid move - position outside board boundaries
        result = rules.isValidMove(-1, 0, "X");
        assertFalse(result, "An invalid move with negative row index should return false");
        
        // Test invalid move - position outside board boundaries
        result = rules.isValidMove(0, 3, "X");
        assertFalse(result, "An invalid move with column index exceeding board size should return false");
    }
}